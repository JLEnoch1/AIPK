package defpackage;

import android.graphics.Rect;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class oj0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private jm3 f24849a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f24850b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f24851c = false;
    private g03 d = new rx0();

    public oj0(int i, jm3 jm3Var) {
        this.f24850b = i;
        this.f24849a = jm3Var;
    }

    public jm3 a(List<jm3> list, boolean z) {
        return this.d.b(list, b(z));
    }

    public jm3 b(boolean z) {
        jm3 jm3Var = this.f24849a;
        if (jm3Var == null) {
            return null;
        }
        return z ? jm3Var.c() : jm3Var;
    }

    public int c() {
        return this.f24850b;
    }

    public Rect d(jm3 jm3Var) {
        return this.d.d(jm3Var, this.f24849a);
    }

    public void e(g03 g03Var) {
        this.d = g03Var;
    }
}
