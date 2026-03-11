terraform {
  backend "s3" {
    bucket  = "tf-state-backend-siaes"
    key     = "siaes/terraform.tfstate"
    region  = "us-east-1"
    profile = "conta-pessoal"
  }
}
