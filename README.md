# First Java CRUD REST

Damir Rymsha · Vistula student ID **73597**

Manage customers in the Vaadin web interface or send JSON requests to the Spring Boot REST API. Both use the same Spring Data JPA repository and H2 database. The default database is in memory. Restarting the application restores the sample customers.

## Run locally

Install JDK 21, set `JAVA_HOME` to its installation directory, and open a terminal in the project directory. The Maven wrapper downloads Maven and the project dependencies on the first run. Vaadin can download Node.js for the frontend if a compatible installation is unavailable. For a manual installation, use Node.js 24. [Vaadin Node.js configuration](https://vaadin.com/docs/latest/flow/configuration/development-mode/node-js)

| Platform | Start the application | Run tests |
| --- | --- | --- |
| Windows PowerShell | `.\mvnw.cmd spring-boot:run` | `.\mvnw.cmd test` |
| macOS / Linux | `./mvnw spring-boot:run` | `./mvnw test` |

Open [the customer interface](http://localhost:8080/) to list customers, search by last name or edit a record. Use a second terminal for the API requests below. Refresh the browser to see changes made through the API. Press Ctrl+C in the server terminal to stop it.

## REST API

| Method | Path | Successful response |
| --- | --- | --- |
| GET | `/api/customers` | `200 OK` and a JSON array of customers |
| GET | `/api/customers?name=John` | `200 OK` and customers whose first or last name contains the text, ignoring case. No matches returns `[]`. |
| GET | `/api/customers/{id}` | `200 OK` and one customer |
| GET | `/api/customers/statistics` | `200 OK` and the current customer count (`totalCustomers`) and the student ID of the endpoint contributor (`contributorStudentId`) |
| POST | `/api/customers` | `201 Created`, the new customer with its generated ID, and a `Location` header for the new resource |
| PUT | `/api/customers/{id}` | `200 OK` and the customer with both names replaced |
| DELETE | `/api/customers/{id}` | `204 No Content` with an empty body |
| GET | `/api/info` | `200 OK` and the student ID, application name and version. Publicly accessible without signing in. |

POST and PUT require a JSON object with nonblank `firstName` and `lastName` strings. An invalid body returns `400 Bad Request`. Reading, updating or deleting an unknown numeric ID returns `404 Not Found`.

`GET /api/info` returns this JSON object.

```json
{"studentId":"73597","applicationName":"First-Java-CRUD-REST","version":"1.0.0"}
```

## Try it with curl

Run these examples in Bash (including Git Bash on Windows). The `-i` option shows the HTTP status and headers alongside the body.

```bash
api=http://localhost:8080/api
curl -i "$api/info"
curl -i "$api/customers"
curl -i "$api/customers?name=John"
curl -i -X POST "$api/customers" -H 'Content-Type: application/json' -d '{"firstName":"Nora","lastName":"Reed"}'
```

Read the ID from the POST response and enter it at the prompt. The next requests read, update and delete that customer. The final GET returns 404 because the customer has been deleted.

```bash
read -rp 'ID returned by POST: ' id
curl -i "$api/customers/$id"
curl -i -X PUT "$api/customers/$id" -H 'Content-Type: application/json' -d '{"firstName":"Nora","lastName":"Hale"}'
curl -i -X DELETE "$api/customers/$id"
curl -i "$api/customers/$id"
```

To see a 400 response, send an empty first name.

```bash
curl -i -X POST "$api/customers" -H 'Content-Type: application/json' -d '{"firstName":"","lastName":"Reed"}'
```

Screenshots of local API checks are in [doc/](doc/). The original customer interface is based on the [Spring CRUD with Vaadin guide](https://spring.io/guides/gs/crud-with-vaadin/).

## Customer statistics

```bash
curl -i http://localhost:8080/api/customers/statistics
```

With five customers in the database, the response body looks like this.

```json
{"totalCustomers":5,"contributorStudentId":"72924"}
```

## Merged pull requests

- [72924 added customer statistics to this application](https://github.com/vistula-team-project-73597/First-Java-CRUD-REST/pull/1)
- [73597 added customer statistics to the partner's application](https://github.com/vistula-team-project-72924-new/First-Java-CRUD-REST/pull/1)
