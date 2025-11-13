<%--
  autor: Eric Campoverde
  Fecha y versión: 12/11/2025  Versión: 1.0
  Descripción: Página de login donde se muestra el formulario de autenticación.
  No se cambia la lógica del formulario, solo se añaden los estilos y comentarios explicativos.
--%>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Iniciar Sesión</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilos.css">
</head>
<body>
<div class="login-container">
    <h1 class="login-title">Iniciar Sesión</h1>

    <form class="login-form" action="${pageContext.request.contextPath}/login" method="post">
        <!-- Campo usuario: el name DEBE ser "username" -->
        <div class="form-group">
            <label for="username">Usuario</label>
            <input type="text" id="username" name="username"
                   placeholder="Ingrese su usuario" required>
        </div>

        <!-- Campo contraseña: el name DEBE ser "password" -->
        <div class="form-group">
            <label for="password">Contraseña</label>
            <input type="password" id="password" name="password"
                   placeholder="Ingrese su contraseña" required>
        </div>

        <div class="form-group">
            <input type="submit" class="btn btn-primario ancho-total" value="Entrar">
        </div>
    </form>
</div>
</body>
</html>