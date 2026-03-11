# Security Group para o RDS - permite conexão do EKS
resource "aws_security_group" "rds_sg" {
  name        = "${var.cluster_name}-rds-sg"
  description = "Security group para RDS PostgreSQL"
  vpc_id      = module.vpc.vpc_id

  ingress {
    description     = "PostgreSQL do EKS nodes"
    from_port       = 5432
    to_port         = 5432
    protocol        = "tcp"
    security_groups = [module.eks.node_security_group_id]
  }

  egress {
    description = "Permitir todo trafego de saida"
    from_port   = 0
    to_port     = 0
    protocol    = "-1"
    cidr_blocks = ["0.0.0.0/0"]
  }
}

# Módulo RDS PostgreSQL usando o módulo oficial do Terraform
module "rds" {
  source  = "terraform-aws-modules/rds/aws"
  version = "~> 6.0"

  identifier = "${var.cluster_name}-postgres"

  # Engine
  engine         = "postgres"
  engine_version = "15.15"
  family         = "postgres15"
  instance_class = "db.t3.micro"

  # Storage
  allocated_storage     = 20
  max_allocated_storage = 100
  storage_type          = "gp3"
  storage_encrypted     = true

  # Database
  db_name  = "siaes"
  username = "siaes_admin"
  password = var.db_password
  port     = 5432

  # Isso faz com que o módulo não altere a senha do usuário master após a criação inicial, usando uma secret do AWS Secrets Manager.
  # Em um ambiente de produção, é recomendável usar o Secrets Manager para gerenciar senhas.
  manage_master_user_password = false

  # Network
  create_db_subnet_group = true
  db_subnet_group_name   = "${var.cluster_name}-rds-subnet-group"
  subnet_ids             = module.vpc.private_subnets
  vpc_security_group_ids = [aws_security_group.rds_sg.id]
  publicly_accessible    = false

  depends_on = [module.vpc, module.eks, aws_security_group.rds_sg]

  # Monitoring
  enabled_cloudwatch_logs_exports = ["postgresql", "upgrade"]
  create_cloudwatch_log_group    = true
}