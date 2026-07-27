package freemarker.core;

/* JADX INFO: loaded from: classes5.dex */
public abstract class InvalidFormatStringException extends TemplateValueFormatException {
    public InvalidFormatStringException(String str, Throwable th) {
        super(str, th);
    }

    public InvalidFormatStringException(String str) {
        this(str, null);
    }
}
