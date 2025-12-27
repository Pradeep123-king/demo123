<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>


<%
int N=Integer.parseInt(request.getParameter("N"));
for(int i=1;i<=N;i++)
{
	for(int j=1;j<=i;j++)
	{
		out.println("* ");
	}
	out.println("<br>");
}
%>

</body>
</html>