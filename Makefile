.PHONY: help build run stop clean test docker-up docker-down docker-logs docker-rebuild db-init db-backup db-restore

help: ## Show this help message
	@echo 'Usage: make [target]'
	@echo ''
	@echo 'Available targets:'
	@awk 'BEGIN {FS = ":.*?## "} /^[a-zA-Z_-]+:.*?## / {printf "  %-20s %s\n", $$1, $$2}' $(MAKEFILE_LIST)

build: ## Build the application with Maven
	./mvnw clean package -DskipTests

run: ## Run the application locally
	./mvnw spring-boot:run

test: ## Run tests
	./mvnw test

clean: ## Clean build artifacts
	./mvnw clean

docker-up: ## Start application with Docker Compose
	docker-compose up -d

docker-down: ## Stop Docker containers
	docker-compose down

docker-logs: ## View Docker logs
	docker-compose logs -f

docker-rebuild: ## Rebuild and restart Docker containers
	docker-compose down
	docker-compose up -d --build

docker-clean: ## Remove all Docker containers, images, and volumes
	docker-compose down -v
	docker rmi sales_mgmt-app 2>/dev/null || true

db-init: ## Initialize database with sample data
	docker exec -i sales_mgmt_postgres psql -U postgres -d sales_mgmt_db < init-db.sql

db-backup: ## Backup database to backup.sql
	docker exec sales_mgmt_postgres pg_dump -U postgres sales_mgmt_db > backup.sql
	@echo "Database backed up to backup.sql"

db-restore: ## Restore database from backup.sql
	docker exec -i sales_mgmt_postgres psql -U postgres sales_mgmt_db < backup.sql
	@echo "Database restored from backup.sql"

db-connect: ## Connect to PostgreSQL database
	docker exec -it sales_mgmt_postgres psql -U postgres -d sales_mgmt_db

swagger: ## Open Swagger UI in browser
	@echo "Opening Swagger UI..."
	@open http://localhost:8080/swagger-ui.html 2>/dev/null || xdg-open http://localhost:8080/swagger-ui.html 2>/dev/null || echo "Please open http://localhost:8080/swagger-ui.html in your browser"

status: ## Check Docker container status
	docker-compose ps

logs-app: ## View application logs only
	docker-compose logs -f app

logs-db: ## View database logs only
	docker-compose logs -f postgres

restart-app: ## Restart application container
	docker-compose restart app

restart-db: ## Restart database container
	docker-compose restart postgres

install: ## Install dependencies
	./mvnw dependency:resolve

format: ## Format code (if formatter is configured)
	./mvnw spring-javaformat:apply

dev: docker-up ## Start development environment
	@echo "Development environment started!"
	@echo "API: http://localhost:8080"
	@echo "Swagger: http://localhost:8080/swagger-ui.html"
	@echo "Database: localhost:5432"
