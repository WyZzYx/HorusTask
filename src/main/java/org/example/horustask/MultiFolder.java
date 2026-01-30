package org.example.horustask;

import java.util.List;

interface MultiFolder extends Folder {
    List<Folder> getFolders();
}