// Calculate Loan
// Module 7 Programming Assignment (1)
// Author: Carson Hebner

// This program uses apache-tomcat-9.0.124 for the server
// This is 1/3 files needed for this assignment
// This java file uses data collected from the index.html file and calculates the loan amounts using the Loan.java file
// This file displays the output via html

/* To run the file:
 1. Start tomcat in terminal
 2. Compile both Loan.java and LoanServlet.java files together
 3. Open the form in browser (http://localhost:8080/loan)
 4. Fill out form
 5. Stop tomcat when done

 */
import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/LoanServlet")
public class LoanServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        // getting parameters and converting them to the correct data type
        String amountString = request.getParameter("amount");
        double amount = Double.parseDouble(amountString);
        String rateString = request.getParameter("rate");
        double rate = Double.parseDouble(rateString);
        String yearString = request.getParameter("years");
        int years = Integer.parseInt(yearString);

        // displaying the givin data
        out.println("<p> Loan Amount: " + amountString + "</p>");
        out.println("<p> Annual Interest Rate: " + rateString + "</p>");
        out.println("<p> Number of Years: " + yearString + "</p>");

        // creating a new Loan object
        Loan loan = new Loan(rate, years, amount);

        double monthly = loan.getMonthlyPayment();
        double total = loan.getTotalPayment();

        // displaying the montly and total payments
        out.println("<p> Monthly Payment: " + monthly + "</p>");
        out.println("<p> Total Payment: " + total + "</p>");

    }
}
