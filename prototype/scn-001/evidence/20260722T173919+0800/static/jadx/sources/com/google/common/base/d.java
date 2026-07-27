package com.google.common.base;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import defpackage.nz2;
import java.lang.reflect.Array;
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
            To view partially-correct add '--show-bad-code' argument
        */
        public java.lang.String toString() {
            /*
                r8 = this;
                boolean r0 = r8.d
                boolean r1 = r8.e
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                r3 = 32
                r2.<init>(r3)
                java.lang.String r3 = r8.f11022a
                r2.append(r3)
                r3 = 123(0x7b, float:1.72E-43)
                r2.append(r3)
                com.google.common.base.d$b$b r3 = r8.f11023b
                com.google.common.base.d$b$b r3 = r3.f11027c
                java.lang.String r4 = ""
            L1b:
                if (r3 == 0) goto L66
                java.lang.Object r5 = r3.f11026b
                boolean r6 = r3 instanceof com.google.common.base.d.b.a
                if (r6 != 0) goto L30
                if (r5 != 0) goto L28
                if (r0 != 0) goto L63
                goto L30
            L28:
                if (r1 == 0) goto L30
                boolean r6 = k(r5)
                if (r6 != 0) goto L63
            L30:
                r2.append(r4)
                java.lang.String r4 = r3.f11025a
                if (r4 == 0) goto L3f
                r2.append(r4)
                r4 = 61
                r2.append(r4)
            L3f:
                if (r5 == 0) goto L5e
                java.lang.Class r4 = r5.getClass()
                boolean r4 = r4.isArray()
                if (r4 == 0) goto L5e
                r4 = 1
                java.lang.Object[] r6 = new java.lang.Object[r4]
                r7 = 0
                r6[r7] = r5
                java.lang.String r5 = java.util.Arrays.deepToString(r6)
                int r6 = r5.length()
                int r6 = r6 - r4
                r2.append(r5, r4, r6)
                goto L61
            L5e:
                r2.append(r5)
            L61:
                java.lang.String r4 = ", "
            L63:
                com.google.common.base.d$b$b r3 = r3.f11027c
                goto L1b
            L66:
                r0 = 125(0x7d, float:1.75E-43)
                r2.append(r0)
                java.lang.String r0 = r2.toString()
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.common.base.d.b.toString():java.lang.String");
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
