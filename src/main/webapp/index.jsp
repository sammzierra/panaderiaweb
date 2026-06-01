<%@ page contentType="text/html;charset=UTF-8" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Panadería Web</title>
</head>
<body>

<h1>Sistema de Inventario para Panadería</h1>

<form action="producto" method="post">

    <label>Nombre del producto:</label><br>
    <input type="text" name="nombre"><br><br>

    <label>Categoría:</label><br>
    <input type="text" name="categoria"><br><br>

    <label>Precio:</label><br>
    <input type="number" name="precio"><br><br>

    <button type="submit">
        Registrar Producto
    </button>

</form>

<br>

<a href="producto">
    Consultar Productos
</a>

</body>
</html>