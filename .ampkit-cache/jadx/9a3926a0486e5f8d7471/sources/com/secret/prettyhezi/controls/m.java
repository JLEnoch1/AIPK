package com.secret.prettyhezi.controls;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.Switch;
import com.secret.prettyhezi.Yclh4J3zF;

/* JADX INFO: loaded from: classes.dex */
public class m extends LinearLayout {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Switch f8532b;

    public m(Context context, String str, int i6, int i7) {
        super(context);
        setOrientation(0);
        setGravity(16);
        setPadding(Yclh4J3zF.j0(i6), 0, Yclh4J3zF.j0(i7), 0);
        View viewB = g4.d.b(context, 16.0f, -16777216, str);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2);
        layoutParams.weight = 1.0f;
        addView(viewB, layoutParams);
        this.f8532b = new Switch(context);
        ViewGroup.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(g4.h.r(50.0f), g4.h.r(24.0f));
        this.f8532b.setTextSize(16.0f);
        addView(this.f8532b, layoutParams2);
        this.f8532b.setChecked(false);
    }
}
