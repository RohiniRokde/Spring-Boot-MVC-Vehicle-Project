<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head><title>Register Vehicle</title></head>
<body>
    <h2>📝 Register New Vehicle</h2>
    <form action="/register" method="post">
        <label>Registration No:</label>
        <input type="text" name="registrationNo" value="${vehicle.registrationNo}"/><br/>

        <label>Model:</label>
        <input type="text" name="model" value="${vehicle.model}"/><br/>

        <label>Year:</label>
        <input type="number" name="year" value="${vehicle.year}"/><br/>

        <label>Type:</label>
        <input type="text" name="type" value="${vehicle.type}"/><br/>

        <label>Color:</label>
        <input type="text" name="color" value="${vehicle.color}"/><br/>

        <label>Owner Name:</label>
        <input type="text" name="ownerName" value="${vehicle.ownerName}"/><br/><br/>

        <input type="submit" value="Register Vehicle"/>
    </form>
</body>
</html>
