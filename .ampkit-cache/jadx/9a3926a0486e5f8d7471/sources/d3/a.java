package d3;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.widget.s;
import androidx.core.widget.d;
import com.google.android.material.internal.j;
import e3.c;
import u2.i;

/* JADX INFO: loaded from: classes.dex */
public class a extends s {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f9401g = i.f13844l;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int[][] f9402h = {new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ColorStateList f9403e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f9404f;

    public a(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, u2.a.f13723z);
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.f9403e == null) {
            int iC = y2.a.c(this, u2.a.f13704g);
            int iC2 = y2.a.c(this, u2.a.f13706i);
            int iC3 = y2.a.c(this, u2.a.f13709l);
            int[][] iArr = f9402h;
            int[] iArr2 = new int[iArr.length];
            iArr2[0] = y2.a.g(iC3, iC, 1.0f);
            iArr2[1] = y2.a.g(iC3, iC2, 0.54f);
            iArr2[2] = y2.a.g(iC3, iC2, 0.38f);
            iArr2[3] = y2.a.g(iC3, iC2, 0.38f);
            this.f9403e = new ColorStateList(iArr, iArr2);
        }
        return this.f9403e;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f9404f && d.b(this) == null) {
            setUseMaterialThemeColors(true);
        }
    }

    public void setUseMaterialThemeColors(boolean z5) {
        this.f9404f = z5;
        d.c(this, z5 ? getMaterialThemeColorsTintList() : null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public a(Context context, AttributeSet attributeSet, int i6) {
        int i7 = f9401g;
        super(i3.a.c(context, attributeSet, i6, i7), attributeSet, i6);
        Context context2 = getContext();
        TypedArray typedArrayH = j.h(context2, attributeSet, u2.j.M2, i6, i7, new int[0]);
        int i8 = u2.j.N2;
        if (typedArrayH.hasValue(i8)) {
            d.c(this, c.a(context2, typedArrayH, i8));
        }
        this.f9404f = typedArrayH.getBoolean(u2.j.O2, false);
        typedArrayH.recycle();
    }
}
