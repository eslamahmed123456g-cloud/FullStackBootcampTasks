<%@ taglib prefix="f" uri="http://www.springframework.org/tags/form" %>
<html>
    <head>

    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/resources/css/bootstrap.min.css"/>
    </head>
    <body>

       <f:form action="processform" modelAttribute="userData">
     <f:input type="text" placeholder="firstName" path="firstName"/>
        <input type="submit" class="btn-outline-danger "/>
        </f:form>
    </body>
</html>