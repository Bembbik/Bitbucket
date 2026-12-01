package controller;

import java.io.IOException;

import dao.AlbumDbDAO;
import exception.DAOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Сервлет удаления альбома (вызывается по ссылке кнопки «Удалить»).
 */
@WebServlet("/deletealbum")
public class DeleteAlbumServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        AlbumDbDAO dao = new AlbumDbDAO();

        try {
            String strId = request.getParameter("id");
            Long deleteId = (strId == null) ? null : Long.valueOf(strId.trim());
            if (deleteId != null) {
                dao.delete(deleteId);
            }
            response.sendRedirect(request.getContextPath() + "/album");
            return;
        } catch (NumberFormatException e) {
            request.setAttribute("error", "Неверный код альбома");
        } catch (DAOException e) {
            e.printStackTrace();
            request.setAttribute("error", "Не удалось удалить альбом: " + e.getRootMessage());
        }
        request.getRequestDispatcher("/album").forward(request, response);
    }
}
