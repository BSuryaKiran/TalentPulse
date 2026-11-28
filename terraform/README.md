# TalentPulse - Terraform Infrastructure as Code (IaC)

This directory contains the automated Infrastructure as Code (IaC) configuration to deploy the **TalentPulse Enterprise Platform** to **Amazon Web Services (AWS)** using Terraform and Docker.

---

## Architecture Overview
The Terraform configuration provisions:
- **AWS EC2 Virtual Machine (`t3.medium`)** with Ubuntu 22.04 LTS and 30GB SSD storage.
- **Custom Security Group (Firewall)**:
  - Port `80` (HTTP Web Application Portal)
  - Port `443` (HTTPS Web Traffic)
  - Port `8080` (Spring Cloud API Gateway)
  - Port `8761` (Eureka Service Discovery Dashboard)
  - Port `22` (Secure SSH Administrative Access)
- **Automated Cloud-Init (`user_data`)**:
  - Automatically installs Docker and Docker Compose Plugin on the cloud server.

---

## 3-Step Deployment Commands

### 1. Initialize Terraform
```bash
terraform init
```

### 2. Preview Infrastructure Plan
```bash
terraform plan
```

### 3. Deploy to AWS Cloud
```bash
terraform apply -auto-approve
```

---

## Outputs & Accessible URLs
Upon completion, Terraform will output:
- `deployment_url`: `http://<EC2-PUBLIC-IP>` (Working accessible web application)
- `eureka_dashboard_url`: `http://<EC2-PUBLIC-IP>:8761` (Service Discovery)
- `api_gateway_url`: `http://<EC2-PUBLIC-IP>:8080` (Microservices Gateway)
- `ssh_login_command`: `ssh -i <your-key.pem> ubuntu@<EC2-PUBLIC-IP>`

---

## Teardown (Avoid Cloud Charges After Grading)
```bash
terraform destroy -auto-approve
```
