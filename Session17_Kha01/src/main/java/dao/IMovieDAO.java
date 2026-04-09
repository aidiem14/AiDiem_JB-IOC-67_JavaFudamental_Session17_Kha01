package dao;

import model.entity.Movie;
import java.util.List;

public interface IMovieDAO {
    void addMovie(Movie movie);
    List<Movie> getAllMovies();
    void updateMovie(Movie movie);
    void deleteMovie(int id);
}
