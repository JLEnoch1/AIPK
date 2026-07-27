package defpackage;

import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import androidx.annotation.Size;
import java.net.UnknownHostException;
import org.checkerframework.dataflow.qual.Pure;

/* JADX INFO: loaded from: classes3.dex */
public final class yy1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @GuardedBy("lock")
    private static int f28554b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @GuardedBy("lock")
    private static boolean f28555c = true;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object f28553a = new Object();

    @GuardedBy("lock")
    private static a d = a.f28556a;

    public interface a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f28556a = new C0736a();

        /* JADX INFO: renamed from: yy1$a$a, reason: collision with other inner class name */
        class C0736a implements a {
            C0736a() {
            }

            @Override // yy1.a
            public void d(String str, String str2) {
                Log.d(str, str2);
            }

            @Override // yy1.a
            public void e(String str, String str2) {
                Log.e(str, str2);
            }

            @Override // yy1.a
            public void i(String str, String str2) {
                Log.i(str, str2);
            }

            @Override // yy1.a
            public void w(String str, String str2) {
                Log.w(str, str2);
            }
        }

        void d(String str, String str2);

        void e(String str, String str2);

        void i(String str, String str2);

        void w(String str, String str2);
    }

    @Pure
    private static String a(String str, @Nullable Throwable th) {
        String strE = e(th);
        if (TextUtils.isEmpty(strE)) {
            return str;
        }
        return str + "\n  " + strE.replace("\n", "\n  ") + '\n';
    }

    @Pure
    public static void b(@Size(max = 23) String str, String str2) {
        synchronized (f28553a) {
            if (f28554b == 0) {
                d.d(str, str2);
            }
        }
    }

    @Pure
    public static void c(@Size(max = 23) String str, String str2) {
        synchronized (f28553a) {
            if (f28554b <= 3) {
                d.e(str, str2);
            }
        }
    }

    @Pure
    public static void d(@Size(max = 23) String str, String str2, @Nullable Throwable th) {
        c(str, a(str2, th));
    }

    @Nullable
    @Pure
    public static String e(@Nullable Throwable th) {
        synchronized (f28553a) {
            if (th == null) {
                return null;
            }
            if (h(th)) {
                return "UnknownHostException (no network)";
            }
            if (f28555c) {
                return Log.getStackTraceString(th).trim().replace("\t", "    ");
            }
            return th.getMessage();
        }
    }

    @Pure
    public static void f(@Size(max = 23) String str, String str2) {
        synchronized (f28553a) {
            if (f28554b <= 1) {
                d.i(str, str2);
            }
        }
    }

    @Pure
    public static void g(@Size(max = 23) String str, String str2, @Nullable Throwable th) {
        f(str, a(str2, th));
    }

    @Pure
    private static boolean h(@Nullable Throwable th) {
        while (th != null) {
            if (th instanceof UnknownHostException) {
                return true;
            }
            th = th.getCause();
        }
        return false;
    }

    @Pure
    public static void i(@Size(max = 23) String str, String str2) {
        synchronized (f28553a) {
            if (f28554b <= 2) {
                d.w(str, str2);
            }
        }
    }

    @Pure
    public static void j(@Size(max = 23) String str, String str2, @Nullable Throwable th) {
        i(str, a(str2, th));
    }
}
