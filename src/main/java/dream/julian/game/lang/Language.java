package dream.julian.game.lang;

public enum Language {
    en_US("en_US"),

    private String language;
    private Language(String language) {
        this.language = language;
    }

    public String getLanguage() {
        return language;
    }
}
