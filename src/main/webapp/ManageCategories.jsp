<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Manage Categories | E-Shopping Admin</title>
    <script src="https://cdn.tailwindcss.com"></script>
</head>
<body class="bg-gradient-to-br from-purple-100 via-indigo-200 to-blue-100 min-h-screen font-sans">

<!-- Header -->
<header class="bg-gradient-to-r from-indigo-700 to-purple-700 text-white shadow-md">
    <div class="max-w-6xl mx-auto px-6 py-4 flex justify-between items-center">
        <h1 class="text-2xl font-bold">E-Shopping Admin Panel</h1>
        <nav>
            <a href="#" class="mx-2 hover:underline">Dashboard</a>
        </nav>
    </div>
</header>

<main class="p-8 max-w-6xl mx-auto">
    <h2 class="text-3xl font-bold text-indigo-800 mb-6">Manage Product Categories</h2>

    <!-- Flash messages -->
    <c:if test="${not empty sessionScope.success}">
        <div class="bg-green-100 border-l-4 border-green-500 text-green-700 p-4 mb-4 rounded shadow">
            ${sessionScope.success}
            <c:remove var="success" scope="session"/>
        </div>
    </c:if>
    <c:if test="${not empty sessionScope.error}">
        <div class="bg-red-100 border-l-4 border-red-500 text-red-700 p-4 mb-4 rounded shadow">
            ${sessionScope.error}
            <c:remove var="error" scope="session"/>
        </div>
    </c:if>

    <!-- Category Form -->
    <c:if test="${mode eq 'create' || mode eq 'edit' || mode eq 'view'}">
        <div class="bg-white shadow-lg rounded-lg p-6 mb-8">
            <form method="post" action="${pageContext.request.contextPath}/categories" class="space-y-4">
                <input type="hidden" name="action" value="${mode eq 'edit' ? 'update' : 'create'}"/>
                <c:if test="${mode eq 'edit'}">
                    <input type="hidden" name="id" value="${currentCategory.categoryId}"/>
                </c:if>

                <div>
                    <label class="block font-medium text-indigo-800">Category Name</label>
                    <input type="text" name="categoryName" class="w-full border p-2 rounded focus:outline-indigo-400"
                           value="${currentCategory.categoryName}" ${mode eq 'view' ? 'readonly' : ''} required/>
                </div>

                <div>
                    <label class="block font-medium text-indigo-800">Description</label>
                    <textarea name="description" class="w-full border p-2 rounded"
                              ${mode eq 'view' ? 'readonly' : ''}>${currentCategory.description}</textarea>
                </div>

                <div>
                    <label class="block font-medium text-indigo-800">Gender</label>
                    <select name="gender" class="w-full border p-2 rounded" ${mode eq 'view' ? 'disabled' : ''}>
                        <option ${currentCategory.gender == 'Unisex' ? 'selected' : ''}>Unisex</option>
                        <option ${currentCategory.gender == 'Men' ? 'selected' : ''}>Men</option>
                        <option ${currentCategory.gender == 'Women' ? 'selected' : ''}>Women</option>
                        <option ${currentCategory.gender == 'Kids' ? 'selected' : ''}>Kids</option>
                    </select>
                </div>

                <div class="flex items-center space-x-2">
                    <label class="text-indigo-800 font-medium">Active</label>
                    <input type="checkbox" name="isActive" value="true"
                           ${currentCategory.active ? 'checked' : ''} ${mode eq 'view' ? 'disabled' : ''}/>
                </div>

                <div class="mt-4">
                    <c:if test="${mode ne 'view'}">
                        <button type="submit"
                                class="bg-indigo-600 hover:bg-indigo-700 text-white px-4 py-2 rounded shadow">
                            ${mode eq 'edit' ? 'Update Category' : 'Create Category'}
                        </button>
                    </c:if>
                    <a href="categories" class="ml-3 text-indigo-700 hover:underline">Cancel</a>
                </div>
            </form>
        </div>
    </c:if>

    <!-- Category List -->
    <div class="bg-white shadow-xl rounded-lg p-6">
        <div class="flex justify-between items-center mb-4">
            <h3 class="text-xl font-semibold text-indigo-800">All Categories</h3>
            <a href="categories?mode=create"
               class="bg-green-600 hover:bg-green-700 text-white px-4 py-2 rounded shadow">+ Add New</a>
        </div>

        <table class="w-full table-auto border rounded overflow-hidden text-sm">
            <thead class="bg-gradient-to-r from-indigo-600 to-purple-600 text-white">
                <tr>
                    <th class="px-4 py-2 text-left">ID</th>
                    <th class="px-4 py-2 text-left">Name</th>
                    <th class="px-4 py-2 text-left">Gender</th>
                    <th class="px-4 py-2 text-left">Active</th>
                    <th class="px-4 py-2 text-left">Actions</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="cat" items="${categories}">
                    <tr class="border-t hover:bg-gray-50">
                        <td class="px-4 py-2">${cat.categoryId}</td>
                        <td class="px-4 py-2">${cat.categoryName}</td>
                        <td class="px-4 py-2">${cat.gender}</td>
                        <td class="px-4 py-2">
                            <span class="${cat.active ? 'text-green-600' : 'text-red-600'} font-semibold">
                                ${cat.active ? 'Yes' : 'No'}
                            </span>
                        </td>
                        <td class="px-4 py-2 space-x-2">
                            <a href="categories?mode=view&id=${cat.categoryId}" class="text-blue-600 hover:underline">View</a>
                            <a href="categories?mode=edit&id=${cat.categoryId}" class="text-yellow-600 hover:underline">Edit</a>
                            <form method="post" action="categories" style="display:inline;">
                                <input type="hidden" name="action" value="delete"/>
                                <input type="hidden" name="id" value="${cat.categoryId}"/>
                                <button type="submit"
                                        onclick="return confirm('Are you sure to delete?')"
                                        class="text-red-600 hover:underline">Delete</button>
                            </form>
                        </td>
                    </tr>
                </c:forEach>
                <c:if test="${empty categories}">
                    <tr>
                        <td colspan="5" class="text-center text-gray-500 py-4">No categories found.</td>
                    </tr>
                </c:if>
            </tbody>
        </table>
    </div>
</main>


</body>
</html>
