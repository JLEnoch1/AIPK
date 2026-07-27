package com.secret.SideMenu;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.secret.SideMenu.c;
import com.secret.prettyhezi.R;

/* JADX INFO: loaded from: classes.dex */
public class b extends ViewGroup {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f6077b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a f6078c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private View f6079d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private View f6080e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f6081f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f6082g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f6083h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f6084i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f6085j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Paint f6086k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f6087l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Drawable f6088m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private Drawable f6089n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f6090o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private float f6091p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f6092q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Bitmap f6093r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private View f6094s;

    public b(Context context) {
        this(context, null);
    }

    private int getSelectorTop() {
        return this.f6094s.getTop() + ((this.f6094s.getHeight() - this.f6093r.getHeight()) / 2);
    }

    public void a(View view, Canvas canvas, float f6) {
        int right;
        if (this.f6085j) {
            int right2 = 0;
            this.f6086k.setColor(Color.argb((int) (this.f6091p * 255.0f * Math.abs(1.0f - f6)), 0, 0, 0));
            int i6 = this.f6084i;
            if (i6 == 0) {
                right2 = view.getLeft() - getBehindWidth();
                right = view.getLeft();
            } else if (i6 == 1) {
                right2 = view.getRight();
                right = view.getRight() + getBehindWidth();
            } else if (i6 == 2) {
                canvas.drawRect(view.getLeft() - getBehindWidth(), 0.0f, view.getLeft(), getHeight(), this.f6086k);
                right2 = view.getRight();
                right = view.getRight() + getBehindWidth();
            } else {
                right = 0;
            }
            canvas.drawRect(right2, 0.0f, right, getHeight(), this.f6086k);
        }
    }

    public void b(View view, Canvas canvas, float f6) {
        View view2;
        Bitmap bitmap;
        int width;
        if (this.f6092q && this.f6093r != null && (view2 = this.f6094s) != null && ((String) view2.getTag(R.id.selected_view)).equals("CustomViewBehindSelectedView")) {
            canvas.save();
            int width2 = (int) (this.f6093r.getWidth() * f6);
            int i6 = this.f6084i;
            if (i6 != 0) {
                if (i6 == 1) {
                    int right = view.getRight();
                    int i7 = width2 + right;
                    canvas.clipRect(right, 0, i7, getHeight());
                    bitmap = this.f6093r;
                    width = i7 - bitmap.getWidth();
                }
                canvas.restore();
            }
            int left = view.getLeft();
            width = left - width2;
            canvas.clipRect(width, 0, left, getHeight());
            bitmap = this.f6093r;
            canvas.drawBitmap(bitmap, width, getSelectorTop(), (Paint) null);
            canvas.restore();
        }
    }

    public void c(View view, Canvas canvas) {
        int right;
        if (this.f6088m == null || this.f6090o <= 0) {
            return;
        }
        int i6 = this.f6084i;
        if (i6 == 0) {
            right = view.getLeft() - this.f6090o;
        } else if (i6 == 1) {
            right = view.getRight();
        } else if (i6 == 2) {
            if (this.f6089n != null) {
                int right2 = view.getRight();
                this.f6089n.setBounds(right2, 0, this.f6090o + right2, getHeight());
                this.f6089n.draw(canvas);
            }
            right = view.getLeft() - this.f6090o;
        } else {
            right = 0;
        }
        this.f6088m.setBounds(right, 0, this.f6090o + right, getHeight());
        this.f6088m.draw(canvas);
    }

    public int d(View view) {
        int i6 = this.f6084i;
        if (i6 == 0 || i6 == 2) {
            return view.getLeft() - getBehindWidth();
        }
        if (i6 == 1) {
            return view.getLeft();
        }
        return 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
    }

    public int e(View view) {
        int i6 = this.f6084i;
        if (i6 == 0) {
            return view.getLeft();
        }
        if (i6 == 1 || i6 == 2) {
            return view.getLeft() + getBehindWidth();
        }
        return 0;
    }

    public int f(View view, int i6) {
        int i7 = this.f6084i;
        if (i7 == 0) {
            if (i6 == 0) {
                return view.getLeft() - getBehindWidth();
            }
            if (i6 == 2) {
                return view.getLeft();
            }
        } else if (i7 == 1) {
            if (i6 == 0) {
                return view.getLeft();
            }
            if (i6 == 2) {
                return view.getLeft() + getBehindWidth();
            }
        } else if (i7 == 2) {
            if (i6 == 0) {
                return view.getLeft() - getBehindWidth();
            }
            if (i6 == 2) {
                return view.getLeft() + getBehindWidth();
            }
        }
        return view.getLeft();
    }

    public int g(int i6) {
        if (i6 > 1) {
            i6 = 2;
        } else if (i6 < 1) {
            i6 = 0;
        }
        int i7 = this.f6084i;
        if (i7 == 0 && i6 > 1) {
            return 0;
        }
        if (i7 != 1 || i6 >= 1) {
            return i6;
        }
        return 2;
    }

    public int getBehindWidth() {
        return this.f6079d.getWidth();
    }

    public View getContent() {
        return this.f6079d;
    }

    public int getMarginThreshold() {
        return this.f6081f;
    }

    public int getMode() {
        return this.f6084i;
    }

    public float getScrollScale() {
        return this.f6087l;
    }

    public View getSecondaryContent() {
        return this.f6080e;
    }

    public boolean h(View view, int i6) {
        int left = view.getLeft();
        int right = view.getRight();
        int i7 = this.f6084i;
        if (i7 == 0) {
            return i6 >= left && i6 <= this.f6081f + left;
        }
        if (i7 == 1) {
            return i6 <= right && i6 >= right - this.f6081f;
        }
        if (i7 == 2) {
            return (i6 >= left && i6 <= this.f6081f + left) || (i6 <= right && i6 >= right - this.f6081f);
        }
        return false;
    }

    public boolean i(float f6) {
        int i6 = this.f6084i;
        return i6 == 0 ? f6 > 0.0f : i6 == 1 ? f6 < 0.0f : i6 == 2;
    }

    public boolean j(float f6) {
        int i6 = this.f6084i;
        return i6 == 0 ? f6 < 0.0f : i6 == 1 ? f6 > 0.0f : i6 == 2;
    }

    public boolean k(View view, int i6, float f6) {
        int i7 = this.f6077b;
        return i7 != 0 ? i7 == 1 : l(view, i6, f6);
    }

    public boolean l(View view, int i6, float f6) {
        int i7 = this.f6084i;
        return (i7 == 0 || (i7 == 2 && i6 == 0)) ? f6 >= ((float) view.getLeft()) : (i7 == 1 || (i7 == 2 && i6 == 2)) && f6 <= ((float) view.getRight());
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m(View view, int i6, int i7) {
        float behindWidth;
        int i8 = this.f6084i;
        if (i8 != 0) {
            if (i8 != 1) {
                if (i8 == 2) {
                    this.f6079d.setVisibility(i6 >= view.getLeft() ? 4 : 0);
                    this.f6080e.setVisibility(i6 <= view.getLeft() ? 4 : 0);
                    i = i6 == 0 ? 4 : 0;
                    if (i6 <= view.getLeft()) {
                    }
                    scrollTo((int) behindWidth, i7);
                }
                if (i == 4) {
                    Log.v("CustomViewBehind", "behind INVISIBLE");
                }
                setVisibility(i);
            }
            if (i6 <= view.getLeft()) {
                i = 4;
            }
            behindWidth = (getBehindWidth() - getWidth()) + ((i6 - getBehindWidth()) * this.f6087l);
            scrollTo((int) behindWidth, i7);
            if (i == 4) {
            }
            setVisibility(i);
        }
        if (i6 >= view.getLeft()) {
            i = 4;
        }
        behindWidth = (i6 + getBehindWidth()) * this.f6087l;
        scrollTo((int) behindWidth, i7);
        if (i == 4) {
        }
        setVisibility(i);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.f6078c.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        int i10 = i8 - i6;
        int i11 = i9 - i7;
        this.f6079d.layout(0, 0, i10 - this.f6082g, i11);
        View view = this.f6080e;
        if (view != null) {
            view.layout(0, 0, i10 - this.f6082g, i11);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i6, int i7) {
        int defaultSize = View.getDefaultSize(0, i6);
        int defaultSize2 = View.getDefaultSize(0, i7);
        setMeasuredDimension(defaultSize, defaultSize2);
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i6, 0, defaultSize - this.f6082g);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i7, 0, defaultSize2);
        this.f6079d.measure(childMeasureSpec, childMeasureSpec2);
        View view = this.f6080e;
        if (view != null) {
            view.measure(childMeasureSpec, childMeasureSpec2);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return this.f6078c.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void scrollTo(int i6, int i7) {
        super.scrollTo(i6, i7);
    }

    public void setCanvasTransformer(c.InterfaceC0065c interfaceC0065c) {
    }

    public void setChildrenEnabled(boolean z5) {
        this.f6083h = z5;
    }

    public void setContent(View view) {
        View view2 = this.f6079d;
        if (view2 != null) {
            removeView(view2);
        }
        this.f6079d = view;
        addView(view);
    }

    public void setCustomViewAbove(a aVar) {
        this.f6078c = aVar;
    }

    public void setFadeDegree(float f6) {
        if (f6 > 1.0f || f6 < 0.0f) {
            throw new IllegalStateException("The BehindFadeDegree must be between 0.0f and 1.0f");
        }
        this.f6091p = f6;
    }

    public void setFadeEnabled(boolean z5) {
        this.f6085j = z5;
    }

    public void setMarginThreshold(int i6) {
        this.f6081f = i6;
    }

    public void setMode(int i6) {
        if (i6 == 0 || i6 == 1) {
            View view = this.f6079d;
            if (view != null) {
                view.setVisibility(0);
            }
            View view2 = this.f6080e;
            if (view2 != null) {
                view2.setVisibility(4);
            }
        }
        this.f6084i = i6;
    }

    public void setScrollScale(float f6) {
        this.f6087l = f6;
    }

    public void setSecondaryContent(View view) {
        View view2 = this.f6080e;
        if (view2 != null) {
            removeView(view2);
        }
        this.f6080e = view;
        addView(view);
    }

    public void setSecondaryShadowDrawable(Drawable drawable) {
        this.f6089n = drawable;
        invalidate();
    }

    public void setSelectedView(View view) {
        View view2 = this.f6094s;
        if (view2 != null) {
            view2.setTag(R.id.selected_view, null);
            this.f6094s = null;
        }
        if (view == null || view.getParent() == null) {
            return;
        }
        this.f6094s = view;
        view.setTag(R.id.selected_view, "CustomViewBehindSelectedView");
        invalidate();
    }

    public void setSelectorBitmap(Bitmap bitmap) {
        this.f6093r = bitmap;
        refreshDrawableState();
    }

    public void setSelectorEnabled(boolean z5) {
        this.f6092q = z5;
    }

    public void setShadowDrawable(Drawable drawable) {
        this.f6088m = drawable;
        invalidate();
    }

    public void setShadowWidth(int i6) {
        this.f6090o = i6;
        invalidate();
    }

    public void setTouchMode(int i6) {
        this.f6077b = i6;
    }

    public void setWidthOffset(int i6) {
        this.f6082g = i6;
        requestLayout();
    }

    public b(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f6077b = 0;
        this.f6086k = new Paint();
        this.f6092q = true;
        this.f6081f = (int) TypedValue.applyDimension(1, 48.0f, getResources().getDisplayMetrics());
    }
}
