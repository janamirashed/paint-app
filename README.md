<div align="center">

# Paint App

**A full-stack vector graphics editor with real-time rendering, undo/redo history, and JSON/XML import-export.**

[![TypeScript](https://img.shields.io/badge/TypeScript-3178C6?style=flat-square&logo=typescript&logoColor=white)](https://www.typescriptlang.org/)
[![Angular](https://img.shields.io/badge/Angular-DD0031?style=flat-square&logo=angular&logoColor=white)](https://angular.dev/)
[![Java](https://img.shields.io/badge/Java-ED8B00?style=flat-square&logo=openjdk&logoColor=white)](https://www.java.com/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-6DB33F?style=flat-square&logo=springboot&logoColor=white)](https://spring.io/projects/spring-boot)

<sub>
<a href="#overview">Overview</a> &nbsp;·&nbsp;
<a href="#screenshots">Screenshots</a> &nbsp;·&nbsp;
<a href="#features">Features</a> &nbsp;·&nbsp;
<a href="#tech-stack">Tech Stack</a> &nbsp;·&nbsp;
<a href="#design-patterns">Design Patterns</a> &nbsp;·&nbsp;
<a href="#running-locally">Run Locally</a>
</sub>

</div>

---

## Overview

Paint App is a full-stack web-based drawing application built with Angular and Spring Boot. It supports freehand drawing, a full set of shape tools, real-time canvas editing, and persistent state managed through a REST API backend. Drawings can be exported and reloaded as JSON or XML files.

---

## Screenshots

<div align="center">
  <img src="assets/ui/drawing_demo.png" width="49%" />
  <img src="assets/ui/drawing-demo1.png" width="49%" />
</div>

---

## Features

**Drawing Tools**
- Freehand pencil with configurable stroke width and color
- Shape tools: Rectangle, Square, Circle, Ellipse, Triangle, Line
- Selection tool for moving, resizing, and rotating objects
- Multi-object selection and transformation

**Canvas Operations**
- Undo/redo with 50-state history
- Duplicate, delete, and clear canvas
- Opacity control per object

**Customization**
- Stroke color, width, and line style
- Fill color with transparency support
- Quick color presets and custom color picker

**Data Persistence**
- Export drawings as JSON or XML
- Import and reload saved drawings
- Auto-sync with backend on every canvas change

---

## Tech Stack

| Layer | Technology |
| :--- | :--- |
| Frontend | Angular 20, TypeScript, Fabric.js |
| Backend | Java 17, Spring Boot 3.5 |
| Serialization | Jackson (JSON + XML) |
| Build | Angular CLI, Maven |

---

## Design Patterns

- **Factory Pattern**: `ShapeFactory` for shape instantiation
- **Prototype Pattern**: shape cloning for duplication
- **DTO Pattern**: decoupled frontend-backend communication
- **MVC**: separation of business logic from controllers

---

## Running Locally

**Prerequisites:** Java 17+, Maven, Node.js 18+

**Backend**
```bash
cd Backend/demo
./mvnw spring-boot:run
```
API available at `http://localhost:8080`

**Frontend**
```bash
cd Frontend
npm install
npm start
```
App available at `http://localhost:4200`

---

## Authors

Jana Rashed · Ahmed Sherif Abd El-Moniem · Mohamed Radwan

---

<div align="center">
<sub>
<strong>Jana Rashed</strong> &nbsp;·&nbsp;
<a href="https://github.com/janamirashed">GitHub</a> &nbsp;·&nbsp;
<a href="https://www.linkedin.com/in/jana-rashed/">LinkedIn</a> &nbsp;·&nbsp;
<a href="https://janamirashed.github.io/my-portfolio/">Portfolio</a>
</sub>
</div>
