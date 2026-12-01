package controller;

import java.io.IOException;
import java.util.List;

import dao.AlbumDbDAO;
import dao.MusicianDbDAO;
import domain.Album;
import domain.Musician;
import exception.DAOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Сервлет страницы «Альбомы»: загружает альбомы и музыкантов из БД
 * и передаёт их в представление /views/album.jsp.
 */
@WebServlet("/album")
public class AlbumServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html; charset=UTF-8");
        AlbumDbDAO dao = new AlbumDbDAO();
        MusicianDbDAO daoMusician = new MusicianDbDAO();

        try {
            List<Album> albums = dao.findAll();
            List<Musician> musicians = daoMusician.findAll();
            // для каждого альбома находим музыканта (навигационное свойство)
            for (Album album : albums) {
                album.setMusician(daoMusician.FindById(album.getIdMusician(), musicians));
            }
            request.setAttribute("albums", albums);
            request.setAttribute("musicians", musicians);
        } catch (DAOException e) {
            e.printStackTrace();
            request.setAttribute("error", "Ошибка при работе с базой данных: " + e.getRootMessage());
        }

        String userPath = request.getServletPath();
        if ("/album".equals(userPath)) {
            request.getRequestDispatcher("/views/album.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        AlbumDbDAO dao = new AlbumDbDAO();

        String title = request.getParameter("title");
        String year = request.getParameter("releaseYear");
        String tracks = request.getParameter("tracksCount");
        String idMusician = request.getParameter("idMusician");

        if (title == null || title.isBlank() || idMusician == null || idMusician.isBlank()) {
            request.setAttribute("error", "Введите название альбома и выберите музыканта");
            doGet(request, response);
            return;
        }

        try {
            Integer releaseYear = (year == null || year.isBlank()) ? null : Integer.valueOf(year.trim());
            Integer tracksCount = (tracks == null || tracks.isBlank()) ? null : Integer.valueOf(tracks.trim());
            // значение select — id музыканта, берём его напрямую
            Album newAlbum = new Album();
            newAlbum.setTitle(title.trim());
            newAlbum.setReleaseYear(releaseYear);
            newAlbum.setTracksCount(tracksCount);
            newAlbum.setIdMusician(Long.valueOf(idMusician.trim()));

            Long index = dao.insert(newAlbum);
            System.out.println("Adding result: " + index);
            response.sendRedirect(request.getContextPath() + "/album");
            return;
        } catch (NumberFormatException e) {
            request.setAttribute("error", "Год выхода и количество композиций должны быть числами");
        } catch (DAOException e) {
            e.printStackTrace();
            request.setAttribute("error", "Не удалось добавить альбом: " + e.getRootMessage());
        }
        doGet(request, response);
    }
}
