package com.secret.prettyhezi.controls;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import com.secret.prettyhezi.R;

/* JADX INFO: loaded from: classes.dex */
public class c extends LinearLayout {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public View f8423b;

    class a extends g4.e {
        a() {
        }

        @Override // g4.e
        public void a(View view) {
            c.this.setSelected(!r2.isSelected());
        }
    }

    public c(Context context, int i6, int i7, int i8, String str) {
        super(context);
        setOrientation(0);
        setGravity(16);
        View view = new View(context);
        this.f8423b = view;
        view.setBackground(g4.h.a(i6, i7));
        float f6 = i8;
        addView(this.f8423b, new LinearLayout.LayoutParams(g4.h.r(f6), g4.h.r(f6)));
        if (str != null && !str.isEmpty()) {
            View viewB = g4.d.b(context, 14.0f, -16777216, str);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            layoutParams.leftMargin = g4.h.r(2.0f);
            addView(viewB, layoutParams);
        }
        setOnClickListener(new a());
    }

    public c(Context context, int i6, int i7, String str) {
        this(context, i6, i7, 36, str);
    }

    public c(Context context, String str) {
        this(context, R.drawable.check_normal, R.drawable.check_checked, str);
    }
}
