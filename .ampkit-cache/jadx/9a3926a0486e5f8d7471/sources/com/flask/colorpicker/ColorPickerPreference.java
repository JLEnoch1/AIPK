package com.flask.colorpicker;

import android.content.DialogInterface;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.preference.Preference;
import android.view.View;
import android.widget.ImageView;
import com.flask.colorpicker.a;
import s0.b;
import s0.e;

/* JADX INFO: loaded from: classes.dex */
public class ColorPickerPreference extends Preference {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected boolean f3390a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected boolean f3391b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected boolean f3392c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected int f3393d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected a.c f3394e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected int f3395f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f3396g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f3397h;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f3398k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f3399l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected ImageView f3400m;

    class a implements t0.a {
        a() {
        }

        @Override // t0.a
        public void a(DialogInterface dialogInterface, int i6, Integer[] numArr) {
            ColorPickerPreference.this.b(i6);
        }
    }

    public static int a(int i6, float f6) {
        return Color.argb(Color.alpha(i6), Math.max((int) (Color.red(i6) * f6), 0), Math.max((int) (Color.green(i6) * f6), 0), Math.max((int) (Color.blue(i6) * f6), 0));
    }

    public void b(int i6) {
        if (callChangeListener(Integer.valueOf(i6))) {
            this.f3393d = i6;
            persistInt(i6);
            notifyChanged();
        }
    }

    @Override // android.preference.Preference
    protected void onBindView(View view) {
        super.onBindView(view);
        int iA = isEnabled() ? this.f3393d : a(this.f3393d, 0.5f);
        ImageView imageView = (ImageView) view.findViewById(e.f13360a);
        this.f3400m = imageView;
        Drawable drawable = imageView.getDrawable();
        b bVar = (drawable == null || !(drawable instanceof b)) ? null : (b) drawable;
        if (bVar == null) {
            bVar = new b(iA);
        }
        this.f3400m.setImageDrawable(bVar);
    }

    @Override // android.preference.Preference
    protected void onClick() {
        t0.b bVarL = t0.b.s(getContext()).o(this.f3397h).h(this.f3393d).p(this.f3392c).r(this.f3394e).d(this.f3395f).q(this.f3396g).n(this.f3399l, new a()).l(this.f3398k, null);
        boolean z5 = this.f3390a;
        if (!z5 && !this.f3391b) {
            bVarL.j();
        } else if (!z5) {
            bVarL.i();
        } else if (!this.f3391b) {
            bVarL.b();
        }
        bVarL.c().show();
    }

    @Override // android.preference.Preference
    protected void onSetInitialValue(boolean z5, Object obj) {
        b(z5 ? getPersistedInt(0) : ((Integer) obj).intValue());
    }
}
