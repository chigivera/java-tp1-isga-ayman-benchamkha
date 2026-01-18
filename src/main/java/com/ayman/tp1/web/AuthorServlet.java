package com.ayman.tp1.web;

import com.ayman.tp1.dao.AuthorDAO;
import com.ayman.tp1.model.Author;
import com.ayman.tp1.model.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/authors")
public class AuthorServlet extends HttpServlet {
    private AuthorDAO authorDAO;

    public void init() {
        authorDAO = new AuthorDAO();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");
        if (action == null)
            action = "list";

        switch (action) {
            case "new":
                showNewForm(request, response);
                break;
            case "edit":
                showEditForm(request, response);
                break;
            case "delete":
                deleteAuthor(request, response);
                break;
            default:
                listAuthors(request, response);
                break;
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");
        if ("insert".equals(action)) {
            insertAuthor(request, response);
        } else if ("update".equals(action)) {
            updateAuthor(request, response);
        } else {
            listAuthors(request, response);
        }
    }

    private void listAuthors(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<Author> listAuthor = authorDAO.getAllAuthors();
        request.setAttribute("listAuthor", listAuthor);
        request.getRequestDispatcher("/WEB-INF/views/author-list.jsp").forward(request, response);
    }

    private void showNewForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        if (!isAdmin(request)) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN);
            return;
        }
        request.getRequestDispatcher("/WEB-INF/views/author-form.jsp").forward(request, response);
    }

    private void showEditForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        if (!isAdmin(request)) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN);
            return;
        }
        int id = Integer.parseInt(request.getParameter("id"));
        Author existingAuthor = authorDAO.getAuthorById(id);
        request.setAttribute("author", existingAuthor);
        request.getRequestDispatcher("/WEB-INF/views/author-form.jsp").forward(request, response);
    }

    private void insertAuthor(HttpServletRequest request, HttpServletResponse response) throws IOException {
        if (!isAdmin(request)) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN);
            return;
        }
        String firstname = request.getParameter("firstname");
        String lastname = request.getParameter("lastname");
        String gender = request.getParameter("gender");
        Author newAuthor = new Author(0, firstname, lastname, gender);
        authorDAO.addAuthor(newAuthor);
        response.sendRedirect("authors");
    }

    private void updateAuthor(HttpServletRequest request, HttpServletResponse response) throws IOException {
        if (!isAdmin(request)) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN);
            return;
        }
        int id = Integer.parseInt(request.getParameter("id"));
        String firstname = request.getParameter("firstname");
        String lastname = request.getParameter("lastname");
        String gender = request.getParameter("gender");
        Author author = new Author(id, firstname, lastname, gender);
        authorDAO.updateAuthor(author);
        response.sendRedirect("authors");
    }

    private void deleteAuthor(HttpServletRequest request, HttpServletResponse response) throws IOException {
        if (!isAdmin(request)) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN);
            return;
        }
        int id = Integer.parseInt(request.getParameter("id"));
        authorDAO.deleteAuthor(id);
        response.sendRedirect("authors");
    }

    private boolean isAdmin(HttpServletRequest request) {
        User user = (User) request.getSession().getAttribute("user");
        return user != null && "Admin".equalsIgnoreCase(user.getRole());
    }
}
