package nz.ac.massey.cs.rss.runner;

import nz.ac.massey.cs.sdc.parsers.*;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBElement;
import javax.xml.bind.Unmarshaller;
import java.io.File;

public class RssReader {
    public static void main(String[] args) {
        try {
            File xmlFile = new File("media-technology.xml");

            JAXBContext context = JAXBContext.newInstance(Rss.class);
            Unmarshaller unmarshaller = context.createUnmarshaller();

            Rss rss = (Rss) unmarshaller.unmarshal(xmlFile);
            RssChannel channel = rss.getChannel();

            for (Object itemObj : channel.getItem()) {
                RssItem item = (RssItem) itemObj;

                String title = null;
                String description = null;
                String link = null;

                for (Object content : item.getTitleOrDescriptionOrLink()) {
                    JAXBElement<?> element = (JAXBElement<?>) content;
                    String localPart = element.getName().getLocalPart();
                    String value = element.getValue().toString();

                    switch (localPart) {
                        case "title":
                            title = value;
                            break;
                        case "description":
                            description = value;
                            break;
                        case "link":
                            link = value;
                            break;
                    }
                }

                System.out.println("title: " + title);
                System.out.println("description: " + description);
                System.out.println("link: " + link);
                System.out.println();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}