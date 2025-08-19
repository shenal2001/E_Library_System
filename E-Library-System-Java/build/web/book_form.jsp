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
    <link rel="stylesheet" type="text/css" href="style.css">
    <link href="https://fonts.googleapis.com/css2?family=Inter:wght@300;400;500;600;700;800&display=swap" rel="stylesheet">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css">
    
    <!-- The title changes based on whether we are editing or adding -->
    <c:if test="${book != null}">
        <title>Edit Book - E-Library</title>
    </c:if>
    <c:if test="${book == null}">
        <title>Add New Book - E-Library</title>
    </c:if>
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
                    <li><a href="BookServlet?action=list"><i class="fas fa-list"></i> Back to List</a></li>
                    <li><a href="LogoutServlet"><i class="fas fa-sign-out-alt"></i> Logout</a></li>
                </ul>
            </nav>
        </div>
    </header>

    <div class="form-container">
        <!-- The form action and title change based on context -->
        <c:if test="${book != null}">
            <form action="BookServlet?action=update" method="post">
                <h2><i class="fas fa-edit"></i> Edit Book</h2>
        </c:if>
        <c:if test="${book == null}">
            <form action="BookServlet?action=insert" method="post">
                <h2><i class="fas fa-plus-circle"></i> Add New Book</h2>
        </c:if>

        <!-- If we are editing, we need to pass the book's ID -->
        <c:if test="${book != null}">
            <input type="hidden" name="id" value="<c:out value='${book.bookId}' />" />
        </c:if>

        <div class="form-group">
            <label for="title">
                <i class="fas fa-book"></i> Title:
            </label>
            <input type="text" name="title" id="title" required 
                   value="<c:out value='${book.title}' />" 
                   placeholder="Enter book title">
        </div>

        <div class="form-group">
            <label for="author">
                <i class="fas fa-user-edit"></i> Author:
            </label>
            <input type="text" name="author" id="author" required 
                   value="<c:out value='${book.author}' />" 
                   placeholder="Enter author name">
        </div>

        <div class="form-group">
            <label for="genre">
                <i class="fas fa-tags"></i> Genre:
            </label>
            <input type="text" name="genre" id="genre" 
                   value="<c:out value='${book.genre}' />" 
                   placeholder="Enter book genre">
        </div>

        <div class="form-group">
            <label for="copies">
                <i class="fas fa-copy"></i> Copies Available:
            </label>
            <input type="number" name="copies" id="copies" required 
                   value="<c:out value='${book.copiesAvailable}' />" 
                   min="0" placeholder="Enter number of copies">
        </div>

        <button type="submit" class="btn btn-primary">
            <i class="fas fa-save"></i> Save Book
        </button>
        </form>
    </div>

    <footer>
        <div class="container">
            <p>&copy; 2024 E-Library System. All rights reserved.</p>
        </div>
    </footer>
</body>
</html>