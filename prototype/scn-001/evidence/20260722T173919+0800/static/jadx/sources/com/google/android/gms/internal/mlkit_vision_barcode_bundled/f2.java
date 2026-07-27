package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import defpackage.x46;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
final class f2 implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f10793a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f10794b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Iterator f10795c;
    final /* synthetic */ h2 d;

    /* synthetic */ f2(h2 h2Var, x46 x46Var) {
        this.d = h2Var;
    }

    private final Iterator a() {
        if (this.f10795c == null) {
            this.f10795c = this.d.f10807c.entrySet().iterator();
        }
        return this.f10795c;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i = this.f10793a + 1;
        h2 h2Var = this.d;
        if (i >= h2Var.f10806b) {
            return !h2Var.f10807c.isEmpty() && a().hasNext();
        }
        return true;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        this.f10794b = true;
        int i = this.f10793a + 1;
        this.f10793a = i;
        h2 h2Var = this.d;
        return i < h2Var.f10806b ? (e2) h2Var.f10805a[i] : (Map.Entry) a().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f10794b) {
            throw new IllegalStateException("remove() was called before next()");
        }
        this.f10794b = false;
        this.d.o();
        int i = this.f10793a;
        h2 h2Var = this.d;
        if (i >= h2Var.f10806b) {
            a().remove();
        } else {
            this.f10793a = i - 1;
            h2Var.m(i);
        }
    }
}
