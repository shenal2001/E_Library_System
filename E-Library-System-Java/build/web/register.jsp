<%@ page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>User Registration</title>
    <link rel="stylesheet" type="text/css" href="style.css">
</head>
<body>
    <header>
        <div class="container">
            <div id="branding"><h1>E-Library System</h1></div>
            <nav>
                <ul>
                    <li><a href="index.jsp">Home</a></li>
                    <li><a href="login.jsp">Login</a></li>
                    <li class="current"><a href="register.jsp">Register</a></li>
                </ul>
            </nav>
        </div>
    </header>

    <div class="form-container">
        <h2>Register</h2>
        
        <c:if test="${not empty errorMessage}">
            <div class="error">${errorMessage}</div>
        </c:if>

        <form action="RegisterServlet" method="post">
            <div class="form-group">
                <label>Register As:</label>
                <input type="radio" name="userType" value="member" checked onchange="toggleFields('member')"> Member
                <input type="radio" name="userType" value="librarian" onchange="toggleFields('librarian')"> Librarian
            </div>
            <div class="form-group">
                <label for="name">Full Name:</label>
                <input type="text" id="name" name="name" required>
            </div>
            <div class="form-group">
                <label for="phone">Phone:</label>
                <input type="text" id="phone" name="phone" required>
            </div>
            
            <div class="form-group" id="nicField">
                <label for="nic">NIC:</label>
                <input type="text" id="nic" name="nic" required>
            </div>
            <div class="form-group" id="empIdField" style="display:none;">
                <label for="employeeId">Employee ID:</label>
                <input type="text" id="employeeId" name="employeeId" disabled>
            </div>

            <div class="form-group">
                <label for="password">Password:</label>
                <input type="password" id="password" name="password" required>
            </div>
            <div class="form-group">
                <label for="confirmPassword">Confirm Password:</label>
                <input type="password" id="confirmPassword" name="confirmPassword" required>
            </div>
            <button type="submit" class="btn">Register</button>
        </form>
    </div>

    <script>
        function toggleFields(userType) {
            var nicField = document.getElementById('nicField');
            var empIdField = document.getElementById('empIdField');
            var nicInput = document.getElementById('nic');
            var empIdInput = document.getElementById('employeeId');

            if (userType === 'member') {
                nicField.style.display = 'block';
                nicInput.disabled = false;
                nicInput.required = true;
                empIdField.style.display = 'none';
                empIdInput.disabled = true;
                empIdInput.required = false;
            } else { // librarian
                nicField.style.display = 'none';
                nicInput.disabled = true;
                nicInput.required = false;
                empIdField.style.display = 'block';
                empIdInput.disabled = false;
                empIdInput.required = true;
            }
        }
    </script>
</body>
</html>