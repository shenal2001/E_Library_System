<%@ page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<%-- We will call the BookServlet to get the data for this page --%>
<jsp:forward page="BookServlet">
    <jsp:param name="action" value="listForMembers"/>
</jsp:forward>