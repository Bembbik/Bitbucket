package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.LinkedList;
import java.util.List;

import domain.Album;
import exception.DAOException;

/**
 * Класс реализации функций взаимодействия с базой данных для таблицы albums
 * (Альбомы)
 */
public class AlbumDbDAO implements RepositoryDAO<Album> {

    // SQL-запросы к таблице albums базы данных
    private static final String select_all_album =
            "SELECT id, musicianid, title, releaseyear, trackscount FROM albums ORDER BY title ASC";
    private static final String select_album_ById =
            "SELECT id, musicianid, title, releaseyear, trackscount FROM albums WHERE id = ?";
    private static final String insert_album =
            "INSERT INTO albums(musicianid, title, releaseyear, trackscount) VALUES(?,?,?,?)";
    private static final String edit_album =
            "UPDATE albums SET musicianid = ?, title = ?, releaseyear = ?, trackscount = ? WHERE id = ?";
    private static final String delete_album = "DELETE FROM albums WHERE id = ?";

    // Создание соединения с базой данных
    private ConnectionBuilder builder = new DbConnectionBuilder();

    private Connection getConnection() throws SQLException {
        return builder.getConnection();
    }

    public AlbumDbDAO() {
    }

    // Добавление нового альбома
    @Override
    public Long insert(Album album) throws DAOException {
        try (Connection con = getConnection();
                PreparedStatement pst = con.prepareStatement(insert_album, new String[] { "id" })) {
            Long id = -1L;
            setParameters(pst, album);
            pst.executeUpdate();
            try (ResultSet gk = pst.getGeneratedKeys()) {
                if (gk.next()) {
                    id = gk.getLong("id");
                }
            }
            return id;
        } catch (Exception e) {
            throw new DAOException(e);
        }
    }

    // Редактирование альбома
    @Override
    public void update(Album album) throws DAOException {
        try (Connection con = getConnection(); PreparedStatement pst = con.prepareStatement(edit_album)) {
            setParameters(pst, album);
            pst.setLong(5, album.getId());
            pst.executeUpdate();
        } catch (Exception e) {
            throw new DAOException(e);
        }
    }

    // Удаление альбома
    @Override
    public void delete(Long id) throws DAOException {
        try (Connection con = getConnection(); PreparedStatement pst = con.prepareStatement(delete_album)) {
            pst.setLong(1, id);
            pst.executeUpdate();
        } catch (Exception e) {
            throw new DAOException(e);
        }
    }

    // Поиск альбома по Id
    @Override
    public Album findById(Long id) throws DAOException {
        Album album = null;
        try (Connection con = getConnection(); PreparedStatement pst = con.prepareStatement(select_album_ById)) {
            pst.setLong(1, id);
            try (ResultSet rs = pst.executeQuery()) {
                if (rs.next()) {
                    album = fillAlbum(rs);
                }
            }
        } catch (Exception e) {
            throw new DAOException(e);
        }
        return album;
    }

    // Формирование списка всех альбомов
    @Override
    public List<Album> findAll() throws DAOException {
        List<Album> list = new LinkedList<>();
        try (Connection con = getConnection();
                PreparedStatement pst = con.prepareStatement(select_all_album);
                ResultSet rs = pst.executeQuery()) {
            while (rs.next()) {
                list.add(fillAlbum(rs));
            }
        } catch (Exception e) {
            throw new DAOException(e);
        }
        return list;
    }

    // Параметры 1-4 запросов добавления и редактирования
    private void setParameters(PreparedStatement pst, Album album) throws SQLException {
        pst.setLong(1, album.getIdMusician());
        pst.setString(2, album.getTitle());
        pst.setObject(3, album.getReleaseYear(), Types.INTEGER);
        pst.setObject(4, album.getTracksCount(), Types.INTEGER);
    }

    // Формирование класса Альбом по результатам запроса к БД
    private Album fillAlbum(ResultSet rs) throws SQLException {
        Album album = new Album();
        album.setId(rs.getLong("id"));
        album.setIdMusician(rs.getLong("musicianid"));
        album.setTitle(rs.getString("title"));
        int year = rs.getInt("releaseyear");
        album.setReleaseYear(rs.wasNull() ? null : year);
        int tracks = rs.getInt("trackscount");
        album.setTracksCount(rs.wasNull() ? null : tracks);
        return album;
    }
}
