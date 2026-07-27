package defpackage;

import androidx.annotation.Nullable;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class vx0 extends jl {
    private final int h;

    @Nullable
    private final Object i;

    public vx0(xy3 xy3Var, int i, int i2) {
        this(xy3Var, i, i2, 0, null);
    }

    @Override // defpackage.bs0
    public int f() {
        return 0;
    }

    @Override // defpackage.bs0
    @Nullable
    public Object k() {
        return this.i;
    }

    @Override // defpackage.bs0
    public void m(long j, long j2, long j3, List<? extends g22> list, h22[] h22VarArr) {
    }

    @Override // defpackage.bs0
    public int t() {
        return this.h;
    }

    public vx0(xy3 xy3Var, int i, int i2, int i3, @Nullable Object obj) {
        super(xy3Var, new int[]{i}, i2);
        this.h = i3;
        this.i = obj;
    }
}
