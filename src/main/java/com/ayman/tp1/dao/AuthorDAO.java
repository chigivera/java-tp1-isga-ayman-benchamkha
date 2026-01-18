package com.ayman.tp1.dao;

import com.ayman.tp1.model.Author;
import com.ayman.tp1.util.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AuthorDAO {
    private Connection connection;

    public AuthorDAO() {
        this.connection = DBConnection.getConnection();
    }

    public List<Author> getAllAuthors() {
        List<Author> authors = new ArrayList<>();
        String sql = "SELECT * FROM authors";
        try (Statement stmt = connection.createStatement();
                ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                authors.add(new Author(rs.getInt("matricule"), rs.getString("firstname"), rs.getString("lastname"),
                        rs.getString("gender")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return authors;
    }

    public Author getAuthorById(int matricule) {
        String sql = "SELECT * FROM authors WHERE matricule = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, matricule);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Author(rs.getInt("matricule"), rs.getString("firstname"), rs.getString("lastname"),
                            rs.getString("gender"));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public void addAuthor(Author author) {
        String sql = "INSERT INTO authors (firstname, lastname, gender) VALUES (?, ?, ?)";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, author.getFirstname());
            ps.setString(2, author.getLastname());
            ps.setString(3, author.getGender());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updateAuthor(Author author) {
        String sql = "UPDATE authors SET firstname = ?, lastname = ?, gender = ? WHERE matricule = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, author.getFirstname());
            ps.setString(2, author.getLastname());
            ps.setString(3, author.getGender());
            ps.setInt(4, author.getMatricule());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteAuthor(int matricule) {
        String sql = "DELETE FROM authors WHERE matricule = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, matricule);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
