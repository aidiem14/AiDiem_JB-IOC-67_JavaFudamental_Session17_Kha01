package business;

import dao.IMovieDAO;
import dao.MovieDAOImpl;
import model.dto.MovieDTO;
import model.entity.Movie;

import java.util.ArrayList;
import java.util.List;

public class MovieBusiness {
    private IMovieDAO movieDAO = new MovieDAOImpl();

    public void addMovie(MovieDTO dto) {
        Movie entity = new Movie(0, dto.getTitle(), dto.getDirector(), dto.getYear());
        movieDAO.addMovie(entity);
    }

    public List<MovieDTO> getAllMovies() {
        List<Movie> entities = movieDAO.getAllMovies();
        List<MovieDTO> dtos = new ArrayList<>();
        for (Movie entity : entities) {
            dtos.add(new MovieDTO(entity.getId(), entity.getTitle(), entity.getDirector(), entity.getYear()));
        }
        return dtos;
    }

    public void updateMovie(MovieDTO dto) {
        Movie entity = new Movie(dto.getId(), dto.getTitle(), dto.getDirector(), dto.getYear());
        movieDAO.updateMovie(entity);
    }

    public void deleteMovie(int id) {
        movieDAO.deleteMovie(id);
    }
}
