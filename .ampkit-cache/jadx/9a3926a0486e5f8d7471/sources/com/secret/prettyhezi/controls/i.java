package com.secret.prettyhezi.controls;

import android.content.Context;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.secret.prettyhezi.R;

/* JADX INFO: loaded from: classes.dex */
public class i extends RelativeLayout {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    z f8477b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f8478c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public TextView f8479d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    com.secret.prettyhezi.e f8480e;

    class a extends g4.e {
        a() {
        }

        @Override // g4.e
        protected void a(View view) {
            i.this.b(!r3.f8478c, null);
        }
    }

    public i(Context context, String str) {
        super(context);
        this.f8478c = false;
        this.f8477b = new z(context, R.drawable.ic_dropdown);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(g4.h.r(20.0f), g4.h.r(20.0f));
        layoutParams.addRule(11, -1);
        layoutParams.addRule(15, -1);
        layoutParams.rightMargin = g4.h.r(4.0f);
        addView(this.f8477b, layoutParams);
        TextView textViewC = g4.d.c(context, 16, -16777216, str, 17);
        this.f8479d = textViewC;
        addView(textViewC, new RelativeLayout.LayoutParams(-1, -1));
        setBackground(g4.h.d(g4.h.c(0, 5.0f, -7829368, 1.0f), g4.h.c(-3355444, 5.0f, -7829368, 1.0f)));
        setOnClickListener(new a());
        b(false, str);
    }

    public void a(com.secret.prettyhezi.e eVar) {
        this.f8480e = eVar;
    }

    public void b(boolean z5, String str) {
        this.f8478c = z5;
        this.f8477b.setRotation(z5 ? 180.0f : 0.0f);
        if (str != null) {
            this.f8479d.setText(str);
        }
        com.secret.prettyhezi.e eVar = this.f8480e;
        if (eVar != null) {
            eVar.a(z5 ? 1 : 0);
        }
    }
}
