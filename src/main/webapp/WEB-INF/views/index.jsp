<%@ page import="java.util.List" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="ISO-8859-1"/>
    <title>Home Page</title>
</head>
<body>
<%
String name = (String) request.getAttribute("name");
Integer id = (Integer) request.getAttribute("ID");
List<String> friends = (List<String>) request.getAttribute("A");
    %>

    <h1>Name is <%= name %></h1>

    <%
    if (friends != null) {
    for (String s : friends) {
    %>
    <h2>Friend: <%= s %></h2>
    <%
    }
    }
    %>

    <h1>ID is <%= id %></h1>

    <h1>This is Home page</h1>
    <h2>Called my home controller</h2>
    <h1>URL /home</h1>
</body>
</html>


