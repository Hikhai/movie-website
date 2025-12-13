<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="pageTitle" value="${countryName != null ? countryName : 'Quốc gia'} - MovieApp" scope="request"/>

<c:import url="inc/header.jsp"/>
<c:import url="inc/navbar.jsp"/>
<c:import url="inc/_country.jsp"/>
<c:import url="inc/footer.jsp"/>