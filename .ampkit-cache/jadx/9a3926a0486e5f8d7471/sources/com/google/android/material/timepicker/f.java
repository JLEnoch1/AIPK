package com.google.android.material.timepicker;

import android.view.accessibility.AccessibilityManager;
import com.google.android.material.timepicker.ClockHandView;
import com.google.android.material.timepicker.TimePickerView;

/* JADX INFO: loaded from: classes.dex */
class f implements ClockHandView.d, TimePickerView.g, TimePickerView.f, ClockHandView.c, g {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String[] f5678g = {"12", "1", "2", "3", "4", "5", "6", "7", "8", "9", "10", "11"};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String[] f5679h = {"00", "2", "4", "6", "8", "10", "12", "14", "16", "18", "20", "22"};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String[] f5680i = {"00", "5", "10", "15", "20", "25", "30", "35", "40", "45", "50", "55"};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TimePickerView f5681b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private e f5682c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f5683d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f5684e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f5685f = false;

    public f(TimePickerView timePickerView, e eVar) {
        this.f5681b = timePickerView;
        this.f5682c = eVar;
        j();
    }

    private int h() {
        return this.f5682c.f5673c == 1 ? 15 : 30;
    }

    private String[] i() {
        return this.f5682c.f5673c == 1 ? f5679h : f5678g;
    }

    private void k(int i6, int i7) {
        e eVar = this.f5682c;
        if (eVar.f5675e == i7 && eVar.f5674d == i6) {
            return;
        }
        this.f5681b.performHapticFeedback(4);
    }

    private void m() {
        TimePickerView timePickerView = this.f5681b;
        e eVar = this.f5682c;
        timePickerView.K(eVar.f5677g, eVar.g(), this.f5682c.f5675e);
    }

    private void n() {
        o(f5678g, "%d");
        o(f5679h, "%d");
        o(f5680i, "%02d");
    }

    private void o(String[] strArr, String str) {
        for (int i6 = 0; i6 < strArr.length; i6++) {
            strArr[i6] = e.f(this.f5681b.getResources(), strArr[i6], str);
        }
    }

    @Override // com.google.android.material.timepicker.g
    public void a() {
        this.f5681b.setVisibility(0);
    }

    @Override // com.google.android.material.timepicker.g
    public void b() {
        this.f5684e = this.f5682c.g() * h();
        e eVar = this.f5682c;
        this.f5683d = eVar.f5675e * 6;
        l(eVar.f5676f, false);
        m();
    }

    @Override // com.google.android.material.timepicker.ClockHandView.c
    public void c(float f6, boolean z5) {
        this.f5685f = true;
        e eVar = this.f5682c;
        int i6 = eVar.f5675e;
        int i7 = eVar.f5674d;
        if (eVar.f5676f == 10) {
            this.f5681b.z(this.f5684e, false);
            if (!((AccessibilityManager) u.c.f(this.f5681b.getContext(), AccessibilityManager.class)).isTouchExplorationEnabled()) {
                l(12, true);
            }
        } else {
            int iRound = Math.round(f6);
            if (!z5) {
                this.f5682c.l(((iRound + 15) / 30) * 5);
                this.f5683d = this.f5682c.f5675e * 6;
            }
            this.f5681b.z(this.f5683d, z5);
        }
        this.f5685f = false;
        m();
        k(i7, i6);
    }

    @Override // com.google.android.material.timepicker.TimePickerView.f
    public void d(int i6) {
        this.f5682c.m(i6);
    }

    @Override // com.google.android.material.timepicker.ClockHandView.d
    public void e(float f6, boolean z5) {
        if (this.f5685f) {
            return;
        }
        e eVar = this.f5682c;
        int i6 = eVar.f5674d;
        int i7 = eVar.f5675e;
        int iRound = Math.round(f6);
        e eVar2 = this.f5682c;
        if (eVar2.f5676f == 12) {
            eVar2.l((iRound + 3) / 6);
            this.f5683d = (float) Math.floor(this.f5682c.f5675e * 6);
        } else {
            this.f5682c.k((iRound + (h() / 2)) / h());
            this.f5684e = this.f5682c.g() * h();
        }
        if (z5) {
            return;
        }
        m();
        k(i6, i7);
    }

    @Override // com.google.android.material.timepicker.TimePickerView.g
    public void f(int i6) {
        l(i6, true);
    }

    @Override // com.google.android.material.timepicker.g
    public void g() {
        this.f5681b.setVisibility(8);
    }

    public void j() {
        if (this.f5682c.f5673c == 0) {
            this.f5681b.J();
        }
        this.f5681b.w(this);
        this.f5681b.F(this);
        this.f5681b.E(this);
        this.f5681b.C(this);
        n();
        b();
    }

    void l(int i6, boolean z5) {
        boolean z6 = i6 == 12;
        this.f5681b.y(z6);
        this.f5682c.f5676f = i6;
        this.f5681b.H(z6 ? f5680i : i(), z6 ? u2.h.f13819k : u2.h.f13817i);
        this.f5681b.z(z6 ? this.f5683d : this.f5684e, z5);
        this.f5681b.x(i6);
        this.f5681b.B(new b(this.f5681b.getContext(), u2.h.f13816h));
        this.f5681b.A(new b(this.f5681b.getContext(), u2.h.f13818j));
    }
}
