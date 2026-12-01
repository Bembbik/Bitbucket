<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<c:set var="ctx" value="${pageContext.request.contextPath}" />

<!DOCTYPE html>
<html lang="ru">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>Редактирование музыканта</title>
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
    <c:if test="${not empty error}">
        <div class="alert alert-danger m-3" role="alert"><c:out value="${error}" /></div>
    </c:if>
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
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
            </div>
            <div class="col-4 border px-4">
                <form method="POST" action="${ctx}/editmusician">
                    <h3>Редактировать музыканта</h3>
                    <br>
                    <div class="mb-3 row">
                        <label for="idmusician" class="col-sm-4 col-form-label">Код</label>
                        <div class="col-sm-8">
                            <input type="text" class="form-control" id="idmusician" name="id" readonly
                                value="${musicianEdit.id}" />
                        </div>
                    </div>
                    <div class="mb-3 row">
                        <label for="fullName" class="col-sm-4 col-form-label">ФИО</label>
                        <div class="col-sm-8">
                            <input type="text" class="form-control" id="fullName" name="fullName"
                                value="<c:out value='${musicianEdit.fullName}'/>" />
                        </div>
                    </div>
                    <div class="mb-3 row">
                        <label for="pseudonym" class="col-sm-4 col-form-label">Псевдоним</label>
                        <div class="col-sm-8">
                            <input type="text" class="form-control" id="pseudonym" name="pseudonym"
                                value="<c:out value='${musicianEdit.pseudonym}'/>" />
                        </div>
                    </div>
                    <div class="mb-3 row">
                        <label for="birthDate" class="col-sm-4 col-form-label">Дата рождения</label>
                        <div class="col-sm-8">
                            <input type="date" class="form-control" id="birthDate" name="birthDate"
                                value="${musicianEdit.birthDate}" />
                        </div>
                    </div>
                    <div class="mb-3 row">
                        <label for="country" class="col-sm-4 col-form-label">Страна</label>
                        <div class="col-sm-8">
                            <input type="text" class="form-control" id="country" name="country"
                                value="<c:out value='${musicianEdit.country}'/>" />
                        </div>
                    </div>
                    <p>
                        <br>
                        <button type="submit" class="btn btn-primary">Редактировать</button>
                        <a href="${ctx}/musician" role="button" class="btn btn-secondary">Отменить</a>
                    </p>
                </form>
            </div>
        </div>
    </main>
    <jsp:include page="/views/footer.jsp" />
</body>
</html>
