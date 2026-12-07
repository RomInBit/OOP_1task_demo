package ru.vsu.cs.oop26.g41.prazdnichnyj_r_m.pretty_print_for_xml_demo;

import ru.vsu.cs.oop26.g41.prazdnichnyj_r_m.pretty_print_for_xml.SimpleXmlParser;
import ru.vsu.cs.oop26.g41.prazdnichnyj_r_m.pretty_print_for_xml.XmlElement;
import ru.vsu.cs.oop26.g41.prazdnichnyj_r_m.pretty_print_for_xml.XmlNode;
import ru.vsu.cs.oop26.g41.prazdnichnyj_r_m.pretty_print_for_xml.XmlText;

public class Main {
    public static void main(String[] args) {
        // 1. Парсинг неформатированного XML и pretty print
        String uglyXml = "<catalog shop=\"Main\"><book id=\"1\" genre=\"fantasy\">"
                + "<title>   Java Programming   </title><price>49.99</price><br/></book>"
                + "<book id=\"2\"><title>Clean Code</title><price>39.99</price></book></catalog>";

        System.out.println("=== 1. Исходный XML ===");
        System.out.println(uglyXml);

        XmlElement root = SimpleXmlParser.parse(uglyXml);

        StringBuilder formatted = new StringBuilder();
        if (root != null) {
            root.format(0, formatted);
        }

        System.out.println("\n=== 2. Отформатированный XML ===");
        System.out.print(formatted);

        // 2. Проверка доступа к данным через геттеры
        if (root != null) {
            System.out.println("\n=== 3. Информация о корневом теге ===");
            System.out.println("Корневой тег: " + root.getName());
            System.out.println("Атрибуты: " + root.getAttributes());
            System.out.println("Количество дочерних узлов: " + root.getChildren().size());

            for (XmlNode child : root.getChildren()) {
                if (child instanceof XmlElement) {
                    XmlElement book = (XmlElement) child;
                    System.out.println(" - Дочерний тег: <" + book.getName() + ">, атрибуты: " + book.getAttributes());
                }
            }
        }

        // 3. Ручное построение XML-дерева средствами библиотеки и форматирование
        XmlElement manualRoot = new XmlElement("library");
        manualRoot.addAttribute("city", "Voronezh");

        XmlElement section = new XmlElement("section");
        section.addAttribute("name", "OOP");

        XmlElement note = new XmlElement("note");
        note.addChild(new XmlText("Создано программно через API библиотеки"));

        section.addChild(note);
        manualRoot.addChild(section);

        StringBuilder manualFormatted = new StringBuilder();
        manualRoot.format(0, manualFormatted);

        System.out.println("\n=== 4. XML, собранный вручную и отформатированный ===");
        System.out.print(manualFormatted);
    }
}