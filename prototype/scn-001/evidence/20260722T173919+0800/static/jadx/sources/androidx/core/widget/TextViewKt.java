package androidx.core.widget;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.TextView;
import com.umeng.ccg.a;
import defpackage.e31;
import defpackage.k34;
import defpackage.pn1;
import defpackage.u31;

/* JADX INFO: loaded from: classes.dex */
public final class TextViewKt {
    public static final TextWatcher addTextChangedListener(TextView textView, u31<? super CharSequence, ? super Integer, ? super Integer, ? super Integer, k34> u31Var, u31<? super CharSequence, ? super Integer, ? super Integer, ? super Integer, k34> u31Var2, e31<? super Editable, k34> e31Var) {
        pn1.f(textView, "<this>");
        pn1.f(u31Var, "beforeTextChanged");
        pn1.f(u31Var2, "onTextChanged");
        pn1.f(e31Var, "afterTextChanged");
        TextViewKt$addTextChangedListener$textWatcher$1 textViewKt$addTextChangedListener$textWatcher$1 = new TextViewKt$addTextChangedListener$textWatcher$1(e31Var, u31Var, u31Var2);
        textView.addTextChangedListener(textViewKt$addTextChangedListener$textWatcher$1);
        return textViewKt$addTextChangedListener$textWatcher$1;
    }

    public static /* synthetic */ TextWatcher addTextChangedListener$default(TextView textView, u31 u31Var, u31 u31Var2, e31 e31Var, int i, Object obj) {
        if ((i & 1) != 0) {
            u31Var = new u31<CharSequence, Integer, Integer, Integer, k34>() { // from class: androidx.core.widget.TextViewKt.addTextChangedListener.1
                @Override // defpackage.u31
                public /* bridge */ /* synthetic */ k34 invoke(CharSequence charSequence, Integer num, Integer num2, Integer num3) {
                    invoke(charSequence, num.intValue(), num2.intValue(), num3.intValue());
                    return k34.f23233a;
                }

                public final void invoke(CharSequence charSequence, int i2, int i3, int i4) {
                }
            };
        }
        if ((i & 2) != 0) {
            u31Var2 = new u31<CharSequence, Integer, Integer, Integer, k34>() { // from class: androidx.core.widget.TextViewKt.addTextChangedListener.2
                @Override // defpackage.u31
                public /* bridge */ /* synthetic */ k34 invoke(CharSequence charSequence, Integer num, Integer num2, Integer num3) {
                    invoke(charSequence, num.intValue(), num2.intValue(), num3.intValue());
                    return k34.f23233a;
                }

                public final void invoke(CharSequence charSequence, int i2, int i3, int i4) {
                }
            };
        }
        if ((i & 4) != 0) {
            e31Var = new e31<Editable, k34>() { // from class: androidx.core.widget.TextViewKt.addTextChangedListener.3
                @Override // defpackage.e31
                public /* bridge */ /* synthetic */ k34 invoke(Editable editable) {
                    invoke2(editable);
                    return k34.f23233a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Editable editable) {
                }
            };
        }
        pn1.f(textView, "<this>");
        pn1.f(u31Var, "beforeTextChanged");
        pn1.f(u31Var2, "onTextChanged");
        pn1.f(e31Var, "afterTextChanged");
        TextViewKt$addTextChangedListener$textWatcher$1 textViewKt$addTextChangedListener$textWatcher$1 = new TextViewKt$addTextChangedListener$textWatcher$1(e31Var, u31Var, u31Var2);
        textView.addTextChangedListener(textViewKt$addTextChangedListener$textWatcher$1);
        return textViewKt$addTextChangedListener$textWatcher$1;
    }

    public static final TextWatcher doAfterTextChanged(TextView textView, final e31<? super Editable, k34> e31Var) {
        pn1.f(textView, "<this>");
        pn1.f(e31Var, a.z);
        TextWatcher textWatcher = new TextWatcher() { // from class: androidx.core.widget.TextViewKt$doAfterTextChanged$$inlined$addTextChangedListener$default$1
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                e31Var.invoke(editable);
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }
        };
        textView.addTextChangedListener(textWatcher);
        return textWatcher;
    }

    public static final TextWatcher doBeforeTextChanged(TextView textView, final u31<? super CharSequence, ? super Integer, ? super Integer, ? super Integer, k34> u31Var) {
        pn1.f(textView, "<this>");
        pn1.f(u31Var, a.z);
        TextWatcher textWatcher = new TextWatcher() { // from class: androidx.core.widget.TextViewKt$doBeforeTextChanged$$inlined$addTextChangedListener$default$1
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                u31Var.invoke(charSequence, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3));
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }
        };
        textView.addTextChangedListener(textWatcher);
        return textWatcher;
    }

    public static final TextWatcher doOnTextChanged(TextView textView, final u31<? super CharSequence, ? super Integer, ? super Integer, ? super Integer, k34> u31Var) {
        pn1.f(textView, "<this>");
        pn1.f(u31Var, a.z);
        TextWatcher textWatcher = new TextWatcher() { // from class: androidx.core.widget.TextViewKt$doOnTextChanged$$inlined$addTextChangedListener$default$1
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                u31Var.invoke(charSequence, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3));
            }
        };
        textView.addTextChangedListener(textWatcher);
        return textWatcher;
    }
}
