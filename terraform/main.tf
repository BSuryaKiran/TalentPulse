terraform {
  required_version = ">= 1.5.0"
  required_providers {
    aws = {
      source  = "hashicorp/aws"
      version = "~> 5.0"
    }
  }
}

provider "aws" {
  region = var.aws_region
}

# -----------------------------------------------------------------------------
# 1. Fetch Latest Ubuntu 22.04 LTS AMI Dynamically
# -----------------------------------------------------------------------------
data "aws_ami" "ubuntu" {
  most_recent = true
  owners      = ["099720109477"] # Canonical

  filter {
    name   = "name"
    values = ["ubuntu/images/hvm-ssd/ubuntu-jammy-22.04-amd64-server-*"]
  }

  filter {
    name   = "virtualization-type"
    values = ["hvm"]
  }
}

# -----------------------------------------------------------------------------
# 2. Security Group for TalentPulse Cloud Deployment
# -----------------------------------------------------------------------------
resource "aws_security_group" "talentpulse_sg" {
  name        = "talentpulse-security-group-${var.environment}"
  description = "Security group for TalentPulse microservices and web portal"

  # SSH for administrative access
  ingress {
    description = "SSH access"
    from_port   = 22
    to_port     = 22
    protocol    = "tcp"
    cidr_blocks = ["0.0.0.0/0"]
  }

  # HTTP Web Application (Port 80)
  ingress {
    description = "HTTP Public Web Traffic"
    from_port   = 80
    to_port     = 80
    protocol    = "tcp"
    cidr_blocks = ["0.0.0.0/0"]
  }

  # HTTPS Web Traffic (Port 443)
  ingress {
    description = "HTTPS Secure Web Traffic"
    from_port   = 443
    to_port     = 443
    protocol    = "tcp"
    cidr_blocks = ["0.0.0.0/0"]
  }

  # Spring Cloud API Gateway (Port 8080)
  ingress {
    description = "API Gateway REST Endpoint"
    from_port   = 8080
    to_port     = 8080
    protocol    = "tcp"
    cidr_blocks = ["0.0.0.0/0"]
  }

  # Eureka Service Discovery Dashboard (Port 8761)
  ingress {
    description = "Eureka Registry Web Dashboard"
    from_port   = 8761
    to_port     = 8761
    protocol    = "tcp"
    cidr_blocks = ["0.0.0.0/0"]
  }

  # Outbound Internet Access
  egress {
    description = "Allow all outbound traffic"
    from_port   = 0
    to_port     = 0
    protocol    = "-1"
    cidr_blocks = ["0.0.0.0/0"]
  }

  tags = {
    Name        = "talentpulse-sg-${var.environment}"
    Project     = "TalentPulse"
    Environment = var.environment
  }
}

# -----------------------------------------------------------------------------
# 3. AWS EC2 Cloud Compute Instance (Docker Host)
# -----------------------------------------------------------------------------
resource "aws_instance" "talentpulse_server" {
  ami                         = data.aws_ami.ubuntu.id
  instance_type               = var.instance_type
  key_name                    = var.key_name != "" ? var.key_name : null
  vpc_security_group_ids      = [aws_security_group.talentpulse_sg.id]
  associate_public_ip_address = true

  root_block_device {
    volume_size           = 30
    volume_type           = "gp3"
    delete_on_termination = true
  }

  user_data = <<-EOF
              #!/bin/bash
              set -e

              # 1. Update OS Packages
              apt-get update -y
              apt-get install -y ca-certificates curl gnupg lsb-release git git-lfs

              # 2. Install Official Docker & Docker Compose Plugin
              mkdir -p /etc/apt/keyrings
              curl -fsSL https://download.docker.com/linux/ubuntu/gpg | gpg --dearmor -o /etc/apt/keyrings/docker.gpg
              echo "deb [arch=$(dpkg --print-architecture) signed-by=/etc/apt/keyrings/docker.gpg] https://download.docker.com/linux/ubuntu $(lsb_release -cs) stable" | tee /etc/apt/sources.list.d/docker.list > /dev/null

              apt-get update -y
              apt-get install -y docker-ce docker-ce-cli containerd.io docker-buildx-plugin docker-compose-plugin

              systemctl start docker
              systemctl enable docker
              usermod -aG docker ubuntu

              # 3. Create TalentPulse Working Directory
              mkdir -p /opt/talentpulse
              cd /opt/talentpulse

              # Note: If deploying from a public/private Git repository:
              # git clone ${var.git_repo_url} .
              # docker compose up -d --build

              echo "Docker and infrastructure initialization completed." > /var/log/talentpulse-init.log
              EOF

  tags = {
    Name        = "TalentPulse-Cloud-Host"
    Project     = "TalentPulse"
    ManagedBy   = "Terraform-IaC"
    Environment = var.environment
  }
}
