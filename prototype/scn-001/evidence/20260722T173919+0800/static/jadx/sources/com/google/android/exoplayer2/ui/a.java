package com.google.android.exoplayer2.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ui.SubtitleView;
import defpackage.h60;
import defpackage.wu;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class a extends View implements SubtitleView.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<g> f10103a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<h60> f10104b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f10105c;
    private float d;
    private wu e;
    private float f;

    public a(Context context) {
        this(context, null);
    }

    private static h60 a(h60 h60Var) {
        h60.b bVarP = h60Var.b().k(-3.4028235E38f).l(Integer.MIN_VALUE).p(null);
        if (h60Var.f == 0) {
            bVarP.h(1.0f - h60Var.e, 0);
        } else {
            bVarP.h((-h60Var.e) - 1.0f, 1);
        }
        int i = h60Var.g;
        if (i == 0) {
            bVarP.i(2);
        } else if (i == 2) {
            bVarP.i(0);
        }
        return bVarP.a();
    }

    @Override // android.view.View
    public void dispatchDraw(Canvas canvas) {
        List<h60> list = this.f10104b;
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
        int i = paddingBottom - paddingTop;
        float fH = j.h(this.f10105c, this.d, height, i);
        if (fH <= 0.0f) {
            return;
        }
        int size = list.size();
        int i2 = 0;
        while (i2 < size) {
            h60 h60VarA = list.get(i2);
            if (h60VarA.p != Integer.MIN_VALUE) {
                h60VarA = a(h60VarA);
            }
            h60 h60Var = h60VarA;
            int i3 = paddingBottom;
            this.f10103a.get(i2).b(h60Var, this.e, fH, j.h(h60Var.n, h60Var.o, height, i), this.f, canvas, paddingLeft, paddingTop, width, i3);
            i2++;
            size = size;
            i = i;
            paddingBottom = i3;
            width = width;
        }
    }

    @Override // com.google.android.exoplayer2.ui.SubtitleView.a
    public void update(List<h60> list, wu wuVar, float f, int i, float f2) {
        this.f10104b = list;
        this.e = wuVar;
        this.d = f;
        this.f10105c = i;
        this.f = f2;
        while (this.f10103a.size() < list.size()) {
            this.f10103a.add(new g(getContext()));
        }
        invalidate();
    }

    public a(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f10103a = new ArrayList();
        this.f10104b = Collections.emptyList();
        this.f10105c = 0;
        this.d = 0.0533f;
        this.e = wu.g;
        this.f = 0.08f;
    }
}
