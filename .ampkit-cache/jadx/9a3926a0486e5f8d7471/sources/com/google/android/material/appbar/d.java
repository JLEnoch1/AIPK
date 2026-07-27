package com.google.android.material.appbar;

import android.view.View;
import e0.b0;

/* JADX INFO: loaded from: classes.dex */
class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final View f5018a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f5019b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f5020c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f5021d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f5022e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f5023f = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f5024g = true;

    public d(View view) {
        this.f5018a = view;
    }

    void a() {
        View view = this.f5018a;
        b0.X(view, this.f5021d - (view.getTop() - this.f5019b));
        View view2 = this.f5018a;
        b0.W(view2, this.f5022e - (view2.getLeft() - this.f5020c));
    }

    public int b() {
        return this.f5021d;
    }

    void c() {
        this.f5019b = this.f5018a.getTop();
        this.f5020c = this.f5018a.getLeft();
    }

    public boolean d(int i6) {
        if (!this.f5024g || this.f5022e == i6) {
            return false;
        }
        this.f5022e = i6;
        a();
        return true;
    }

    public boolean e(int i6) {
        if (!this.f5023f || this.f5021d == i6) {
            return false;
        }
        this.f5021d = i6;
        a();
        return true;
    }
}
