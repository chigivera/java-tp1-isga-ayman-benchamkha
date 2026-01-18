package com.ayman.tp1.web;

import com.ayman.tp1.dao.BookDAO;
import com.ayman.tp1.dao.AuthorDAO;
import com.ayman.tp1.model.Book;
import com.ayman.tp1.model.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Date;

@WebServlet("/books")
public class BookServlet extends HttpServlet {
    private BookDAO bookDAO;
    private AuthorDAO authorDAO;

    public void init() {
        bookDAO = new BookDAO();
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
                deleteBook(request, response);
                break;
            default:
                listBooks(request, response);
                break;
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");
        if ("insert".equals(action)) {
            insertBook(request, response);
        } else if ("update".equals(action)) {
            updateBook(request, response);
        } else {
            listBooks(request, response);
        }
    }

    private void listBooks(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String query = request.getParameter("query");
        String type = request.getParameter("type");
        List<Book> listBook;
        if (query != null && !query.trim().isEmpty()) {
            listBook = bookDAO.searchBooks(query, type);
        } else {
            listBook = bookDAO.getAllBooks();
        }
        request.setAttribute("listBook", listBook);
        request.getRequestDispatcher("/WEB-INF/views/book-list.jsp").forward(request, response);
    }

    private void showNewForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        if (!isAdmin(request)) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN);
            return;
        }
        request.setAttribute("listAuthor", authorDAO.getAllAuthors());
        request.getRequestDispatcher("/WEB-INF/views/book-form.jsp").forward(request, response);
    }

    private void showEditForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        if (!isAdmin(request)) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN);
            return;
        }
        int id = Integer.parseInt(request.getParameter("id"));
        Book existingBook = bookDAO.getBookById(id);
        request.setAttribute("book", existingBook);
        request.setAttribute("listAuthor", authorDAO.getAllAuthors());
        request.getRequestDispatcher("/WEB-INF/views/book-form.jsp").forward(request, response);
    }

    private void insertBook(HttpServletRequest request, HttpServletResponse response) throws IOException {
        if (!isAdmin(request)) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN);
            return;
        }
        try {
            int isbn = Integer.parseInt(request.getParameter("isbn"));
            String title = request.getParameter("title");
            String description = request.getParameter("description");
            Date releaseDate = new SimpleDateFormat("yyyy-MM-dd").parse(request.getParameter("releaseDate"));
            String editor = request.getParameter("editor");
            int authorId = Integer.parseInt(request.getParameter("authorId"));
            Book newBook = new Book(isbn, title, description, releaseDate, editor, authorId);
            bookDAO.addBook(newBook);
        } catch (Exception e) {
            e.printStackTrace();
        }
        response.sendRedirect("books");
    }

    private void updateBook(HttpServletRequest request, HttpServletResponse response) throws IOException {
        if (!isAdmin(request)) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN);
            return;
        }
        try {
            int isbn = Integer.parseInt(request.getParameter("id")); // Hidden field provided as id
            String title = request.getParameter("title");
            String description = request.getParameter("description");
            Date releaseDate = new SimpleDateFormat("yyyy-MM-dd").parse(request.getParameter("releaseDate"));
            String editor = request.getParameter("editor");
            int authorId = Integer.parseInt(request.getParameter("authorId"));
            Book book = new Book(isbn, title, description, releaseDate, editor, authorId);
            bookDAO.updateBook(book);
        } catch (Exception e) {
            e.printStackTrace();
        }
        response.sendRedirect("books");
    }

    private void deleteBook(HttpServletRequest request, HttpServletResponse response) throws IOException {
        if (!isAdmin(request)) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN);
            return;
        }
        int id = Integer.parseInt(request.getParameter("id"));
        bookDAO.deleteBook(id);
        response.sendRedirect("books");
    }

    private boolean isAdmin(HttpServletRequest request) {
        User user = (User) request.getSession().getAttribute("user");
        return user != null && "Admin".equalsIgnoreCase(user.getRole());
    }
}
