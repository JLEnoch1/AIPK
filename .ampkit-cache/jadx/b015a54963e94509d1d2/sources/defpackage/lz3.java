package defpackage;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.i2;

/* JADX INFO: loaded from: classes3.dex */
public final class lz3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f24055a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final y53[] f24056b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final bs0[] f24057c;
    public final i2 d;

    @Nullable
    public final Object e;

    public lz3(y53[] y53VarArr, bs0[] bs0VarArr, i2 i2Var, @Nullable Object obj) {
        this.f24056b = y53VarArr;
        this.f24057c = (bs0[]) bs0VarArr.clone();
        this.d = i2Var;
        this.e = obj;
        this.f24055a = y53VarArr.length;
    }

    public boolean a(@Nullable lz3 lz3Var) {
        if (lz3Var == null || lz3Var.f24057c.length != this.f24057c.length) {
            return false;
        }
        for (int i = 0; i < this.f24057c.length; i++) {
            if (!b(lz3Var, i)) {
                return false;
            }
        }
        return true;
    }

    public boolean b(@Nullable lz3 lz3Var, int i) {
        return lz3Var != null && p54.c(this.f24056b[i], lz3Var.f24056b[i]) && p54.c(this.f24057c[i], lz3Var.f24057c[i]);
    }

    public boolean c(int i) {
        return this.f24056b[i] != null;
    }
}
