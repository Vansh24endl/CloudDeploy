# CloudDeploy - DevOps Portfolio Project

**Goal:** demonstrate an end-to-end build, containerization, CI, infrastructure provisioning, Kubernetes deployment and monitoring workflow for a Java REST API.

## Stack
Java 17, Spring Boot, Maven, Git/GitHub, GitHub Actions, Jenkins, Docker, AWS EC2, Terraform, Kubernetes, Python, Datadog.

## Run locally (start here)
Prerequisites: Java 17, Maven, Docker and Git.

```bash
cd app
mvn clean verify
cd ..
docker compose up --build -d
curl http://localhost:8080/
curl http://localhost:8080/health
python scripts/health_check.py
docker compose down
```

## GitHub Actions
1. Create a GitHub repository and push this project to the `main` branch.
2. GitHub Actions runs Maven tests and builds the Docker image on each push / pull request.
3. Check the Actions tab and save a screenshot of a successful run.

## Jenkins
1. Run Jenkins on a Linux machine/VM with Java and Docker available to the Jenkins agent.
2. Install the Pipeline and Git plugins.
3. Create a Pipeline job pointing to this repository.
4. Ensure the Jenkins agent can run `mvn`, `docker`, `curl` and `git`.
5. Run the pipeline. It builds, tests, creates a Docker image and performs a local smoke test.

## AWS + Terraform (can incur charges)
**Cost warning:** AWS resources can cost money. Use a small instance, set a budget alert, and destroy resources immediately after the demo.

```bash
cd terraform
cp terraform.tfvars.example terraform.tfvars
# Edit allowed_cidr to YOUR_PUBLIC_IP/32
aws configure
terraform init
terraform fmt -recursive
terraform validate
terraform plan
terraform apply
# When finished:
terraform destroy
```

The Terraform configuration provisions an EC2 instance and a restricted security group. It installs Docker; it does not automatically publish or deploy your application. For the demo, build/push your image to a registry, SSH into the instance and run it:

```bash
docker run -d --name clouddeploy-api -p 8080:8080 YOUR_DOCKERHUB_USERNAME/clouddeploy-api:1.0.0
```

Build and push the image first:

```bash
docker build -t YOUR_DOCKERHUB_USERNAME/clouddeploy-api:1.0.0 ./app
docker login
docker push YOUR_DOCKERHUB_USERNAME/clouddeploy-api:1.0.0
```

## Kubernetes (local learning/demo)
1. Start a local cluster with Minikube or kind.
2. Build and load/push the image so the cluster can access it.
3. Replace the placeholder image in `k8s/deployment.yaml`.
4. Apply and inspect:

```bash
kubectl apply -f k8s/deployment.yaml
kubectl get deployments,pods,services
kubectl port-forward service/clouddeploy-service 8080:8080
```

Open `http://localhost:8080/health`. Clean up with `kubectl delete -f k8s/deployment.yaml`.

## Datadog
Follow `monitoring/datadog-notes.md` to install the Agent and configure host/container metrics and an HTTP health check. Keep API keys out of source control.