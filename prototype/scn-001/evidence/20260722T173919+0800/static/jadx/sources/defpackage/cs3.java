package defpackage;

/* JADX INFO: loaded from: classes5.dex */
final /* synthetic */ class cs3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f19924a = Runtime.getRuntime().availableProcessors();

    public static final int a() {
        return f19924a;
    }

    public static final String b(String str) {
        try {
            return System.getProperty(str);
        } catch (SecurityException unused) {
            return null;
        }
    }
}
