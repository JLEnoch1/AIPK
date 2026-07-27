package ms.bz.bd.c.Pgl;

import android.util.SparseArray;
import com.facebook.stetho.dumpapp.Framer;
import com.umeng.analytics.pro.ei;

/* JADX INFO: loaded from: classes5.dex */
public final class pbly {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final SparseArray<pgla> f24382a = new SparseArray<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f24383b = 0;

    public static abstract class pgla {
        public Object a(int i, int i2, long j, String str, Object obj) throws Throwable {
            return b(j, str, obj);
        }

        protected Object b(long j, String str, Object obj) throws Throwable {
            return null;
        }
    }

    public static Object a(int i, int i2, long j, String str, Object obj) {
        pgla pglaVar = f24382a.get(i);
        if (pglaVar == null) {
            throw new RuntimeException(String.format((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "c7cf03", new byte[]{125, 37, 80, 17, 0, 32, 101, 86, 119, Framer.STDERR_FRAME_PREFIX, Framer.STDERR_FRAME_PREFIX, 60, 3, 82, 6, 42, 118, 23, 62, 63, 118}), Integer.valueOf(i)));
        }
        try {
            return pglaVar.a(i, i2, j, str, obj);
        } catch (Throwable th) {
            throw new RuntimeException(th);
        }
    }

    public static void b(int i, pgla pglaVar) {
        SparseArray<pgla> sparseArray = f24382a;
        pgla pglaVar2 = sparseArray.get(i);
        if (pglaVar2 != null) {
            throw new RuntimeException(String.format((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "f3c10f", new byte[]{Framer.STDERR_FRAME_PREFIX, 34, 80, 77, ei.l, 117, 37, 16, 55, 100, 121, 113, 2, 64, 8, Framer.EXIT_FRAME_PREFIX, 118, 6, 55, 115, 57}), pglaVar2.toString()));
        }
        sparseArray.put(i, pglaVar);
    }
}
