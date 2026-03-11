variable "cluster_name" {
  default = "siaes-cluster"
}

variable "db_password" {
  description = "Senha do banco de dados PostgreSQL RDS"
  type        = string
  sensitive   = true
}