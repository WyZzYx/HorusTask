package org.example.horustask;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

public class FileCabinet implements Cabinet {
    private List<Folder> folders;

    @Override
    public Optional<Folder> findFolderByName(String name) {
        if (name == null) return Optional.empty();
        return findByNameInList(folders, name);
    }

    @Override
    public List<Folder> findFoldersBySize(String size) {
        if (size == null) return Collections.emptyList();

        List<Folder> result = new ArrayList<>();
        collectBySize(folders, size, result);
        return result;
    }
    @Override
    public int count() {
        return countInList(folders);
    }

    private Optional<Folder> findByNameInList(List<Folder> list, String name) {
        if (list == null) return Optional.empty();

        for (Folder f : list) {
            if (f == null) continue;

            if (name.equals(f.getName())) {
                return Optional.of(f);
            }

            if (f instanceof MultiFolder) {
                Optional<Folder> inside = findByNameInList(((MultiFolder) f).getFolders(), name);
                if (inside.isPresent()) return inside;
            }
        }
        return Optional.empty();
    }

    private void collectBySize(List<Folder> list, String size, List<Folder> out) {
        if (list == null) return;

        for (Folder f : list) {
            if (f == null) continue;

            if (size.equals(f.getSize())) {
                out.add(f);
            }

            if (f instanceof MultiFolder) {
                collectBySize(((MultiFolder) f).getFolders(), size, out);
            }
        }
    }

    private int countInList(List<Folder> list) {
        if (list == null) return 0;

        int total = 0;
        for (Folder f : list) {
            if (f == null) continue;

            total++;

            if (f instanceof MultiFolder) {
                total += countInList(((MultiFolder) f).getFolders());
            }
        }
        return total;
    }

}
