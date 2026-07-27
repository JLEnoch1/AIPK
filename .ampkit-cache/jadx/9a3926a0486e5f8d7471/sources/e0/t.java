package e0;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f9575a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f9576b;

    public t(ViewGroup viewGroup) {
    }

    public int a() {
        return this.f9575a | this.f9576b;
    }

    public void b(View view, View view2, int i6) {
        c(view, view2, i6, 0);
    }

    public void c(View view, View view2, int i6, int i7) {
        if (i7 == 1) {
            this.f9576b = i6;
        } else {
            this.f9575a = i6;
        }
    }

    public void d(View view, int i6) {
        if (i6 == 1) {
            this.f9576b = 0;
        } else {
            this.f9575a = 0;
        }
    }
}
