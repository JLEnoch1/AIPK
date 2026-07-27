package com.google.android.exoplayer2.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import com.google.android.exoplayer2.ui.SubtitleView;
import e2.b;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class a extends View implements SubtitleView.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f4654b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List f4655c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f4656d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f4657e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private e2.a f4658f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f4659g;

    public a(Context context) {
        this(context, null);
    }

    private static e2.b b(e2.b bVar) {
        b.C0158b c0158bN = bVar.a().j(-3.4028235E38f).k(Integer.MIN_VALUE).n(null);
        if (bVar.f9645e == 0) {
            c0158bN.h(1.0f - bVar.f9644d, 0);
        } else {
            c0158bN.h((-bVar.f9644d) - 1.0f, 1);
        }
        int i6 = bVar.f9646f;
        if (i6 == 0) {
            c0158bN.i(2);
        } else if (i6 == 2) {
            c0158bN.i(0);
        }
        return c0158bN.a();
    }

    @Override // com.google.android.exoplayer2.ui.SubtitleView.a
    public void a(List list, e2.a aVar, float f6, int i6, float f7) {
        this.f4655c = list;
        this.f4658f = aVar;
        this.f4657e = f6;
        this.f4656d = i6;
        this.f4659g = f7;
        while (this.f4654b.size() < list.size()) {
            this.f4654b.add(new f(getContext()));
        }
        invalidate();
    }

    @Override // android.view.View
    public void dispatchDraw(Canvas canvas) {
        List list = this.f4655c;
        if (list.isEmpty()) {
            return;
        }
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int width = getWidth() - getPaddingRight();
        int paddingBottom = height - getPaddingBottom();
        if (paddingBottom <= paddingTop || width <= paddingLeft) {
            return;
        }
        int i6 = paddingBottom - paddingTop;
        float fA = g.a(this.f4656d, this.f4657e, height, i6);
        if (fA <= 0.0f) {
            return;
        }
        int size = list.size();
        int i7 = 0;
        while (i7 < size) {
            e2.b bVarB = (e2.b) list.get(i7);
            if (bVarB.f9655o != Integer.MIN_VALUE) {
                bVarB = b(bVarB);
            }
            e2.b bVar = bVarB;
            int i8 = paddingBottom;
            ((f) this.f4654b.get(i7)).b(bVar, this.f4658f, fA, g.a(bVar.f9653m, bVar.f9654n, height, i6), this.f4659g, canvas, paddingLeft, paddingTop, width, i8);
            i7++;
            size = size;
            i6 = i6;
            paddingBottom = i8;
            width = width;
        }
    }

    public a(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f4654b = new ArrayList();
        this.f4655c = Collections.emptyList();
        this.f4656d = 0;
        this.f4657e = 0.0533f;
        this.f4658f = e2.a.f9633g;
        this.f4659g = 0.08f;
    }
}
