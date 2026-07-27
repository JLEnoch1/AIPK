package com.facebook.drawee.generic;

import android.R;
import android.content.res.Resources;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import defpackage.kz2;
import defpackage.vb3;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class b {
    public static final vb3.b t = vb3.b.f;
    public static final vb3.b u = vb3.b.g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Resources f9062a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f9063b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f9064c;
    private Drawable d;

    @Nullable
    private vb3.b e;
    private Drawable f;
    private vb3.b g;
    private Drawable h;
    private vb3.b i;
    private Drawable j;
    private vb3.b k;
    private vb3.b l;
    private Matrix m;
    private PointF n;
    private ColorFilter o;
    private Drawable p;
    private List<Drawable> q;
    private Drawable r;
    private RoundingParams s;

    public b(Resources resources) {
        this.f9062a = resources;
        s();
    }

    private void I() {
        List<Drawable> list = this.q;
        if (list != null) {
            Iterator<Drawable> it = list.iterator();
            while (it.hasNext()) {
                kz2.g(it.next());
            }
        }
    }

    private void s() {
        this.f9063b = 300;
        this.f9064c = 0.0f;
        this.d = null;
        vb3.b bVar = t;
        this.e = bVar;
        this.f = null;
        this.g = bVar;
        this.h = null;
        this.i = bVar;
        this.j = null;
        this.k = bVar;
        this.l = u;
        this.m = null;
        this.n = null;
        this.o = null;
        this.p = null;
        this.q = null;
        this.r = null;
        this.s = null;
    }

    public b A(@Nullable Drawable drawable) {
        this.d = drawable;
        return this;
    }

    public b B(@Nullable vb3.b bVar) {
        this.e = bVar;
        return this;
    }

    public b C(@Nullable Drawable drawable) {
        if (drawable == null) {
            this.r = null;
        } else {
            StateListDrawable stateListDrawable = new StateListDrawable();
            stateListDrawable.addState(new int[]{R.attr.state_pressed}, drawable);
            this.r = stateListDrawable;
        }
        return this;
    }

    public b D(@Nullable Drawable drawable) {
        this.j = drawable;
        return this;
    }

    public b E(@Nullable vb3.b bVar) {
        this.k = bVar;
        return this;
    }

    public b F(@Nullable Drawable drawable) {
        this.f = drawable;
        return this;
    }

    public b G(@Nullable vb3.b bVar) {
        this.g = bVar;
        return this;
    }

    public b H(@Nullable RoundingParams roundingParams) {
        this.s = roundingParams;
        return this;
    }

    public a a() {
        I();
        return new a(this);
    }

    @Nullable
    public ColorFilter b() {
        return this.o;
    }

    @Nullable
    public PointF c() {
        return this.n;
    }

    @Nullable
    public vb3.b d() {
        return this.l;
    }

    @Nullable
    public Drawable e() {
        return this.p;
    }

    public float f() {
        return this.f9064c;
    }

    public int g() {
        return this.f9063b;
    }

    public Resources getResources() {
        return this.f9062a;
    }

    @Nullable
    public Drawable h() {
        return this.h;
    }

    @Nullable
    public vb3.b i() {
        return this.i;
    }

    @Nullable
    public List<Drawable> j() {
        return this.q;
    }

    @Nullable
    public Drawable k() {
        return this.d;
    }

    @Nullable
    public vb3.b l() {
        return this.e;
    }

    @Nullable
    public Drawable m() {
        return this.r;
    }

    @Nullable
    public Drawable n() {
        return this.j;
    }

    @Nullable
    public vb3.b o() {
        return this.k;
    }

    @Nullable
    public Drawable p() {
        return this.f;
    }

    @Nullable
    public vb3.b q() {
        return this.g;
    }

    @Nullable
    public RoundingParams r() {
        return this.s;
    }

    public b t(@Nullable vb3.b bVar) {
        this.l = bVar;
        this.m = null;
        return this;
    }

    public b u(@Nullable Drawable drawable) {
        this.p = drawable;
        return this;
    }

    public b v(float f) {
        this.f9064c = f;
        return this;
    }

    public b w(int i) {
        this.f9063b = i;
        return this;
    }

    public b x(@Nullable Drawable drawable) {
        this.h = drawable;
        return this;
    }

    public b y(@Nullable vb3.b bVar) {
        this.i = bVar;
        return this;
    }

    public b z(@Nullable Drawable drawable) {
        if (drawable == null) {
            this.q = null;
        } else {
            this.q = Arrays.asList(drawable);
        }
        return this;
    }
}
