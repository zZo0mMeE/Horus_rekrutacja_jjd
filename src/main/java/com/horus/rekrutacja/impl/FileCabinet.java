package com.horus.rekrutacja.impl;

import com.horus.rekrutacja.Cabinet;
import com.horus.rekrutacja.Folder;
import com.horus.rekrutacja.MultiFolder;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class FileCabinet implements Cabinet {

    private List<Folder> folders;
    public FileCabinet(List<Folder> folders) {
        if (folders != null) {
            this.folders = folders;
        } else {
            this.folders = new ArrayList<>();
        }
    }

    @Override
    public Optional<Folder> findFolderByName(String name) {
        if (name == null || name.trim().isEmpty()) {
            return Optional.empty();
        }
        return findFolderByNameRecursive(folders, name);
    }
    private Optional<Folder> findFolderByNameRecursive(List<Folder> folderList, String name) {
        for (Folder folder : folderList) {
            if (folder.getName().equals(name)) {
                return Optional.of(folder);
            }
            if (folder instanceof MultiFolder) {
                Optional<Folder> found = findFolderByNameRecursive(
                        ((MultiFolder) folder).getFolders(),
                        name
                );
                if (found.isPresent()) {
                    return found;
                }
            }
        }
        return Optional.empty();
    }

    @Override
    public List<Folder> findFoldersBySize(String size) {
        if (size == null || size.trim().isEmpty()) {
            return new ArrayList<>();
        }
        List<Folder> result = new ArrayList<>();
        findFoldersBySizeRecursive(folders, size, result);
        return result;
    }
    private void findFoldersBySizeRecursive(List<Folder> folderList, String size, List<Folder> result) {
        for (Folder folder : folderList) {
            if (folder.getSize().equals(size)) {
                result.add(folder);
            }
            if (folder instanceof MultiFolder) {
                findFoldersBySizeRecursive(((MultiFolder) folder).getFolders(), size, result);
            }
        }
    }

    @Override
    public int count() {
        return countRecursive(folders);
    }
    private int countRecursive(List<Folder> folderList) {
        int count = 0;
        for (Folder folder : folderList) {
            count++;
            if (folder instanceof MultiFolder) {
                count += countRecursive(((MultiFolder) folder).getFolders());
            }
        }
        return count;
    }
}
