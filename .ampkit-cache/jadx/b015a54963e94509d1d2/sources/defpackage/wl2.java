package defpackage;

import com.baidu.mapapi.UIMsg;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
final class wl2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final xl2 f27462a = new xl2();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final cq2 f27463b = new cq2(new byte[UIMsg.m_AppUI.V_WM_WIFISTATECHANGE], 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f27464c = -1;
    private int d;
    private boolean e;

    wl2() {
    }

    private int a(int i) {
        int i2;
        int i3 = 0;
        this.d = 0;
        do {
            int i4 = this.d;
            int i5 = i + i4;
            xl2 xl2Var = this.f27462a;
            if (i5 >= xl2Var.g) {
                break;
            }
            int[] iArr = xl2Var.j;
            this.d = i4 + 1;
            i2 = iArr[i4 + i];
            i3 += i2;
        } while (i2 == 255);
        return i3;
    }

    public xl2 b() {
        return this.f27462a;
    }

    public cq2 c() {
        return this.f27463b;
    }

    public boolean d(os0 os0Var) throws IOException {
        int i;
        mf.g(os0Var != null);
        if (this.e) {
            this.e = false;
            this.f27463b.O(0);
        }
        while (!this.e) {
            if (this.f27464c < 0) {
                if (!this.f27462a.c(os0Var) || !this.f27462a.a(os0Var, true)) {
                    return false;
                }
                xl2 xl2Var = this.f27462a;
                int iA = xl2Var.h;
                if ((xl2Var.f27798b & 1) == 1 && this.f27463b.g() == 0) {
                    iA += a(0);
                    i = this.d + 0;
                } else {
                    i = 0;
                }
                if (!qs0.e(os0Var, iA)) {
                    return false;
                }
                this.f27464c = i;
            }
            int iA2 = a(this.f27464c);
            int i2 = this.f27464c + this.d;
            if (iA2 > 0) {
                cq2 cq2Var = this.f27463b;
                cq2Var.c(cq2Var.g() + iA2);
                if (!qs0.d(os0Var, this.f27463b.e(), this.f27463b.g(), iA2)) {
                    return false;
                }
                cq2 cq2Var2 = this.f27463b;
                cq2Var2.R(cq2Var2.g() + iA2);
                this.e = this.f27462a.j[i2 + (-1)] != 255;
            }
            if (i2 == this.f27462a.g) {
                i2 = -1;
            }
            this.f27464c = i2;
        }
        return true;
    }

    public void e() {
        this.f27462a.b();
        this.f27463b.O(0);
        this.f27464c = -1;
        this.e = false;
    }

    public void f() {
        if (this.f27463b.e().length == 65025) {
            return;
        }
        cq2 cq2Var = this.f27463b;
        cq2Var.Q(Arrays.copyOf(cq2Var.e(), Math.max(UIMsg.m_AppUI.V_WM_WIFISTATECHANGE, this.f27463b.g())), this.f27463b.g());
    }
}
