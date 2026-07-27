package freemarker.core;

/* JADX INFO: loaded from: classes5.dex */
public class UnparsableValueException extends TemplateValueFormatException {
    public UnparsableValueException(String str, Throwable th) {
        super(str, th);
    }

    public UnparsableValueException(String str) {
        this(str, null);
    }
}
