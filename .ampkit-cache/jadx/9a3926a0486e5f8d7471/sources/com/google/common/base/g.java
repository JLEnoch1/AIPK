package com.google.common.base;

import java.util.Arrays;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public abstract class g {

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f5717a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final a f5718b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private a f5719c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f5720d;

        private static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            String f5721a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            Object f5722b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            a f5723c;

            private a() {
            }
        }

        private b(String str) {
            a aVar = new a();
            this.f5718b = aVar;
            this.f5719c = aVar;
            this.f5720d = false;
            this.f5717a = (String) j.j(str);
        }

        private a c() {
            a aVar = new a();
            this.f5719c.f5723c = aVar;
            this.f5719c = aVar;
            return aVar;
        }

        private b d(Object obj) {
            c().f5722b = obj;
            return this;
        }

        private b e(String str, Object obj) {
            a aVarC = c();
            aVarC.f5722b = obj;
            aVarC.f5721a = (String) j.j(str);
            return this;
        }

        public b a(String str, int i6) {
            return e(str, String.valueOf(i6));
        }

        public b b(String str, Object obj) {
            return e(str, obj);
        }

        public b f(Object obj) {
            return d(obj);
        }

        public String toString() {
            boolean z5 = this.f5720d;
            StringBuilder sb = new StringBuilder(32);
            sb.append(this.f5717a);
            sb.append('{');
            String str = HttpUrl.FRAGMENT_ENCODE_SET;
            for (a aVar = this.f5718b.f5723c; aVar != null; aVar = aVar.f5723c) {
                Object obj = aVar.f5722b;
                if (!z5 || obj != null) {
                    sb.append(str);
                    String str2 = aVar.f5721a;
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
                }
            }
            sb.append('}');
            return sb.toString();
        }
    }

    public static Object a(Object obj, Object obj2) {
        if (obj != null) {
            return obj;
        }
        if (obj2 != null) {
            return obj2;
        }
        throw new NullPointerException("Both parameters are null");
    }

    public static b b(Object obj) {
        return new b(obj.getClass().getSimpleName());
    }
}
