# 📚 StudyHub  

## 👥 Integrantes Grupo SinWifi 
- Juan Martín Sánchez  
- Natalia Ramirez  
- Santiago Saavedra
- Sebastian Mendez

---

## 📝 Descripción del Proyecto  
**StudyHub** es una aplicación móvil diseñada para estudiantes universitarios que busca centralizar en un solo lugar la organización académica.  

La app permite:  
- Gestionar horarios y tareas.  
- Administrar exámenes y recordatorios.  
- Generación de quices con IA de acuerdo a apuntes o temas personalizados.
- Escanear apuntes físicos y digitalizarlos (OCR).  
- Usar mapas y rutas de lugares para estudiar.  
- Recibir recomendaciones inteligentes gracias a IA.  

---

## 🎨 Mockups  
Aquí se muestran algunos diseños preliminares de la aplicación:  

https://www.figma.com/deck/UURS1NIHI9T2tGkfbgeavh/Untitled?node-id=8-44

---

## ⚙️ Funcionalidades  
- 📅 **Gestión de horarios y calendario académico** (clases, exámenes y recordatorios).  
- ✅ **Control de tareas y notificaciones push.**  
- 📝 **Apuntes compartidos** (PDF, imágenes, texto).  
- 📷 **Escaneo de apuntes físicos** con la cámara para guardarlos en digital (OCR).  
- 🗺️ **Mapas y rutas del campus** con Google Maps API.  
- 🤖 **IA básica para recomendaciones de estudio, quices y recordatorios inteligentes.**  

---

## 🛠️ Componentes del Proyecto  

### **Hardware**  
- 📱 Smartphones Android (aplicación desarrollada en **Kotlin**).  

### **Software / Tecnologías**  
- **Lenguaje principal**: Kotlin (Android Studio).  
- **Backend en la nube**: Firebase (autenticación, almacenamiento y sincronización).  

### **APIs y Servicios Externos**  
- **Google Maps API** → localización y rutas dentro del campus.  
- **Google Calendar API** (en revisión) → sincronización de eventos académicos.  
- **OCR (Optical Character Recognition)** → escaneo y digitalización de apuntes.  
- **Firebase** → autenticación, base de datos en la nube y hosting.  
- **Servicio de IA** → algoritmos básicos de recordatorio y recomendaciones inteligentes.  

---

## 📐 Diagrama de Clases  
A continuación, se muestra el diagrama de clases del proyecto:  

![Diagrama de Clases](./img/diagrama-clases.png)
