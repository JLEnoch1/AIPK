package freemarker.core;

/* JADX INFO: loaded from: classes5.dex */
public class UnregisteredOutputFormatException extends Exception {
    public UnregisteredOutputFormatException(String str) {
        this(str, null);
    }

    public UnregisteredOutputFormatException(String str, Throwable th) {
        super(str, th);
    }
}
