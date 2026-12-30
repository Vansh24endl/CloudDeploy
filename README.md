# CloudDeploy – Automated CI/CD and Cloud Deployment

**CloudDeploy** is a DevOps portfolio project demonstrating how a Java REST API can be built, tested, containerized, published and deployed using modern DevOps tools.

## Technology Stack

- **Backend:** Java 17, Spring Boot, Maven
- **Version Control:** Git, GitHub
- **CI/CD:** GitHub Actions
- **Containerization:** Docker
- **Container Registry:** GitHub Container Registry (GHCR)
- **Orchestration:** Kubernetes (Docker Desktop)
- **Infrastructure as Code:** Terraform
- **Cloud Platform:** AWS EC2 (planned deployment)
- **Automation:** Python
- **Monitoring:** Datadog (optional integration)
- **Jenkins:** Optional pipeline integration

## Implemented Features

- Spring Boot REST API with health and status endpoints.
- Maven build and automated tests.
- Docker image creation and container execution.
- GitHub Actions CI pipeline.
- Automatic Docker image publishing to GHCR.
- Kubernetes deployment with two running replicas.
- Kubernetes service and port forwarding.
- Python-based HTTP health-check script.
- Terraform configuration for AWS EC2 infrastructure.

## Run Locally

### Prerequisites

Java 17, Maven, Docker, Python and Git.

```bash
cd app
mvn clean verify
cd ..
docker compose up --build -d
```

Test the API:

```bash
curl http://localhost:8080/
curl http://localhost:8080/health
```

Run the Python health check:

```bash
python scripts/health_check.py
```

Stop the application:

```bash
docker compose down
```

## CI/CD Pipeline – GitHub Actions

The GitHub Actions workflow automatically:

1. Checks out the repository.
2. Sets up Java 17.
3. Builds and tests the Spring Boot application using Maven.
4. Builds the Docker image.
5. Publishes the image to GitHub Container Registry on pushes to the main branch.

**Container image:**

`ghcr.io/vansh24endl/clouddeploy-api:latest`

Check the Actions tab in the GitHub repository to view pipeline execution results.

## Kubernetes Deployment

The application is deployed locally using Kubernetes through Docker Desktop.

Apply the configuration:

```powershell
kubectl apply -f .\k8s\deployment.yaml
```

Check the resources:

```powershell
kubectl get deployments,pods,services
```

Forward the service port:

```powershell
kubectl port-forward service/clouddeploy-service 8081:8080
```

Test the API:

```text
http://localhost:8081/health
http://localhost:8081/api/status
```

Run the Python health check against Kubernetes:

```powershell
python .\scripts\health_check.py http://localhost:8081/health
```

Clean up Kubernetes resources:

```powershell
kubectl delete -f .\k8s\deployment.yaml
```

## AWS Infrastructure with Terraform

Terraform configuration is available in the `terraform` directory.

It is designed to provision:

- Amazon EC2 instance.
- Security group with restricted SSH access.
- Docker installation through EC2 user data.

**Important:** AWS infrastructure deployment has not yet been performed. Running Terraform apply can incur AWS charges. Review your account billing and credits before creating resources.

Terraform validation:

```powershell
cd terraform
terraform init
terraform fmt -recursive
terraform validate
terraform plan -var="allowed_cidr=YOUR_PUBLIC_IP/32"
```

Do not run `terraform apply` without reviewing the potential costs.

## Python Health Check

The Python script in `scripts/health_check.py` sends an HTTP request to the application's health endpoint and checks whether the service returns a successful response.

Default endpoint:

`http://localhost:8080/health`

A custom URL can also be supplied as a command-line argument.

## Optional Integrations

### Jenkins

A Jenkins pipeline definition is available in the root `Jenkinsfile`. Jenkins execution is an optional extension and is not part of the verified GitHub Actions pipeline.

### Datadog

Monitoring setup notes are available in `monitoring/datadog-notes.md`. Datadog Agent integration and dashboard configuration are optional future enhancements.

## Repository Structure

```text
CloudDeploy/
├── .github/
│   └── workflows/
├── app/
├── k8s/
├── monitoring/
├── scripts/
├── terraform/
├── docker-compose.yml
├── Dockerfile
├── Jenkinsfile
└── README.md
```

## Project Status

| Component               | Status    |
| ----------------------- | --------- |
| Spring Boot API         | Completed |
| Maven Build and Tests   | Completed |
| Docker                  | Completed |
| GitHub Actions CI/CD    | Completed |
| GHCR Publishing         | Completed |
| Kubernetes Deployment   | Completed |
| Python Health Check     | Completed |
| Terraform Configuration | Validated |
| AWS EC2 Deployment      | Pending   |
| Jenkins Execution       | Optional  |
| Datadog Integration     | Optional  |

## Author

**Vansh Dhumal**

GitHub: [https://github.com/Vansh24endl](https://github.com/Vansh24endl)

Project Repository: [https://github.com/Vansh24endl/CloudDeploy](https://github.com/Vansh24endl/CloudDeploy)