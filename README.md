# Team Task Management Application

# Non completed application functionality
- All users can see all tasks
- All users can crate, update and delete all tasks

# Comments
## NOTE
- Unfortunately the initial backend implementation and the commits are available at: 
```bash
https://github.com/apet-dev/team-task-manager-first.git
```
- The rest of the commits for backend are at:
```bash
https://github.com/apet-dev/team-task-manager-service.git
```
- Moreover the commits for frontend are available at:
```bash
https://github.com/apet-dev/team-task-manager-frontend.git
```
- Follow the instruction bellow to download the project
# Download SourceCode

- Download the application from github repository: 
```bash
https://github.com/apet-dev/team-task-management-app.git
```
- Or clone with terminal: 
```bash
git clone https://github.com/apet-dev/team-task-management-app.git
```

# Build & deploy with docker compose

## Build the application
- Using terminal in the folder "team-task-manager"
- Run script
```bash
docker compose build keylocak backend frontend
```
- Note use sudo if root access is required
- If rebuild is necessary run the following for all the containers
```bash
docker compose up -d --force-recreate keylocak backend frontend
```
- Otherwise run for each individual container, selecting one of (keycloak, frontend, backend)
```bash
docker compose up -d --force-recreate frontend
```

## Deploy the application with docker compose
- Deploy all applications with docker compose detached
```bash
sudo docker compose up --build -d
```
- Deploy specific application with docker compose detached, selecting one of (keycloak, frontend, backend)
```bash
sudo docker compose up -d frontend
```
- Stop application
```bash
sudo docker compose down
```
- Stop specific application, selecting one of (keycloak, frontend, backend)
```bash
sudo docker compose down frontend
```
- Stop application and remove volumes
```bash
sudo docker compose down -v
```

# Keycloak
## Setup keycloak

Go to the following
URL: http://localhost:8080/admin

1) On login page add username "admin" and password "admin-password"
2) Create realm
   That’s expected: master is the only realm created by default. Create a separate realm for your app, then add the two roles there.

- In the Admin Console, open the realm menu in the upper-left and choose Manage realms.
- Click Create realm, In the Realm name field enter the name "ttm_realm", and create it.
- Select the new realm from the realm menu.

3) Creating Realm Roles
- After create realm, go to Realm roles and create "ASSIGNER" and "ASSIGNEE".

4) Creating Users
- Users are created inside a realm. First select your app’s realm "ttm_realm" from the upper-left realm menu, must—not be master then:
- Open Users and click Create new user (or Add user, depending on the Keycloak version).
- Click Credentials tab
- Enter a username, leave the account enabled, and click Save.
- Open new user’s Credentials tab and set a password.
- Turn Temporary off if you don’t want them be forced to change it at first login.
- Open Role mapping → Assign role, select assigner or assignee, and assign it.
5) Set Clients
- Select Clients
- In the field Client type select OpenID Connect
- Add Client ID "team-task-client"
- Click Next
- Select Standard flow if not selected
- Set Root URL http://localhost
- Set Valid redirect URIs http://localhost/*
- Click next
- Click save

# Task Manager application default page (Login page)

- http://localhost
- When loading the page will be redirected to the login page
- Insert the credentials to login
- In the application:
- Can create, edit, delete task
- Can logout from the application

# Rest API

Get All Tasks

```bash
curl -i -X GET "http://localhost:8081/api/v1/tasks"
```

Create Task

```bash
curl --X POST "http://localhost:8081/api/v1/tasks" -H "Content-Type:application/json" -d '{"title":"Product Service", "description":"Product Service BackEnd Implementation", "priority":"HIGH", "deadline":"2026-12-30T12:12:12.946359150Z", "assignee":"john_doe", "createdBy":"john_wick}'
```

Find Task By Id

```bash
curl -i -X GET "http://localhost:8081/api/v1/tasks/8aaec89d-76ce-4007-910b-0ff28c772c4f"
```

Update Task

```bash
curl -i -X PUT "http://localhost:8081/api/v1/tasks/8aaec89d-76ce-4007-910b-0ff28c772c4f" -H "Content-Type:application/json" -d '{"title":"Product Service", "description":"Product Service BackEnd Implementation", "priority":"HIGH", "deadline":"2026-12-30T12:12:12.946359150Z", "status":"IN_PROGRESS", "assignee":"john_doe"}'
```

Delete Task

```bash
curl -i -X DELETE "http://localhost:8081/api/v1/tasks/8aaec89d-76ce-4007-910b-0ff28c772c4f"
```

# URLs 

-- Vew All Tasks

http://localhost:8081/api/v1/tasks

# Swagger-UI

http://localhost:8081/swagger-ui/index.html


# API Docs

http://localhost:8081/v3/api-docs

