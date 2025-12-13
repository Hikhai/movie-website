<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="pageTitle" value="${categoryName != null ? categoryName : 'Thể loại'} - MovieApp" scope="request"/>

<c:import url="inc/header.jsp"/>
<c:import url="inc/navbar.jsp"/>
<c:import url="inc/_category.jsp"/>
<c:import url="inc/footer.jsp"/>