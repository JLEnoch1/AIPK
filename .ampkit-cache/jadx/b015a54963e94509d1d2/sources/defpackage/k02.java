package defpackage;

import android.annotation.SuppressLint;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import defpackage.s62;

/* JADX INFO: loaded from: classes2.dex */
public class k02 extends i02<ct1, g73<?>> implements s62 {
    private s62.a e;

    public k02(long j) {
        super(j);
    }

    @Override // defpackage.s62
    @SuppressLint({"InlinedApi"})
    public void a(int i) {
        if (i >= 40) {
            b();
        } else if (i >= 20 || i == 15) {
            m(h() / 2);
        }
    }

    @Override // defpackage.s62
    @Nullable
    public /* bridge */ /* synthetic */ g73 c(@NonNull ct1 ct1Var, @Nullable g73 g73Var) {
        return (g73) super.k(ct1Var, g73Var);
    }

    @Override // defpackage.s62
    public void d(@NonNull s62.a aVar) {
        this.e = aVar;
    }

    @Override // defpackage.s62
    @Nullable
    public /* bridge */ /* synthetic */ g73 e(@NonNull ct1 ct1Var) {
        return (g73) super.l(ct1Var);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.i02
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public int i(@Nullable g73<?> g73Var) {
        return g73Var == null ? super.i(null) : g73Var.getSize();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.i02
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public void j(@NonNull ct1 ct1Var, @Nullable g73<?> g73Var) {
        s62.a aVar = this.e;
        if (aVar == null || g73Var == null) {
            return;
        }
        aVar.d(g73Var);
    }
}
