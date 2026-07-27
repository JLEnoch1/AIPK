package defpackage;

import freemarker.template.Version;

/* JADX INFO: loaded from: classes5.dex */
public final class pj4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final boolean f25258a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final kj4 f25259b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final boolean f25260c;
    public static final mj4 d;

    /* JADX WARN: Code restructure failed: missing block: B:62:0x0080, code lost:
    
        r3 = false;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0026  */
    static {
        Version version;
        boolean z;
        kj4 kj4Var;
        mj4 mj4Var = null;
        String strC = rd3.c("java.version", null);
        boolean z2 = true;
        if (strC != null) {
            try {
                version = new Version(strC);
            } catch (Exception unused) {
            }
            if (version.getMajor() != 1 || version.getMinor() < 6) {
                if (version.getMajor() <= 1) {
                    z = false;
                }
            }
            z = true;
        }
        if (strC == null) {
            try {
                Class.forName("java.util.ServiceLoader");
                z = true;
            } catch (Exception unused2) {
            }
        }
        f25258a = z;
        if (z) {
            try {
                kj4 kj4Var2 = lj4.f23935a;
                kj4Var = (kj4) lj4.class.getField("INSTANCE").get(null);
            } catch (Exception e) {
                try {
                    rz1.j("freemarker.runtime").g("Failed to access Java 6 functionality", e);
                } catch (Exception unused3) {
                }
                kj4Var = null;
            }
        } else {
            kj4Var = null;
        }
        f25259b = kj4Var;
        String strC2 = rd3.c("java.version", null);
        try {
        } catch (Exception unused4) {
            z2 = false;
        }
        if (strC2 != null) {
            Version version2 = new Version(strC2);
            if ((version2.getMajor() != 1 || version2.getMinor() < 8) && version2.getMajor() <= 1) {
                z2 = false;
            }
        } else {
            Class.forName("java.time.Instant");
        }
        f25260c = z2;
        if (z2) {
            try {
                mj4 mj4Var2 = oj4.f24855a;
                mj4Var = (mj4) oj4.class.getField("INSTANCE").get(null);
            } catch (Exception e2) {
                try {
                    rz1.j("freemarker.runtime").g("Failed to access Java 8 functionality", e2);
                } catch (Exception unused5) {
                }
            }
        }
        d = mj4Var;
    }
}
