package dao;

import db.DBUtility;
import model.entity.Movie;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MovieDAOImpl implements IMovieDAO {

    @Override
    public void addMovie(Movie movie) {
        Connection conn = null;
        CallableStatement stmt = null;
        try {
            conn = DBUtility.getConnection();
            stmt = conn.prepareCall("{call add_movie(?, ?, ?)}");
            stmt.setString(1, movie.getTitle());
            stmt.setString(2, movie.getDirector());
            stmt.setInt(3, movie.getYear());
            stmt.execute();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtility.closeAll(conn, stmt, null);
        }
    }

    @Override
    public List<Movie> getAllMovies() {
        List<Movie> list = new ArrayList<>();
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        try {
            conn = DBUtility.getConnection();
            stmt = conn.prepareStatement("SELECT * FROM list_movies()");
            rs = stmt.executeQuery();
            while (rs.next()) {
                list.add(new Movie(rs.getInt("id"), rs.getString("title"), rs.getString("director"), rs.getInt("year")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtility.closeAll(conn, stmt, rs);
        }
        return list;
    }

    @Override
    public void updateMovie(Movie movie) {
        Connection conn = null;
        CallableStatement stmt = null;
        try {
            conn = DBUtility.getConnection();
            stmt = conn.prepareCall("{call update_movie(?, ?, ?, ?)}");
            stmt.setInt(1, movie.getId());
            stmt.setString(2, movie.getTitle());
            stmt.setString(3, movie.getDirector());
            stmt.setInt(4, movie.getYear());
            stmt.execute();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtility.closeAll(conn, stmt, null);
        }
    }

    @Override
    public void deleteMovie(int id) {
        Connection conn = null;
        CallableStatement stmt = null;
        try {
            conn = DBUtility.getConnection();
            stmt = conn.prepareCall("{call delete_movie(?)}");
            stmt.setInt(1, id);
            stmt.execute();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DBUtility.closeAll(conn, stmt, null);
        }
    }
}