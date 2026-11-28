variable "aws_region" {
  description = "AWS Cloud region to deploy the infrastructure"
  type        = string
  default     = "us-east-1"
}

variable "instance_type" {
  description = "EC2 Instance Compute Size (Recommended: t3.medium or t2.medium with 4GB RAM)"
  type        = string
  default     = "t3.medium"
}

variable "key_name" {
  description = "Name of the existing AWS Key Pair (.pem) to SSH into the instance"
  type        = string
  default     = ""
}

variable "environment" {
  description = "Deployment environment name"
  type        = string
  default     = "production"
}

variable "git_repo_url" {
  description = "Git Repository URL to clone onto the server (optional)"
  type        = string
  default     = "https://github.com/your-username/TalentPulse.git"
}
