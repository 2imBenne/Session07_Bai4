<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Them Mon An Moi</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 24px;
        }

        .container {
            max-width: 760px;
        }

        .form-row {
            margin-bottom: 12px;
        }

        label {
            display: block;
            font-weight: bold;
            margin-bottom: 4px;
        }

        input, select, textarea, button {
            width: 100%;
            padding: 8px;
            box-sizing: border-box;
        }

        .message-success {
            color: #0f7a00;
            font-weight: bold;
            margin-bottom: 12px;
        }

        .message-error {
            color: #b30000;
            margin-bottom: 12px;
        }

        table {
            border-collapse: collapse;
            width: 100%;
            margin-top: 20px;
        }

        th, td {
            border: 1px solid #d0d0d0;
            padding: 8px;
            text-align: left;
        }
    </style>
</head>
<body>
<div class="container">
    <h2>Module Them Mon An Moi</h2>

    <c:if test="${not empty successMessage}">
        <div class="message-success">${successMessage}</div>
    </c:if>

    <c:if test="${not empty errors}">
        <div class="message-error">
            <c:forEach var="err" items="${errors}">
                <div>- ${err}</div>
            </c:forEach>
        </div>
    </c:if>

    <form action="${pageContext.request.contextPath}/foods" method="post" enctype="multipart/form-data">
        <div class="form-row">
            <label for="name">Ten mon an</label>
            <input id="name" type="text" name="name" value="${name}" required/>
        </div>

        <div class="form-row">
            <label for="category">Danh muc</label>
            <select id="category" name="category" required>
                <option value="">-- Chon danh muc --</option>
                <c:forEach var="cat" items="${categories}">
                    <c:choose>
                        <c:when test="${cat == category}">
                            <option value="${cat}" selected>${cat}</option>
                        </c:when>
                        <c:otherwise>
                            <option value="${cat}">${cat}</option>
                        </c:otherwise>
                    </c:choose>
                </c:forEach>
            </select>
        </div>

        <div class="form-row">
            <label for="price">Gia tien</label>
            <input id="price" type="number" step="0.01" min="0" name="price" value="${price}" required/>
        </div>

        <div class="form-row">
            <label for="description">Mo ta</label>
            <textarea id="description" name="description" rows="3">${description}</textarea>
        </div>

        <div class="form-row">
            <label for="image">Hinh anh (.jpg/.jpeg/.png, toi da 2MB)</label>
            <input id="image" type="file" name="image" accept=".jpg,.jpeg,.png,image/*" required/>
        </div>

        <button type="submit">Them mon an</button>
    </form>

    <h3>Danh sach tam thoi (${totalFoods})</h3>
    <table>
        <thead>
        <tr>
            <th>ID</th>
            <th>Ten mon</th>
            <th>Danh muc</th>
            <th>Gia</th>
            <th>Anh</th>
            <th>Chi tiet</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach var="food" items="${foods}">
            <tr>
                <td>${food.id}</td>
                <td>${food.name}</td>
                <td>${food.category}</td>
                <td>${food.price}</td>
                <td>${food.imageFileName}</td>
                <td><a href="${pageContext.request.contextPath}/foods/detail?id=${food.id}">Xem</a></td>
            </tr>
        </c:forEach>
        <c:if test="${empty foods}">
            <tr>
                <td colspan="6">Chua co mon nao trong bo nho.</td>
            </tr>
        </c:if>
        </tbody>
    </table>
</div>
</body>
</html>
