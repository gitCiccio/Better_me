package com.betterme.backend.enumeration;


public enum LogEvent {
    // Task events
    TASK_CREATED(Category.TASK, "Task {} creato con successo"),
    TASK_NOT_FOUND(Category.TASK, "Task {} non trovato"),
    
    // Check-in events
    CHECKIN_NOT_FOUND(Category.CHECKIN, "Check-in {} non trovato"),
    CHECKIN_CREATED(Category.CHECKIN, "Check-in {} registrato"),
    
    // Label events
    LABEL_NOT_FOUND(Category.LABEL, "Etichetta {} non trovata"),
    LABEL_ASSIGNED(Category.LABEL, "Etichetta {} assegnata al task {}"),

    // Exception events
    REQUEST_REJECTED(Category.HTTP, "Richiesta rifiutata | status={} | tipo={} | path={}"),
    SERVER_ERROR(Category.HTTP, "Errore lato server | status={} | tipo={} | path={}");
    
    public enum Category {
        TASK,
        CHECKIN,
        LABEL,
        HTTP
    }

    private final Category category;
    private final String messageTemplate;

    LogEvent(Category category, String messageTemplate) {
        this.category = category;
        this.messageTemplate = messageTemplate;
    }

    public String format() {
        return "[" + category + "][" + name() + "] " + messageTemplate;
    }
}
