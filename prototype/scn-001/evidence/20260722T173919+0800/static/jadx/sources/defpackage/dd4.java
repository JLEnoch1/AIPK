package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public class dd4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static cd4 f20101a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f20102b = false;

    static {
        try {
            f20101a = (cd4) Class.forName("com.facebook.imagepipeline.nativecode.WebpTranscoderImpl").newInstance();
            f20102b = true;
        } catch (Throwable unused) {
            f20102b = false;
        }
    }

    public static cd4 a() {
        return f20101a;
    }
}
