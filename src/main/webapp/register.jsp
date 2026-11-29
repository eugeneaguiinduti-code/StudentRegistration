<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
    <title>Student Registration</title>
</head>

<body>

    <h2>Student Registration Form</h2>

    <form action="Register" method="post">

        <label>First Name:</label>
        <input type="text" name="fname" required>
        <br><br>

        <label>Second name:</label>
        <input type="text" name="sname" required>
        <br><br>

        <label>Email:</label>
        <input type="email" name="email" required>
        <br><br>

        <button type="submit">Register</button>

    </form>

</body>
</html>
