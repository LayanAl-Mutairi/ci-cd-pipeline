# Docker CI/CD Pipeline Project

## Overview

This project implements a complete Docker-based CI/CD pipeline using GitLab CI/CD. The pipeline automates building, testing, performance evaluation, tagging, releasing, deploying, and failure notification of a simple email and national ID validation service.

---

## Pipeline Stages Explained

### 1. Build

- Builds the Docker image for the application.
- Tags the image with the current commit SHA.
- Saves the built image as an artifact for subsequent jobs.

### 2. Integration Test

- Loads the saved Docker image.
- Runs integration tests inside a container.
- Tests API endpoints to validate functionality.
- Generates JUnit test reports uploaded to GitLab.

### 3. User Acceptance Test (UAT)

- Similar to integration test but focused on end-user scenarios.
- Runs UAT test scripts inside a container.
- Generates JUnit test reports for UAT.

### 4. Performance Test

- Runs performance load testing using Gatling.
- Simulates user requests to the API.
- Stores performance test results as artifacts.

### 5. Tag Release

- If all tests pass, creates a new Git tag with a timestamp.
- Pushes the tag to the GitLab repository.
- This triggers the release and deployment stages.

### 6. Release

- Loads the saved Docker image.
- Tags it with the generated Git tag.
- Pushes the image to the GitLab Container Registry.

### 7. Deploy

- Deploys the application to a Kubernetes cluster.
- Uses `kubectl apply` to apply deployment manifests.
- This stage is currently commented out and not executed in this pipeline configuration 

### 8. Notify Fail

- If any job fails, sends an email notification to the manager via SendGrid API.

---

## How to Use

1. **Prepare your project repository** with all necessary files:
   - `app.py` (Flask application)
   - `Dockerfile`
   - Test scripts (`tests/integration/`, `tests/uat/`)
   - Gatling performance test scripts (`gatling/simulations/`)
   - Kubernetes manifests (`k8s/deployment.yaml`)
   - GitLab CI/CD configuration file (`.gitlab-ci.yml`)

2. **Configure GitLab CI/CD variables** in your project settings:
   - `GITLAB_TOKEN`: Personal Access Token with repo write permissions.
   - `SENDGRID_API_KEY`: API key for sending email notifications.
   - `CI_REGISTRY_USER` and `CI_JOB_TOKEN`: Usually set automatically.

3. **Push your code to the main branch** (or any branch if modified):
   - This triggers the CI/CD pipeline.
   - Monitor the pipeline progress in the GitLab UI.

4. **Verify pipeline success**:
   - Check logs for each stage.
   - Review JUnit test reports for integration and UAT tests.
   - Confirm performance test results artifacts.
   - Ensure Docker images are tagged and pushed.

5. **In case of failure**, check the email notification sent by the pipeline for details.

---

## Notes

- Ensure your GitLab Runner supports Docker-in-Docker (`docker:dind`) for building and testing images.
- Make sure Kubernetes access is properly configured and accessible from the Runner environment.
- You can customize the Gatling test script to match your expected load scenarios.
- This pipeline assumes a single Kubernetes deployment manifest; modify as necessary for your environment.
- Deploy stage requires a fully configured kubernetes cluster and proper access, which is outside the scope of this demonstration. 

---

Thank you for reviewing this project! For any questions or support, please reach out.

