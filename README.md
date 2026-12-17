# MotorSur — Taller Mecánico (DSY1102)

Aplicación de escritorio en JavaFX con arquitectura MVC, patrón DAO/Repository y persistencia en MySQL.

## Subir el proyecto a GitHub

1. Crea un repositorio en GitHub (por ejemplo, `motorsur-dsy1102`).
2. En GitHub, ve a **Settings > Collaborators** e invita a tu docente como colaborador.
3. Abre una terminal dentro de esta carpeta (`Examen_Transversal_Miguel_Rojas`) y ejecuta:

```bash
git init
git add .
git commit -m "Configuración inicial del proyecto MotorSur, .gitignore y script SQL"
git branch -M main
git remote add origin https://github.com/TU_USUARIO/motorsur-dsy1102.git
git push -u origin main
```

4. Realiza commits frecuentes y descriptivos desde las cuentas de ambos integrantes a lo largo del desarrollo.

## Base de datos MySQL

1. Asegúrate de tener MySQL en ejecución (`localhost:3306`).
2. Ejecuta el script `motorsur.sql` para crear la base de datos `motorsur`, sus tablas y los datos iniciales.
3. Revisa `src/main/java/cl/duoc/motorsur/dao/ConexionBD.java` y configura `USUARIO` y `CONTRASENA` según tu entorno local.
