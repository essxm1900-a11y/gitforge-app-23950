package com.daily.athkar;

public class Record {
    public final String id;
    public final String title;
    public final double value;
    public final String date;
    public boolean done;

    public Record(String id, String title, double value, String date) {
        this(id, title, value, date, false);
    }

    public Record(String id, String title, double value, String date, boolean done) {
        this.id = id;
        this.title = title;
        this.value = value;
        this.date = date;
        this.done = done;
    }

    public String serialize() {
        return id + "|" + title.replace("|", " ") + "|" + value + "|" + date + "|" + (done ? "1" : "0");
    }

    public static Record parse(String line) {
        String[] parts = line.split("\\|");
        if (parts.length < 4) return null;
        try {
            boolean isDone = parts.length > 4 && "1".equals(parts[4]);
            return new Record(parts[0], parts[1], Double.parseDouble(parts[2]), parts[3], isDone);
        } catch (NumberFormatException error) {
            return null;
        }
    }
}
