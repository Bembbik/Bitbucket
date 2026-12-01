package dao;

import java.util.List;

import exception.DAOException;

public interface RepositoryDAO<T> {

    // Добавление сущности в таблицу базы данных
    // возвращает ID добавленной записи
    public Long insert(T o) throws DAOException;

    // Редактирование сущности
    public void update(T o) throws DAOException;

    // Удаление сущности
    public void delete(Long id) throws DAOException;

    // Поиск сущности по Id
    public T findById(Long id) throws DAOException;

    // Получение списка сущностей
    public List<T> findAll() throws DAOException;
}
