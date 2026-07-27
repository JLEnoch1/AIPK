package freemarker.core;

/* JADX INFO: loaded from: classes5.dex */
public class ParsingNotSupportedException extends TemplateValueFormatException {
    public ParsingNotSupportedException(String str, Throwable th) {
        super(str, th);
    }

    public ParsingNotSupportedException(String str) {
        this(str, null);
    }
}
