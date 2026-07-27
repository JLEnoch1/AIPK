package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public class wr3 implements rx {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final wr3 f27539a = new wr3();

    private wr3() {
    }

    public static wr3 a() {
        return f27539a;
    }

    @Override // defpackage.rx
    public long now() {
        return System.currentTimeMillis();
    }
}
