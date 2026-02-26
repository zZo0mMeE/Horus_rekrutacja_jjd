package com.horus.rekrutacja;

import com.horus.rekrutacja.impl.FileCabinet;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

public class FileCabinetTest {

    private FileCabinet cabinet;
    private Folder doc1;
    private Folder doc2;
    private MultiFolder workFolder;
    private MultiFolder photosFolder;

    @BeforeEach
    void setUp() {
        doc1 = FileCabinetHelper.createSimpleFolder("dokument1.txt", "SMALL");
        doc2 = FileCabinetHelper.createSimpleFolder("dokument2.txt", "SMALL");

        List<Folder> workSubFolders = new ArrayList<>();
        workSubFolders.add(FileCabinetHelper.createSimpleFolder("projekt1", "MEDIUM"));
        workSubFolders.add(FileCabinetHelper.createSimpleFolder("projekt2", "LARGE"));
        workFolder = FileCabinetHelper.createSimpleMultiFolder("praca", "LARGE", workSubFolders);

        List<Folder> photosSubFolders = new ArrayList<>();
        photosSubFolders.add(FileCabinetHelper.createSimpleFolder("wakacje2023", "LARGE"));
        photosSubFolders.add(FileCabinetHelper.createSimpleFolder("wakacje2024", "LARGE"));
        photosFolder = FileCabinetHelper.createSimpleMultiFolder("zdjecia", "MEDIUM", photosSubFolders);

        List<Folder> rootFolders = new ArrayList<>();
        rootFolders.add(doc1);
        rootFolders.add(doc2);
        rootFolders.add(workFolder);
        rootFolders.add(photosFolder);

        cabinet = new FileCabinet(rootFolders);
    }

    @Test
    void shouldFindFolderByName() {
        Optional<Folder> found = cabinet.findFolderByName("dokument1.txt");

        assertTrue(found.isPresent());
        assertEquals("dokument1.txt", found.get().getName());
        assertEquals("SMALL", found.get().getSize());
    }

    @Test
    void shouldFindFolderInNestedStructure() {
        Optional<Folder> found = cabinet.findFolderByName("projekt1");

        assertTrue(found.isPresent());
        assertEquals("projekt1", found.get().getName());
        assertEquals("MEDIUM", found.get().getSize());
    }

    @Test
    void shouldReturnEmptyWhenFolderNotFound() {
        Optional<Folder> found = cabinet.findFolderByName("nieistniejacy.txt");

        assertFalse(found.isPresent());
    }

    @Test
    void shouldReturnEmptyForNullName() {
        Optional<Folder> found = cabinet.findFolderByName(null);

        assertFalse(found.isPresent());
    }

    @Test
    void shouldReturnEmptyForEmptyName() {
        Optional<Folder> found = cabinet.findFolderByName("");

        assertFalse(found.isPresent());
    }

    @Test
    void shouldReturnEmptyForBlankName() {
        Optional<Folder> found = cabinet.findFolderByName("   ");

        assertFalse(found.isPresent());
    }

    @Test
    void shouldFindAllFoldersBySize() {
        List<Folder> largeFolders = cabinet.findFoldersBySize("LARGE");

        assertEquals(4, largeFolders.size());
        assertTrue(largeFolders.stream().allMatch(f -> f.getSize().equals("LARGE")));
    }

    @Test
    void shouldFindFoldersBySizeInNestedStructure() {
        List<Folder> mediumFolders = cabinet.findFoldersBySize("MEDIUM");

        assertEquals(2, mediumFolders.size());
        assertTrue(mediumFolders.stream().allMatch(f -> f.getSize().equals("MEDIUM")));
    }

    @Test
    void shouldFindSmallFolders() {
        List<Folder> smallFolders = cabinet.findFoldersBySize("SMALL");

        assertEquals(2, smallFolders.size());
        assertTrue(smallFolders.stream().allMatch(f -> f.getSize().equals("SMALL")));
    }

    @Test
    void shouldReturnEmptyListWhenSizeNotFound() {
        List<Folder> result = cabinet.findFoldersBySize("EXTRA_LARGE");

        assertTrue(result.isEmpty());
    }

    @Test
    void shouldReturnEmptyListForNullSize() {
        List<Folder> result = cabinet.findFoldersBySize(null);

        assertTrue(result.isEmpty());
    }

    @Test
    void shouldReturnEmptyListForEmptySize() {
        List<Folder> result = cabinet.findFoldersBySize("");

        assertTrue(result.isEmpty());
    }

    @Test
    void shouldCountAllFolders() {
        int totalCount = cabinet.count();

        assertEquals(8, totalCount);
    }

    @Test
    void shouldCountEmptyCabinet() {
        FileCabinet emptyCabinet = new FileCabinet(new ArrayList<>());

        int count = emptyCabinet.count();

        assertEquals(0, count);
    }

    @Test
    void shouldCountCabinetWithOnlySimpleFolders() {
        List<Folder> simpleFolders = new ArrayList<>();
        simpleFolders.add(FileCabinetHelper.createSimpleFolder("f1", "SMALL"));
        simpleFolders.add(FileCabinetHelper.createSimpleFolder("f2", "MEDIUM"));
        FileCabinet simpleCabinet = new FileCabinet(simpleFolders);

        int count = simpleCabinet.count();

        assertEquals(2, count);
    }

    @Test
    void shouldCountDeeplyNestedStructure() {
        List<Folder> level3 = new ArrayList<>();
        level3.add(FileCabinetHelper.createSimpleFolder("deep.txt", "SMALL"));

        List<Folder> level2 = new ArrayList<>();
        level2.add(FileCabinetHelper.createSimpleMultiFolder("level2", "MEDIUM", level3));

        List<Folder> level1 = new ArrayList<>();
        level1.add(FileCabinetHelper.createSimpleMultiFolder("level1", "LARGE", level2));

        FileCabinet deepCabinet = new FileCabinet(level1);

        int count = deepCabinet.count();

        assertEquals(3, count);
    }

    @Test
    void shouldHandleNullInConstructor() {
        FileCabinet cabinetWithNull = new FileCabinet(null);

        assertEquals(0, cabinetWithNull.count());
        assertTrue(cabinetWithNull.findFoldersBySize("SMALL").isEmpty());
        assertFalse(cabinetWithNull.findFolderByName("any").isPresent());
    }

    @Test
    void shouldHandleMultiFolderWithEmptySubfolders() {
        List<Folder> root = new ArrayList<>();
        root.add(FileCabinetHelper.createSimpleMultiFolder("empty", "SMALL", new ArrayList<>()));
        FileCabinet cabinetWithEmptyMulti = new FileCabinet(root);

        int count = cabinetWithEmptyMulti.count();
        Optional<Folder> found = cabinetWithEmptyMulti.findFolderByName("empty");
        List<Folder> smallFolders = cabinetWithEmptyMulti.findFoldersBySize("SMALL");

        assertEquals(1, count);
        assertTrue(found.isPresent());
        assertEquals(1, smallFolders.size());
    }

    @Test
    void shouldWorkCorrectlyWithComplexOperations() {
        Optional<Folder> foundByName = cabinet.findFolderByName("projekt1");
        List<Folder> largeFolders = cabinet.findFoldersBySize("LARGE");
        int totalCount = cabinet.count();

        assertTrue(foundByName.isPresent());
        assertEquals(4, largeFolders.size());
        assertEquals(8, totalCount);

        boolean foundWorkFolder = false;
        for (Folder f : largeFolders) {
            if (f == workFolder) {
                foundWorkFolder = true;
                break;
            }
        }
        assertTrue(foundWorkFolder);
    }

    @Test
    void shouldDetectCircularReferences() {
        List<Folder> folder1Subfolders = new ArrayList<>();
        List<Folder> folder2Subfolders = new ArrayList<>();

        MultiFolder folder1 = FileCabinetHelper.createSimpleMultiFolder("folder1", "LARGE", folder1Subfolders);
        MultiFolder folder2 = FileCabinetHelper.createSimpleMultiFolder("folder2", "MEDIUM", folder2Subfolders);

        folder1Subfolders.add(folder2);
        folder2Subfolders.add(folder1);

        FileCabinet cabinetWithCycle = new FileCabinet(List.of(folder1));

        assertThrows(StackOverflowError.class, () -> {
            cabinetWithCycle.count();
        });
    }
}
