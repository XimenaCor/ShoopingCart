# 🛍️ Shopping Cart Application

**Proyecto:** Carrito de la compra con Spring Boot + Thymeleaf  
**Autor:** Ximena Cordero  
**Repositorio:** https://github.com/XimenaCor/ShoopingCart  

---

## 📋 Descripción

Esta aplicación permite gestionar un catálogo de productos y un carrito de la compra.  
Usa **Spring Boot**, **Thymeleaf**, **Spring Data JPA**, **Spring Security**, **H2 in-memory DB** y **Bootstrap** para la interfaz.

### Funcionalidades principales:
- CRUD completo de productos (añadir, editar, eliminar, listar)  
- Carrito de compras: añadir productos al carrito, ver el carrito, eliminar artículos, limpiar carrito  
- Autenticación básica: cualquier usuario puede ver productos/cart, pero solo usuario `ADMIN` puede acceder a funcionalidades protegidas  
- Exportación de datos: generación de un script SQL con los productos para descarga (endpoint `/admin/export`)  
- Interfaz responsive con Bootstrap y vistas Thymeleaf  

---

## 🧮 Tecnologías usadas

- Java 17  
- Spring Boot 3.5.x  
- Thymeleaf  
- Spring Data JPA (H2)  
- Spring Security  
- Maven (wrapper incluido)  
- Bootstrap 5 para el front-end  
- Git para control de versiones  

---

## 🚀 Cómo ejecutar la aplicación (github)

```bash
1. Clonar el repositorio:
   git clone https://github.com/XimenaCor/ShoopingCart.git
   cd ShoopingCart

2. Ejecutar con Maven:
    ./mvnw spring-boot:run

    o en Windows:
    mvnw.cmd spring-boot:run

3. Una vez iniciada la aplicación, abre en tu navegador:
    http://localhost:8080/products
    
   ```

## 🧰 Cómo ejecutar la aplicación (archivo .zip)

```bash
1. Descomprimir el archivo ZIP en cualquier carpeta.
2. Abrir una terminal dentro de la carpeta del proyecto.
3. Ejecutar el comando (no requiere tener Maven instalado):
        ./mvnw spring-boot:run
    (En Windows sería mvnw.cmd spring-boot:run)
4. Una vez iniciada la aplicación, abre en tu navegador:
    http://localhost:8080/products
    
   ```

