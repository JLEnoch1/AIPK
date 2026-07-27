package com.secret.prettyhezi.controls;

import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.secret.prettyhezi.Yclh4J3zF;

/* JADX INFO: loaded from: classes.dex */
public class w extends LinearLayout {
    public w(Yclh4J3zF yclh4J3zF) {
        super(yclh4J3zF);
        setLayoutParams(a());
    }

    public RelativeLayout.LayoutParams a() {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(13, 1);
        int iR = g4.h.r(20.0f);
        layoutParams.rightMargin = iR;
        layoutParams.leftMargin = iR;
        return layoutParams;
    }
}
