package ms.bz.bd.c.Pgl;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.bytedance.sdk.component.oq.r.cw;
import com.facebook.stetho.dumpapp.Framer;
import com.umeng.analytics.pro.ei;

/* JADX INFO: loaded from: classes5.dex */
public final class pblk {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final pblb f24358a;

    public interface pblb {
        void j(String str);
    }

    final class pgla implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f24359a;

        pgla(Context context) {
            this.f24359a = context;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                if (((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "b94f7c", new byte[]{82, 8, 114, Framer.ENTER_FRAME_PREFIX})).equals(pblk.b(pblk.this).toUpperCase())) {
                    new ms.bz.bd.c.Pgl.pgla(this.f24359a).a(pblk.this.f24358a);
                    return;
                }
                if (((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "1b423b", new byte[]{8, 85, 102, 113, 41, 92})).equals(pblk.b(pblk.this).toUpperCase())) {
                    new pblo(this.f24359a).a(pblk.this.f24358a);
                    return;
                }
                if (((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "ceb2eb", new byte[]{93, 87, Framer.ENTER_FRAME_PREFIX, 105})).equals(pblk.b(pblk.this).toUpperCase()) || ((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "652279", new byte[]{8, 25, 100, 118, 36, 27, 6})).equals(pblk.b(pblk.this).toUpperCase())) {
                    b1 b1Var = new b1(this.f24359a);
                    b1Var.c(pblk.this.f24358a);
                    return;
                }
                if (((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "e50fbb", new byte[]{78, 3, 102})).equals(pblk.b(pblk.this).toUpperCase()) || ((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "8661bd", new byte[]{ei.m, 17, 119, 119, 112, 86, 20, 36})).equals(pblk.b(pblk.this).toUpperCase())) {
                    return;
                }
                pblk.this.getClass();
                if (pblk.d() || ((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "fa8dcf", new byte[]{68, 80, 126, 57})).equals(pblk.b(pblk.this).toUpperCase())) {
                    return;
                }
                pblk.this.getClass();
                if (pblk.g() || ((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "22b542", new byte[]{16, 17, 60, 114, 62, 11, 22})).equals(pblk.b(pblk.this).toUpperCase())) {
                    return;
                }
                if (((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "f871ad", new byte[]{91, 31, 106, 106, 104, 92})).equals(pblk.b(pblk.this).toUpperCase()) || ((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "601731", new byte[]{10, 29, 118, 108, 32, 9, 7, 48})).equals(pblk.b(pblk.this).toUpperCase())) {
                    pbls pblsVar = new pbls(this.f24359a);
                    pblsVar.a(pblk.this.f24358a);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public pblk(pblb pblbVar) {
        this.f24358a = pblbVar;
    }

    private static String a(String str) {
        if (str == null) {
            return null;
        }
        try {
            Class<?> cls = Class.forName((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "efe468", new byte[]{117, 106, 18, 82, 6, 38, 98, 9, 59, 119, 58, 87, ei.m, 83, 29, 42, 107, 119, 38, 107, 100, 97, 4, 84, 0, 42, 117}));
            return (String) cls.getMethod((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "051d61", new byte[]{38, Framer.STDERR_FRAME_PREFIX, 86}), String.class, String.class).invoke(cls, str, (String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "dc923d", new byte[]{96, 111, 65, 72, 3, 100, 105}));
        } catch (Exception unused) {
            return null;
        }
    }

    static String b(pblk pblkVar) {
        pblkVar.getClass();
        return Build.MANUFACTURER.toUpperCase();
    }

    public static boolean d() {
        String strA = a((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "945b58", new byte[]{58, 57, 8, 20, 31, 38, 54, 17, 42, 52, 58, 51, 67, 27, ei.m, 97, 54, 20, 102, 55, 36}));
        return !TextUtils.isEmpty(strA) && strA.equalsIgnoreCase((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "fb5fb1", new byte[]{81, 82, 99, 55, 112, 3, 74, 112}));
    }

    private void f(Context context) {
        new cw(new pgla(context), "bd/c/Pgl/pblk").start();
    }

    public static boolean g() {
        String strA = a((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "d7a200", new byte[]{103, 58, 92, 85, 28, Framer.STDERR_FRAME_PREFIX, 110, 88, 32, 112, 122, Framer.STDOUT_FRAME_PREFIX, 7, 69, 27}));
        return (TextUtils.isEmpty(strA) || strA.equalsIgnoreCase((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "338385", new byte[]{55, 63, 64, 73, 8, 53, 62}))) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x023e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c(android.content.Context r13) {
        /*
            Method dump skipped, instruction units count: 698
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ms.bz.bd.c.Pgl.pblk.c(android.content.Context):void");
    }
}
