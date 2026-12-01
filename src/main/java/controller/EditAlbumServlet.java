package controller;

import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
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
 * Сервлет редактирования альбома: GET показывает форму, POST сохраняет изменения.
 */
@WebServlet("/editalbum")
public class EditAlbumServlet extends HttpServlet {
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
            for (Album album : albums) {
                album.setMusician(daoMusician.FindById(album.getIdMusician(), musicians));
            }
            request.setAttribute("albums", albums);
            request.setAttribute("musicians", musicians);

            String strId = request.getParameter("id");
            Album albumEdit = null;
            if (strId != null) {
                albumEdit = dao.findById(Long.parseLong(strId.trim()));
            }
            if (albumEdit == null) {
                response.sendRedirect(request.getContextPath() + "/album");
                return;
            }
            request.setAttribute("albumEdit", albumEdit);
        } catch (NumberFormatException e) {
            response.sendRedirect(request.getContextPath() + "/album");
            return;
        } catch (DAOException e) {
            e.printStackTrace();
            request.setAttribute("error", "Ошибка при работе с базой данных: " + e.getRootMessage());
        }

        request.getRequestDispatcher("/views/editalbum.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        AlbumDbDAO dao = new AlbumDbDAO();

        String strId = request.getParameter("id");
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
            Album editAlbum = new Album();
            editAlbum.setId(Long.valueOf(strId.trim()));
            editAlbum.setTitle(title.trim());
            editAlbum.setReleaseYear((year == null || year.isBlank()) ? null : Integer.valueOf(year.trim()));
            editAlbum.setTracksCount((tracks == null || tracks.isBlank()) ? null : Integer.valueOf(tracks.trim()));
            editAlbum.setIdMusician(Long.valueOf(idMusician.trim()));

            dao.update(editAlbum);
            response.sendRedirect(request.getContextPath() + "/album");
            return;
        } catch (NumberFormatException e) {
            request.setAttribute("error", "Код, год выхода и количество композиций должны быть числами");
        } catch (DAOException e) {
            e.printStackTrace();
            request.setAttribute("error", "Не удалось изменить альбом: " + e.getRootMessage());
        }
        doGet(request, response);
    }
}
