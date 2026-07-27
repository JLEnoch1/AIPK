package com.google.android.material.textview;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.widget.n0;
import e3.b;
import e3.c;
import u2.a;
import u2.j;

/* JADX INFO: loaded from: classes.dex */
public class MaterialTextView extends n0 {
    public MaterialTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.textViewStyle);
    }

    private void f(Resources.Theme theme, int i6) {
        TypedArray typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(i6, j.S2);
        int i7 = i(getContext(), typedArrayObtainStyledAttributes, j.U2, j.V2);
        typedArrayObtainStyledAttributes.recycle();
        if (i7 >= 0) {
            setLineHeight(i7);
        }
    }

    private static boolean g(Context context) {
        return b.b(context, a.A, true);
    }

    private static int h(Resources.Theme theme, AttributeSet attributeSet, int i6, int i7) {
        TypedArray typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(attributeSet, j.W2, i6, i7);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(j.X2, -1);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId;
    }

    private static int i(Context context, TypedArray typedArray, int... iArr) {
        int iC = -1;
        for (int i6 = 0; i6 < iArr.length && iC < 0; i6++) {
            iC = c.c(context, typedArray, iArr[i6], -1);
        }
        return iC;
    }

    private static boolean j(Context context, Resources.Theme theme, AttributeSet attributeSet, int i6, int i7) {
        TypedArray typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(attributeSet, j.W2, i6, i7);
        int i8 = i(context, typedArrayObtainStyledAttributes, j.Y2, j.Z2);
        typedArrayObtainStyledAttributes.recycle();
        return i8 != -1;
    }

    @Override // androidx.appcompat.widget.n0, android.widget.TextView
    public void setTextAppearance(Context context, int i6) {
        super.setTextAppearance(context, i6);
        if (g(context)) {
            f(context.getTheme(), i6);
        }
    }

    public MaterialTextView(Context context, AttributeSet attributeSet, int i6) {
        this(context, attributeSet, i6, 0);
    }

    public MaterialTextView(Context context, AttributeSet attributeSet, int i6, int i7) {
        int iH;
        super(i3.a.c(context, attributeSet, i6, i7), attributeSet, i6);
        Context context2 = getContext();
        if (g(context2)) {
            Resources.Theme theme = context2.getTheme();
            if (j(context2, theme, attributeSet, i6, i7) || (iH = h(theme, attributeSet, i6, i7)) == -1) {
                return;
            }
            f(theme, iH);
        }
    }
}
