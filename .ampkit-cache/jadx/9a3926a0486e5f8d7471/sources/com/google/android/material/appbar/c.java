package com.google.android.material.appbar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* JADX INFO: loaded from: classes.dex */
abstract class c extends CoordinatorLayout.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private d f5015a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f5016b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f5017c;

    public c() {
        this.f5016b = 0;
        this.f5017c = 0;
    }

    public int E() {
        d dVar = this.f5015a;
        if (dVar != null) {
            return dVar.b();
        }
        return 0;
    }

    protected void F(CoordinatorLayout coordinatorLayout, View view, int i6) {
        coordinatorLayout.G(view, i6);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public boolean l(CoordinatorLayout coordinatorLayout, View view, int i6) {
        F(coordinatorLayout, view, i6);
        if (this.f5015a == null) {
            this.f5015a = new d(view);
        }
        this.f5015a.c();
        this.f5015a.a();
        int i7 = this.f5016b;
        if (i7 != 0) {
            this.f5015a.e(i7);
            this.f5016b = 0;
        }
        int i8 = this.f5017c;
        if (i8 == 0) {
            return true;
        }
        this.f5015a.d(i8);
        this.f5017c = 0;
        return true;
    }

    public c(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f5016b = 0;
        this.f5017c = 0;
    }
}
