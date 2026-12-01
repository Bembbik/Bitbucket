package controller;

import java.io.IOException;

import dao.MusicianDbDAO;
import exception.DAOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Сервлет удаления музыканта (вызывается по ссылке кнопки «Удалить»).
 */
@WebServlet("/deletemusician")
public class DeleteMusicianServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        MusicianDbDAO dao = new MusicianDbDAO();

        try {
            String strId = request.getParameter("id");
            Long deleteId = (strId == null) ? null : Long.valueOf(strId.trim());
            if (deleteId != null) {
                dao.delete(deleteId);
            }
            response.sendRedirect(request.getContextPath() + "/musician");
            return;
        } catch (NumberFormatException e) {
            request.setAttribute("error", "Неверный код музыканта");
        } catch (DAOException e) {
            e.printStackTrace();
            // у музыканта есть альбомы — внешний ключ не даёт удалить запись
            request.setAttribute("error",
                    "Не удалось удалить музыканта (возможно, у него есть альбомы — сначала удалите их): "
                            + e.getRootMessage());
        }
        request.getRequestDispatcher("/musician").forward(request, response);
    }
}
