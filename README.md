<div align="center">

# Paint App

[![CI](https://img.shields.io/github/actions/workflow/status/janamirashed/paint-app/ci.yml?branch=main&style=flat-square&label=CI)](https://github.com/janamirashed/paint-app/actions/workflows/ci.yml)
[![Angular](https://img.shields.io/badge/Angular-20-DD0031?style=flat-square&logo=angular&logoColor=white)](https://angular.dev/)
[![TypeScript](https://img.shields.io/badge/TypeScript-5.9-3178C6?style=flat-square&logo=typescript&logoColor=white)](https://www.typescriptlang.org/)
[![Java](https://img.shields.io/badge/Java-17-ED8B00?style=flat-square&logo=openjdk&logoColor=white)](https://www.java.com/)
[![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.5-6DB33F?style=flat-square&logo=springboot&logoColor=white)](https://spring.io/projects/spring-boot)

<sub>
<a href="#demo"><b>Demo</b></a> &nbsp;·&nbsp;
<a href="#overview">Overview</a> &nbsp;·&nbsp;
<a href="#features">Features</a> &nbsp;·&nbsp;
<a href="#tech-stack">Tech Stack</a> &nbsp;·&nbsp;
<a href="#project-structure">Structure</a> &nbsp;·&nbsp;
<a href="#running-locally">Run Locally</a>
</sub>

</div>

---

A full-stack vector graphics editor with real-time rendering, undo/redo history, and JSON/XML import and export.

## Overview

Paint App is a full-stack web-based drawing application built with Angular and Spring Boot. It supports freehand drawing, a full set of shape tools, real-time canvas editing, and persistent state managed through a REST API backend. Drawings can be exported and reloaded as JSON or XML files.

## Demo

<p align="center">
  <img src="docs/demo.gif" alt="Paint App demo" width="100%">
</p>

<p align="center">
  <sub>Full-resolution 1080p60 video: <a href="docs/demo.mp4">docs/demo.mp4</a></sub>
</p>

## Features

- **Drawing Tools:** Freehand pencil, Rectangle, Square, Circle, Ellipse, Triangle, Line, and multi-object selection
- **Canvas Operations:** Undo/redo with 50-state history, duplicate, delete, clear canvas, and per-object opacity
- **Customization:** Stroke color/width/line style, fill color with transparency, presets, and custom color picker
- **Data Persistence:** Export/import drawings as JSON or XML and auto-sync canvas state with the backend
- **Testing & CI:** JUnit 5 backend tests running automatically via GitHub Actions

## Tech Stack

| Layer | Technology |
| :--- | :--- |
| Frontend | Angular 20, TypeScript 5.9, Fabric.js |
| Backend | Java 17, Spring Boot 3.5.7 |
| Serialization | Jackson (JSON + XML) |
| Testing & CI | JUnit 5, Maven, Angular CLI, GitHub Actions |

## Design Patterns

- **Factory Pattern:** `ShapeFactory` for shape instantiation
- **Prototype Pattern:** Shape cloning for duplication
- **DTO Pattern:** Decoupled frontend-backend communication
- **MVC:** Separation of business logic from controllers

## Project Structure

<details>
<summary><b>View directory tree</b></summary>

```text
paint-app/
├── .github/workflows/
│   └── ci.yml                                # Backend Maven test workflow
├── backend/demo/
│   ├── src/main/java/com/example/paintapp/
│   │   ├── controllers/                      # Drawing, Export, Import REST APIs
│   │   ├── services/                         # Drawing, Export, Import, ShapeFactory, ShapeDTO
│   │   └── shapes/                           # Circle, Ellipse, Freehand, Line, Rectangle, Square, Triangle
│   ├── src/test/java/                        # JUnit 5 tests
│   └── pom.xml
├── frontend/
│   ├── src/app/
│   │   ├── components/                       # Canvas, header toolbar, side toolbar, properties panel
│   │   ├── dtos/                             # ShapeDTO
│   │   └── services/                         # Draw, load, update, delete, HTTP, undo/redo states
│   └── package.json
├── assets/
│   ├── report/                               # Project report PDF
│   ├── ui/                                   # UI screenshots
│   └── uml/                                  # Class & sequence diagrams
└── docs/
    ├── demo.gif                              # Auto-looping demo
    └── demo.mp4                              # Full-res 1080p60 H.264 video
```

</details>

## Running Locally

**Prerequisites:** Java 17+, Maven, Node.js 18+

```bash
# Backend (http://localhost:8080)
cd backend/demo
./mvnw spring-boot:run

# Run backend tests
./mvnw test

# Frontend (http://localhost:4200)
cd frontend
npm install
npm start
```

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
