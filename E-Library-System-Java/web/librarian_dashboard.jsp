<%@ page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<%-- Security Check: Redirect to login if user is not in session --%>
<c:if test="${empty sessionScope.user || sessionScope.user.role.roleName ne 'Librarian'}">
    <c:redirect url="login.jsp"/>
</c:if>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Librarian Dashboard - E-Library</title>
    <link rel="stylesheet" type="text/css" href="style.css">
    <link href="https://fonts.googleapis.com/css2?family=Inter:wght@300;400;500;600;700;800&display=swap" rel="stylesheet">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css">
</head>
<body>
    <header>
        <div class="container">
            <div id="branding">
                <i class="fas fa-book-open"></i>
                <h1>E-Library System</h1>
            </div>
            <nav>
                <ul>
                    <li><i class="fas fa-user-tie"></i> Welcome, ${sessionScope.user.name}</li>
                    <li><a href="LogoutServlet"><i class="fas fa-sign-out-alt"></i> Logout</a></li>
                </ul>
            </nav>
        </div>
    </header>

    <div class="container">
        <div class="dashboard-container">
            <h2><i class="fas fa-tools"></i> Librarian Dashboard</h2>
            <h3><i class="fas fa-cogs"></i> Main Functions</h3>
            <ul>
                <li>
                    <a href="BookServlet?action=list">
                        <i class="fas fa-books"></i>
                        Manage Books (Add, Edit, Delete)
                    </a>
                </li>
                <li>
                    <a href="#" style="color: #6b7280; cursor: not-allowed;">
                        <i class="fas fa-users"></i>
                        Manage Members (Coming Soon)
                    </a>
                </li>
            </ul>
        </div>
    </div>

    <footer>
        <div class="container">
            <p>&copy; 2024 E-Library System. All rights reserved.</p>
        </div>
    </footer>
</body>
</html>