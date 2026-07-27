package freemarker.core;

/* JADX INFO: loaded from: classes5.dex */
public final class InvalidFormatParametersException extends InvalidFormatStringException {
    public InvalidFormatParametersException(String str, Throwable th) {
        super(str, th);
    }

    public InvalidFormatParametersException(String str) {
        this(str, null);
    }
}
