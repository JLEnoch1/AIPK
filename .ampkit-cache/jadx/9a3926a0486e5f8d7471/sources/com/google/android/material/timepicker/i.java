package com.google.android.material.timepicker;

import android.content.res.Resources;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.google.android.material.timepicker.TimePickerView;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
class i implements TimePickerView.g, g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final LinearLayout f5690b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e f5691c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final TextWatcher f5692d = new a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final TextWatcher f5693e = new b();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ChipTextInputComboView f5694f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final ChipTextInputComboView f5695g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final h f5696h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final EditText f5697i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final EditText f5698j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private MaterialButtonToggleGroup f5699k;

    class a extends com.google.android.material.internal.i {
        a() {
        }

        @Override // com.google.android.material.internal.i, android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            try {
                if (TextUtils.isEmpty(editable)) {
                    i.this.f5691c.l(0);
                } else {
                    i.this.f5691c.l(Integer.parseInt(editable.toString()));
                }
            } catch (NumberFormatException unused) {
            }
        }
    }

    class b extends com.google.android.material.internal.i {
        b() {
        }

        @Override // com.google.android.material.internal.i, android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            try {
                if (TextUtils.isEmpty(editable)) {
                    i.this.f5691c.k(0);
                } else {
                    i.this.f5691c.k(Integer.parseInt(editable.toString()));
                }
            } catch (NumberFormatException unused) {
            }
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            i.this.f(((Integer) view.getTag(u2.e.O)).intValue());
        }
    }

    class d implements MaterialButtonToggleGroup.e {
        d() {
        }

        @Override // com.google.android.material.button.MaterialButtonToggleGroup.e
        public void a(MaterialButtonToggleGroup materialButtonToggleGroup, int i6, boolean z5) {
            i.this.f5691c.m(i6 == u2.e.f13775m ? 1 : 0);
        }
    }

    public i(LinearLayout linearLayout, e eVar) {
        this.f5690b = linearLayout;
        this.f5691c = eVar;
        Resources resources = linearLayout.getResources();
        ChipTextInputComboView chipTextInputComboView = (ChipTextInputComboView) linearLayout.findViewById(u2.e.f13780r);
        this.f5694f = chipTextInputComboView;
        ChipTextInputComboView chipTextInputComboView2 = (ChipTextInputComboView) linearLayout.findViewById(u2.e.f13777o);
        this.f5695g = chipTextInputComboView2;
        int i6 = u2.e.f13779q;
        TextView textView = (TextView) chipTextInputComboView.findViewById(i6);
        TextView textView2 = (TextView) chipTextInputComboView2.findViewById(i6);
        textView.setText(resources.getString(u2.h.f13822n));
        textView2.setText(resources.getString(u2.h.f13821m));
        int i7 = u2.e.O;
        chipTextInputComboView.setTag(i7, 12);
        chipTextInputComboView2.setTag(i7, 10);
        if (eVar.f5673c == 0) {
            l();
        }
        c cVar = new c();
        chipTextInputComboView2.setOnClickListener(cVar);
        chipTextInputComboView.setOnClickListener(cVar);
        chipTextInputComboView2.c(eVar.h());
        chipTextInputComboView.c(eVar.i());
        this.f5697i = chipTextInputComboView2.e().getEditText();
        this.f5698j = chipTextInputComboView.e().getEditText();
        this.f5696h = new h(chipTextInputComboView2, chipTextInputComboView, eVar);
        chipTextInputComboView2.f(new com.google.android.material.timepicker.b(linearLayout.getContext(), u2.h.f13816h));
        chipTextInputComboView.f(new com.google.android.material.timepicker.b(linearLayout.getContext(), u2.h.f13818j));
        h();
    }

    private void d() {
        this.f5697i.addTextChangedListener(this.f5693e);
        this.f5698j.addTextChangedListener(this.f5692d);
    }

    private void i() {
        this.f5697i.removeTextChangedListener(this.f5693e);
        this.f5698j.removeTextChangedListener(this.f5692d);
    }

    private void k(e eVar) {
        i();
        Locale locale = this.f5690b.getResources().getConfiguration().locale;
        String str = String.format(locale, "%02d", Integer.valueOf(eVar.f5675e));
        String str2 = String.format(locale, "%02d", Integer.valueOf(eVar.g()));
        this.f5694f.g(str);
        this.f5695g.g(str2);
        d();
        m();
    }

    private void l() {
        MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) this.f5690b.findViewById(u2.e.f13776n);
        this.f5699k = materialButtonToggleGroup;
        materialButtonToggleGroup.g(new d());
        this.f5699k.setVisibility(0);
        m();
    }

    private void m() {
        MaterialButtonToggleGroup materialButtonToggleGroup = this.f5699k;
        if (materialButtonToggleGroup == null) {
            return;
        }
        materialButtonToggleGroup.j(this.f5691c.f5677g == 0 ? u2.e.f13774l : u2.e.f13775m);
    }

    @Override // com.google.android.material.timepicker.g
    public void a() {
        this.f5690b.setVisibility(0);
    }

    @Override // com.google.android.material.timepicker.g
    public void b() {
        k(this.f5691c);
    }

    public void e() {
        this.f5694f.setChecked(false);
        this.f5695g.setChecked(false);
    }

    @Override // com.google.android.material.timepicker.TimePickerView.g
    public void f(int i6) {
        this.f5691c.f5676f = i6;
        this.f5694f.setChecked(i6 == 12);
        this.f5695g.setChecked(i6 == 10);
        m();
    }

    @Override // com.google.android.material.timepicker.g
    public void g() {
        InputMethodManager inputMethodManager;
        View focusedChild = this.f5690b.getFocusedChild();
        if (focusedChild != null && (inputMethodManager = (InputMethodManager) u.c.f(this.f5690b.getContext(), InputMethodManager.class)) != null) {
            inputMethodManager.hideSoftInputFromWindow(focusedChild.getWindowToken(), 0);
        }
        this.f5690b.setVisibility(8);
    }

    public void h() {
        d();
        k(this.f5691c);
        this.f5696h.a();
    }

    public void j() {
        this.f5694f.setChecked(this.f5691c.f5676f == 12);
        this.f5695g.setChecked(this.f5691c.f5676f == 10);
    }
}
