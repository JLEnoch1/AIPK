package com.flask.colorpicker;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.Iterator;
import s0.e;
import s0.g;
import s0.h;
import t0.d;

/* JADX INFO: loaded from: classes.dex */
public class a extends View {
    private int A;
    private int B;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Bitmap f3402b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Canvas f3403c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Bitmap f3404d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Canvas f3405e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f3406f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f3407g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f3408h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f3409i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f3410j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Integer[] f3411k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f3412l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Integer f3413m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private Integer f3414n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Paint f3415o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Paint f3416p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Paint f3417q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private s0.a f3418r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private ArrayList f3419s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private ArrayList f3420t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private v0.c f3421u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private v0.b f3422v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private EditText f3423w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private TextWatcher f3424x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private LinearLayout f3425y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private u0.c f3426z;

    /* JADX INFO: renamed from: com.flask.colorpicker.a$a, reason: collision with other inner class name */
    class C0034a implements TextWatcher {
        C0034a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i6, int i7, int i8) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i6, int i7, int i8) {
            try {
                a.this.g(Color.parseColor(charSequence.toString()), false);
            } catch (Exception e6) {
                e6.printStackTrace();
            }
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Object tag;
            if (view == null || (tag = view.getTag()) == null || !(tag instanceof Integer)) {
                return;
            }
            a.this.setSelectedColor(((Integer) tag).intValue());
        }
    }

    public enum c {
        FLOWER,
        CIRCLE;

        public static c indexOf(int i6) {
            if (i6 != 0 && i6 == 1) {
                return CIRCLE;
            }
            return FLOWER;
        }
    }

    public a(Context context) {
        super(context);
        this.f3407g = 8;
        this.f3408h = 1.0f;
        this.f3409i = 1.0f;
        this.f3410j = 0;
        this.f3411k = new Integer[]{null, null, null, null, null};
        this.f3412l = 0;
        this.f3415o = d.c().b(0).a();
        this.f3416p = d.c().b(0).a();
        this.f3417q = d.c().a();
        this.f3419s = new ArrayList();
        this.f3420t = new ArrayList();
        this.f3424x = new C0034a();
        f(context, null);
    }

    private void c() {
        this.f3403c.drawColor(0, PorterDuff.Mode.CLEAR);
        this.f3405e.drawColor(0, PorterDuff.Mode.CLEAR);
        if (this.f3426z == null) {
            return;
        }
        float width = this.f3403c.getWidth() / 2.0f;
        float f6 = (width - 1.5374999f) - (width / this.f3407g);
        u0.b bVarA = this.f3426z.a();
        bVarA.f13674a = this.f3407g;
        bVarA.f13675b = f6;
        bVarA.f13676c = (f6 / (r4 - 1)) / 2.0f;
        bVarA.f13677d = 1.5374999f;
        bVarA.f13678e = this.f3409i;
        bVarA.f13679f = this.f3408h;
        bVarA.f13680g = this.f3403c;
        this.f3426z.c(bVarA);
        this.f3426z.d();
    }

    private s0.a d(int i6) {
        float[] fArr = new float[3];
        Color.colorToHSV(i6, fArr);
        char c6 = 1;
        char c7 = 0;
        double dCos = ((double) fArr[1]) * Math.cos((((double) fArr[0]) * 3.141592653589793d) / 180.0d);
        double dSin = ((double) fArr[1]) * Math.sin((((double) fArr[0]) * 3.141592653589793d) / 180.0d);
        s0.a aVar = null;
        double d6 = Double.MAX_VALUE;
        for (s0.a aVar2 : this.f3426z.b()) {
            float[] fArrB = aVar2.b();
            double d7 = dSin;
            double dCos2 = ((double) fArrB[c6]) * Math.cos((((double) fArrB[c7]) * 3.141592653589793d) / 180.0d);
            double d8 = dCos - dCos2;
            double dSin2 = d7 - (((double) fArrB[1]) * Math.sin((((double) fArrB[0]) * 3.141592653589793d) / 180.0d));
            double d9 = (d8 * d8) + (dSin2 * dSin2);
            if (d9 < d6) {
                d6 = d9;
                aVar = aVar2;
            }
            dSin = d7;
            c6 = 1;
            c7 = 0;
        }
        return aVar;
    }

    private s0.a e(float f6, float f7) {
        s0.a aVar = null;
        double d6 = Double.MAX_VALUE;
        for (s0.a aVar2 : this.f3426z.b()) {
            double dG = aVar2.g(f6, f7);
            if (d6 > dG) {
                aVar = aVar2;
                d6 = dG;
            }
        }
        return aVar;
    }

    private void f(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, g.f13383s);
        this.f3407g = typedArrayObtainStyledAttributes.getInt(g.f13385u, 10);
        this.f3413m = Integer.valueOf(typedArrayObtainStyledAttributes.getInt(g.f13386v, -1));
        this.f3414n = Integer.valueOf(typedArrayObtainStyledAttributes.getInt(g.f13388x, -1));
        u0.c cVarA = t0.c.a(c.indexOf(typedArrayObtainStyledAttributes.getInt(g.f13389y, 0)));
        this.A = typedArrayObtainStyledAttributes.getResourceId(g.f13384t, 0);
        this.B = typedArrayObtainStyledAttributes.getResourceId(g.f13387w, 0);
        setRenderer(cVarA);
        setDensity(this.f3407g);
        i(this.f3413m.intValue(), true);
        typedArrayObtainStyledAttributes.recycle();
    }

    private void k() {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (measuredHeight < measuredWidth) {
            measuredWidth = measuredHeight;
        }
        if (measuredWidth <= 0) {
            return;
        }
        Bitmap bitmap = this.f3402b;
        if (bitmap == null || bitmap.getWidth() != measuredWidth) {
            this.f3402b = Bitmap.createBitmap(measuredWidth, measuredWidth, Bitmap.Config.ARGB_8888);
            this.f3403c = new Canvas(this.f3402b);
            this.f3417q.setShader(d.b(26));
        }
        Bitmap bitmap2 = this.f3404d;
        if (bitmap2 == null || bitmap2.getWidth() != measuredWidth) {
            this.f3404d = Bitmap.createBitmap(measuredWidth, measuredWidth, Bitmap.Config.ARGB_8888);
            this.f3405e = new Canvas(this.f3404d);
        }
        c();
        invalidate();
    }

    private void setColorPreviewColor(int i6) {
        Integer[] numArr;
        int i7;
        LinearLayout linearLayout = this.f3425y;
        if (linearLayout == null || (numArr = this.f3411k) == null || (i7 = this.f3412l) > numArr.length || numArr[i7] == null || linearLayout.getChildCount() == 0 || this.f3425y.getVisibility() != 0) {
            return;
        }
        View childAt = this.f3425y.getChildAt(this.f3412l);
        if (childAt instanceof LinearLayout) {
            ((ImageView) ((LinearLayout) childAt).findViewById(e.f13361b)).setImageDrawable(new s0.b(i6));
        }
    }

    private void setColorText(int i6) {
        EditText editText = this.f3423w;
        if (editText == null) {
            return;
        }
        editText.setText(h.e(i6, this.f3422v != null));
    }

    private void setColorToSliders(int i6) {
        v0.c cVar = this.f3421u;
        if (cVar != null) {
            cVar.setColor(i6);
        }
        v0.b bVar = this.f3422v;
        if (bVar != null) {
            bVar.setColor(i6);
        }
    }

    private void setHighlightedColor(int i6) {
        int childCount = this.f3425y.getChildCount();
        if (childCount == 0 || this.f3425y.getVisibility() != 0) {
            return;
        }
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = this.f3425y.getChildAt(i7);
            if (childAt instanceof LinearLayout) {
                LinearLayout linearLayout = (LinearLayout) childAt;
                if (i7 == i6) {
                    linearLayout.setBackgroundColor(-1);
                } else {
                    linearLayout.setBackgroundColor(0);
                }
            }
        }
    }

    public void a(s0.c cVar) {
        this.f3420t.add(cVar);
    }

    protected void b(int i6, int i7) {
        ArrayList arrayList = this.f3419s;
        if (arrayList == null || i6 == i7) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            android.support.v4.media.a.a(it.next());
            try {
                throw null;
            } catch (Exception e6) {
                e6.printStackTrace();
            }
        }
    }

    public void g(int i6, boolean z5) {
        i(i6, z5);
        k();
        invalidate();
    }

    public Integer[] getAllColors() {
        return this.f3411k;
    }

    public int getSelectedColor() {
        s0.a aVar = this.f3418r;
        return h.a(this.f3409i, aVar != null ? h.c(aVar.a(), this.f3408h) : 0);
    }

    public void h(LinearLayout linearLayout, Integer num) {
        if (linearLayout == null) {
            return;
        }
        this.f3425y = linearLayout;
        if (num == null) {
            num = 0;
        }
        int childCount = linearLayout.getChildCount();
        if (childCount == 0 || linearLayout.getVisibility() != 0) {
            return;
        }
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = linearLayout.getChildAt(i6);
            if (childAt instanceof LinearLayout) {
                LinearLayout linearLayout2 = (LinearLayout) childAt;
                if (i6 == num.intValue()) {
                    linearLayout2.setBackgroundColor(-1);
                }
                ImageView imageView = (ImageView) linearLayout2.findViewById(e.f13361b);
                imageView.setClickable(true);
                imageView.setTag(Integer.valueOf(i6));
                imageView.setOnClickListener(new b());
            }
        }
    }

    public void i(int i6, boolean z5) {
        float[] fArr = new float[3];
        Color.colorToHSV(i6, fArr);
        this.f3409i = h.d(i6);
        this.f3408h = fArr[2];
        this.f3411k[this.f3412l] = Integer.valueOf(i6);
        this.f3413m = Integer.valueOf(i6);
        setColorPreviewColor(i6);
        setColorToSliders(i6);
        if (this.f3423w != null && z5) {
            setColorText(i6);
        }
        this.f3418r = d(i6);
    }

    public void j(Integer[] numArr, int i6) {
        this.f3411k = numArr;
        this.f3412l = i6;
        Integer num = numArr[i6];
        if (num == null) {
            num = -1;
        }
        i(num.intValue(), true);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        s0.a aVar;
        super.onDraw(canvas);
        canvas.drawColor(this.f3410j);
        float width = ((canvas.getWidth() / 1.025f) / this.f3407g) / 2.0f;
        if (this.f3402b == null || (aVar = this.f3418r) == null) {
            return;
        }
        this.f3415o.setColor(Color.HSVToColor(aVar.c(this.f3408h)));
        this.f3415o.setAlpha((int) (this.f3409i * 255.0f));
        float f6 = 4.0f + width;
        this.f3405e.drawCircle(this.f3418r.d(), this.f3418r.e(), f6, this.f3417q);
        this.f3405e.drawCircle(this.f3418r.d(), this.f3418r.e(), f6, this.f3415o);
        this.f3416p = d.c().b(-1).e(Paint.Style.STROKE).d(0.5f * width).f(PorterDuff.Mode.CLEAR).a();
        if (this.f3406f) {
            this.f3403c.drawCircle(this.f3418r.d(), this.f3418r.e(), (this.f3416p.getStrokeWidth() / 2.0f) + width, this.f3416p);
        }
        canvas.drawBitmap(this.f3402b, 0.0f, 0.0f, (Paint) null);
        this.f3405e.drawCircle(this.f3418r.d(), this.f3418r.e(), width + (this.f3416p.getStrokeWidth() / 2.0f), this.f3416p);
        canvas.drawBitmap(this.f3404d, 0.0f, 0.0f, (Paint) null);
    }

    @Override // android.view.View
    protected void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        super.onLayout(z5, i6, i7, i8, i9);
        if (this.A != 0) {
            setAlphaSlider((v0.b) getRootView().findViewById(this.A));
        }
        if (this.B != 0) {
            setLightnessSlider((v0.c) getRootView().findViewById(this.B));
        }
        k();
        this.f3418r = d(this.f3413m.intValue());
    }

    @Override // android.view.View
    protected void onMeasure(int i6, int i7) {
        super.onMeasure(i6, i7);
        int mode = View.MeasureSpec.getMode(i6);
        if (mode != 0) {
            i6 = (mode == Integer.MIN_VALUE || mode == 1073741824) ? View.MeasureSpec.getSize(i6) : 0;
        }
        int mode2 = View.MeasureSpec.getMode(i7);
        if (mode2 != 0) {
            i7 = (mode2 == Integer.MIN_VALUE || mode2 == 1073741824) ? View.MeasureSpec.getSize(i7) : 0;
        }
        if (i7 < i6) {
            i6 = i7;
        }
        setMeasuredDimension(i6, i6);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i6, int i7, int i8, int i9) {
        super.onSizeChanged(i6, i7, i8, i9);
        k();
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x000a, code lost:
    
        if (r0 != 2) goto L21;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            int selectedColor = getSelectedColor();
            this.f3418r = e(motionEvent.getX(), motionEvent.getY());
            int selectedColor2 = getSelectedColor();
            b(selectedColor, selectedColor2);
            this.f3413m = Integer.valueOf(selectedColor2);
            setColorToSliders(selectedColor2);
            k();
            invalidate();
        } else if (action == 1) {
            int selectedColor3 = getSelectedColor();
            ArrayList arrayList = this.f3420t;
            if (arrayList != null) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    try {
                        ((s0.c) it.next()).a(selectedColor3);
                    } catch (Exception e6) {
                        e6.printStackTrace();
                    }
                }
            }
            setColorToSliders(selectedColor3);
            setColorText(selectedColor3);
            setColorPreviewColor(selectedColor3);
            invalidate();
        }
        return true;
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z5) {
        super.onWindowFocusChanged(z5);
        k();
        this.f3418r = d(this.f3413m.intValue());
    }

    public void setAlphaSlider(v0.b bVar) {
        this.f3422v = bVar;
        if (bVar != null) {
            bVar.setColorPicker(this);
            this.f3422v.setColor(getSelectedColor());
        }
    }

    public void setAlphaValue(float f6) {
        Integer num;
        int selectedColor = getSelectedColor();
        this.f3409i = f6;
        Integer numValueOf = Integer.valueOf(Color.HSVToColor(h.b(f6), this.f3418r.c(this.f3408h)));
        this.f3413m = numValueOf;
        EditText editText = this.f3423w;
        if (editText != null) {
            editText.setText(h.e(numValueOf.intValue(), this.f3422v != null));
        }
        v0.c cVar = this.f3421u;
        if (cVar != null && (num = this.f3413m) != null) {
            cVar.setColor(num.intValue());
        }
        b(selectedColor, this.f3413m.intValue());
        k();
        invalidate();
    }

    public void setColorEdit(EditText editText) {
        this.f3423w = editText;
        if (editText != null) {
            editText.setVisibility(0);
            this.f3423w.addTextChangedListener(this.f3424x);
            setColorEditTextColor(this.f3414n.intValue());
        }
    }

    public void setColorEditTextColor(int i6) {
        this.f3414n = Integer.valueOf(i6);
        EditText editText = this.f3423w;
        if (editText != null) {
            editText.setTextColor(i6);
        }
    }

    public void setDensity(int i6) {
        this.f3407g = Math.max(2, i6);
        invalidate();
    }

    public void setLightness(float f6) {
        Integer num;
        int selectedColor = getSelectedColor();
        this.f3408h = f6;
        if (this.f3418r != null) {
            Integer numValueOf = Integer.valueOf(Color.HSVToColor(h.b(this.f3409i), this.f3418r.c(f6)));
            this.f3413m = numValueOf;
            EditText editText = this.f3423w;
            if (editText != null) {
                editText.setText(h.e(numValueOf.intValue(), this.f3422v != null));
            }
            v0.b bVar = this.f3422v;
            if (bVar != null && (num = this.f3413m) != null) {
                bVar.setColor(num.intValue());
            }
            b(selectedColor, this.f3413m.intValue());
            k();
            invalidate();
        }
    }

    public void setLightnessSlider(v0.c cVar) {
        this.f3421u = cVar;
        if (cVar != null) {
            cVar.setColorPicker(this);
            this.f3421u.setColor(getSelectedColor());
        }
    }

    public void setRenderer(u0.c cVar) {
        this.f3426z = cVar;
        invalidate();
    }

    public void setSelectedColor(int i6) {
        Integer[] numArr = this.f3411k;
        if (numArr == null || numArr.length < i6) {
            return;
        }
        this.f3412l = i6;
        setHighlightedColor(i6);
        Integer num = this.f3411k[i6];
        if (num == null) {
            return;
        }
        g(num.intValue(), true);
    }

    public void setShowBorder(boolean z5) {
        this.f3406f = z5;
    }
}
