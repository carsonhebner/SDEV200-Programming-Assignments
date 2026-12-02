<!--Addition Quiz
// Module 7 Programming Assignment (2)
// Author: Carson Hebner

This program utalizes apache tomcat

-->

<!DOCTYPE html>
<html lang="en">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Addition Quiz</title>
</head>

<body>

    <% if (request.getParameter("answer0")==null) { %>
        <form action="quiz.jsp" method="post">
            <% for (int i=0; i < 10; i++) { int a=(int)(Math.random() * 100); int b=(int)(Math.random() * 10); %> <input
                    type="hidden" name="a<%=i %>" value="<%= a %>">
                <input type="hidden" name="b<%=i %>" value="<%= b %>">
                <p>
                    <%= a + " + " + b + " = " %> <input type="text" name="answer<%= i %>">
                </p>
                <% } %>
                    <input type="submit" value="Submit">
                    <p> Click the browser's Refresh button to get a new quiz</p>
        </form>
        <% } else { %>
            <% int counter=0; %>
                <% for (int i=0; i < 10; i++) { String aValue=request.getParameter("a" + i); String
                    bValue=request.getParameter("b" + i); String answerValue=request.getParameter("answer" + i); int
                    aInt=Integer.parseInt(aValue); int bInt=Integer.parseInt(bValue); String correct; try { int
                    answerInt=Integer.parseInt(answerValue); if (aInt + bInt==answerInt) { correct="Correct" ;
                    counter++; } else { correct="Wrong" ; } } catch (NumberFormatException e) { correct="Wrong" ; } %>
                    <p>
                        <%= aInt + " + " + bInt + " = " + answerValue %>
                            <%= correct %>
                    </p>
                    <% } %>
                        <p>You got <%= counter %> out of 10 correct</p>
                        <a href="quiz.jsp">Take another quiz</a>
                        <% } %>


</body>

</html>
