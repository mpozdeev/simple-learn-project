package org.example.core;

import org.example.annotations.MyConfiguration;

import java.io.File;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

public class MyComponentScanner {

    public static List<Class<?>> scanForConfigurationClasses(String packageForScan) {
        List<Class<?>> configClasses = new ArrayList<>();

        try {
            List<String> classNames = findClassesInPackage(packageForScan);

            for (String className : classNames) {
                Class<?> clazz = Class.forName(className);
                if (clazz.isAnnotationPresent(MyConfiguration.class)) {
                    configClasses.add(clazz);
                    System.out.println("Found class marked @MyConfiguration: " + className);
                }
            }
        } catch (Exception e) {
            throw new RuntimeException("Error scanning package: " + packageForScan, e);
        }
        return configClasses;
    }

    private static List<String> findClassesInPackage(String packageName) {
        List<String> classNames = new ArrayList<>();

        String packagePath = packageName.replace('.', '/');

        try {
            URL packageUrl = Thread.currentThread()
                    .getContextClassLoader()
                    .getResource(packagePath);

            if (packageUrl == null) {
                System.err.println("Package not found: " + packageName);
                return classNames;
            }

            if (packageUrl.getProtocol().equals("file")) {
                File directory = new File(packageUrl.getPath());
                if (directory.exists() && directory.isDirectory()) {
                    findClassesInDirectory(directory, packageName, classNames);
                }
            }
        } catch (Exception e) {
            System.err.println("Error scanning package: " + e.getMessage());
        }
        return classNames;
    }

    private static void findClassesInDirectory(File directory, String packageName, List<String> classNames) {
        File[] files = directory.listFiles((dir, name) -> name.endsWith(".class"));

        if (files != null) {
            for (File file : files) {
                String className = packageName + "." + file.getName().replace(".class", "");
                classNames.add(className);
            }
        }
    }

}
