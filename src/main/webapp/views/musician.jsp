<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<%@ page import="java.time.LocalDate"%>
<%@ page import="domain.Musician"%>

<%
// Тестовые данные
Musician m1 = new Musician(1L, "Меркьюри Фредди Фаррух", "Фредди Меркьюри", LocalDate.of(1946, 9, 5), "Великобритания");
Musician m2 = new Musician(2L, "Гребенщиков Борис Борисович", "БГ", LocalDate.of(1953, 11, 27), "Россия");
Musician m3 = new Musician(3L, "Цой Виктор Робертович", "Виктор Цой", LocalDate.of(1962, 6, 21), "СССР");
Musician m4 = new Musician(4L, "Джонс Дэвид Роберт", "Дэвид Боуи", LocalDate.of(1947, 1, 8), "Великобритания");
Musician[] musicians = new Musician[]{m1, m2, m3, m4};
pageContext.setAttribute("musicians", musicians);
%>
<c:set var="ctx" value="${pageContext.request.contextPath}" />

<!DOCTYPE html>
<html lang="ru">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>Музыканты</title>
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
                <h3>Список музыкантов</h3>
                <table class="table">
                    <thead>
                        <tr>
                            <th scope="col">Код</th>
                            <th scope="col">ФИО</th>
                            <th scope="col">Псевдоним</th>
                            <th scope="col">Дата рождения</th>
                            <th scope="col">Страна</th>
                            <th scope="col">Редактировать</th>
                            <th scope="col">Удалить</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="musician" items="${musicians}">
                            <tr>
                                <td>${musician.id}</td>
                                <td>${musician.fullName}</td>
                                <td>${musician.pseudonym}</td>
                                <td>${musician.birthDateText}</td>
                                <td>${musician.country}</td>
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
                <form method="POST" action="${ctx}/musician">
                    <h3>Новый музыкант</h3>
                    <br>
                    <div class="mb-3 row">
                        <label for="fullName" class="col-sm-4 col-form-label">ФИО</label>
                        <div class="col-sm-8">
                            <input type="text" class="form-control" id="fullName" name="fullName" />
                        </div>
                    </div>
                    <div class="mb-3 row">
                        <label for="pseudonym" class="col-sm-4 col-form-label">Псевдоним</label>
                        <div class="col-sm-8">
                            <input type="text" class="form-control" id="pseudonym" name="pseudonym" />
                        </div>
                    </div>
                    <div class="mb-3 row">
                        <label for="birthDate" class="col-sm-4 col-form-label">Дата рождения</label>
                        <div class="col-sm-8">
                            <input type="date" class="form-control" id="birthDate" name="birthDate" />
                        </div>
                    </div>
                    <div class="mb-3 row">
                        <label for="country" class="col-sm-4 col-form-label">Страна</label>
                        <div class="col-sm-8">
                            <input type="text" class="form-control" id="country" name="country" />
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
