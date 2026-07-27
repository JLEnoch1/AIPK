package creativemaybeno.wakelock;

/* JADX INFO: loaded from: classes5.dex */
public final class NoActivityException extends Exception {
    public NoActivityException() {
        super("wakelock requires a foreground activity");
    }
}
