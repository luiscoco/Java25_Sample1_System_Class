package com.example;

import java.util.Arrays;
import java.util.Properties;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // This program shows small, runnable examples of common
        // java.lang.System features. Skim the headers and comments
        // to understand what each call is for and when to use it.
        //
        // Tips:
        // - Add --read-stdin to try a non-blocking System.in demo
        // - Add --exit to call System.exit at the end (terminates JVM)
        header("Java System class demos");
        System.out.println("Run with --read-stdin to demo System.in, --exit to call System.exit at end.\n");

        printStreamsDemo();
        timeDemo();
        envAndPropertiesDemo();
        lineSeparatorDemo();
        arrayCopyDemo();
        identityHashDemo();
        loggerDemo();
        consoleDemo();
        gcDemo();
        stdinDemoIfRequested(args);

        if (Arrays.asList(args).contains("--exit")) {
            // System.exit(int) terminates the JVM with a status code.
            // 0 usually means success; non-zero indicates an error to the OS.
            header("System.exit(int)");
            System.out.println("Exiting the JVM with status 0...");
            System.exit(0); // Comment this out if you don't want the program to terminate here
        }

        header("Done");
        System.out.println("All demos completed without calling System.exit().");
    }

    // --- Helpers & demos ---

    private static void header(String title) {
        // Small helper to keep output sections easy to scan.
        System.out.println();
        System.out.println("=== " + title + " ===");
    }

    private static void printStreamsDemo() {
        header("System.out and System.err");
        // System.out is the standard output stream (for normal program output).
        System.out.println("Standard output via System.out.println");
        // printf supports formatting (numbers, strings, etc.).
        System.out.printf("Formatted number with printf: %d, hex: 0x%X%n", 42, 42);
        // System.err is the error stream (commonly used for warnings/errors).
        // Many terminals render it differently and it can be redirected separately.
        System.err.println("Standard error via System.err.println (often shows in red)");
    }

    private static void timeDemo() {
        header("System.currentTimeMillis() and System.nanoTime()");
        // currentTimeMillis: wall-clock time since Unix epoch (1970-01-01 UTC).
        // Use it for timestamps, not for measuring short durations.
        long epochMs = System.currentTimeMillis();
        // nanoTime: monotonic clock ideal for measuring elapsed time intervals.
        long startNs = System.nanoTime();
        // do a tiny bit of work
        long sum = 0;
        for (int i = 0; i < 1_0000; i++)
            sum += i;
        long elapsedNs = System.nanoTime() - startNs;
        System.out.println("Current epoch millis: " + epochMs);
        System.out.println("Work result: " + sum + ", elapsed ~" + elapsedNs + " ns");
    }

    private static void envAndPropertiesDemo() {
        header("System.getenv(...) and System.get/set/clearProperty(...)");
        // Environment variables are provided by the OS and are read-only in Java.
        // They’re good for configuration that comes from the environment.
        String path = System.getenv("PATH");
        System.out.println("Sample env var PATH (first 60 chars): "
                + (path == null ? "<not set>" : path.substring(0, Math.min(60, path.length())) + "..."));

        // System properties are JVM-level key/value pairs (Strings).
        // You can read built-in ones, add your own, or clear them.
        String javaVersion = System.getProperty("java.version");
        String osName = System.getProperty("os.name");
        System.out.println("java.version=" + javaVersion + ", os.name=" + osName);

        System.setProperty("demo.key", "demo-value");
        System.out.println("Set property demo.key -> " + System.getProperty("demo.key"));
        String removed = System.clearProperty("demo.key");
        System.out.println("Cleared demo.key, previous value was: " + removed);

        // You can inspect all properties, but avoid dumping them in prod logs.
        Properties props = System.getProperties();
        System.out.println("Total system properties: " + props.size());
    }

    private static void lineSeparatorDemo() {
        header("System.lineSeparator()");
        // Returns the platform-dependent line break.
        // Windows usually "\r\n" (length 2), Linux/macOS "\n" (length 1).
        String ls = System.lineSeparator();
        String multi = "first" + ls + "second";
        System.out.println("Joined with platform line separator, length=" + ls.length());
        System.out.println(multi);
    }

    private static void arrayCopyDemo() {
        header("System.arraycopy(...)");
        // Fast, native array copy. Arguments:
        // src, srcPos, dest, destPos, length
        int[] src = { 1, 2, 3, 4, 5 };
        int[] dst = new int[7];
        Arrays.fill(dst, -1);
        System.arraycopy(src, 1, dst, 2, 3); // copy [2,3,4] into dst starting at index 2
        System.out.println("src=" + Arrays.toString(src));
        System.out.println("dst=" + Arrays.toString(dst));
    }

    private static void identityHashDemo() {
        header("System.identityHashCode(Object)");
        // identityHashCode returns a hash based on object identity (like default
        // Object#hashCode),
        // ignoring any overridden equals/hashCode implementations.
        Object a = new Object();
        Object b = new Object();
        System.out.println("identityHash(a)=" + System.identityHashCode(a));
        System.out.println("identityHash(b)=" + System.identityHashCode(b));
        System.out.println("Note: identity hash is based on object identity, not equals/hashCode overrides.");
    }

    private static void loggerDemo() {
        header("System.getLogger(String)");
        // Available since Java 9. Returns a platform logger (no external deps).
        // It integrates with the JDK logging pipeline and respects JVM logging config.
        System.Logger logger = System.getLogger("demo");
        logger.log(System.Logger.Level.INFO, "Hello from System.getLogger");
        logger.log(System.Logger.Level.WARNING, "A sample warning");
    }

    private static void consoleDemo() {
        header("System.console()");
        // When running from many IDEs or CI, there is no attached console,
        // so System.console() often returns null. In a real terminal, it
        // can be used for password reading without echo, etc.
        if (System.console() == null) {
            System.out.println("No console is attached (common in IDEs/CI).");
        } else {
            System.out.println("Console is available (running in a real terminal).");
        }
    }

    private static void gcDemo() {
        header("System.gc()");
        // Requests (hints) the JVM to perform garbage collection.
        // The JVM is free to ignore the request; there’s no guarantee when/if it runs.
        System.out.println("Requesting garbage collection (hint to the JVM)...");
        System.gc();
        System.out.println("GC requested. There is no guaranteed immediate effect.");
    }

    private static void stdinDemoIfRequested(String[] args) {
        if (!Arrays.asList(args).contains("--read-stdin"))
            return;
        header("System.in (only when --read-stdin provided)");
        // Reading from System.in can block. We gate the demo behind a flag
        // to keep default runs non-blocking. Here we use Scanner for simplicity.
        System.out.println("Type a line and press Enter (or pipe input). Ctrl+D/Ctrl+Z to end.");
        try (Scanner sc = new Scanner(System.in)) {
            if (sc.hasNextLine()) {
                String line = sc.nextLine();
                System.out.println("You typed: " + line);
            } else {
                System.out.println("No input available on System.in.");
            }
        }
    }
}
