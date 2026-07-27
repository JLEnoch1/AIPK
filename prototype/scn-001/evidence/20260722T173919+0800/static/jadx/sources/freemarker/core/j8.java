package freemarker.core;

import com.baidu.mapapi.http.HttpClient;
import defpackage.iq3;
import defpackage.rz1;
import freemarker.template.Template;
import freemarker.template.utility.ClassUtil;
import java.lang.reflect.Constructor;
import java.lang.reflect.Member;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes5.dex */
public class j8 {
    private static final rz1 h = rz1.j("freemarker.runtime");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f21094a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object[] f21095b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private f5 f21096c;
    private boolean d;
    private Object e;
    private Object[] f;
    private Template g;

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        z7 f21097a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        h7 f21098b;

        private b() {
        }
    }

    public j8(String str) {
        this.f21094a = str;
        this.f21095b = null;
    }

    private void a(StringBuilder sb, Object[] objArr) {
        Template templateY = this.g;
        if (templateY == null) {
            f5 f5Var = this.f21096c;
            templateY = f5Var != null ? f5Var.y() : null;
        }
        for (Object obj : objArr) {
            if (obj instanceof Object[]) {
                a(sb, (Object[]) obj);
            } else {
                String strN = n(obj);
                if (strN == null) {
                    strN = "null";
                }
                if (templateY == null) {
                    sb.append(strN);
                } else if (strN.length() <= 4 || strN.charAt(0) != '<' || ((strN.charAt(1) != '#' && strN.charAt(1) != '@' && (strN.charAt(1) != '/' || (strN.charAt(2) != '#' && strN.charAt(2) != '@'))) || strN.charAt(strN.length() - 1) != '>')) {
                    sb.append(strN);
                } else if (templateY.Q1() == 2) {
                    sb.append('[');
                    sb.append(strN.substring(1, strN.length() - 1));
                    sb.append(']');
                } else {
                    sb.append(strN);
                }
            }
        }
    }

    private boolean c(f5 f5Var, int i) {
        if (f5Var == null || i > 20) {
            return false;
        }
        if ((f5Var instanceof t7) && ((t7) f5Var).e0()) {
            return true;
        }
        int iS = f5Var.s();
        for (int i2 = 0; i2 < iS; i2++) {
            Object objU = f5Var.u(i2);
            if ((objU instanceof f5) && c((f5) objU, i + 1)) {
                return true;
            }
        }
        return false;
    }

    private b d(z7 z7Var, f5 f5Var, int i) {
        b bVarD;
        if (i > 50) {
            return null;
        }
        int iS = z7Var.s();
        for (int i2 = 0; i2 < iS; i2++) {
            Object objU = z7Var.u(i2);
            if (objU == f5Var) {
                b bVar = new b();
                bVar.f21097a = z7Var;
                bVar.f21098b = z7Var.t(i2);
                return bVar;
            }
            if ((objU instanceof z7) && (bVarD = d((z7) objU, f5Var, i + 1)) != null) {
                return bVarD;
            }
        }
        return null;
    }

    private String[] f(String str) {
        return iq3.Y(iq3.R(iq3.R(str, HttpClient.NEWLINE, "\n"), "\r", "\n"), '\n');
    }

    private j8 g(Object obj) {
        if (obj == null) {
            return this;
        }
        if (this.e == null) {
            this.e = obj;
        } else {
            Object[] objArr = this.f;
            if (objArr == null) {
                this.f = new Object[]{obj};
            } else {
                int length = objArr.length;
                Object[] objArr2 = new Object[length + 1];
                for (int i = 0; i < length; i++) {
                    objArr2[i] = this.f[i];
                }
                objArr2[length] = obj;
                this.f = objArr2;
            }
        }
        return this;
    }

    public static String l(Object obj) {
        return m(obj, false);
    }

    private static String m(Object obj, boolean z) {
        if (obj == null) {
            return null;
        }
        return obj instanceof Class ? ClassUtil.g((Class) obj) : ((obj instanceof Method) || (obj instanceof Constructor)) ? freemarker.ext.beans.z0.n((Member) obj) : z ? iq3.e0(obj) : obj.toString();
    }

    public static String n(Object obj) {
        return m(obj, true);
    }

    public j8 b(f5 f5Var) {
        this.f21096c = f5Var;
        return this;
    }

    public j8 e(boolean z) {
        this.d = z;
        return this;
    }

    public j8 h(String str) {
        g(str);
        return this;
    }

    public j8 i(Object... objArr) {
        g(objArr);
        return this;
    }

    public j8 j(Object... objArr) {
        if (objArr != null && objArr.length != 0) {
            Object[] objArr2 = this.f;
            if (objArr2 == null) {
                this.f = objArr;
            } else {
                int length = objArr2.length;
                int length2 = objArr.length;
                Object[] objArr3 = new Object[length + length2];
                for (int i = 0; i < length; i++) {
                    objArr3[i] = this.f[i];
                }
                for (int i2 = 0; i2 < length2; i2++) {
                    objArr3[length + i2] = objArr[i2];
                }
                this.f = objArr3;
            }
        }
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x00eb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String k(freemarker.core.w7 r8, boolean r9) {
        /*
            Method dump skipped, instruction units count: 356
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: freemarker.core.j8.k(freemarker.core.w7, boolean):java.lang.String");
    }

    public String toString() {
        return k(null, true);
    }

    public j8(Object... objArr) {
        this.f21095b = objArr;
        this.f21094a = null;
    }
}
