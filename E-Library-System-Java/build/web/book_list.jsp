<%@ page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<%-- Security Check --%>
<c:if test="${empty sessionScope.user || sessionScope.user.role.roleName ne 'Librarian'}">
    <c:redirect url="login.jsp"/>
</c:if>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Manage Books - E-Library</title>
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
                    <li><a href="librarian_dashboard.jsp"><i class="fas fa-tachometer-alt"></i> Dashboard</a></li>
                    <li><a href="LogoutServlet"><i class="fas fa-sign-out-alt"></i> Logout</a></li>
                </ul>
            </nav>
        </div>
    </header>

    <div class="container">
        <div class="dashboard-container">
            <h2><i class="fas fa-books"></i> Book Management</h2>
            
            <div class="text-center mt-2 mb-2">
                <a href="BookServlet?action=new" class="btn btn-primary">
                    <i class="fas fa-plus-circle"></i>
                    Add New Book
                </a>
            </div>

            <table>
                <thead>
                    <tr>
                        <th><i class="fas fa-book"></i> Title</th>
                        <th><i class="fas fa-user-edit"></i> Author</th>
                        <th><i class="fas fa-tags"></i> Genre</th>
                        <th><i class="fas fa-copy"></i> Copies Available</th>
                        <th><i class="fas fa-tools"></i> Actions</th>
                    </tr>
                </thead>
                <tbody>
                    <!-- Loop through the bookList passed from the servlet -->
                    <c:forEach var="book" items="${bookList}">
                        <tr>
                            <td><c:out value="${book.title}" /></td>
                            <td><c:out value="${book.author}" /></td>
                            <td><c:out value="${book.genre}" /></td>
                            <td>
                                <span style="background: #d1fae5; color: #065f46; padding: 0.3rem 0.8rem; border-radius: 20px; font-weight: 600;">
                                    <c:out value="${book.copiesAvailable}" />
                                </span>
                            </td>
                            <td>
                                <a href="BookServlet?action=edit&id=<c:out value='${book.bookId}'/>">
                                    <i class="fas fa-edit"></i> Edit
                                </a>
                                <a href="BookServlet?action=delete&id=<c:out value='${book.bookId}'/>" 
                                   onclick="return confirm('Are you sure you want to delete this book?')"
                                   style="background: #fee2e2; color: #991b1b; margin-left: 0.5rem;">
                                    <i class="fas fa-trash"></i> Delete
                                </a>
                            </td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </div>
    </div>

    <footer>
        <div class="container">
            <p>&