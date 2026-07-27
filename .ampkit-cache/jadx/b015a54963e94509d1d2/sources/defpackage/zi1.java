package defpackage;

import android.graphics.drawable.Animatable;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class zi1 extends qk {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f28721b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f28722c = -1;

    @Nullable
    private aj1 d;

    public zi1(@Nullable aj1 aj1Var) {
        this.d = aj1Var;
    }

    @Override // defpackage.qk, defpackage.s40
    public void d(String str, @Nullable Object obj, @Nullable Animatable animatable) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f28722c = jCurrentTimeMillis;
        aj1 aj1Var = this.d;
        if (aj1Var != null) {
            aj1Var.a(jCurrentTimeMillis - this.f28721b);
        }
    }

    @Override // defpackage.qk, defpackage.s40
    public void e(String str, Object obj) {
        this.f28721b = System.currentTimeMillis();
    }
}
