package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public final class ig0 extends lc3 {
    public static final ig0 g = new ig0();

    private ig0() {
        super(ws3.f27544b, ws3.f27545c, ws3.d, "DefaultDispatcher");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public String toString() {
        return "Dispatchers.Default";
    }
}
