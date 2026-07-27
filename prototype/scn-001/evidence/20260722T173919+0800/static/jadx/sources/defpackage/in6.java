package defpackage;

import java.util.Arrays;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
public final class in6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f22288a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final qk6 f22289b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private qk6 f22290c;

    /* synthetic */ in6(String str, zl6 zl6Var) {
        qk6 qk6Var = new qk6();
        this.f22289b = qk6Var;
        this.f22290c = qk6Var;
        str.getClass();
        this.f22288a = str;
    }

    public final in6 a(String str, @CheckForNull Object obj) {
        qk6 qk6Var = new qk6();
        this.f22290c.f25617c = qk6Var;
        this.f22290c = qk6Var;
        qk6Var.f25616b = obj;
        qk6Var.f25615a = str;
        return this;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(32);
        sb.append(this.f22288a);
        sb.append('{');
        qk6 qk6Var = this.f22289b.f25617c;
        String str = "";
        while (qk6Var != null) {
            Object obj = qk6Var.f25616b;
            sb.append(str);
            String str2 = qk6Var.f25615a;
            if (str2 != null) {
                sb.append(str2);
                sb.append('=');
            }
            if (obj == null || !obj.getClass().isArray()) {
                sb.append(obj);
            } else {
                sb.append((CharSequence) Arrays.deepToString(new Object[]{obj}), 1, r3.length() - 1);
            }
            qk6Var = qk6Var.f25617c;
            str = ", ";
        }
        sb.append('}');
        return sb.toString();
    }
}
