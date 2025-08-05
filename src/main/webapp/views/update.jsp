<form action="save" method="post">
    <input type="hidden" name="id" value="${vehicle.id}"/>
    Vehicle Name: <input type="text" name="vehicleName" value="${vehicle.vehicleName}"/><br/>
    Type: <input type="text" name="vehicleType" value="${vehicle.vehicleType}"/><br/>
    Reg. No: <input type="text" name="registrationNumber" value="${vehicle.registrationNumber}"/><br/>
    Owner Name: <input type="text" name="ownerName" value="${vehicle.ownerName}"/><br/>
    Purchase Date: <input type="date" name="purchaseDate" value="${vehicle.purchaseDate}"/><br/>
    Fuel Type: <input type="text" name="fuelType" value="${vehicle.fuelType}"/><br/>
    Status:
    <select name="status">
        <option ${vehicle.status == 'Active' ? 'selected' : ''}>Active</option>
        <option ${vehicle.status == 'Inactive' ? 'selected' : ''}>Inactive</option>
    </select><br/>
    <input type="submit" value="Update"/>
</form>
