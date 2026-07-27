package defpackage;

import androidx.annotation.Nullable;
import defpackage.cz3;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class w04 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f27262a = new byte[10];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f27263b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f27264c;
    private long d;
    private int e;
    private int f;
    private int g;

    public void a(cz3 cz3Var, @Nullable cz3.a aVar) {
        if (this.f27264c > 0) {
            cz3Var.b(this.d, this.e, this.f, this.g, aVar);
            this.f27264c = 0;
        }
    }

    public void b() {
        this.f27263b = false;
        this.f27264c = 0;
    }

    public void c(cz3 cz3Var, long j, int i, int i2, int i3, @Nullable cz3.a aVar) {
        mf.h(this.g <= i2 + i3, "TrueHD chunk samples must be contiguous in the sample queue.");
        if (this.f27263b) {
            int i4 = this.f27264c;
            int i5 = i4 + 1;
            this.f27264c = i5;
            if (i4 == 0) {
                this.d = j;
                this.e = i;
                this.f = 0;
            }
            this.f += i2;
            this.g = i3;
            if (i5 >= 16) {
                a(cz3Var, aVar);
            }
        }
    }

    public void d(os0 os0Var) throws IOException {
        if (this.f27263b) {
            return;
        }
        os0Var.o(this.f27262a, 0, 10);
        os0Var.e();
        if (u0.j(this.f27262a) == 0) {
            return;
        }
        this.f27263b = true;
    }
}
