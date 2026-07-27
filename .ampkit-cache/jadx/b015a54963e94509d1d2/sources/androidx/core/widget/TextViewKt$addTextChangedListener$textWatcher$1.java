package androidx.core.widget;

import android.text.Editable;
import android.text.TextWatcher;
import defpackage.e31;
import defpackage.k34;
import defpackage.u31;

/* JADX INFO: loaded from: classes.dex */
public final class TextViewKt$addTextChangedListener$textWatcher$1 implements TextWatcher {
    final /* synthetic */ e31<Editable, k34> $afterTextChanged;
    final /* synthetic */ u31<CharSequence, Integer, Integer, Integer, k34> $beforeTextChanged;
    final /* synthetic */ u31<CharSequence, Integer, Integer, Integer, k34> $onTextChanged;

    /* JADX WARN: Multi-variable type inference failed */
    public TextViewKt$addTextChangedListener$textWatcher$1(e31<? super Editable, k34> e31Var, u31<? super CharSequence, ? super Integer, ? super Integer, ? super Integer, k34> u31Var, u31<? super CharSequence, ? super Integer, ? super Integer, ? super Integer, k34> u31Var2) {
        this.$afterTextChanged = e31Var;
        this.$beforeTextChanged = u31Var;
        this.$onTextChanged = u31Var2;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        this.$afterTextChanged.invoke(editable);
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        this.$beforeTextChanged.invoke(charSequence, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3));
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        this.$onTextChanged.invoke(charSequence, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3));
    }
}
