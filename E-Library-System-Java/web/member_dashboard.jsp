<%@ page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<%-- Security Check --%>
<c:if test="${empty sessionScope.user || sessionScope.user.role.roleName ne 'Member'}">
    <c:redirect url="login.jsp"/>
</c:if>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Member Dashboard - E-Library</title>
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
                    <li><i class="fas fa-user-circle"></i> Welcome, ${sessionScope.user.name}</li>
                    <li><a href="LogoutServlet"><i class="fas fa-sign-out-alt"></i> Logout</a></li>
                </ul>
            </nav>
        </div>
    </header>

    <div class="container">
        <div class="dashboard-container">
            <h2><i class="fas fa-tachometer-alt"></i> Member Dashboard</h2>
            <h3><i class="fas fa-tasks"></i> What would you like to do?</h3>
            <ul>
                <li>
                    <a href="available_books.jsp">
                        <i class="fas fa-book-reader"></i>
                        View & Borrow Books
                    </a>
                </li>
                <li>
                    <a href="#" style="color: #6b7280; cursor: not-allowed;">
                        <i class="fas fa-bookmark"></i>
                        View My Borrowed Books (Coming Soon)
                    </a>
                </li>
                <li>
                    <a href="#" style="color: #6b7280; cursor: not-allowed;">
                        <i class="fas fa-user-edit"></i>
                        Update My Profile (Coming Soon)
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