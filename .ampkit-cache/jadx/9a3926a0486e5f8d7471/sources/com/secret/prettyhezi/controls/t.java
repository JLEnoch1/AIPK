package com.secret.prettyhezi.controls;

import android.content.Context;
import android.graphics.Color;
import android.text.Editable;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public class t extends LinearLayout {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    EditText f8586b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f8587c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    com.secret.prettyhezi.e f8588d;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int iA = t.this.a();
            if (iA > 1) {
                t.this.f8586b.setText(HttpUrl.FRAGMENT_ENCODE_SET + (iA - 1));
            }
        }
    }

    class b implements View.OnClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f8590b;

        b(int i6) {
            this.f8590b = i6;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int iA = t.this.a();
            if (iA < this.f8590b) {
                t.this.f8586b.setText(HttpUrl.FRAGMENT_ENCODE_SET + (iA + 1));
            }
        }
    }

    class c extends e0 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f8592b;

        c(int i6) {
            this.f8592b = i6;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            t tVar;
            int i6;
            String strTrim = t.this.f8586b.getText().toString().trim();
            if (strTrim.length() == 0) {
                t.this.f8586b.setText("1");
                tVar = t.this;
                i6 = 1;
            } else {
                int i7 = Integer.parseInt(strTrim);
                if (i7 <= this.f8592b) {
                    t.this.d(i7);
                    return;
                }
                t.this.f8586b.setText(HttpUrl.FRAGMENT_ENCODE_SET + this.f8592b);
                tVar = t.this;
                i6 = this.f8592b;
            }
            tVar.d(i6);
        }
    }

    public t(Context context, int i6) {
        super(context);
        this.f8588d = null;
        this.f8587c = i6;
        setOrientation(0);
        setGravity(17);
        setBackground(g4.h.c(Color.parseColor("#a0a0a0"), 4.0f, -16777216, 1.0f));
        setPadding(0, 0, 0, 0);
        TextView textViewC = g4.d.c(context, 18, -16777216, "-", 17);
        addView(textViewC, new LinearLayout.LayoutParams(g4.h.r(30.0f), g4.h.r(30.0f)));
        EditText editText = new EditText(context);
        this.f8586b = editText;
        editText.setTextSize(14.0f);
        this.f8586b.setTextColor(-16777216);
        this.f8586b.setGravity(17);
        this.f8586b.setText("1");
        this.f8586b.setInputType(2);
        this.f8586b.setBackground(g4.h.c(-1, 0.0f, -16777216, 1.0f));
        this.f8586b.setPadding(0, 0, 0, 0);
        j.a(this.f8586b, (i6 + HttpUrl.FRAGMENT_ENCODE_SET).length(), 2);
        addView(this.f8586b, new LinearLayout.LayoutParams(g4.h.r(50.0f), g4.h.r(30.0f)));
        TextView textViewC2 = g4.d.c(context, 18, -16777216, k5.d.ANY_NON_NULL_MARKER, 17);
        addView(textViewC2, new LinearLayout.LayoutParams(g4.h.r(30.0f), g4.h.r(30.0f)));
        textViewC.setOnClickListener(new a());
        textViewC2.setOnClickListener(new b(i6));
        this.f8586b.addTextChangedListener(new c(i6));
    }

    public int a() {
        String strTrim = this.f8586b.getText().toString().trim();
        if (strTrim.length() > 0) {
            return Integer.parseInt(strTrim);
        }
        return 1;
    }

    public void b(com.secret.prettyhezi.e eVar) {
        this.f8588d = eVar;
    }

    public void c(int i6) {
        this.f8586b.setText(HttpUrl.FRAGMENT_ENCODE_SET + i6);
    }

    void d(int i6) {
        com.secret.prettyhezi.e eVar = this.f8588d;
        if (eVar != null) {
            eVar.a(i6);
        }
    }
}
