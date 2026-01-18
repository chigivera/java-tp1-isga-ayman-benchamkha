package com.ayman.tp1.dao;

import com.ayman.tp1.model.Book;
import com.ayman.tp1.util.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BookDAO {
    private Connection connection;
    private AuthorDAO authorDAO;

    public BookDAO() {
        this.connection = DBConnection.getConnection();
        this.authorDAO = new AuthorDAO();
    }

    public List<Book> getAllBooks() {
        List<Book> books = new ArrayList<>();
        String sql = "SELECT * FROM books";
        try (Statement stmt = connection.createStatement();
                ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                books.add(mapResultSetToBook(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return books;
    }

    public List<Book> searchBooks(String query, String type) {
        List<Book> books = new ArrayList<>();
        StringBuilder sql = new StringBuilder(
                "SELECT b.*, a.firstname, a.lastname FROM books b LEFT JOIN authors a ON b.author_id = a.matricule WHERE 1=1 ");

        if (query != null && !query.trim().isEmpty()) {
            if ("author".equals(type)) {
                sql.append("AND (a.firstname LIKE ? OR a.lastname LIKE ?) ");
            } else if ("date".equals(type)) {
                // Assuming query is a year or full date. For simplicity using LIKE on string
                // conversion
                sql.append("AND CAST(b.release_date AS CHAR) LIKE ? ");
            } else {
                sql.append("AND b.title LIKE ? ");
            }
        }

        try (PreparedStatement ps = connection.prepareStatement(sql.toString())) {
            if (query != null && !query.trim().isEmpty()) {
                String likeQuery = "%" + query.trim() + "%";
                if ("author".equals(type)) {
                    ps.setString(1, likeQuery);
                    ps.setString(2, likeQuery);
                } else {
                    ps.setString(1, likeQuery);
                }
            }

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    books.add(mapResultSetToBook(rs));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return books;
    }

    public Book getBookById(int isbn) {
        String sql = "SELECT * FROM books WHERE isbn = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, isbn);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToBook(rs);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public void addBook(Book book) {
        String sql = "INSERT INTO books (isbn, title, description, release_date, editor, author_id) VALUES (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, book.getIsbn());
            ps.setString(2, book.getTitle());
            ps.setString(3, book.getDescription());
            ps.setDate(4, new java.sql.Date(book.getReleaseDate().getTime()));
            ps.setString(5, book.getEditor());
            ps.setInt(6, book.getAuthorId());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updateBook(Book book) {
        String sql = "UPDATE books SET title = ?, description = ?, release_date = ?, editor = ?, author_id = ? WHERE isbn = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, book.getTitle());
            ps.setString(2, book.getDescription());
            ps.setDate(3, new java.sql.Date(book.getReleaseDate().getTime()));
            ps.setString(4, book.getEditor());
            ps.setInt(5, book.getAuthorId());
            ps.setInt(6, book.getIsbn());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteBook(int isbn) {
        String sql = "DELETE FROM books WHERE isbn = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, isbn);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private Book mapResultSetToBook(ResultSet rs) throws SQLException {
        Book book = new Book();
        book.setIsbn(rs.getInt("isbn"));
        book.setTitle(rs.getString("title"));
        book.setDescription(rs.getString("description"));
        book.setReleaseDate(rs.getDate("release_date"));
        book.setEditor(rs.getString("editor"));
        book.setAuthorId(rs.getInt("author_id"));
        book.setAuthor(authorDAO.getAuthorById(book.getAuthorId()));
        return book;
    }
}
