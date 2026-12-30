package com.example.paintapp.services;

import com.example.paintapp.shapes.Circle;
import com.example.paintapp.shapes.Freehand;
import com.example.paintapp.shapes.Rectangle;
import com.example.paintapp.shapes.base.Shape;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ShapeFactoryTest {

    @Test
    void createsKnownShapes() {
        ShapeDTO circleDto = new ShapeDTO();
        circleDto.setId("1");
        circleDto.setType("circle");
        Shape circle = ShapeFactory.createShape(circleDto);
        assertInstanceOf(Circle.class, circle);
        assertEquals("1", circle.getId());

        ShapeDTO rectDto = new ShapeDTO();
        rectDto.setType("rectangle");
        assertInstanceOf(Rectangle.class, ShapeFactory.createShape(rectDto));

        ShapeDTO pathDto = new ShapeDTO();
        pathDto.setType("path");
        assertInstanceOf(Freehand.class, ShapeFactory.createShape(pathDto));
    }

    @Test
    void rejectsNullOrUnknownShapeType() {
        assertThrows(IllegalArgumentException.class, () -> ShapeFactory.createShape(null));

        ShapeDTO badDto = new ShapeDTO();
        badDto.setType("hexagon");
        assertThrows(IllegalArgumentException.class, () -> ShapeFactory.createShape(badDto));
    }
}
