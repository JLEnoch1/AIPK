package androidx.appcompat.widget;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
class h2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f934a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final View f935b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final TextView f936c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final WindowManager.LayoutParams f937d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Rect f938e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int[] f939f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int[] f940g;

    h2(Context context) {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.f937d = layoutParams;
        this.f938e = new Rect();
        this.f939f = new int[2];
        this.f940g = new int[2];
        this.f934a = context;
        View viewInflate = LayoutInflater.from(context).inflate(b.g.f2822s, (ViewGroup) null);
        this.f935b = viewInflate;
        this.f936c = (TextView) viewInflate.findViewById(b.f.f2796s);
        layoutParams.setTitle(getClass().getSimpleName());
        layoutParams.packageName = context.getPackageName();
        layoutParams.type = 1002;
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.format = -3;
        layoutParams.windowAnimations = b.i.f2836a;
        layoutParams.flags = 24;
    }

    private void a(View view, int i6, int i7, boolean z5, WindowManager.LayoutParams layoutParams) {
        int height;
        int i8;
        layoutParams.token = view.getApplicationWindowToken();
        int dimensionPixelOffset = this.f934a.getResources().getDimensionPixelOffset(b.d.f2749h);
        if (view.getWidth() < dimensionPixelOffset) {
            i6 = view.getWidth() / 2;
        }
        if (view.getHeight() >= dimensionPixelOffset) {
            int dimensionPixelOffset2 = this.f934a.getResources().getDimensionPixelOffset(b.d.f2748g);
            height = i7 + dimensionPixelOffset2;
            i8 = i7 - dimensionPixelOffset2;
        } else {
            height = view.getHeight();
            i8 = 0;
        }
        layoutParams.gravity = 49;
        int dimensionPixelOffset3 = this.f934a.getResources().getDimensionPixelOffset(z5 ? b.d.f2751j : b.d.f2750i);
        View viewB = b(view);
        if (viewB == null) {
            Log.e("TooltipPopup", "Cannot find app view");
            return;
        }
        viewB.getWindowVisibleDisplayFrame(this.f938e);
        Rect rect = this.f938e;
        if (rect.left < 0 && rect.top < 0) {
            Resources resources = this.f934a.getResources();
            int identifier = resources.getIdentifier("status_bar_height", "dimen", "android");
            int dimensionPixelSize = identifier != 0 ? resources.getDimensionPixelSize(identifier) : 0;
            DisplayMetrics displayMetrics = resources.getDisplayMetrics();
            this.f938e.set(0, dimensionPixelSize, displayMetrics.widthPixels, displayMetrics.heightPixels);
        }
        viewB.getLocationOnScreen(this.f940g);
        view.getLocationOnScreen(this.f939f);
        int[] iArr = this.f939f;
        int i9 = iArr[0];
        int[] iArr2 = this.f940g;
        int i10 = i9 - iArr2[0];
        iArr[0] = i10;
        iArr[1] = iArr[1] - iArr2[1];
        layoutParams.x = (i10 + i6) - (viewB.getWidth() / 2);
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        this.f935b.measure(iMakeMeasureSpec, iMakeMeasureSpec);
        int measuredHeight = this.f935b.getMeasuredHeight();
        int i11 = this.f939f[1];
        int i12 = ((i8 + i11) - dimensionPixelOffset3) - measuredHeight;
        int i13 = i11 + height + dimensionPixelOffset3;
        if (!z5 ? measuredHeight + i13 <= this.f938e.height() : i12 < 0) {
            layoutParams.y = i12;
        } else {
            layoutParams.y = i13;
        }
    }

    private static View b(View view) {
        View rootView = view.getRootView();
        ViewGroup.LayoutParams layoutParams = rootView.getLayoutParams();
        if ((layoutParams instanceof WindowManager.LayoutParams) && ((WindowManager.LayoutParams) layoutParams).type == 2) {
            return rootView;
        }
        for (Context context = view.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                return ((Activity) context).getWindow().getDecorView();
            }
        }
        return rootView;
    }

    void c() {
        if (d()) {
            ((WindowManager) this.f934a.getSystemService("window")).removeView(this.f935b);
        }
    }

    boolean d() {
        return this.f935b.getParent() != null;
    }

    void e(View view, int i6, int i7, boolean z5, CharSequence charSequence) {
        if (d()) {
            c();
        }
        this.f936c.setText(charSequence);
        a(view, i6, i7, z5, this.f937d);
        ((WindowManager) this.f934a.getSystemService("window")).addView(this.f935b, this.f937d);
    }
}
