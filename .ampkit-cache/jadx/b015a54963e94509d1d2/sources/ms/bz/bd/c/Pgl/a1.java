package ms.bz.bd.c.Pgl;

import android.content.Context;
import android.os.Build;
import ms.bz.bd.c.Pgl.pblk;

/* JADX INFO: loaded from: classes5.dex */
public final class a1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile boolean f24312c = true;
    public static String d;
    private static volatile a1 e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private pblk f24313a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f24314b = null;

    final class pgla implements pblk.pblb {
        pgla() {
        }

        @Override // ms.bz.bd.c.Pgl.pblk.pblb
        public final void j(String str) {
            a1.this.f24314b = str;
        }
    }

    private a1(Context context) {
        try {
            this.f24313a = new pblk(new pgla());
            if (!f24312c || Build.VERSION.SDK_INT > 32) {
                return;
            }
            this.f24313a.c(context);
        } catch (Throwable unused) {
            com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "b802bc", new byte[]{124, 47, 64});
        }
    }

    public static a1 b(Context context) {
        if (e == null) {
            synchronized (a1.class) {
                if (e == null) {
                    e = new a1(context);
                }
            }
        }
        return e;
    }

    public final String a() {
        String str = d;
        return str != null ? str : this.f24314b;
    }
}
