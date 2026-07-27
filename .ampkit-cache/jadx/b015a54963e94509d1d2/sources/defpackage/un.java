package defpackage;

import com.facebook.common.time.RealtimeSinceBootClock;
import javax.annotation.Nullable;
import javax.annotation.concurrent.Immutable;

/* JADX INFO: loaded from: classes3.dex */
@Immutable
public class un implements xr {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f26846a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final n93 f26847b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ki1 f26848c;

    @Nullable
    private final xr d;

    @Nullable
    private final String e;
    private final int f;
    private final Object g;
    private final long h = RealtimeSinceBootClock.get().now();

    public un(String str, @Nullable b73 b73Var, n93 n93Var, ki1 ki1Var, @Nullable xr xrVar, @Nullable String str2, Object obj) {
        this.f26846a = (String) kz2.g(str);
        this.f26847b = n93Var;
        this.f26848c = ki1Var;
        this.d = xrVar;
        this.e = str2;
        this.f = uc1.d(Integer.valueOf(str.hashCode()), 0, Integer.valueOf(n93Var.hashCode()), ki1Var, xrVar, str2);
        this.g = obj;
    }

    @Override // defpackage.xr
    public String a() {
        return this.f26846a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof un)) {
            return false;
        }
        un unVar = (un) obj;
        return this.f == unVar.f && this.f26846a.equals(unVar.f26846a) && ql2.a(null, null) && ql2.a(this.f26847b, unVar.f26847b) && ql2.a(this.f26848c, unVar.f26848c) && ql2.a(this.d, unVar.d) && ql2.a(this.e, unVar.e);
    }

    public int hashCode() {
        return this.f;
    }

    public String toString() {
        return String.format(null, "%s_%s_%s_%s_%s_%s_%d", this.f26846a, null, this.f26847b, this.f26848c, this.d, this.e, Integer.valueOf(this.f));
    }
}
