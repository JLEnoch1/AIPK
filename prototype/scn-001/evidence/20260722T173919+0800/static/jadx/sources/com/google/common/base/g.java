package com.google.common.base;

import defpackage.nz2;
import java.util.Locale;
import java.util.logging.Logger;
import java.util.regex.Pattern;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Logger f11028a = Logger.getLogger(g.class.getName());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final f f11029b = d();

    private static final class b implements f {
        private b() {
        }

        @Override // com.google.common.base.f
        public com.google.common.base.b a(String str) {
            return new JdkPattern(Pattern.compile(str));
        }

        @Override // com.google.common.base.f
        public boolean b() {
            return true;
        }
    }

    private g() {
    }

    static com.google.common.base.b a(String str) {
        nz2.p(str);
        return f11029b.a(str);
    }

    @CheckForNull
    static String b(@CheckForNull String str) {
        if (g(str)) {
            return null;
        }
        return str;
    }

    static String c(double d) {
        return String.format(Locale.ROOT, "%.4g", Double.valueOf(d));
    }

    private static f d() {
        return new b();
    }

    static String e(@CheckForNull String str) {
        return str == null ? "" : str;
    }

    static boolean f() {
        return f11029b.b();
    }

    static boolean g(@CheckForNull String str) {
        return str == null || str.isEmpty();
    }

    static long h() {
        return System.nanoTime();
    }
}
