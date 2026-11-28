output "instance_public_ip" {
  description = "Public IP address of the deployed EC2 Cloud Server"
  value       = aws_instance.talentpulse_server.public_ip
}

output "deployment_url" {
  description = "Primary Working Accessible Web Application URL"
  value       = "http://${aws_instance.talentpulse_server.public_ip}"
}

output "eureka_dashboard_url" {
  description = "Service Registry & Discovery Dashboard"
  value       = "http://${aws_instance.talentpulse_server.public_ip}:8761"
}

output "api_gateway_url" {
  description = "Spring Cloud API Gateway Entry Point"
  value       = "http://${aws_instance.talentpulse_server.public_ip}:8080"
}

output "ssh_login_command" {
  description = "Command to SSH connect into the server"
  value       = "ssh -i <your-key-file.pem> ubuntu@${aws_instance.talentpulse_server.public_ip}"
}
