package com.google.android.material.timepicker;

import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Checkable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.google.android.material.chip.Chip;
import com.google.android.material.timepicker.ClockHandView;
import e0.b0;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
class TimePickerView extends ConstraintLayout {
    private final ClockHandView A;
    private final ClockFaceView B;
    private final MaterialButtonToggleGroup C;
    private final View.OnClickListener D;
    private f E;
    private g F;
    private e G;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final Chip f5659y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final Chip f5660z;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (TimePickerView.this.F != null) {
                TimePickerView.this.F.f(((Integer) view.getTag(u2.e.O)).intValue());
            }
        }
    }

    class b implements MaterialButtonToggleGroup.e {
        b() {
        }

        @Override // com.google.android.material.button.MaterialButtonToggleGroup.e
        public void a(MaterialButtonToggleGroup materialButtonToggleGroup, int i6, boolean z5) {
            int i7 = i6 == u2.e.f13775m ? 1 : 0;
            if (TimePickerView.this.E == null || !z5) {
                return;
            }
            TimePickerView.this.E.d(i7);
        }
    }

    class c extends GestureDetector.SimpleOnGestureListener {
        c() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            boolean zOnDoubleTap = super.onDoubleTap(motionEvent);
            if (TimePickerView.this.G != null) {
                TimePickerView.this.G.a();
            }
            return zOnDoubleTap;
        }
    }

    class d implements View.OnTouchListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ GestureDetector f5664b;

        d(GestureDetector gestureDetector) {
            this.f5664b = gestureDetector;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (((Checkable) view).isChecked()) {
                return this.f5664b.onTouchEvent(motionEvent);
            }
            return false;
        }
    }

    interface e {
        void a();
    }

    interface f {
        void d(int i6);
    }

    interface g {
        void f(int i6);
    }

    public TimePickerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void G() {
        Chip chip = this.f5659y;
        int i6 = u2.e.O;
        chip.setTag(i6, 12);
        this.f5660z.setTag(i6, 10);
        this.f5659y.setOnClickListener(this.D);
        this.f5660z.setOnClickListener(this.D);
    }

    private void I() {
        d dVar = new d(new GestureDetector(getContext(), new c()));
        this.f5659y.setOnTouchListener(dVar);
        this.f5660z.setOnTouchListener(dVar);
    }

    private void L() {
        if (this.C.getVisibility() == 0) {
            androidx.constraintlayout.widget.d dVar = new androidx.constraintlayout.widget.d();
            dVar.g(this);
            dVar.e(u2.e.f13771i, b0.B(this) == 0 ? 2 : 1);
            dVar.c(this);
        }
    }

    public void A(e0.a aVar) {
        b0.l0(this.f5659y, aVar);
    }

    public void B(e0.a aVar) {
        b0.l0(this.f5660z, aVar);
    }

    public void C(ClockHandView.c cVar) {
        this.A.o(cVar);
    }

    void D(e eVar) {
        this.G = eVar;
    }

    void E(f fVar) {
        this.E = fVar;
    }

    void F(g gVar) {
        this.F = gVar;
    }

    public void H(String[] strArr, int i6) {
        this.B.F(strArr, i6);
    }

    public void J() {
        this.C.setVisibility(0);
    }

    public void K(int i6, int i7, int i8) {
        this.C.j(i6 == 1 ? u2.e.f13775m : u2.e.f13774l);
        Locale locale = getResources().getConfiguration().locale;
        String str = String.format(locale, "%02d", Integer.valueOf(i8));
        String str2 = String.format(locale, "%02d", Integer.valueOf(i7));
        this.f5659y.setText(str);
        this.f5660z.setText(str2);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        L();
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View view, int i6) {
        super.onVisibilityChanged(view, i6);
        if (view == this && i6 == 0) {
            L();
        }
    }

    public void w(ClockHandView.d dVar) {
        this.A.b(dVar);
    }

    public void x(int i6) {
        this.f5659y.setChecked(i6 == 12);
        this.f5660z.setChecked(i6 == 10);
    }

    public void y(boolean z5) {
        this.A.j(z5);
    }

    public void z(float f6, boolean z5) {
        this.A.m(f6, z5);
    }

    public TimePickerView(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        this.D = new a();
        LayoutInflater.from(context).inflate(u2.g.f13799j, this);
        this.B = (ClockFaceView) findViewById(u2.e.f13772j);
        MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) findViewById(u2.e.f13776n);
        this.C = materialButtonToggleGroup;
        materialButtonToggleGroup.g(new b());
        this.f5659y = (Chip) findViewById(u2.e.f13781s);
        this.f5660z = (Chip) findViewById(u2.e.f13778p);
        this.A = (ClockHandView) findViewById(u2.e.f13773k);
        I();
        G();
    }
}
