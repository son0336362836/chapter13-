package murach.email;

import java.io.IOException;

import jakarta.persistence.PersistenceException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import murach.business.User;
import murach.data.UserDB;

@WebServlet("/emailList")
public class EmailListServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String url = "/email/index.jsp";
        if ("add".equals(request.getParameter("action"))) {
            String firstName = request.getParameter("firstName");
            String lastName = request.getParameter("lastName");
            String email = request.getParameter("email");

            User user = new User(firstName, lastName, email);

            request.setAttribute("user", user);
            try {
                if (UserDB.emailExists(user.getEmail())) {
                    request.setAttribute("message",
                            "This email address already exists. Please enter another email address.");
                } else {
                    UserDB.insert(user);
                    url = "/email/thanks.jsp";
                }
            } catch (PersistenceException e) {
                log("Unable to save email registration", e);
                request.setAttribute("message", "Could not save your registration. Please try again.");
            }
        }

        getServletContext()
                .getRequestDispatcher(url)
                .forward(request, response);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        getServletContext().getRequestDispatcher("/email/index.jsp").forward(request, response);
    }
}
