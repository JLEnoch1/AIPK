package ms.bz.bd.c.Pgl;

import android.content.Context;
import com.facebook.stetho.dumpapp.Framer;
import com.umeng.analytics.pro.ei;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes5.dex */
public final class v1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f24392a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Class f24393b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object f24394c;
    private Method d;

    public v1(Context context) {
        int i;
        this.f24392a = context;
        try {
            i = 1;
            try {
                Class<?> cls = Class.forName((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "51c5bf", new byte[]{39, 60, 29, ei.m, 92, 127, Framer.STDERR_FRAME_PREFIX, 2, 61, 108, 32, 125, 25, 69, 19, Framer.EXIT_FRAME_PREFIX, 59, 0, 62, 43, ei.k, 55, 32, 83, 82, 103, 63, 20, 55, 119, ei.k, 62, 0, 77}));
                this.f24393b = cls;
                this.f24394c = cls.newInstance();
            } catch (Exception unused) {
            }
        } catch (Exception unused2) {
            i = 1;
        }
        try {
            Class cls2 = this.f24393b;
            byte[] bArr = new byte[7];
            bArr[0] = 35;
            bArr[i] = Framer.STDERR_FRAME_PREFIX;
            bArr[2] = 86;
            bArr[3] = 62;
            bArr[4] = Framer.EXIT_FRAME_PREFIX;
            bArr[5] = 91;
            bArr[6] = 18;
            String str = (String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "551efe", bArr);
            Class<?>[] clsArr = new Class[i];
            clsArr[0] = Context.class;
            this.d = cls2.getMethod(str, clsArr);
        } catch (Exception unused3) {
        }
    }

    public final String a() {
        Context context = this.f24392a;
        Method method = this.d;
        Object obj = this.f24394c;
        if (obj != null && method != null) {
            try {
                return (String) method.invoke(obj, context);
            } catch (Exception unused) {
            }
        }
        return null;
    }
}
