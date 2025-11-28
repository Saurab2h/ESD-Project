# Remove the .git directory and start fresh
Remove-Item -Path ".git" -Recurse -Force

# Reinitialize git
git init
git config user.name "Saurabh2h"
git config user.email "saurabhpandey576@gmail.com"

# Add remote
git remote add origin https://github.com/Saurab2h/ESD-Project

# Create all commits again (secrets are already removed from application.properties)
git add .gitignore
git commit -m "Initial commit: Project setup and gitignore"

git add FacultySalaryDistribution/mvnw FacultySalaryDistribution/mvnw.cmd FacultySalaryDistribution/.mvn
git commit -m "Add Maven wrapper for backend build consistency"

git add FacultySalaryDistribution/pom.xml FacultySalaryDistribution/src/main/resources/application.properties.template
git commit -m "Configure Spring Boot backend dependencies and properties"

git add FacultySalaryDistribution/src/main/java/com/example/SalaryDistribution/Entity
git commit -m "Implement JPA Entities: Staff, Department, Salary"

git add FacultySalaryDistribution/src/main/java/com/example/SalaryDistribution/dto
git commit -m "Add Data Transfer Objects for API communication"

git add FacultySalaryDistribution/src/main/java/com/example/SalaryDistribution/Repository
git commit -m "Create JPA Repositories for database access"

git add FacultySalaryDistribution/src/main/java/com/example/SalaryDistribution/security FacultySalaryDistribution/src/main/java/com/example/SalaryDistribution/config
git commit -m "Implement JWT Security and OAuth2 configuration"

git add FacultySalaryDistribution/src/main/java/com/example/SalaryDistribution/service
git commit -m "Add Service layer for business logic"

git add FacultySalaryDistribution/src/main/java/com/example/SalaryDistribution/Controller
git commit -m "Implement REST Controllers for API endpoints"

git add FacultySalaryDistribution/src/main/resources/sql
git commit -m "Add SQL scripts for schema creation and seed data"

git add FacultySalaryDistribution/src/main/java/com/example/SalaryDistribution/FacultySalaryDistributionApplication.java FacultySalaryDistribution/src/main/java/com/example/SalaryDistribution/DataSeeder.java
git commit -m "Add main application class and data seeder"

git add FrontEnd/salary-frontend/package.json FrontEnd/salary-frontend/package-lock.json FrontEnd/salary-frontend/public
git commit -m "Initialize React frontend project structure"

git add FrontEnd/salary-frontend/src/*.css
git commit -m "Add CSS styles for application UI"

git add FrontEnd/salary-frontend/src/assets FrontEnd/salary-frontend/src/index.js FrontEnd/salary-frontend/src/App.jsx FrontEnd/salary-frontend/src/Dashboard.jsx FrontEnd/salary-frontend/src/LoginPortal.jsx
git commit -m "Implement core React components and Dashboard"

git add FrontEnd/salary-frontend/src/*Modal.jsx
git commit -m "Add modal components for Disbursement and History"

git add .
git commit -m "Finalize project setup and add remaining files"

# Push to GitHub
git branch -M main
git push -u origin main --force

Write-Host "Git history rewritten and pushed successfully!"
