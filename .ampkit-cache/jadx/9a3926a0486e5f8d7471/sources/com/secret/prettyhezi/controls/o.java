package com.secret.prettyhezi.controls;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class o extends ViewGroup {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List f8533b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f8534c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f8535d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f8536e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f8537f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f8538g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f8539h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f8540i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f8541j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f8542k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f8543l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f8544m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f8545n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Paint f8546o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Paint f8547p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private StringBuilder f8548q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private b f8549r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    boolean f8550s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    Runnable f8551t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    boolean f8552u;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            o.this.c(false);
            o.this.b();
        }
    }

    public interface b {
        void a(String str);

        void b();
    }

    private class c extends View {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f8554b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f8555c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f8556d;

        public c(Context context, int i6) {
            super(context);
            this.f8555c = false;
            this.f8556d = false;
            this.f8554b = i6;
            setBackgroundResource(o.this.f8536e);
        }

        public void a() {
            setBackgroundResource(this.f8556d ? this.f8555c ? o.this.f8539h : o.this.f8538g : this.f8555c ? o.this.f8537f : o.this.f8536e);
        }

        public int b() {
            return (getLeft() + getRight()) / 2;
        }

        public int c() {
            return (getTop() + getBottom()) / 2;
        }

        public int d() {
            return this.f8554b;
        }

        public boolean e() {
            return this.f8555c;
        }

        public void f(boolean z5) {
            if (this.f8556d != z5) {
                this.f8556d = z5;
                a();
            }
        }

        public void g(boolean z5) {
            if (this.f8555c != z5) {
                this.f8555c = z5;
                a();
            }
        }
    }

    public o(Context context) {
        super(context);
        this.f8533b = new ArrayList();
        this.f8548q = new StringBuilder();
        this.f8550s = false;
        this.f8551t = new a();
        this.f8552u = false;
    }

    private c j(float f6, float f7) {
        for (int i6 = 0; i6 < getChildCount(); i6++) {
            c cVar = (c) getChildAt(i6);
            if (f6 >= cVar.getLeft() - this.f8541j && f6 < cVar.getRight() + this.f8541j && f7 >= cVar.getTop() - this.f8541j && f7 < cVar.getBottom() + this.f8541j) {
                return cVar;
            }
        }
        return null;
    }

    private c k(c cVar, c cVar2) {
        int iD;
        if (cVar.d() > cVar2.d()) {
            cVar2 = cVar;
            cVar = cVar2;
        }
        if (cVar.d() % 3 == 1 && cVar2.d() - cVar.d() == 2) {
            iD = cVar.d();
        } else if (cVar.d() <= 3 && cVar2.d() - cVar.d() == 6) {
            iD = cVar.d() + 2;
        } else {
            if ((cVar.d() != 1 || cVar2.d() != 9) && (cVar.d() != 3 || cVar2.d() != 7)) {
                return null;
            }
            iD = 4;
        }
        return (c) getChildAt(iD);
    }

    public void a() {
        Paint paint = new Paint(4);
        this.f8546o = paint;
        paint.setStyle(Paint.Style.STROKE);
        this.f8546o.setStrokeWidth(this.f8544m);
        this.f8546o.setColor(this.f8542k);
        this.f8546o.setAntiAlias(true);
        Paint paint2 = new Paint(4);
        this.f8547p = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        this.f8547p.setStrokeWidth(this.f8544m);
        this.f8547p.setColor(this.f8543l);
        this.f8547p.setAntiAlias(true);
        int i6 = 0;
        while (i6 < 9) {
            i6++;
            addView(new c(getContext(), i6));
        }
        setWillNotDraw(false);
    }

    public void b() {
        this.f8533b.clear();
        for (int i6 = 0; i6 < getChildCount(); i6++) {
            ((c) getChildAt(i6)).g(false);
        }
        invalidate();
    }

    public void c(boolean z5) {
        if (this.f8552u == z5) {
            return;
        }
        this.f8552u = z5;
        for (int i6 = 0; i6 < getChildCount(); i6++) {
            ((c) getChildAt(i6)).f(z5);
        }
        if (z5) {
            postDelayed(this.f8551t, 2000L);
        } else {
            removeCallbacks(this.f8551t);
            b bVar = this.f8549r;
            if (bVar != null) {
                bVar.b();
            }
        }
        invalidate();
    }

    public void d(int i6, int i7, float f6) {
        this.f8542k = i6;
        this.f8543l = i7;
        this.f8544m = f6;
    }

    public void e(int i6, int i7, int i8, int i9, int i10) {
        this.f8536e = i6;
        this.f8538g = i7;
        this.f8537f = i8;
        this.f8539h = i9;
        this.f8540i = i10;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        Paint paint = this.f8552u ? this.f8547p : this.f8546o;
        for (int i6 = 1; i6 < this.f8533b.size(); i6++) {
            c cVar = (c) this.f8533b.get(i6 - 1);
            c cVar2 = (c) this.f8533b.get(i6);
            canvas.drawLine(cVar.b(), cVar.c(), cVar2.b(), cVar2.c(), paint);
        }
        if (this.f8533b.size() <= 0 || !this.f8550s) {
            return;
        }
        List list = this.f8533b;
        c cVar3 = (c) list.get(list.size() - 1);
        canvas.drawLine(cVar3.b(), cVar3.c(), this.f8534c, this.f8535d, paint);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        float f6;
        float f7;
        int i10;
        if (!z5 || this.f8540i <= 0.0f) {
            return;
        }
        int paddingLeft = ((i8 - i6) - getPaddingLeft()) - getPaddingRight();
        int paddingTop = ((i9 - i7) - getPaddingTop()) - getPaddingBottom();
        for (int i11 = 0; i11 < 9; i11++) {
            c cVar = (c) getChildAt(i11);
            int i12 = i11 / 3;
            int i13 = i11 % 3;
            if (i13 == 0) {
                i10 = 0;
            } else {
                if (i13 == 1) {
                    f6 = paddingLeft / 2;
                    f7 = this.f8540i / 2.0f;
                } else {
                    f6 = paddingLeft;
                    f7 = this.f8540i;
                }
                i10 = (int) (f6 - f7);
            }
            int i14 = i12 == 0 ? 0 : (int) (i12 == 1 ? (paddingTop / 2) - (this.f8540i / 2.0f) : paddingTop - this.f8540i);
            int paddingLeft2 = i10 + getPaddingLeft();
            int paddingTop2 = i14 + getPaddingTop();
            float f8 = this.f8540i;
            cVar.layout(paddingLeft2, paddingTop2, (int) (paddingLeft2 + f8), (int) (paddingTop2 + f8));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0012  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0050  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            if (motionEvent.getAction() == 0) {
                c(false);
                if (this.f8533b.size() > 0) {
                    b();
                }
            }
            this.f8550s = true;
            this.f8534c = motionEvent.getX();
            float y5 = motionEvent.getY();
            this.f8535d = y5;
            c cVarJ = j(this.f8534c, y5);
            if (cVarJ != null && !cVarJ.e()) {
                if (this.f8533b.size() > 0 && this.f8545n) {
                    List list = this.f8533b;
                    c cVarK = k((c) list.get(list.size() - 1), cVarJ);
                    if (cVarK != null && !cVarK.e()) {
                        cVarK.g(true);
                        this.f8533b.add(cVarK);
                    }
                }
                cVarJ.g(true);
                this.f8533b.add(cVarJ);
            }
            if (this.f8533b.size() > 0) {
                invalidate();
            }
        } else if (action == 1) {
            this.f8550s = false;
            if (this.f8533b.size() > 0) {
                if (this.f8549r != null) {
                    this.f8548q.setLength(0);
                    Iterator it = this.f8533b.iterator();
                    while (it.hasNext()) {
                        this.f8548q.append(((c) it.next()).d());
                    }
                    this.f8549r.a(this.f8548q.toString());
                }
                invalidate();
            }
        } else if (action != 2) {
            if (action == 3) {
            }
        }
        return true;
    }

    public void setCallBack(b bVar) {
        this.f8549r = bVar;
    }
}
