package ms.bz.bd.c.Pgl;

import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import java.lang.reflect.Method;
import ms.bz.bd.c.Pgl.pbly;

/* JADX INFO: loaded from: classes5.dex */
public final class w0 {

    final class pblb extends pbly.pgla {
        pblb() {
        }

        @Override // ms.bz.bd.c.Pgl.pbly.pgla
        public final Object b(long j, String str, Object obj) throws Throwable {
            a1.b(pblv.a().c());
            return null;
        }
    }

    final class pblc extends pbly.pgla {
        pblc() {
        }

        @Override // ms.bz.bd.c.Pgl.pbly.pgla
        public final Object b(long j, String str, Object obj) throws Throwable {
            return a1.b(pblv.a().c()).a();
        }
    }

    final class pbld extends pbly.pgla {
        pbld() {
        }

        @Override // ms.bz.bd.c.Pgl.pbly.pgla
        public final Object b(long j, String str, Object obj) throws Throwable {
            return j1.b(pblv.a().c());
        }
    }

    final class pble extends pbly.pgla {
        pble() {
        }

        @Override // ms.bz.bd.c.Pgl.pbly.pgla
        public final Object b(long j, String str, Object obj) throws Throwable {
            return i1.a(pblv.a().c());
        }
    }

    final class pblf extends pbly.pgla {
        pblf() {
        }

        @Override // ms.bz.bd.c.Pgl.pbly.pgla
        public final Object b(long j, String str, Object obj) throws Throwable {
            return "np";
        }
    }

    final class pblg extends pbly.pgla {
        pblg() {
        }

        @Override // ms.bz.bd.c.Pgl.pbly.pgla
        public final Object b(long j, String str, Object obj) throws Throwable {
            return "np";
        }
    }

    final class pblh extends pbly.pgla {
        pblh() {
        }

        @Override // ms.bz.bd.c.Pgl.pbly.pgla
        public final Object b(long j, String str, Object obj) throws Throwable {
            return h1.a(pblv.a().c());
        }
    }

    final class pbli extends pbly.pgla {
        pbli() {
        }

        @Override // ms.bz.bd.c.Pgl.pbly.pgla
        public final Object b(long j, String str, Object obj) throws Throwable {
            return h1.b(pblv.a().c());
        }
    }

    final class pblj extends pbly.pgla {
        pblj() {
        }

        @Override // ms.bz.bd.c.Pgl.pbly.pgla
        public final Object b(long j, String str, Object obj) throws Throwable {
            return ms.bz.bd.c.Pgl.pblh.b();
        }
    }

    final class pblk extends pbly.pgla {
        pblk() {
        }

        @Override // ms.bz.bd.c.Pgl.pbly.pgla
        public final Object b(long j, String str, Object obj) throws Throwable {
            return k1.a(pblv.a().c());
        }
    }

    final class pbll extends pbly.pgla {
        pbll() {
        }

        @Override // ms.bz.bd.c.Pgl.pbly.pgla
        public final Object b(long j, String str, Object obj) throws Throwable {
            String str2;
            String str3;
            StringBuilder sb;
            String strTrim = "0";
            String strTrim2 = "null";
            try {
                WifiInfo connectionInfo = ((WifiManager) pblv.a().c().getSystemService("wifi")).getConnectionInfo();
                Class<?> cls = connectionInfo.getClass();
                Method declaredMethod = cls.getDeclaredMethod(new String(pbla.a("6765744253534944")), new Class[0]);
                declaredMethod.setAccessible(true);
                str2 = (String) declaredMethod.invoke(connectionInfo, new Object[0]);
                try {
                    Method declaredMethod2 = cls.getDeclaredMethod(new String(pbla.a("67657453534944")), new Class[0]);
                    declaredMethod2.setAccessible(true);
                    str3 = (String) declaredMethod2.invoke(connectionInfo, new Object[0]);
                    try {
                        Method declaredMethod3 = cls.getDeclaredMethod(new String(pbla.a("676574497041646472657373")), new Class[0]);
                        declaredMethod3.setAccessible(true);
                        String string = Integer.toString(((Integer) declaredMethod3.invoke(connectionInfo, new Object[0])).intValue());
                        String strA = q1.a(str3);
                        String strA2 = q1.a(str2);
                        String strA3 = q1.a(string);
                        sb = new StringBuilder();
                        sb.append((strA2 == null || strA2.length() <= 0) ? "null" : strA2.trim());
                        sb.append("[<!>]");
                        if (strA != null && strA.length() > 0) {
                            strTrim2 = strA.trim();
                        }
                        sb.append(strTrim2);
                        sb.append("[<!>]");
                        if (strA3 != null && strA3.length() > 0) {
                            strTrim = strA3.trim();
                        }
                    } catch (Throwable unused) {
                        String strA4 = q1.a(str3);
                        String strA5 = q1.a(str2);
                        String strA6 = q1.a(null);
                        sb = new StringBuilder();
                        sb.append((strA5 == null || strA5.length() <= 0) ? "null" : strA5.trim());
                        sb.append("[<!>]");
                        if (strA4 != null && strA4.length() > 0) {
                            strTrim2 = strA4.trim();
                        }
                        sb.append(strTrim2);
                        sb.append("[<!>]");
                        if (strA6 != null && strA6.length() > 0) {
                            strTrim = strA6.trim();
                        }
                    }
                } catch (Throwable unused2) {
                    str3 = null;
                }
            } catch (Throwable unused3) {
                str2 = null;
                str3 = null;
            }
            sb.append(strTrim);
            sb.append("[<!>]");
            return sb.toString().trim();
        }
    }

    final class pblm extends pbly.pgla {
        pblm() {
        }

        @Override // ms.bz.bd.c.Pgl.pbly.pgla
        public final Object b(long j, String str, Object obj) throws Throwable {
            return j1.a(pblv.a().c());
        }
    }

    final class pgla extends pbly.pgla {
        pgla() {
        }

        @Override // ms.bz.bd.c.Pgl.pbly.pgla
        public final Object b(long j, String str, Object obj) throws Throwable {
            return null;
        }
    }

    public static void a() {
        pbly.b(268435457, new pble());
        pbly.b(268435458, new pblf());
        pbly.b(268435459, new pblg());
        pbly.b(268435460, new pblh());
        pbly.b(268435461, new pbli());
        pbly.b(268435462, new pblj());
        pbly.b(268435463, new pblk());
        pbly.b(268435464, new pbll());
        pbly.b(268435465, new pblm());
        pbly.b(268435466, new pgla());
        pbly.b(268435467, new pblb());
        pbly.b(268435468, new pblc());
        pbly.b(268435469, new pbld());
    }
}
