package common;

import java.util.Arrays;

public class Protocol {

    public static String messageToString(Message message) {
        StringBuilder result = new StringBuilder(message.getType().name());
        for (String field : message.getFields()) {
            result.append("|").append(field);
        }
        return result.toString();
    }

    public static Message stringToMessage(String line) {
        String[] parts = line.split("\\|", -1);
        MessageType type = MessageType.valueOf(parts[0]);
        String[] fields = Arrays.copyOfRange(parts, 1, parts.length);
        return new Message(type, fields);
    }
}