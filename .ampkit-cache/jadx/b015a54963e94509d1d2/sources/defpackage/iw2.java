package defpackage;

import android.content.res.Resources;
import com.facebook.common.internal.ImmutableList;
import com.facebook.drawee.backends.pipeline.a;
import java.util.concurrent.Executor;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class iw2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Resources f22879a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private kh0 f22880b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private hl0 f22881c;
    private Executor d;
    private t62<xr, vx> e;

    @Nullable
    private ImmutableList<hl0> f;

    @Nullable
    private er3<Boolean> g;

    public void a(Resources resources, kh0 kh0Var, hl0 hl0Var, Executor executor, t62<xr, vx> t62Var, @Nullable ImmutableList<hl0> immutableList, @Nullable er3<Boolean> er3Var) {
        this.f22879a = resources;
        this.f22880b = kh0Var;
        this.f22881c = hl0Var;
        this.d = executor;
        this.e = t62Var;
        this.f = immutableList;
        this.g = er3Var;
    }

    protected a b(Resources resources, kh0 kh0Var, hl0 hl0Var, Executor executor, t62<xr, vx> t62Var, @Nullable ImmutableList<hl0> immutableList) {
        return new a(resources, kh0Var, hl0Var, executor, t62Var, immutableList);
    }

    public a c() {
        a aVarB = b(this.f22879a, this.f22880b, this.f22881c, this.d, this.e, this.f);
        er3<Boolean> er3Var = this.g;
        if (er3Var != null) {
            aVarB.g0(er3Var.get().booleanValue());
        }
        return aVarB;
    }
}
