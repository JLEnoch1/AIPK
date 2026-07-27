package com.google.android.material.timepicker;

import android.text.Editable;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import com.google.android.material.textfield.TextInputLayout;

/* JADX INFO: loaded from: classes.dex */
class h implements TextView.OnEditorActionListener, View.OnKeyListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ChipTextInputComboView f5686b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ChipTextInputComboView f5687c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final e f5688d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f5689e = false;

    h(ChipTextInputComboView chipTextInputComboView, ChipTextInputComboView chipTextInputComboView2, e eVar) {
        this.f5686b = chipTextInputComboView;
        this.f5687c = chipTextInputComboView2;
        this.f5688d = eVar;
    }

    private void b(int i6) {
        this.f5687c.setChecked(i6 == 12);
        this.f5686b.setChecked(i6 == 10);
        this.f5688d.f5676f = i6;
    }

    private boolean c(int i6, KeyEvent keyEvent, EditText editText) {
        Editable text = editText.getText();
        if (text == null) {
            return false;
        }
        if (!(i6 >= 7 && i6 <= 16 && keyEvent.getAction() == 1 && editText.getSelectionStart() == 2 && text.length() == 2)) {
            return false;
        }
        b(12);
        return true;
    }

    private boolean d(int i6, KeyEvent keyEvent, EditText editText) {
        if (!(i6 == 67 && keyEvent.getAction() == 0 && TextUtils.isEmpty(editText.getText()))) {
            return false;
        }
        b(10);
        return true;
    }

    public void a() {
        TextInputLayout textInputLayoutE = this.f5686b.e();
        TextInputLayout textInputLayoutE2 = this.f5687c.e();
        EditText editText = textInputLayoutE.getEditText();
        EditText editText2 = textInputLayoutE2.getEditText();
        editText.setImeOptions(268435461);
        editText2.setImeOptions(268435462);
        editText.setOnEditorActionListener(this);
        editText.setOnKeyListener(this);
        editText2.setOnKeyListener(this);
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public boolean onEditorAction(TextView textView, int i6, KeyEvent keyEvent) {
        boolean z5 = i6 == 5;
        if (z5) {
            b(12);
        }
        return z5;
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i6, KeyEvent keyEvent) {
        if (this.f5689e) {
            return false;
        }
        this.f5689e = true;
        EditText editText = (EditText) view;
        boolean zD = this.f5688d.f5676f == 12 ? d(i6, keyEvent, editText) : c(i6, keyEvent, editText);
        this.f5689e = false;
        return zD;
    }
}
