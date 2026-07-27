package com.secret.prettyhezi;

import android.graphics.Color;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.secret.prettyhezi.controls.z;
import com.secret.prettyhezi.share.Fr0m1CD;

/* JADX INFO: loaded from: classes.dex */
public class q extends LinearLayout {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public TextView f8865b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    Yclh4J3zF f8866c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f8867d;

    class a extends g4.e {
        a() {
        }

        @Override // g4.e
        public void a(View view) {
            q.this.f8866c.N0(Fr0m1CD.class);
        }
    }

    public q(Yclh4J3zF yclh4J3zF) {
        super(yclh4J3zF);
        this.f8867d = false;
        this.f8866c = yclh4J3zF;
        setOrientation(0);
        setGravity(16);
        if (MainApplication.f6868r.a()) {
            View viewA = a(yclh4J3zF);
            addView(viewA);
            viewA.setOnClickListener(new a());
        }
        TextView textViewB = g4.d.b(yclh4J3zF, 14.0f, -1, k5.d.ANY_NON_NULL_MARKER + yclh4J3zF.t0(R.string.follow));
        this.f8865b = textViewB;
        textViewB.setGravity(17);
        this.f8865b.setBackground(g4.h.d(g4.h.b(-65536, 4.0f), g4.h.b(Color.parseColor("#aa0000"), 4.0f)));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(g4.h.r(68.0f), g4.h.r(30.0f));
        layoutParams.rightMargin = g4.h.r(18.0f);
        addView(this.f8865b, layoutParams);
    }

    static z a(Yclh4J3zF yclh4J3zF) {
        z zVar = new z(yclh4J3zF, R.drawable.ic_share);
        int iR = g4.h.r(8.0f);
        zVar.setPadding(iR, iR, iR, iR);
        zVar.setBackground(g4.h.d(null, g4.h.b(Color.parseColor("#cccccc"), 4.0f)));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(g4.h.r(42.0f), g4.h.r(42.0f));
        layoutParams.rightMargin = g4.h.r(12.0f);
        zVar.setLayoutParams(layoutParams);
        return zVar;
    }

    public void b(boolean z5) {
        String strT0;
        this.f8867d = z5;
        this.f8865b.setBackground(!z5 ? g4.h.d(g4.h.b(-65536, 4.0f), g4.h.b(Color.parseColor("#aa0000"), 4.0f)) : g4.h.d(g4.h.b(Color.parseColor("#aa0000"), 4.0f), g4.h.b(Color.parseColor("#dd0000"), 4.0f)));
        TextView textView = this.f8865b;
        if (z5) {
            strT0 = this.f8866c.t0(R.string.followed);
        } else {
            strT0 = k5.d.ANY_NON_NULL_MARKER + this.f8866c.t0(R.string.follow);
        }
        textView.setText(strT0);
    }
}
