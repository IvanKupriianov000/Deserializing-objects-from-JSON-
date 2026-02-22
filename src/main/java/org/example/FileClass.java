package org.example;


//1. Класс на основе которого будут создаватся обьекты, десериализованные из JSON файла
public class FileClass {

    private String name;
    private long size;
    private String type;

    @Override
    public String toString() {
        return "FileClass{" +
                "name='" + name + '\'' +
                ", size=" + size +
                ", type='" + type + '\'' +
                '}';
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public long getSize() {
        return size;
    }

    public void setSize(long size) {
        this.size = size;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

}
