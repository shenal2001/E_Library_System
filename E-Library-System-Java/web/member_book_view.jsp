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
    <title>Available Books - E-Library</title>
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
                    <li><a href="member_dashboard.jsp"><i class="fas fa-tachometer-alt"></i> Dashboard</a></li>
                    <li><a href="LogoutServlet"><i class="fas fa-sign-out-alt"></i> Logout</a></li>
                </ul>
            </nav>
        </div>
    </header>

    <div class="container">
        <div class="dashboard-container">
            <h2><i class="fas fa-book-reader"></i> Available Books</h2>

            <!-- Display Success Message -->
            <c:if test="${param.borrowSuccess eq 'true'}">
                <div class="success">
                    <i class="fas fa-check-circle"></i>
                    Book borrowed successfully! Due in 14 days.
                </div>
            </c:if>

            <!-- Display Error Messages -->
            <c:if test="${param.error eq 'limitReached'}">
                <div class="error">
                    <i class="fas fa-exclamation-triangle"></i>
                    You have reached your borrow limit of 3 books.
                </div>
            </c:if>
            <c:if test="${param.error eq 'notAvailable'}">
                <div class="error">
                    <i class="fas fa-times-circle"></i>
                    Sorry, this book is no longer available or an error occurred.
                </div>
            </c:if>

            <table>
                <thead>
                    <tr>
                        <th><i class="fas fa-book"></i> Title</th>
                        <th><i class="fas fa-user-edit"></i> Author</th>
                        <th><i class="fas fa-tags"></i> Genre</th>
                        <th><i class="fas fa-copy"></i> Copies Available</th>
                        <th><i class="fas fa-hand-paper"></i> Action</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="book" items="${bookList}">
                        <tr>
                            <td><c:out value="${book.title}" /></td>
                            <td><c:out value="${book.author}" /></td>
                            <td><c:out value="${book.genre}" /></td>
                            <td>
                                <c:if test="${book.copiesAvailable > 0}">
                                    <span style="background: #d1fae5; color: #065f46; padding: 0.3rem 0.8rem; border-radius: 20px; font-weight: 600;">
                                        <c:out value="${book.copiesAvailable}" />
                                    </span>
                                </c:if>
                                <c:if test="${book.copiesAvailable <= 0}">
                                    <span style="background: #fee2e2; color: #991b1b; padding: 0.3rem 0.8rem; border-radius: 20px; font-weight: 600;">
                                        0
                                    </span>
                                </c:if>
                            </td>
                            <td>
                                <c:if test="${book.copiesAvailable > 0}">
                                    <a href="BorrowServlet?id=<c:out value='${book.bookId}'/>"
                                       style="background: #10b981; color: white; padding: 0.5rem 1rem; border-radius: 8px; text-decoration: none; font-weight: 600;">
                                        <i class="fas fa-hand-paper"></i> Borrow
                                    </a>
                                </c:if>
                                <c:if test="${book.copiesAvailable <= 0}">
                                    <span style="background: #f3f4f6; color: #6b7280; padding: 0.5rem 1rem; border-radius: 8px; font-weight: 600; cursor: not-allowed;">
                                        <i class="fas fa-ban"></i> Unavailable
                                    </span>
                                </c:if>
                            </td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </div>
    </div>

    <footer>
        <div class="container">
            <p>&copy; 2024 E-Library System. All rights reserved.</p>
        </div>
    </footer>
</body>
</html>