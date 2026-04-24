<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Chi Tiet Mon An</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 24px;
        }

        .container {
            max-width: 760px;
        }

        .message-success {
            color: #0f7a00;
            font-weight: bold;
            margin-bottom: 12px;
        }

        .detail-row {
            margin-bottom: 10px;
        }

        .label {
            font-weight: bold;
        }

        .actions {
            margin-top: 18px;
        }
    </style>
</head>
<body>
<div class="container">
    <h2>Chi Tiet Mon An</h2>

    <c:if test="${not empty successMessage}">
        <div class="message-success">${successMessage}</div>
    </c:if>

    <div class="detail-row"><span class="label">ID:</span> ${food.id}</div>
    <div class="detail-row"><span class="label">Ten mon:</span> ${food.name}</div>
    <div class="detail-row"><span class="label">Danh muc:</span> ${food.category}</div>
    <div class="detail-row"><span class="label">Gia:</span> ${food.price}</div>
    <div class="detail-row"><span class="label">Mo ta:</span> ${food.description}</div>
    <div class="detail-row"><span class="label">Ten file anh:</span> ${food.imageFileName}</div>
    <div class="detail-row"><span class="label">Duong dan vat ly:</span> ${food.imagePhysicalPath}</div>

    <div class="actions">
        <a href="${pageContext.request.contextPath}/foods/new">Them mon moi</a>
    </div>
</div>
</body>
</html>
