package com.horus.rekrutacja;

import java.util.List;

public class FileCabinetHelper {

    public static SimpleFolder createSimpleFolder(String name, String size) {
        return new SimpleFolder(name, size);

    }

    public static SimpleMultiFolder createSimpleMultiFolder(String name, String size, List<Folder> folders) {
        return new SimpleMultiFolder(name, size, folders);

    }

    static class SimpleFolder implements Folder {
        private String name;
        private String size;

        SimpleFolder(String name, String size) {
            this.name = name;
            this.size = size;
        }

        @Override
        public String getName() {
            return name;
        }

        @Override
        public String getSize() {
            return size;
        }
    }

    static class SimpleMultiFolder extends SimpleFolder implements MultiFolder {
        private List<Folder> folders;

        SimpleMultiFolder(String name, String size, List<Folder> folders) {
            super(name, size);
            this.folders = folders;
        }

        @Override
        public List<Folder> getFolders() {
            return folders;
        }
    }
}
