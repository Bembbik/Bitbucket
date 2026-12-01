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
 * Сервлет редактирования музыканта: GET показывает форму, POST сохраняет изменения.
 */
@WebServlet("/editmusician")
public class EditMusicianServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html; charset=UTF-8");
        MusicianDbDAO dao = new MusicianDbDAO();

        try {
            List<Musician> musicians = dao.findAll();
            request.setAttribute("musicians", musicians);

            String strId = request.getParameter("id");
            Musician musicianEdit = null;
            if (strId != null) {
                musicianEdit = dao.findById(Long.parseLong(strId.trim()));
            }
            if (musicianEdit == null) {
                response.sendRedirect(request.getContextPath() + "/musician");
                return;
            }
            request.setAttribute("musicianEdit", musicianEdit);
        } catch (NumberFormatException e) {
            response.sendRedirect(request.getContextPath() + "/musician");
            return;
        } catch (DAOException e) {
            e.printStackTrace();
            request.setAttribute("error", "Ошибка при работе с базой данных: " + e.getRootMessage());
        }

        request.getRequestDispatcher("/views/editmusician.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        MusicianDbDAO dao = new MusicianDbDAO();

        String strId = request.getParameter("id");
        String fullName = request.getParameter("fullName");
        String pseudonym = request.getParameter("pseudonym");
        String birth = request.getParameter("birthDate");
        String country = request.getParameter("country");

        if (fullName == null || fullName.isBlank()) {
            request.setAttribute("error", "Введите ФИО музыканта");
            doGet(request, response);
            return;
        }

        try {
            Long id = Long.valueOf(strId.trim());
            LocalDate birthDate = (birth == null || birth.isBlank()) ? null : LocalDate.parse(birth);
            Musician editMusician = new Musician(id, fullName.trim(), pseudonym, birthDate, country);
            dao.update(editMusician);
            response.sendRedirect(request.getContextPath() + "/musician");
            return;
        } catch (NumberFormatException e) {
            request.setAttribute("error", "Неверный код музыканта");
        } catch (DateTimeParseException e) {
            request.setAttribute("error", "Неверный формат даты рождения");
        } catch (DAOException e) {
            e.printStackTrace();
            request.setAttribute("error", "Не удалось изменить музыканта: " + e.getRootMessage());
        }
        doGet(request, response);
    }
}
