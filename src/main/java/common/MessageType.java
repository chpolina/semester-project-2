package common;

public enum MessageType {
    // от клиента серверу
    JOIN,
    READY,
    START_GAME,
    ROLL,
    CHOOSE_TARGET,
    USE_CARD,
    REMATCH,

    // от сервера клиенту
    WELCOME,
    LOBBY_STATE,
    GAME_STARTED,
    TARGET_REQUIRED,
    TURN_RESULT,
    CARD_RESULT,
    TURN_SKIPPED,
    GAME_OVER,
    PLAYER_LEFT,
    ERROR
}
