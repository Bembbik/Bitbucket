package dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedList;
import java.util.List;

import domain.Musician;
import exception.DAOException;

/**
 * Класс реализации функций взаимодействия с базой данных для таблицы musicians
 * (Музыканты)
 */
public class MusicianDbDAO implements RepositoryDAO<Musician> {

    // SQL-запросы к таблице musicians базы данных
    private static final String select_all_musician =
            "SELECT id, fullname, pseudonym, birthdate, country FROM musicians ORDER BY fullname ASC";
    private static final String select_musician_ById =
            "SELECT id, fullname, pseudonym, birthdate, country FROM musicians WHERE id = ?";
    private static final String insert_musician =
            "INSERT INTO musicians(fullname, pseudonym, birthdate, country) VALUES(?,?,?,?)";
    private static final String edit_musician =
            "UPDATE musicians SET fullname = ?, pseudonym = ?, birthdate = ?, country = ? WHERE id = ?";
    private static final String delete_musician = "DELETE FROM musicians WHERE id = ?";

    // Создание соединения с базой данных
    private ConnectionBuilder builder = new DbConnectionBuilder();

    private Connection getConnection() throws SQLException {
        return builder.getConnection();
    }

    public MusicianDbDAO() {
    }

    // Добавление нового музыканта
    @Override
    public Long insert(Musician musician) throws DAOException {
        try (Connection con = getConnection();
                PreparedStatement pst = con.prepareStatement(insert_musician, new String[] { "id" })) {
            Long id = -1L;
            setParameters(pst, musician);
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

    // Редактирование музыканта
    @Override
    public void update(Musician musician) throws DAOException {
        try (Connection con = getConnection(); PreparedStatement pst = con.prepareStatement(edit_musician)) {
            setParameters(pst, musician);
            pst.setLong(5, musician.getId());
            pst.executeUpdate();
        } catch (Exception e) {
            throw new DAOException(e);
        }
    }

    // Удаление музыканта
    @Override
    public void delete(Long id) throws DAOException {
        try (Connection con = getConnection(); PreparedStatement pst = con.prepareStatement(delete_musician)) {
            pst.setLong(1, id);
            pst.executeUpdate();
        } catch (Exception e) {
            throw new DAOException(e);
        }
    }

    // Поиск музыканта по Id
    @Override
    public Musician findById(Long id) throws DAOException {
        Musician musician = null;
        try (Connection con = getConnection(); PreparedStatement pst = con.prepareStatement(select_musician_ById)) {
            pst.setLong(1, id);
            try (ResultSet rs = pst.executeQuery()) {
                if (rs.next()) {
                    musician = fillMusician(rs);
                }
            }
        } catch (Exception e) {
            throw new DAOException(e);
        }
        return musician;
    }

    // Формирование списка всех музыкантов
    @Override
    public List<Musician> findAll() throws DAOException {
        List<Musician> list = new LinkedList<>();
        try (Connection con = getConnection();
                PreparedStatement pst = con.prepareStatement(select_all_musician);
                ResultSet rs = pst.executeQuery()) {
            while (rs.next()) {
                list.add(fillMusician(rs));
            }
        } catch (Exception e) {
            throw new DAOException(e);
        }
        return list;
    }

    // Параметры 1-4 запросов добавления и редактирования
    private void setParameters(PreparedStatement pst, Musician musician) throws SQLException {
        pst.setString(1, musician.getFullName());
        pst.setString(2, musician.getPseudonym());
        pst.setDate(3, musician.getBirthDate() == null ? null : Date.valueOf(musician.getBirthDate()));
        pst.setString(4, musician.getCountry());
    }

    // Формирование класса Музыкант по результатам запроса к БД
    private Musician fillMusician(ResultSet rs) throws SQLException {
        Musician musician = new Musician();
        musician.setId(rs.getLong("id"));
        musician.setFullName(rs.getString("fullname"));
        musician.setPseudonym(rs.getString("pseudonym"));
        Date birth = rs.getDate("birthdate");
        musician.setBirthDate(birth == null ? null : birth.toLocalDate());
        musician.setCountry(rs.getString("country"));
        return musician;
    }

    // Поиск музыканта по id из списка музыкантов
    public Musician FindById(Long id, List<Musician> musicians) {
        if (musicians != null) {
            for (Musician m : musicians) {
                if (m.getId().equals(id)) {
                    return m;
                }
            }
        }
        return null;
    }
}
