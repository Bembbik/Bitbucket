<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<%@ page import="java.time.LocalDate"%>
<%@ page import="domain.Musician"%>
<%@ page import="domain.Album"%>

<%
// Тестовые данные: музыканты (для выбора в форме) и альбомы
Musician m1 = new Musician(1L, "Меркьюри Фредди Фаррух", "Фредди Меркьюри", LocalDate.of(1946, 9, 5), "Великобритания");
Musician m2 = new Musician(2L, "Гребенщиков Борис Борисович", "БГ", LocalDate.of(1953, 11, 27), "Россия");
Musician m3 = new Musician(3L, "Цой Виктор Робертович", "Виктор Цой", LocalDate.of(1962, 6, 21), "СССР");
Musician m4 = new Musician(4L, "Джонс Дэвид Роберт", "Дэвид Боуи", LocalDate.of(1947, 1, 8), "Великобритания");
Musician[] musicians = new Musician[]{m1, m2, m3, m4};
pageContext.setAttribute("musicians", musicians);

Album a1 = new Album(1L, "A Night at the Opera", 1975, 12, m1.getId(), m1);
Album a2 = new Album(2L, "Радио Африка", 1983, 10, m2.getId(), m2);
Album a3 = new Album(3L, "Группа крови", 1988, 9, m3.getId(), m3);
Album a4 = new Album(4L, "The Rise and Fall of Ziggy Stardust", 1972, 11, m4.getId(), m4);
Album[] albums = new Album[]{a1, a2, a3, a4};
pageContext.setAttribute("albums", albums);
%>
<c:set var="ctx" value="${pageContext.request.contextPath}" />

<!DOCTYPE html>
<html lang="ru">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>Альбомы</title>
<!-- Bootstrap CSS -->
<link rel="stylesheet" href="${ctx}/css/bootstrap.min.css">
<link rel="stylesheet" type="text/css" href="${ctx}/css/style.css">
<!-- jQuery -->
<script defer src="${ctx}/js/jquery-3.6.4.js"></script>
<!-- Bootstrap JS + Popper JS -->
<script defer src="${ctx}/js/bootstrap.bundle.min.js"></script>
</head>
<body>
    <jsp:include page="/views/header.jsp" />
    <main class="container-fluid">
        <div class="row justify-content-start">
            <div class="col-8 border bg-light px-4">
                <h3>Список альбомов</h3>
                <table class="table">
                    <thead>
                        <tr>
                            <th scope="col">Код</th>
                            <th scope="col">Название</th>
                            <th scope="col">Год выхода</th>
                            <th scope="col">Композиций</th>
                            <th scope="col">Музыкант</th>
                            <th scope="col">Редактировать</th>
                            <th scope="col">Удалить</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="album" items="${albums}">
                            <tr>
                                <td>${album.id}</td>
                                <td>${album.title}</td>
                                <td>${album.releaseYear}</td>
                                <td>${album.tracksCount}</td>
                                <td>${album.musician.pseudonym}</td>
                                <td width="20"><a href="#" role="button" class="btn btn-outline-primary">
                                        <img alt="Редактировать" src="${ctx}/images/icon-edit.png"></a></td>
                                <td width="20"><a href="#" role="button" class="btn btn-outline-primary">
                                        <img alt="Удалить" src="${ctx}/images/icon-delete.png"></a></td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
            </div>
            <div class="col-4 border px-4">
                <form method="POST" action="${ctx}/album">
                    <h3>Новый альбом</h3>
                    <br>
                    <div class="mb-3 row">
                        <label for="title" class="col-sm-4 col-form-label">Название</label>
                        <div class="col-sm-8">
                            <input type="text" class="form-control" id="title" name="title" />
                        </div>
                    </div>
                    <div class="mb-3 row">
                        <label for="releaseYear" class="col-sm-4 col-form-label">Год выхода</label>
                        <div class="col-sm-8">
                            <input type="number" class="form-control" id="releaseYear" name="releaseYear" />
                        </div>
                    </div>
                    <div class="mb-3 row">
                        <label for="tracksCount" class="col-sm-4 col-form-label">Композиций</label>
                        <div class="col-sm-8">
                            <input type="number" class="form-control" id="tracksCount" name="tracksCount" />
                        </div>
                    </div>
                    <div class="mb-3 row">
                        <label for="idMusician" class="col-sm-4 col-form-label">Музыкант</label>
                        <div class="col-sm-8">
                            <select name="idMusician" id="idMusician" class="form-control">
                                <option value="">Выберите музыканта</option>
                                <c:forEach var="musician" items="${musicians}">
                                    <option value="${musician.id}">
                                        <c:out value="${musician.pseudonym}"></c:out>
                                    </option>
                                </c:forEach>
                            </select>
                        </div>
                    </div>
                    <p>
                        <br>
                        <button type="submit" class="btn btn-primary">Добавить</button>
                    </p>
                </form>
            </div>
        </div>
    </main>
    <jsp:include page="/views/footer.jsp" />
</body>
</html>
