package defpackage;

import java.util.Arrays;
import javax.annotation.CheckReturnValue;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class ql2 {

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f25618a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private a f25619b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private a f25620c;
        private boolean d;

        private static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @Nullable
            String f25621a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            @Nullable
            Object f25622b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            a f25623c;

            private a() {
            }
        }

        private a d() {
            a aVar = new a();
            this.f25620c.f25623c = aVar;
            this.f25620c = aVar;
            return aVar;
        }

        private b e(String str, @Nullable Object obj) {
            a aVarD = d();
            aVarD.f25622b = obj;
            aVarD.f25621a = (String) kz2.g(str);
            return this;
        }

        public b a(String str, int i) {
            return e(str, String.valueOf(i));
        }

        public b b(String str, @Nullable Object obj) {
            return e(str, obj);
        }

        public b c(String str, boolean z) {
            return e(str, String.valueOf(z));
        }

        public String toString() {
            boolean z = this.d;
            StringBuilder sb = new StringBuilder(32);
            sb.append(this.f25618a);
            sb.append('{');
            String str = "";
            for (a aVar = this.f25619b.f25623c; aVar != null; aVar = aVar.f25623c) {
                if (!z || aVar.f25622b != null) {
                    sb.append(str);
                    String str2 = aVar.f25621a;
                    if (str2 != null) {
                        sb.append(str2);
                        sb.append('=');
                    }
                    sb.append(aVar.f25622b);
                    str = ", ";
                }
            }
            sb.append('}');
            return sb.toString();
        }

        private b(String str) {
            a aVar = new a();
            this.f25619b = aVar;
            this.f25620c = aVar;
            this.d = false;
            this.f25618a = (String) kz2.g(str);
        }
    }

    @CheckReturnValue
    public static boolean a(@Nullable Object obj, @Nullable Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    public static int b(@Nullable Object... objArr) {
        return Arrays.hashCode(objArr);
    }

    private static String c(Class<?> cls) {
        String strReplaceAll = cls.getName().replaceAll("\\$[0-9]+", "\\$");
        int iLastIndexOf = strReplaceAll.lastIndexOf(36);
        if (iLastIndexOf == -1) {
            iLastIndexOf = strReplaceAll.lastIndexOf(46);
        }
        return strReplaceAll.substring(iLastIndexOf + 1);
    }

    public static b d(Object obj) {
        return new b(c(obj.getClass()));
    }
}
