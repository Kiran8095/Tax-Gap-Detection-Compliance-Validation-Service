# Tax Gap Detection \& Compliance Service

How to Run the Application

Using Maven:



How to Run the Application


mvn clean install
mvn spring-boot:run


Using IDE:

Run the main class: TaxAppEnterpriseApplication

Application URL:
http://localhost:9092





Database Setup

MySQL

sql
CREATE DATABASE tax\_app;


Update application properties:
spring.datasource.url=jdbc:mysql://localhost:3306/tax\_app
spring.datasource.username=root
spring.datasource.password=yourpassword
spring.jpa.hibernate.ddl-auto=update




Sample POSTMAN Requests:



http://localhost:9092/transactions/upload

http://localhost:9092/exceptions

http://localhost:9092/exceptions?customerId=CUST1001

http://localhost:9092/exceptions?ruleName=AmountValidation

http://localhost:9092/exceptions?customerId=CUST1001\&severity=HIGH\&ruleName=AmountValidation

http://localhost:9092/reports/customer/CUST1001

http://localhost:9092/reports/exceptions

http://localhost:9092/transactions

http://localhost:9092/transactions/customer/CUST1001



Upload Transactions:

### 

Invalid Input:


 \[{ "amount": 1000 }]'






Get All Transactions


http://localhost:9092/transactions
 

Sample JSON

Valid Input:
\[

&#x20; {

&#x20;   "transactionId": "TXN001",

&#x20;   "date": "2026-03-15",

&#x20;   "customerId": "CUST1001",

&#x20;   "amount": 5000.00,

&#x20;   "taxRate": 0.18,

&#x20;   "reportedTax": 900.00,

&#x20;   "transactionType": "SALE"

&#x20; },

&#x20; {

&#x20;   "transactionId": "TXN002",

&#x20;   "date": "2026-03-16",

&#x20;   "customerId": "CUST1001",

&#x20;   "amount": 2000.00,

&#x20;   "taxRate": 0.18,

&#x20;   "reportedTax": 360.00,

&#x20;   "transactionType": "REFUND"

&#x20; }

]




 Architecture

* Controller Layer → Handles APIs
* Service Layer → Business logic
* Repository Layer → DB operations
* Rule Engine → Dynamic validation rules
* Exception Handling → Global error handling





Flow

Client → Controller → Service → RuleEngine → DB → Response

\---



Test Coverage

Run:


mvn test


Or generate report:


mvn jacoco:report


Check:
target/site/jacoco/index.html

Expected Coverage: 40–60%

