# Student Registration System

A web application for registering students, built with Java Servlets, JSP, Apache Tomcat 9 and Microsoft SQL Server.

## Technologies
- Java (Servlets and JSP)
- Apache Tomcat 9
- Microsoft SQL Server with the Microsoft JDBC driver
- Eclipse IDE

## Database setup
1. Create a database named `StudentRegistration` in SQL Server.
2. Run `schema.sql` to create the `dbo.Students` table.
3. Create a SQL login named `studentapp_login` and give it INSERT and SELECT permission on `dbo.Students`.
4. Check the connection settings in `DBConnection.java` (URL, user and password).

## Running the project
1. Import the project into Eclipse.
2. Add the `mssql-jdbc` driver jar to `WEB-INF/lib`.
3. Run the project on Tomcat 9 and open `register.jsp`.

## Output

Registration form:

![Registration form](screenshots/form.png)

Registration successful:

![Success page](screenshots/success.png)

Saved records in SQL Server:

![Database records](screenshots/database.png)
