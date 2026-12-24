# Datadog monitoring setup (manual integration)
1. Create a Datadog account and obtain an API key. Never commit the key.
2. Install the Datadog Agent on the EC2 host using the official Datadog instructions for Amazon Linux.
3. Enable Docker/container monitoring in the Agent configuration.
4. Add an HTTP check for `http://localhost:8080/health`.
5. Create monitors for host CPU/memory, container restarts and HTTP check failures.
6. Capture a dashboard screenshot for the project portfolio.

Do not put API keys in GitHub, Docker images, source files or screenshots.
