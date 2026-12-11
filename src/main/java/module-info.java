module linstezh {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;
    requires java.sql;
    //requires ormlite.core;
    requires ormlite.jdbc;
    requires com.opencsv;
    requires jdk.jfr;
    requires java.compiler;
    requires javafx.web;
    requires org.commonmark;

    exports linstezh;  // your main package
    exports linstezh.database.dbo;
    exports linstezh.businessLogicObjects.Item;
    exports linstezh.businessLogicObjects.Section;
    opens linstezh.database;
    opens linstezh.database.dbo;
    opens linstezh.database.dao;
    opens linstezh.database.mapper;
    opens linstezh.businessLogicObjects.Item;
    opens linstezh.businessLogicObjects.Section;
    opens linstezh.businessLogicObjects.Experiment;
    opens linstezh.businessLogicObjects.ActiveExperiment;
    opens linstezh.ui.adapters;
    opens linstezh.ui.controllers;
    opens linstezh.executionManagers;
    opens linstezh.exceptions;
}