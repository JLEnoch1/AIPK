package defpackage;

import anetwork.channel.util.RequestConstant;
import java.io.PrintStream;
import java.security.AccessControlException;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public abstract class rz1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String[] f26041a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static int f26042b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static sz1 f26043c;
    private static boolean d;
    private static String e;
    private static final Map f;

    static class a implements PrivilegedAction {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f26044a;

        a(String str) {
            this.f26044a = str;
        }

        @Override // java.security.PrivilegedAction
        public Object run() {
            return System.getProperty(this.f26044a, null);
        }
    }

    static {
        String[] strArr = {null, "JUL", "org.apache.log.Logger", "Avalon", "org.apache.log4j.Logger", "Log4j", "org.apache.commons.logging.Log", "CommonsLogging", "org.slf4j.Logger", "SLF4J"};
        f26041a = strArr;
        if (strArr.length / 2 != 5) {
            throw new AssertionError();
        }
        e = "";
        f = new HashMap();
    }

    private static sz1 a(int i) throws ClassNotFoundException {
        if (i != -1) {
            return b(i);
        }
        int i2 = 5;
        while (i2 >= -1) {
            if (o(i2)) {
                if (i2 == 3 && l()) {
                    i2 = 5;
                }
                try {
                    return b(i2);
                } catch (ClassNotFoundException unused) {
                    continue;
                } catch (Throwable th) {
                    t("Unexpected error when initializing logging for \"" + i(i2) + "\".", th);
                }
            }
            i2--;
        }
        v("Auto detecton couldn't set up any logger libraries; FreeMarker logging suppressed.");
        return new rj4();
    }

    private static sz1 b(int i) throws ClassNotFoundException {
        String strH = h(i);
        if (strH == null) {
            if (i == 1) {
                return new jj4();
            }
            if (i == 0) {
                return new rj4();
            }
            throw new RuntimeException("Bug");
        }
        Class.forName(strH);
        String strI = i(i);
        try {
            return (sz1) Class.forName("freemarker.log._" + strI + "LoggerFactory").newInstance();
        } catch (Exception e2) {
            throw new RuntimeException("Unexpected error when creating logger factory for \"" + strI + "\".", e2);
        }
    }

    private static void e(boolean z) {
        RuntimeException runtimeException;
        if (f26043c != null) {
            return;
        }
        synchronized (rz1.class) {
            if (f26043c != null) {
                return;
            }
            String strK = k("org.freemarker.loggerLibrary");
            int i = -1;
            boolean z2 = true;
            if (strK != null) {
                strK = strK.trim();
                int i2 = -1;
                boolean z3 = false;
                do {
                    if (strK.equalsIgnoreCase(i(i2))) {
                        z3 = true;
                    } else {
                        i2++;
                    }
                    if (i2 > 5) {
                        break;
                    }
                } while (!z3);
                if (!z3) {
                    v("Ignored invalid \"org.freemarker.loggerLibrary\" system property value: \"" + strK + "\"");
                    if (z) {
                        return;
                    }
                }
                if (z3) {
                    i = i2;
                }
            } else if (z) {
                return;
            }
            try {
                w(i);
                if (strK != null) {
                    d = true;
                }
            } finally {
                if (z2) {
                    try {
                    } catch (ClassNotFoundException e2) {
                    }
                }
            }
        }
    }

    private static String h(int i) {
        if (i == -1 || i == 0) {
            return null;
        }
        return f26041a[(i - 1) * 2];
    }

    private static String i(int i) {
        return i == -1 ? "auto" : i == 0 ? "none" : f26041a[((i - 1) * 2) + 1];
    }

    public static rz1 j(String str) {
        rz1 rz1VarA;
        if (e.length() != 0) {
            str = e + str;
        }
        Map map = f;
        synchronized (map) {
            rz1VarA = (rz1) map.get(str);
            if (rz1VarA == null) {
                e(false);
                rz1VarA = f26043c.a(str);
                map.put(str, rz1VarA);
            }
        }
        return rz1VarA;
    }

    private static String k(String str) {
        try {
            return (String) AccessController.doPrivileged(new a(str));
        } catch (AccessControlException unused) {
            v("Insufficient permissions to read system property \"" + str + "\".");
            return null;
        } catch (Throwable th) {
            t("Failed to read system property \"" + str + "\".", th);
            return null;
        }
    }

    private static boolean l() {
        try {
            Class.forName(h(3));
            Class.forName(h(5));
            try {
                Class.forName("org.apache.log4j.FileAppender");
                return false;
            } catch (ClassNotFoundException unused) {
                int i = qj4.f25596a;
                return ((Boolean) qj4.class.getMethod(RequestConstant.ENV_TEST, new Class[0]).invoke(null, new Object[0])).booleanValue();
            }
        } catch (Throwable unused2) {
            return false;
        }
    }

    private static boolean o(int i) {
        return (i == -1 || i == 0 || i == 5 || i == 4) ? false : true;
    }

    private static void t(String str, Throwable th) {
        u(true, str, th);
    }

    private static void u(boolean z, String str, Throwable th) {
        boolean z2;
        boolean z3;
        synchronized (rz1.class) {
            sz1 sz1Var = f26043c;
            z2 = false;
            z3 = (sz1Var == null || (sz1Var instanceof rj4)) ? false : true;
        }
        if (z3) {
            try {
                rz1 rz1VarJ = j("freemarker.logger");
                if (z) {
                    rz1VarJ.f(str);
                } else {
                    rz1VarJ.y(str);
                }
                z2 = z3;
            } catch (Throwable unused) {
            }
        } else {
            z2 = z3;
        }
        if (z2) {
            return;
        }
        PrintStream printStream = System.err;
        StringBuilder sb = new StringBuilder();
        sb.append(z ? "ERROR" : "WARN");
        sb.append(" ");
        sb.append(sz1.class.getName());
        sb.append(": ");
        sb.append(str);
        printStream.println(sb.toString());
        if (th != null) {
            System.err.println("\tException: " + x(th));
            while (th.getCause() != null) {
                th = th.getCause();
                System.err.println("\tCaused by: " + x(th));
            }
        }
    }

    private static void v(String str) {
        u(false, str, null);
    }

    private static synchronized void w(int i) throws ClassNotFoundException {
        f26043c = a(i);
        f26042b = i;
    }

    private static String x(Object obj) {
        if (obj == null) {
            return null;
        }
        try {
            return obj.toString();
        } catch (Throwable unused) {
            return obj.getClass().getName();
        }
    }

    public abstract void c(String str);

    public abstract void d(String str, Throwable th);

    public abstract void f(String str);

    public abstract void g(String str, Throwable th);

    public abstract void m(String str);

    public abstract void n(String str, Throwable th);

    public abstract boolean p();

    public abstract boolean q();

    public abstract boolean r();

    public abstract boolean s();

    public abstract void y(String str);

    public abstract void z(String str, Throwable th);
}
