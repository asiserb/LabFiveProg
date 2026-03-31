package io;


import model.Color;
import model.Coordinates;
import model.Dragon;
import model.DragonCharacter;
import model.DragonHead;
import model.DragonType;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.LinkedList;

/**
 * Утилитный класс для чтения и записи коллекции драконов в XML-формате.
 * Чтение выполняется через {@link BufferedReader}, запись — через {@link FileWriter}.
 */
public class XmlParser {

    /**
     * Читает коллекцию драконов из XML-файла.
     * Использует {@link BufferedReader} для построчного чтения файла.
     *
     * @param filePath путь к XML-файлу
     * @return коллекция {@link LinkedList} объектов {@link Dragon}
     * @throws IOException если файл не найден, нет прав доступа или файл повреждён
     */
    public static LinkedList<Dragon> readFromFile(String filePath) throws IOException {
        LinkedList<Dragon> result = new LinkedList<>();
        StringBuilder sb = new StringBuilder();

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                sb.append(line.trim());
            }
        }

        String content = sb.toString();
        int pos = 0;

        while (true) {
            int start = content.indexOf("<dragon>", pos);
            if (start == -1) break;
            int end = content.indexOf("</dragon>", start);
            if (end == -1) break;

            String dragonXml = content.substring(start + "<dragon>".length(), end);
            Dragon dragon = parseDragon(dragonXml);
            if (dragon != null) {
                result.add(dragon);
            }
            pos = end + "</dragon>".length();
        }

        return result;
    }

    /**
     * Разбирает одного дракона из фрагмента XML.
     *
     * @param xml строка XML, содержащая поля одного дракона
     * @return объект {@link Dragon} или {@code null} при ошибке разбора
     */
    private static Dragon parseDragon(String xml) {
        try {
            Long id = Long.parseLong(requireTag(xml, "id"));
            String name = requireTag(xml, "name");

            String coordXml = requireTag(xml, "coordinates");
            Float x = Float.parseFloat(requireTag(coordXml, "x"));
            long y = Long.parseLong(requireTag(coordXml, "y"));
            Coordinates coordinates = new Coordinates(x, y);

            LocalDateTime creationDate = LocalDateTime.parse(requireTag(xml, "creationDate"));
            long age = Long.parseLong(requireTag(xml, "age"));
            Color color = Color.valueOf(requireTag(xml, "color"));

            String typeStr = getTagValue(xml, "type");
            DragonType type = (typeStr == null || typeStr.isEmpty()) ? null : DragonType.valueOf(typeStr);

            DragonCharacter character = DragonCharacter.valueOf(requireTag(xml, "character"));

            DragonHead head = null;
            String headXml = getTagValue(xml, "head");
            if (headXml != null && !headXml.isEmpty()) {
                String toothStr = getTagValue(headXml, "toothCount");
                if (toothStr != null && !toothStr.isEmpty()) {
                    head = new DragonHead(Double.parseDouble(toothStr));
                }
            }

            return new Dragon(id, name, coordinates, creationDate, age, color, type, character, head);
        } catch (Exception e) {
            System.err.println("Ошибка при разборе элемента dragon из XML: " + e.getMessage());
            return null;
        }
    }

    /**
     * Извлекает значение указанного тега из XML-строки.
     * Возвращает {@code null} если тег не найден.
     *
     * @param xml  XML-строка для поиска
     * @param tag  имя тега
     * @return содержимое тега или {@code null}
     */
    private static String getTagValue(String xml, String tag) {
        String open = "<" + tag + ">";
        String close = "</" + tag + ">";
        int start = xml.indexOf(open);
        if (start == -1) return null;
        start += open.length();
        int end = xml.indexOf(close, start);
        if (end == -1) return null;
        return xml.substring(start, end).trim();
    }

    /**
     * Извлекает значение обязательного тега. Бросает исключение если тег не найден.
     *
     * @param xml  XML-строка
     * @param tag  имя тега
     * @return содержимое тега
     * @throws IllegalArgumentException если тег отсутствует
     */
    private static String requireTag(String xml, String tag) {
        String val = getTagValue(xml, tag);
        if (val == null) {
            throw new IllegalArgumentException("Обязательный тег <" + tag + "> не найден");
        }
        return val;
    }

    /**
     * Записывает коллекцию драконов в XML-файл.
     * Использует {@link FileWriter} для записи.
     *
     * @param filePath путь к файлу для записи
     * @param dragons  коллекция драконов
     * @throws IOException если нет прав на запись или произошла ошибка ввода/вывода
     */
    public static void writeToFile(String filePath, LinkedList<Dragon> dragons) throws IOException {
        try (FileWriter writer = new FileWriter(filePath)) {
            writer.write("<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n");
            writer.write("<dragons>\n");
            for (Dragon dragon : dragons) {
                writer.write(dragonToXml(dragon));
            }
            writer.write("</dragons>\n");
        }
    }

    /**
     * Конвертирует объект {@link Dragon} в XML-строку.
     *
     * @param dragon дракон для сериализации
     * @return строка XML-представления дракона
     */
    private static String dragonToXml(Dragon dragon) {
        StringBuilder sb = new StringBuilder();
        sb.append("    <dragon>\n");
        sb.append("        <id>").append(dragon.getId()).append("</id>\n");
        sb.append("        <name>").append(escapeXml(dragon.getName())).append("</name>\n");
        sb.append("        <coordinates>\n");
        sb.append("            <x>").append(dragon.getCoordinates().getX()).append("</x>\n");
        sb.append("            <y>").append(dragon.getCoordinates().getY()).append("</y>\n");
        sb.append("        </coordinates>\n");
        sb.append("        <creationDate>").append(dragon.getCreationDate()).append("</creationDate>\n");
        sb.append("        <age>").append(dragon.getAge()).append("</age>\n");
        sb.append("        <color>").append(dragon.getColor()).append("</color>\n");
        sb.append("        <type>").append(dragon.getType() != null ? dragon.getType() : "").append("</type>\n");
        sb.append("        <character>").append(dragon.getCharacter()).append("</character>\n");
        sb.append("        <head>");
        if (dragon.getHead() != null) {
            sb.append("\n");
            sb.append("            <toothCount>").append(dragon.getHead().getToothCount()).append("</toothCount>\n");
            sb.append("        </head>\n");
        } else {
            sb.append("</head>\n");
        }
        sb.append("    </dragon>\n");
        return sb.toString();
    }

    /**
     * Экранирует специальные символы XML в строке.
     *
     * @param str входная строка
     * @return строка с экранированными символами
     */
    private static String escapeXml(String str) {
        if (str == null) return "";
        return str.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&apos;");
    }
}
