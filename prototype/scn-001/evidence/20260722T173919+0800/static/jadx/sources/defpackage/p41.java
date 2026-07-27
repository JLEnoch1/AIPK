package defpackage;

import java.util.Arrays;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
@ApiStatus.Internal
public final class p41 extends xa2 {
    private double e;
    private double f;
    private double g;
    private double h;
    private int i;

    @Override // defpackage.xa2
    public int d() {
        return 5;
    }

    @Override // defpackage.xa2
    public Iterable<?> e() {
        return Arrays.asList(Double.valueOf(this.e), Double.valueOf(this.f), Double.valueOf(this.g), Double.valueOf(this.h), Integer.valueOf(this.i));
    }

    public int f() {
        return this.i;
    }

    public double g() {
        return this.g;
    }

    public double h() {
        return this.f;
    }

    public double i() {
        return this.h;
    }
}
