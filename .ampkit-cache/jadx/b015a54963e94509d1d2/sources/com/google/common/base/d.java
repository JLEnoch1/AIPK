package com.google.common.base;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import defpackage.nz2;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
public final class d {

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f11022a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final C0451b f11023b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private C0451b f11024c;
        private boolean d;
        private boolean e;

        private static final class a extends C0451b {
            private a() {
                super();
            }
        }

        /* JADX INFO: renamed from: com.google.common.base.d$b$b, reason: collision with other inner class name */
        private static class C0451b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @CheckForNull
            String f11025a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            @CheckForNull
            Object f11026b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            @CheckForNull
            C0451b f11027c;

            private C0451b() {
            }
        }

        private C0451b e() {
            C0451b c0451b = new C0451b();
            this.f11024c.f11027c = c0451b;
            this.f11024c = c0451b;
            return c0451b;
        }

        private b f(@CheckForNull Object obj) {
            e().f11026b = obj;
            return this;
        }

        private b g(String str, @CheckForNull Object obj) {
            C0451b c0451bE = e();
            c0451bE.f11026b = obj;
            c0451bE.f11025a = (String) nz2.p(str);
            return this;
        }

        private a h() {
            a aVar = new a();
            this.f11024c.f11027c = aVar;
            this.f11024c = aVar;
            return aVar;
        }

        private b i(String str, Object obj) {
            a aVarH = h();
            aVarH.f11026b = obj;
            aVarH.f11025a = (String) nz2.p(str);
            return this;
        }

        private static boolean k(Object obj) {
            return obj instanceof CharSequence ? ((CharSequence) obj).length() == 0 : obj instanceof Collection ? ((Collection) obj).isEmpty() : obj instanceof Map ? ((Map) obj).isEmpty() : obj instanceof Optional ? !((Optional) obj).isPresent() : obj.getClass().isArray() && Array.getLength(obj) == 0;
        }

        @CanIgnoreReturnValue
        public b a(String str, double d) {
            return i(str, String.valueOf(d));
        }

        @CanIgnoreReturnValue
        public b b(String str, int i) {
            return i(str, String.valueOf(i));
        }

        @CanIgnoreReturnValue
        public b c(String str, long j) {
            return i(str, String.valueOf(j));
        }

        @CanIgnoreReturnValue
        public b d(String str, @CheckForNull Object obj) {
            return g(str, obj);
        }

        @CanIgnoreReturnValue
        public b j(@CheckForNull Object obj) {
            return f(obj);
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x0030  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public String toString() {
            boolean z = this.d;
            boolean z2 = this.e;
            StringBuilder sb = new StringBuilder(32);
            sb.append(this.f11022a);
            sb.append('{');
            String str = "";
            for (C0451b c0451b = this.f11023b.f11027c; c0451b != null; c0451b = c0451b.f11027c) {
                Object obj = c0451b.f11026b;
                if (c0451b instanceof a) {
                    sb.append(str);
                    String str2 = c0451b.f11025a;
                    if (str2 != null) {
                        sb.append(str2);
                        sb.append('=');
                    }
                    if (obj == null || !obj.getClass().isArray()) {
                        sb.append(obj);
                    } else {
                        String strDeepToString = Arrays.deepToString(new Object[]{obj});
                        sb.append((CharSequence) strDeepToString, 1, strDeepToString.length() - 1);
                    }
                    str = ", ";
                } else if (obj == null) {
                    if (!z) {
                    }
                } else if (!z2 || !k(obj)) {
                }
            }
            sb.append('}');
            return sb.toString();
        }

        private b(String str) {
            C0451b c0451b = new C0451b();
            this.f11023b = c0451b;
            this.f11024c = c0451b;
            this.d = false;
            this.e = false;
            this.f11022a = (String) nz2.p(str);
        }
    }

    public static <T> T a(@CheckForNull T t, T t2) {
        if (t != null) {
            return t;
        }
        if (t2 != null) {
            return t2;
        }
        throw new NullPointerException("Both parameters are null");
    }

    public static b b(Object obj) {
        return new b(obj.getClass().getSimpleName());
    }
}
