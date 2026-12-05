First-Java-CRUD-REST

Student ID: 73249


How to run

You need Java 17+ installed. Clone the repo and start the app:

git clone https://github.com/vistula-team-project-73249/First-Java-CRUD-REST.git
cd First-Java-CRUD-REST
.\mvnw spring-boot:run

(on macOS/Linux use ./mvnw spring-boot:run). The app runs on http://localhost:8080.

API endpoints
Method	Endpoint	What it does
GET	/api/customers	get all customers
GET	/api/customers?name=John	filter customers by name
GET	/api/customers/{id}	get one customer
POST	/api/customers	create a customer
PUT	/api/customers/{id}	update a customer
DELETE	/api/customers/{id}	delete a customer
GET	/api/customers/statistics	number of customers
GET	/api/info	app info
Example requests

Create a customer:

POST http://localhost:8080/api/customers
Content-Type: application/json

{"firstName": "John", "lastName": "Smith", "email": "john@example.com"}

Get all customers:

GET http://localhost:8080/api/customers

Filter by name:

GET http://localhost:8080/api/customers?name=john

Update a customer:

PUT http://localhost:8080/api/customers/1
Content-Type: application/json

{"firstName": "John", "lastName": "Brown", "email": "john@example.com"}

Delete a customer:

DELETE http://localhost:8080/api/customers/1

Screenshots are in the doc folder.

Pull Requests
PR in my repo (partner's work): PASTE_PR_LINK_1
PR in my partner's repo (my work): PASTE_PR_LINK_2
