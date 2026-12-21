package com.gumdojourney.gvip;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import com.gumdojourney.gvip.shortcut.WindowsShortcutResolver;

class AppTest {
    @Test
    void discoversMp4OnlyInDirectYearSubdirectories(@TempDir Path root) throws Exception {
        Path year = Files.createDirectory(root.resolve("2026"));
        Path badYear = Files.createDirectory(root.resolve("20260"));
        Path named = Files.createDirectory(root.resolve("videos"));

        Path found = Files.createFile(year.resolve("found.mp4"));
        Files.createFile(year.resolve("ignored.txt"));
        Files.createFile(root.resolve("root.mp4"));
        Files.createFile(badYear.resolve("bad-year.mp4"));
        Files.createFile(named.resolve("named.mp4"));

        Path nestedDir = Files.createDirectory(year.resolve("nested"));
        Files.createFile(nestedDir.resolve("nested.mp4"));

        List<Path> discovered = App.discoverMp4Files(root, new WindowsShortcutResolver());

        assertEquals(List.of(found), discovered);
    }
}
