<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Products | Product Document Management System</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<main class="page">
    <div class="page-head">
        <div>
            <h1>Product Document Management System</h1>
            <p class="sub">Product records and their current versions.</p>
        </div>
        <a class="btn" href="products?action=new">Add product</a>
    </div>

    <c:if test="${param.msg == 'added'}"><div class="alert alert-ok">Product added.</div></c:if>
    <c:if test="${param.msg == 'updated'}"><div class="alert alert-ok">Product updated.</div></c:if>
    <c:if test="${param.msg == 'deleted'}"><div class="alert alert-ok">Product deleted.</div></c:if>

    <div class="table-wrap">
        <c:choose>
            <c:when test="${empty products}">
                <p class="empty">No products yet. Add your first product to get started.</p>
            </c:when>
            <c:otherwise>
                <table>
                    <thead>
                    <tr>
                        <th>Product ID</th>
                        <th>Product name</th>
                        <th>Category</th>
                        <th>Version</th>
                        <th><span class="sr-only">Actions</span></th>
                    </tr>
                    </thead>
                    <tbody>
                    <c:forEach var="p" items="${products}">
                        <tr>
                            <td><c:out value="${p.productId}"/></td>
                            <td><c:out value="${p.productName}"/></td>
                            <td><c:out value="${p.category}"/></td>
                            <td><c:out value="${p.version}"/></td>
                            <td>
                                <div class="actions">
                                    <a class="btn btn-quiet btn-small" href="products?action=edit&id=${p.productId}">Edit</a>
                                    <form action="products" method="post"
                                          onsubmit="return confirm('Delete this product?');">
                                        <input type="hidden" name="action" value="delete">
                                        <input type="hidden" name="id" value="${p.productId}">
                                        <button class="btn btn-danger btn-small" type="submit">Delete</button>
                                    </form>
                                </div>
                            </td>
                        </tr>
                    </c:forEach>
                    </tbody>
                </table>
            </c:otherwise>
        </c:choose>
    </div>
</main>
</body>
</html>
