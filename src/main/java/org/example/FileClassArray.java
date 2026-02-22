package org.example;

import java.util.Arrays;

public class FileClassArray {
    private int count;
    private FileClass[] files;

    @Override
    public String toString() {
        return "FileClassArray{" +
                "count=" + count +
                ", files=" + Arrays.toString(files) +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        FileClassArray fca = (FileClassArray) o;
        return this.count == fca.count;
    }

    @Override
    public int hashCode() {
        return count;
    }
}
