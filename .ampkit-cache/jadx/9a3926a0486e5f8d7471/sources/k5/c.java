package k5;

import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.LinkedBlockingQueue;
import org.slf4j.helpers.e;
import org.slf4j.helpers.g;
import org.slf4j.helpers.h;
import org.slf4j.helpers.i;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static volatile int f11489a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static h f11490b = new h();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static e f11491c = new e();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static boolean f11492d = i.c("slf4j.detectLoggerNameMismatch");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String[] f11493e = {"1.6", "1.7"};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static String f11494f = "org/slf4j/impl/StaticLoggerBinder.class";

    private static final void a() {
        Set setD;
        try {
            if (i()) {
                setD = null;
            } else {
                setD = d();
                o(setD);
            }
            org.slf4j.impl.c.c();
            f11489a = 3;
            n(setD);
            e();
            l();
            f11490b.b();
        } catch (Exception e6) {
            c(e6);
            throw new IllegalStateException("Unexpected initialization failure", e6);
        } catch (NoClassDefFoundError e7) {
            if (!j(e7.getMessage())) {
                c(e7);
                throw e7;
            }
            f11489a = 4;
            i.a("Failed to load class \"org.slf4j.impl.StaticLoggerBinder\".");
            i.a("Defaulting to no-operation (NOP) logger implementation");
            i.a("See http://www.slf4j.org/codes.html#StaticLoggerBinder for further details.");
        } catch (NoSuchMethodError e8) {
            String message = e8.getMessage();
            if (message != null && message.contains("org.slf4j.impl.StaticLoggerBinder.getSingleton()")) {
                f11489a = 2;
                i.a("slf4j-api 1.6.x (or later) is incompatible with this binding.");
                i.a("Your binding is version 1.5.5 or earlier.");
                i.a("Upgrade your binding to version 1.6.x.");
            }
            throw e8;
        }
    }

    private static void b(l5.a aVar, int i6) {
        throw null;
    }

    static void c(Throwable th) {
        f11489a = 2;
        i.b("Failed to instantiate SLF4J LoggerFactory", th);
    }

    static Set d() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        try {
            ClassLoader classLoader = c.class.getClassLoader();
            Enumeration<URL> systemResources = classLoader == null ? ClassLoader.getSystemResources(f11494f) : classLoader.getResources(f11494f);
            while (systemResources.hasMoreElements()) {
                linkedHashSet.add(systemResources.nextElement());
            }
        } catch (IOException e6) {
            i.b("Error getting resources from path", e6);
        }
        return linkedHashSet;
    }

    private static void e() {
        synchronized (f11490b) {
            f11490b.e();
            for (g gVar : f11490b.d()) {
                gVar.b(g(gVar.a()));
            }
        }
    }

    public static a f() {
        if (f11489a == 0) {
            synchronized (c.class) {
                if (f11489a == 0) {
                    f11489a = 1;
                    k();
                }
            }
        }
        int i6 = f11489a;
        if (i6 == 1) {
            return f11490b;
        }
        if (i6 == 2) {
            throw new IllegalStateException("org.slf4j.LoggerFactory could not be successfully initialized. See also http://www.slf4j.org/codes.html#unsuccessfulInit");
        }
        if (i6 == 3) {
            return org.slf4j.impl.c.c().a();
        }
        if (i6 == 4) {
            return f11491c;
        }
        throw new IllegalStateException("Unreachable code");
    }

    public static b g(String str) {
        return f().a(str);
    }

    private static boolean h(Set set) {
        return set.size() > 1;
    }

    private static boolean i() {
        String strD = i.d("java.vendor.url");
        if (strD == null) {
            return false;
        }
        return strD.toLowerCase().contains("android");
    }

    private static boolean j(String str) {
        if (str == null) {
            return false;
        }
        return str.contains("org/slf4j/impl/StaticLoggerBinder") || str.contains("org.slf4j.impl.StaticLoggerBinder");
    }

    private static final void k() {
        a();
        if (f11489a == 3) {
            p();
        }
    }

    private static void l() {
        LinkedBlockingQueue linkedBlockingQueueC = f11490b.c();
        int size = linkedBlockingQueueC.size();
        ArrayList arrayList = new ArrayList(128);
        int i6 = 0;
        while (linkedBlockingQueueC.drainTo(arrayList, 128) != 0) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                android.support.v4.media.a.a(it.next());
                m(null);
                int i7 = i6 + 1;
                if (i6 == 0) {
                    b(null, size);
                }
                i6 = i7;
            }
            arrayList.clear();
        }
    }

    private static void m(l5.a aVar) {
    }

    private static void n(Set set) {
        if (set == null || !h(set)) {
            return;
        }
        i.a("Actual binding is of type [" + org.slf4j.impl.c.c().b() + "]");
    }

    private static void o(Set set) {
        if (h(set)) {
            i.a("Class path contains multiple SLF4J bindings.");
            Iterator it = set.iterator();
            while (it.hasNext()) {
                i.a("Found binding in [" + ((URL) it.next()) + "]");
            }
            i.a("See http://www.slf4j.org/codes.html#multiple_bindings for an explanation.");
        }
    }

    private static final void p() {
        try {
            String str = org.slf4j.impl.c.f12718c;
            boolean z5 = false;
            for (String str2 : f11493e) {
                if (str.startsWith(str2)) {
                    z5 = true;
                }
            }
            if (z5) {
                return;
            }
            i.a("The requested version " + str + " by your slf4j binding is not compatible with " + Arrays.asList(f11493e).toString());
            i.a("See http://www.slf4j.org/codes.html#version_mismatch for further details.");
        } catch (NoSuchFieldError unused) {
        } catch (Throwable th) {
            i.b("Unexpected problem occured during version sanity check", th);
        }
    }
}
