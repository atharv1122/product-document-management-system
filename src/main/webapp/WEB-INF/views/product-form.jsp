<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>${isEdit ? 'Edit product' : 'Add product'} | Product Document Management System</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<main class="page">
    <div class="page-head">
        <h1>${isEdit ? 'Edit product' : 'Add product'}</h1>
        <a class="btn btn-quiet" href="products">Back to products</a>
    </div>

    <c:if test="${not empty error}">
        <div class="alert alert-error"><c:out value="${error}"/></div>
    </c:if>

    <form class="card" action="products" method="post">
        <input type="hidden" name="action" value="${isEdit ? 'update' : 'insert'}">

        <label for="productId">Product ID</label>
        <input type="number" id="productId" name="productId" min="1" required
               value="${product.productId == 0 ? '' : product.productId}" ${isEdit ? 'readonly' : ''}>
        <c:if test="${isEdit}"><p class="hint">The ID can't be changed after a product is created.</p></c:if>

        <label for="productName">Product name</label>
        <input type="text" id="productName" name="productName" maxlength="100" required
               value="<c:out value='${product.productName}'/>">

        <label for="category">Category</label>
        <input type="text" id="category" name="category" maxlength="50" required
               value="<c:out value='${product.category}'/>">

        <label for="version">Version</label>
        <input type="text" id="version" name="version" maxlength="20" required
               value="<c:out value='${product.version}'/>">

        <div class="form-actions">
            <button class="btn" type="submit">${isEdit ? 'Save changes' : 'Save product'}</button>
            <a class="btn btn-quiet" href="products">Cancel</a>
        </div>
    </form>
</main>
</body>
</html>
