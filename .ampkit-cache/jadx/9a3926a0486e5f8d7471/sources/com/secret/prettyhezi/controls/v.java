package com.secret.prettyhezi.controls;

import android.content.Context;
import android.graphics.Color;
import android.text.InputFilter;
import android.view.View;
import android.widget.EditText;
import android.widget.RelativeLayout;
import com.secret.prettyhezi.R;

/* JADX INFO: loaded from: classes.dex */
public class v extends RelativeLayout {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public EditText f8594b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f8595c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    View f8596d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f8597e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f8598f;

    class a extends g4.e {
        a() {
        }

        @Override // g4.e
        public void a(View view) {
            v.this.setHidden(!r2.f8595c);
        }
    }

    public v(Context context, int i6) {
        this(context, i6, R.drawable.ic_password_see_on, R.drawable.ic_password_see);
    }

    public void setHidden(boolean z5) {
        EditText editText;
        int i6;
        this.f8595c = z5;
        int selectionStart = this.f8594b.getSelectionStart();
        int selectionEnd = this.f8594b.getSelectionEnd();
        if (z5) {
            this.f8596d.setBackgroundResource(this.f8598f);
            editText = this.f8594b;
            i6 = 129;
        } else {
            this.f8596d.setBackgroundResource(this.f8597e);
            editText = this.f8594b;
            i6 = 1;
        }
        editText.setInputType(i6);
        this.f8594b.setSelection(selectionStart, selectionEnd);
    }

    public void setMaxLength(int i6) {
        this.f8594b.setFilters(new InputFilter[]{new InputFilter.LengthFilter(i6)});
    }

    public v(Context context, int i6, int i7, int i8) {
        super(context);
        this.f8595c = true;
        this.f8597e = i7;
        this.f8598f = i8;
        setBackground(g4.h.b(Color.parseColor("#f2f2f2"), 4.0f));
        setPadding(g4.h.r(12.0f), 0, 0, 0);
        View view = new View(context);
        this.f8596d = view;
        view.setBackgroundResource(i8);
        View viewA = u.a(this.f8596d, 20, 20);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(g4.h.r(44.0f), g4.h.r(44.0f));
        layoutParams.addRule(11, 1);
        layoutParams.addRule(15, 1);
        addView(viewA, layoutParams);
        viewA.setId(101);
        EditText editText = new EditText(context);
        this.f8594b = editText;
        editText.setBackground(null);
        this.f8594b.setGravity(16);
        this.f8594b.setSingleLine(true);
        this.f8594b.setPadding(0, 0, 0, 0);
        this.f8594b.setTextSize(16.0f);
        this.f8594b.setTextColor(-16777216);
        this.f8594b.setHintTextColor(Color.parseColor("#aaaaaa"));
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams2.addRule(0, viewA.getId());
        layoutParams2.leftMargin = g4.h.r(i6);
        addView(this.f8594b, layoutParams2);
        this.f8594b.setInputType(129);
        viewA.setOnClickListener(new a());
    }
}
