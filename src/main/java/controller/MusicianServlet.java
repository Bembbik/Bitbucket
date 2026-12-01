package controller;

import java.io.IOException;
import java.util.List;

import dao.MusicianDbDAO;
import domain.Musician;
import exception.DAOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Сервлет страницы «Музыканты»: загружает данные из БД и передаёт их в представление /views/musician.jsp.
 */
@WebServlet("/musician")
public class MusicianServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html; charset=UTF-8");
        MusicianDbDAO dao = new MusicianDbDAO();

        try {
            List<Musician> musicians = dao.findAll();
            request.setAttribute("musicians", musicians);
        } catch (DAOException e) {
            e.printStackTrace();
            request.setAttribute("error", "Ошибка при работе с базой данных: " + e.getRootMessage());
        }

        String userPath = request.getServletPath();
        if ("/musician".equals(userPath)) {
            request.getRequestDispatcher("/views/musician.jsp").forward(request, response);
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
