<%@ page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>User Login</title>
    <link rel="stylesheet" type="text/css" href="style.css">
</head>
<body>
    <header>
        <div class="container">
            <div id="branding"><h1>E-Library System</h1></div>
            <nav>
                <ul>
                    <li><a href="index.jsp">Home</a></li>
                    <li class="current"><a href="login.jsp">Login</a></li>
                    <li><a href="register.jsp">Register</a></li>
                </ul>
            </nav>
        </div>
    </header>

    <div class="form-container">
        <h2>Login</h2>

        <!-- Display error message if it exists in the request -->
        <c:if test="${not empty errorMessage}">
            <div class="error">${errorMessage}</div>
        </c:if>

        <!-- Display success message (e.g., after successful registration) -->
        <c:if test="${param.success eq 'true'}">
            <div class="success">Registration successful! Please login.</div>
        </c:if>
        
        <form action="LoginServlet" method="post">
            <div class="form-group">
                <label>Login As:</label>
                <input type="radio" name="userType" value="member" checked onchange="toggleIdentifier('member')"> Member
                <input type="radio" name="userType" value="librarian" onchange="toggleIdentifier('librarian')"> Librarian
            </div>
            
            <div class="form-group" id="nicGroup">
                <label for="nic">NIC:</label>
                <input type="text" id="nic" name="identifier" required>
            </div>

            <div class="form-group" id="empIdGroup" style="display:none;">
                <label for="employeeId">Employee ID:</label>
                <input type="text" id="employeeId" name="identifier_emp" disabled>
            </div>

            <div class="form-group">
                <label for="password">Password:</label>
                <input type="password" id="password" name="password" required>
            </div>
            
            <button type="submit" class="btn">Login</button>
        </form>
    </div>

    <script>
        function toggleIdentifier(userType) {
            var nicGroup = document.getElementById('nicGroup');
            var empIdGroup = document.getElementById('empIdGroup');
            var nicInput = document.getElementById('nic');
            var empIdInput = document.getElementById('employeeId');

            if (userType === 'member') {
                nicGroup.style.display = 'block';
                empIdGroup.style.display = 'none';
                nicInput.name = 'identifier';
                nicInput.disabled = false;
                empIdInput.disabled = true;
            } else {
                nicGroup.style.display = 'none';
                empIdGroup.style.display = 'block';
                empIdInput.name = 'identifier';
                empIdInput.disabled = false;
                nicInput.disabled = true;
            }
        }
    </script>
</body>
</html>