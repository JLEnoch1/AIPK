package com.secret.prettyhezi.Game;

import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.secret.prettyhezi.Yclh4J3zF;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public class a extends LinearLayout {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public TextView f6624b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TextView f6625c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public LinearLayout f6626d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public TextView f6627e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public TextView f6628f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public EditText f6629g;

    /* JADX INFO: renamed from: com.secret.prettyhezi.Game.a$a, reason: collision with other inner class name */
    class ViewOnClickListenerC0084a implements View.OnClickListener {
        ViewOnClickListenerC0084a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            a.this.c(false);
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            a.this.c(true);
        }
    }

    public a(Yclh4J3zF yclh4J3zF, String str, String str2) {
        super(yclh4J3zF);
        setOrientation(0);
        setGravity(17);
        TextView textViewB = g4.d.b(yclh4J3zF, 14.0f, -16777216, str);
        this.f6624b = textViewB;
        addView(textViewB, new LinearLayout.LayoutParams(-2, -2));
        LinearLayout linearLayout = new LinearLayout(yclh4J3zF);
        this.f6626d = linearLayout;
        linearLayout.setOrientation(0);
        this.f6626d.setGravity(16);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -1);
        int iR = g4.h.r(8.0f);
        layoutParams.rightMargin = iR;
        layoutParams.leftMargin = iR;
        addView(this.f6626d, layoutParams);
        this.f6626d.setBackground(g4.h.b(-16777216, 5.0f));
        TextView textViewC = g4.d.c(yclh4J3zF, 18, -1, "--", 17);
        this.f6628f = textViewC;
        this.f6626d.addView(textViewC, new LinearLayout.LayoutParams(g4.h.r(42.0f), -2));
        EditText editText = new EditText(yclh4J3zF);
        this.f6629g = editText;
        editText.setGravity(17);
        this.f6629g.setTextColor(-16777216);
        this.f6629g.setTextSize(20.0f);
        this.f6629g.setBackgroundColor(-1);
        this.f6629g.setInputType(2);
        com.secret.prettyhezi.controls.j.a(this.f6629g, 4, 2);
        this.f6629g.setPadding(0, 0, 0, 0);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(g4.h.r(66.0f), -1);
        int iR2 = g4.h.r(1.0f);
        layoutParams2.bottomMargin = iR2;
        layoutParams2.topMargin = iR2;
        this.f6626d.addView(this.f6629g, layoutParams2);
        TextView textViewC2 = g4.d.c(yclh4J3zF, 18, -1, k5.d.ANY_NON_NULL_MARKER, 17);
        this.f6627e = textViewC2;
        this.f6626d.addView(textViewC2, new LinearLayout.LayoutParams(g4.h.r(42.0f), -2));
        TextView textViewB2 = g4.d.b(yclh4J3zF, 14.0f, -16777216, str2);
        this.f6625c = textViewB2;
        addView(textViewB2, new LinearLayout.LayoutParams(-2, -2));
        this.f6628f.setOnClickListener(new ViewOnClickListenerC0084a());
        this.f6627e.setOnClickListener(new b());
        b();
    }

    public int a() {
        int i6 = Integer.parseInt(this.f6629g.getText().toString().trim());
        if (i6 <= 0) {
            return 0;
        }
        return i6;
    }

    public void b() {
        this.f6629g.setText("1");
    }

    void c(boolean z5) {
        int i6;
        String strTrim = this.f6629g.getText().toString().trim();
        int i7 = 0;
        if (!strTrim.isEmpty() && (i6 = Integer.parseInt(strTrim)) > 0) {
            i7 = i6;
        }
        if (z5 || i7 > 1) {
            int i8 = i7 + (z5 ? 1 : -1);
            this.f6629g.setText(HttpUrl.FRAGMENT_ENCODE_SET + i8);
        }
    }
}
