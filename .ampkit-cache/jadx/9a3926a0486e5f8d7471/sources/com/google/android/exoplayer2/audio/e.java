package com.google.android.exoplayer2.audio;

import android.media.AudioAttributes;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final e f3479f = new b().a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3480a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3481b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3482c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f3483d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private AudioAttributes f3484e;

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f3485a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f3486b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f3487c = 1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f3488d = 1;

        public e a() {
            return new e(this.f3485a, this.f3486b, this.f3487c, this.f3488d);
        }
    }

    private e(int i6, int i7, int i8, int i9) {
        this.f3480a = i6;
        this.f3481b = i7;
        this.f3482c = i8;
        this.f3483d = i9;
    }

    public AudioAttributes a() {
        if (this.f3484e == null) {
            AudioAttributes.Builder usage = new AudioAttributes.Builder().setContentType(this.f3480a).setFlags(this.f3481b).setUsage(this.f3482c);
            if (com.google.android.exoplayer2.util.s0.f4801a >= 29) {
                usage.setAllowedCapturePolicy(this.f3483d);
            }
            this.f3484e = usage.build();
        }
        return this.f3484e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || e.class != obj.getClass()) {
            return false;
        }
        e eVar = (e) obj;
        return this.f3480a == eVar.f3480a && this.f3481b == eVar.f3481b && this.f3482c == eVar.f3482c && this.f3483d == eVar.f3483d;
    }

    public int hashCode() {
        return ((((((527 + this.f3480a) * 31) + this.f3481b) * 31) + this.f3482c) * 31) + this.f3483d;
    }
}
