package defpackage;

import android.content.Context;
import androidx.annotation.RestrictTo;
import java.util.Collections;
import java.util.Set;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes3.dex */
@Singleton
public class r04 implements p04 {
    private static volatile s04 e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ox f25779a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ox f25780b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final kc3 f25781c;
    private final i44 d;

    @Inject
    r04(ox oxVar, ox oxVar2, kc3 kc3Var, i44 i44Var, ng4 ng4Var) {
        this.f25779a = oxVar;
        this.f25780b = oxVar2;
        this.f25781c = kc3Var;
        this.d = i44Var;
        ng4Var.a();
    }

    private pp0 b(te3 te3Var) {
        return pp0.a().i(this.f25779a.getTime()).k(this.f25780b.getTime()).j(te3Var.g()).h(new mo0(te3Var.b(), te3Var.d())).g(te3Var.c().a()).d();
    }

    public static r04 c() {
        s04 s04Var = e;
        if (s04Var != null) {
            return s04Var.q();
        }
        throw new IllegalStateException("Not initialized!");
    }

    private static Set<qo0> d(sh0 sh0Var) {
        return sh0Var instanceof ho0 ? Collections.unmodifiableSet(((ho0) sh0Var).a()) : Collections.singleton(qo0.b("proto"));
    }

    public static void f(Context context) {
        if (e == null) {
            synchronized (r04.class) {
                if (e == null) {
                    e = z60.w().a(context).build();
                }
            }
        }
    }

    @Override // defpackage.p04
    public void a(te3 te3Var, u04 u04Var) {
        this.f25781c.a(te3Var.f().e(te3Var.c().c()), b(te3Var), u04Var);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public i44 e() {
        return this.d;
    }

    public l04 g(sh0 sh0Var) {
        return new m04(d(sh0Var), k04.a().b(sh0Var.getName()).c(sh0Var.getExtras()).a(), this);
    }
}
