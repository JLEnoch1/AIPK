package com.google.android.material.timepicker;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Checkable;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.google.android.material.chip.Chip;
import com.google.android.material.textfield.TextInputLayout;
import e0.b0;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
class ChipTextInputComboView extends FrameLayout implements Checkable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Chip f5612b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final TextInputLayout f5613c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final EditText f5614d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TextWatcher f5615e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private TextView f5616f;

    private class b extends com.google.android.material.internal.i {
        private b() {
        }

        @Override // com.google.android.material.internal.i, android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (TextUtils.isEmpty(editable)) {
                ChipTextInputComboView.this.f5612b.setText(ChipTextInputComboView.this.d("00"));
            } else {
                ChipTextInputComboView.this.f5612b.setText(ChipTextInputComboView.this.d(editable));
            }
        }
    }

    public ChipTextInputComboView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String d(CharSequence charSequence) {
        return e.e(getResources(), charSequence);
    }

    private void h() {
        if (Build.VERSION.SDK_INT >= 24) {
            this.f5614d.setImeHintLocales(getContext().getResources().getConfiguration().getLocales());
        }
    }

    public void c(InputFilter inputFilter) {
        InputFilter[] filters = this.f5614d.getFilters();
        InputFilter[] inputFilterArr = (InputFilter[]) Arrays.copyOf(filters, filters.length + 1);
        inputFilterArr[filters.length] = inputFilter;
        this.f5614d.setFilters(inputFilterArr);
    }

    public TextInputLayout e() {
        return this.f5613c;
    }

    public void f(e0.a aVar) {
        b0.l0(this.f5612b, aVar);
    }

    public void g(CharSequence charSequence) {
        this.f5612b.setText(d(charSequence));
        if (TextUtils.isEmpty(this.f5614d.getText())) {
            return;
        }
        this.f5614d.removeTextChangedListener(this.f5615e);
        this.f5614d.setText((CharSequence) null);
        this.f5614d.addTextChangedListener(this.f5615e);
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.f5612b.isChecked();
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        h();
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z5) {
        this.f5612b.setChecked(z5);
        this.f5614d.setVisibility(z5 ? 0 : 4);
        this.f5612b.setVisibility(z5 ? 8 : 0);
        if (isChecked()) {
            this.f5614d.requestFocus();
            if (TextUtils.isEmpty(this.f5614d.getText())) {
                return;
            }
            EditText editText = this.f5614d;
            editText.setSelection(editText.getText().length());
        }
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f5612b.setOnClickListener(onClickListener);
    }

    @Override // android.view.View
    public void setTag(int i6, Object obj) {
        this.f5612b.setTag(i6, obj);
    }

    @Override // android.widget.Checkable
    public void toggle() {
        this.f5612b.toggle();
    }

    public ChipTextInputComboView(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        Chip chip = (Chip) layoutInflaterFrom.inflate(u2.g.f13797h, (ViewGroup) this, false);
        this.f5612b = chip;
        TextInputLayout textInputLayout = (TextInputLayout) layoutInflaterFrom.inflate(u2.g.f13798i, (ViewGroup) this, false);
        this.f5613c = textInputLayout;
        EditText editText = textInputLayout.getEditText();
        this.f5614d = editText;
        editText.setVisibility(4);
        b bVar = new b();
        this.f5615e = bVar;
        editText.addTextChangedListener(bVar);
        h();
        addView(chip);
        addView(textInputLayout);
        this.f5616f = (TextView) findViewById(u2.e.f13779q);
        editText.setSaveEnabled(false);
    }
}
