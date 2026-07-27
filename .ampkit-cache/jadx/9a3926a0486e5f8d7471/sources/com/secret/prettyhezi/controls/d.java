package com.secret.prettyhezi.controls;

import android.content.Context;
import android.graphics.Color;
import android.text.Editable;
import android.view.View;
import android.widget.EditText;
import android.widget.RelativeLayout;
import com.secret.prettyhezi.R;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public class d extends RelativeLayout {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public View f8425b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public EditText f8426c;

    class a extends g4.e {
        a() {
        }

        @Override // g4.e
        public void a(View view) {
            d.this.f8426c.setText(HttpUrl.FRAGMENT_ENCODE_SET);
            d.this.f8426c.requestFocus();
        }
    }

    class b extends e0 {
        b() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            d.this.f8425b.setVisibility(editable.toString().length() > 0 ? 0 : 8);
        }
    }

    public d(Context context) {
        super(context);
        a(context, 0, R.drawable.ic_clear_text);
    }

    void a(Context context, int i6, int i7) {
        setBackground(g4.h.b(Color.parseColor("#f2f2f2"), 4.0f));
        setPadding(g4.h.r(12.0f), 0, 0, 0);
        View view = new View(context);
        this.f8425b = view;
        view.setBackgroundResource(i7);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(g4.h.r(44.0f), g4.h.r(44.0f));
        layoutParams.addRule(11, 1);
        layoutParams.addRule(15, 1);
        addView(this.f8425b, layoutParams);
        this.f8425b.setId(101);
        this.f8425b.setVisibility(8);
        EditText editText = new EditText(context);
        this.f8426c = editText;
        editText.setBackground(null);
        this.f8426c.setGravity(16);
        this.f8426c.setSingleLine(true);
        this.f8426c.setPadding(0, 0, 0, 0);
        this.f8426c.setInputType(this.f8426c.getInputType() & (-524289));
        this.f8426c.setTextSize(16.0f);
        this.f8426c.setTextColor(-16777216);
        this.f8426c.setHintTextColor(Color.parseColor("#aaaaaa"));
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams2.addRule(0, this.f8425b.getId());
        layoutParams2.leftMargin = g4.h.r(i6);
        addView(this.f8426c, layoutParams2);
        this.f8425b.setOnClickListener(new a());
        this.f8426c.addTextChangedListener(new b());
    }

    public String getText() {
        return this.f8426c.getText().toString();
    }

    public void setMaxLength(int i6) {
        j.b(this.f8426c, i6);
    }

    public d(Context context, int i6) {
        super(context);
        a(context, i6, R.drawable.ic_clear_text);
    }
}
