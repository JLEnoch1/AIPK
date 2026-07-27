package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public final class qu1 {
    public static final void a(int i) {
        if (i >= 1) {
            return;
        }
        throw new IllegalArgumentException(("Expected positive parallelism level, but got " + i).toString());
    }
}
