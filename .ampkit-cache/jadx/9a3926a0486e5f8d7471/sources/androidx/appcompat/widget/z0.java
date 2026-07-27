package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.TypedValue;
import android.widget.TextView;
import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
class z0 {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final RectF f1146l = new RectF();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static ConcurrentHashMap f1147m = new ConcurrentHashMap();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static ConcurrentHashMap f1148n = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f1149a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f1150b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f1151c = -1.0f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f1152d = -1.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f1153e = -1.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int[] f1154f = new int[0];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f1155g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private TextPaint f1156h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final TextView f1157i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Context f1158j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final c f1159k;

    private static class a extends c {
        a() {
        }

        @Override // androidx.appcompat.widget.z0.c
        void a(StaticLayout.Builder builder, TextView textView) {
            builder.setTextDirection((TextDirectionHeuristic) z0.o(textView, "getTextDirectionHeuristic", TextDirectionHeuristics.FIRSTSTRONG_LTR));
        }
    }

    private static class b extends a {
        b() {
        }

        @Override // androidx.appcompat.widget.z0.a, androidx.appcompat.widget.z0.c
        void a(StaticLayout.Builder builder, TextView textView) {
            builder.setTextDirection(textView.getTextDirectionHeuristic());
        }

        @Override // androidx.appcompat.widget.z0.c
        boolean b(TextView textView) {
            return textView.isHorizontallyScrollable();
        }
    }

    private static class c {
        c() {
        }

        void a(StaticLayout.Builder builder, TextView textView) {
        }

        boolean b(TextView textView) {
            return ((Boolean) z0.o(textView, "getHorizontallyScrolling", Boolean.FALSE)).booleanValue();
        }
    }

    z0(TextView textView) {
        this.f1157i = textView;
        this.f1158j = textView.getContext();
        int i6 = Build.VERSION.SDK_INT;
        this.f1159k = i6 >= 29 ? new b() : i6 >= 23 ? new a() : new c();
    }

    private boolean A() {
        return !(this.f1157i instanceof k);
    }

    private void B(float f6, float f7, float f8) {
        if (f6 <= 0.0f) {
            throw new IllegalArgumentException("Minimum auto-size text size (" + f6 + "px) is less or equal to (0px)");
        }
        if (f7 <= f6) {
            throw new IllegalArgumentException("Maximum auto-size text size (" + f7 + "px) is less or equal to minimum auto-size text size (" + f6 + "px)");
        }
        if (f8 <= 0.0f) {
            throw new IllegalArgumentException("The auto-size step granularity (" + f8 + "px) is less or equal to (0px)");
        }
        this.f1149a = 1;
        this.f1152d = f6;
        this.f1153e = f7;
        this.f1151c = f8;
        this.f1155g = false;
    }

    private int[] b(int[] iArr) {
        int length = iArr.length;
        if (length == 0) {
            return iArr;
        }
        Arrays.sort(iArr);
        ArrayList arrayList = new ArrayList();
        for (int i6 : iArr) {
            if (i6 > 0 && Collections.binarySearch(arrayList, Integer.valueOf(i6)) < 0) {
                arrayList.add(Integer.valueOf(i6));
            }
        }
        if (length == arrayList.size()) {
            return iArr;
        }
        int size = arrayList.size();
        int[] iArr2 = new int[size];
        for (int i7 = 0; i7 < size; i7++) {
            iArr2[i7] = ((Integer) arrayList.get(i7)).intValue();
        }
        return iArr2;
    }

    private void c() {
        this.f1149a = 0;
        this.f1152d = -1.0f;
        this.f1153e = -1.0f;
        this.f1151c = -1.0f;
        this.f1154f = new int[0];
        this.f1150b = false;
    }

    private StaticLayout e(CharSequence charSequence, Layout.Alignment alignment, int i6, int i7) {
        StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), this.f1156h, i6);
        StaticLayout.Builder hyphenationFrequency = builderObtain.setAlignment(alignment).setLineSpacing(this.f1157i.getLineSpacingExtra(), this.f1157i.getLineSpacingMultiplier()).setIncludePad(this.f1157i.getIncludeFontPadding()).setBreakStrategy(this.f1157i.getBreakStrategy()).setHyphenationFrequency(this.f1157i.getHyphenationFrequency());
        if (i7 == -1) {
            i7 = Integer.MAX_VALUE;
        }
        hyphenationFrequency.setMaxLines(i7);
        try {
            this.f1159k.a(builderObtain, this.f1157i);
        } catch (ClassCastException unused) {
            Log.w("ACTVAutoSizeHelper", "Failed to obtain TextDirectionHeuristic, auto size may be incorrect");
        }
        return builderObtain.build();
    }

    private StaticLayout f(CharSequence charSequence, Layout.Alignment alignment, int i6) {
        return new StaticLayout(charSequence, this.f1156h, i6, alignment, this.f1157i.getLineSpacingMultiplier(), this.f1157i.getLineSpacingExtra(), this.f1157i.getIncludeFontPadding());
    }

    private int g(RectF rectF) {
        int length = this.f1154f.length;
        if (length == 0) {
            throw new IllegalStateException("No available text sizes to choose from.");
        }
        int i6 = 1;
        int i7 = length - 1;
        int i8 = 0;
        while (i6 <= i7) {
            int i9 = (i6 + i7) / 2;
            if (z(this.f1154f[i9], rectF)) {
                int i10 = i9 + 1;
                i8 = i6;
                i6 = i10;
            } else {
                i8 = i9 - 1;
                i7 = i8;
            }
        }
        return this.f1154f[i8];
    }

    private static Method m(String str) {
        try {
            Method declaredMethod = (Method) f1147m.get(str);
            if (declaredMethod == null && (declaredMethod = TextView.class.getDeclaredMethod(str, new Class[0])) != null) {
                declaredMethod.setAccessible(true);
                f1147m.put(str, declaredMethod);
            }
            return declaredMethod;
        } catch (Exception e6) {
            Log.w("ACTVAutoSizeHelper", "Failed to retrieve TextView#" + str + "() method", e6);
            return null;
        }
    }

    static Object o(Object obj, String str, Object obj2) {
        try {
            return m(str).invoke(obj, new Object[0]);
        } catch (Exception e6) {
            Log.w("ACTVAutoSizeHelper", "Failed to invoke TextView#" + str + "() method", e6);
            return obj2;
        }
    }

    private void u(float f6) {
        if (f6 != this.f1157i.getPaint().getTextSize()) {
            this.f1157i.getPaint().setTextSize(f6);
            boolean zIsInLayout = this.f1157i.isInLayout();
            if (this.f1157i.getLayout() != null) {
                this.f1150b = false;
                try {
                    Method methodM = m("nullLayouts");
                    if (methodM != null) {
                        methodM.invoke(this.f1157i, new Object[0]);
                    }
                } catch (Exception e6) {
                    Log.w("ACTVAutoSizeHelper", "Failed to invoke TextView#nullLayouts() method", e6);
                }
                if (zIsInLayout) {
                    this.f1157i.forceLayout();
                } else {
                    this.f1157i.requestLayout();
                }
                this.f1157i.invalidate();
            }
        }
    }

    private boolean w() {
        if (A() && this.f1149a == 1) {
            if (!this.f1155g || this.f1154f.length == 0) {
                int iFloor = ((int) Math.floor((this.f1153e - this.f1152d) / this.f1151c)) + 1;
                int[] iArr = new int[iFloor];
                for (int i6 = 0; i6 < iFloor; i6++) {
                    iArr[i6] = Math.round(this.f1152d + (i6 * this.f1151c));
                }
                this.f1154f = b(iArr);
            }
            this.f1150b = true;
        } else {
            this.f1150b = false;
        }
        return this.f1150b;
    }

    private void x(TypedArray typedArray) {
        int length = typedArray.length();
        int[] iArr = new int[length];
        if (length > 0) {
            for (int i6 = 0; i6 < length; i6++) {
                iArr[i6] = typedArray.getDimensionPixelSize(i6, -1);
            }
            this.f1154f = b(iArr);
            y();
        }
    }

    private boolean y() {
        boolean z5 = this.f1154f.length > 0;
        this.f1155g = z5;
        if (z5) {
            this.f1149a = 1;
            this.f1152d = r0[0];
            this.f1153e = r0[r1 - 1];
            this.f1151c = -1.0f;
        }
        return z5;
    }

    private boolean z(int i6, RectF rectF) {
        CharSequence transformation;
        CharSequence text = this.f1157i.getText();
        TransformationMethod transformationMethod = this.f1157i.getTransformationMethod();
        if (transformationMethod != null && (transformation = transformationMethod.getTransformation(text, this.f1157i)) != null) {
            text = transformation;
        }
        int maxLines = this.f1157i.getMaxLines();
        n(i6);
        StaticLayout staticLayoutD = d(text, (Layout.Alignment) o(this.f1157i, "getLayoutAlignment", Layout.Alignment.ALIGN_NORMAL), Math.round(rectF.right), maxLines);
        return (maxLines == -1 || (staticLayoutD.getLineCount() <= maxLines && staticLayoutD.getLineEnd(staticLayoutD.getLineCount() - 1) == text.length())) && ((float) staticLayoutD.getHeight()) <= rectF.bottom;
    }

    void a() {
        if (p()) {
            if (this.f1150b) {
                if (this.f1157i.getMeasuredHeight() <= 0 || this.f1157i.getMeasuredWidth() <= 0) {
                    return;
                }
                int measuredWidth = this.f1159k.b(this.f1157i) ? 1048576 : (this.f1157i.getMeasuredWidth() - this.f1157i.getTotalPaddingLeft()) - this.f1157i.getTotalPaddingRight();
                int height = (this.f1157i.getHeight() - this.f1157i.getCompoundPaddingBottom()) - this.f1157i.getCompoundPaddingTop();
                if (measuredWidth <= 0 || height <= 0) {
                    return;
                }
                RectF rectF = f1146l;
                synchronized (rectF) {
                    rectF.setEmpty();
                    rectF.right = measuredWidth;
                    rectF.bottom = height;
                    float fG = g(rectF);
                    if (fG != this.f1157i.getTextSize()) {
                        v(0, fG);
                    }
                }
            }
            this.f1150b = true;
        }
    }

    StaticLayout d(CharSequence charSequence, Layout.Alignment alignment, int i6, int i7) {
        return Build.VERSION.SDK_INT >= 23 ? e(charSequence, alignment, i6, i7) : f(charSequence, alignment, i6);
    }

    int h() {
        return Math.round(this.f1153e);
    }

    int i() {
        return Math.round(this.f1152d);
    }

    int j() {
        return Math.round(this.f1151c);
    }

    int[] k() {
        return this.f1154f;
    }

    int l() {
        return this.f1149a;
    }

    void n(int i6) {
        TextPaint textPaint = this.f1156h;
        if (textPaint == null) {
            this.f1156h = new TextPaint();
        } else {
            textPaint.reset();
        }
        this.f1156h.set(this.f1157i.getPaint());
        this.f1156h.setTextSize(i6);
    }

    boolean p() {
        return A() && this.f1149a != 0;
    }

    void q(AttributeSet attributeSet, int i6) {
        int resourceId;
        Context context = this.f1158j;
        int[] iArr = b.j.f2881i0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i6, 0);
        TextView textView = this.f1157i;
        e0.b0.j0(textView, textView.getContext(), iArr, attributeSet, typedArrayObtainStyledAttributes, i6, 0);
        int i7 = b.j.f2906n0;
        if (typedArrayObtainStyledAttributes.hasValue(i7)) {
            this.f1149a = typedArrayObtainStyledAttributes.getInt(i7, 0);
        }
        int i8 = b.j.f2901m0;
        float dimension = typedArrayObtainStyledAttributes.hasValue(i8) ? typedArrayObtainStyledAttributes.getDimension(i8, -1.0f) : -1.0f;
        int i9 = b.j.f2891k0;
        float dimension2 = typedArrayObtainStyledAttributes.hasValue(i9) ? typedArrayObtainStyledAttributes.getDimension(i9, -1.0f) : -1.0f;
        int i10 = b.j.f2886j0;
        float dimension3 = typedArrayObtainStyledAttributes.hasValue(i10) ? typedArrayObtainStyledAttributes.getDimension(i10, -1.0f) : -1.0f;
        int i11 = b.j.f2896l0;
        if (typedArrayObtainStyledAttributes.hasValue(i11) && (resourceId = typedArrayObtainStyledAttributes.getResourceId(i11, 0)) > 0) {
            TypedArray typedArrayObtainTypedArray = typedArrayObtainStyledAttributes.getResources().obtainTypedArray(resourceId);
            x(typedArrayObtainTypedArray);
            typedArrayObtainTypedArray.recycle();
        }
        typedArrayObtainStyledAttributes.recycle();
        if (!A()) {
            this.f1149a = 0;
            return;
        }
        if (this.f1149a == 1) {
            if (!this.f1155g) {
                DisplayMetrics displayMetrics = this.f1158j.getResources().getDisplayMetrics();
                if (dimension2 == -1.0f) {
                    dimension2 = TypedValue.applyDimension(2, 12.0f, displayMetrics);
                }
                if (dimension3 == -1.0f) {
                    dimension3 = TypedValue.applyDimension(2, 112.0f, displayMetrics);
                }
                if (dimension == -1.0f) {
                    dimension = 1.0f;
                }
                B(dimension2, dimension3, dimension);
            }
            w();
        }
    }

    void r(int i6, int i7, int i8, int i9) {
        if (A()) {
            DisplayMetrics displayMetrics = this.f1158j.getResources().getDisplayMetrics();
            B(TypedValue.applyDimension(i9, i6, displayMetrics), TypedValue.applyDimension(i9, i7, displayMetrics), TypedValue.applyDimension(i9, i8, displayMetrics));
            if (w()) {
                a();
            }
        }
    }

    void s(int[] iArr, int i6) {
        if (A()) {
            int length = iArr.length;
            if (length > 0) {
                int[] iArrCopyOf = new int[length];
                if (i6 == 0) {
                    iArrCopyOf = Arrays.copyOf(iArr, length);
                } else {
                    DisplayMetrics displayMetrics = this.f1158j.getResources().getDisplayMetrics();
                    for (int i7 = 0; i7 < length; i7++) {
                        iArrCopyOf[i7] = Math.round(TypedValue.applyDimension(i6, iArr[i7], displayMetrics));
                    }
                }
                this.f1154f = b(iArrCopyOf);
                if (!y()) {
                    throw new IllegalArgumentException("None of the preset sizes is valid: " + Arrays.toString(iArr));
                }
            } else {
                this.f1155g = false;
            }
            if (w()) {
                a();
            }
        }
    }

    void t(int i6) {
        if (A()) {
            if (i6 == 0) {
                c();
                return;
            }
            if (i6 != 1) {
                throw new IllegalArgumentException("Unknown auto-size text type: " + i6);
            }
            DisplayMetrics displayMetrics = this.f1158j.getResources().getDisplayMetrics();
            B(TypedValue.applyDimension(2, 12.0f, displayMetrics), TypedValue.applyDimension(2, 112.0f, displayMetrics), 1.0f);
            if (w()) {
                a();
            }
        }
    }

    void v(int i6, float f6) {
        Context context = this.f1158j;
        u(TypedValue.applyDimension(i6, f6, (context == null ? Resources.getSystem() : context.getResources()).getDisplayMetrics()));
    }
}
