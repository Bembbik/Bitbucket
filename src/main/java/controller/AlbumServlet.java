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
        // сохранение данных формы в БД будет добавлено в следующих лабораторных работах
        doGet(request, response);
    }
}
