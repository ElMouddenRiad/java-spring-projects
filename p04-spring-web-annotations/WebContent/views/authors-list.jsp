<%@page import="com.esisa.biblio.models.Author"%>
<%@page import="java.util.List"%>
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
	<meta charset="ISO-8859-1">
	<title>Liste des auteurs</title>
	<link rel="stylesheet" href="../css/styles.css"> 
</head>
<body>
	<h1>Liste des auteurs</h1>
	<%
		List<Author> authors = (List<Author>)request.getAttribute("authors");
	%>
	
	<table class="data-table">
		<tr>
			<th>Id</th> <th>Nom</th> <th>Annee</th>
		</tr>
		<%
			for (Author a : authors){
		%>
			<tr>
					<td> <%=a.getId() %></td>
					<td> <%=a.getName() %></td>
					<td> <%=a.getYearBorn() %></td>
			</tr>
		<%
			}
		%>
	</table>
</body>
</html>