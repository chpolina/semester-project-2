package common;

import lombok.Getter;

@Getter
public class Message {

    private final MessageType type;
    private final String[] fields;

    public Message(MessageType type, String... fields) {
        this.type = type;
        this.fields = fields;
    }
}