Tienda de Bicicletas - Versión Entrega SENA (Consola Java + POO)

Estructura:
- src/main/java/co/sena/tiendabicicletas  (código)
- src/main/resources (recursos)
- docs/DER_TiendaBicicletas.pdf
- docs/Guia_Pruebas_TiendaBicicletas.pdf
- script/tienda_bicicletas.sql

Requisitos cubiertos:
- Menú interactivo (while + switch)
- Validaciones con if
- ArrayList para almacenar objetos
- Encapsulamiento (private + getters/setters)
- Clases: Bicicleta, Cliente, Venta, SistemaTienda
- Reglas de venta: stock, existencia, cliente

Cómo compilar y ejecutar (sin Maven):
1) Ir a la carpeta base del proyecto:
   cd TiendaBicicletas_SENA

2) Compilar:
   javac -d out src/main/java/co/sena/tiendabicicletas/*.java

3) Ejecutar:
   java -cp out co.sena.tiendabicicletas.SistemaTienda

SQL:
- Abrir script/tienda_bicicletas.sql en MySQL Workbench y ejecutar.
