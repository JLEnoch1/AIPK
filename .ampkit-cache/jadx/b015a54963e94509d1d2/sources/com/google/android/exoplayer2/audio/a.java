package com.google.android.exoplayer2.audio;

import android.media.AudioAttributes;
import android.os.Bundle;
import androidx.annotation.DoNotInline;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.google.android.exoplayer2.audio.a;
import com.google.android.exoplayer2.g;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import defpackage.p54;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements com.google.android.exoplayer2.g {
    public static final a g = new e().a();
    private static final String h = p54.t0(0);
    private static final String i = p54.t0(1);
    private static final String j = p54.t0(2);
    private static final String k = p54.t0(3);
    private static final String l = p54.t0(4);
    public static final g.a<a> m = new g.a() { // from class: zg
        @Override // com.google.android.exoplayer2.g.a
        public final g a(Bundle bundle) {
            return a.c(bundle);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9301a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f9302b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f9303c;
    public final int d;
    public final int e;

    @Nullable
    private d f;

    @RequiresApi(29)
    private static final class b {
        @DoNotInline
        public static void a(AudioAttributes.Builder builder, int i) {
            builder.setAllowedCapturePolicy(i);
        }
    }

    @RequiresApi(32)
    private static final class c {
        @DoNotInline
        public static void a(AudioAttributes.Builder builder, int i) {
            builder.setSpatializationBehavior(i);
        }
    }

    @RequiresApi(21)
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AudioAttributes f9304a;

        private d(a aVar) {
            AudioAttributes.Builder usage = new AudioAttributes.Builder().setContentType(aVar.f9301a).setFlags(aVar.f9302b).setUsage(aVar.f9303c);
            int i = p54.f25124a;
            if (i >= 29) {
                b.a(usage, aVar.d);
            }
            if (i >= 32) {
                c.a(usage, aVar.e);
            }
            this.f9304a = usage.build();
        }
    }

    public static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f9305a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f9306b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f9307c = 1;
        private int d = 1;
        private int e = 0;

        public a a() {
            return new a(this.f9305a, this.f9306b, this.f9307c, this.d, this.e);
        }

        @CanIgnoreReturnValue
        public e b(int i) {
            this.d = i;
            return this;
        }

        @CanIgnoreReturnValue
        public e c(int i) {
            this.f9305a = i;
            return this;
        }

        @CanIgnoreReturnValue
        public e d(int i) {
            this.f9306b = i;
            return this;
        }

        @CanIgnoreReturnValue
        public e e(int i) {
            this.e = i;
            return this;
        }

        @CanIgnoreReturnValue
        public e f(int i) {
            this.f9307c = i;
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ a c(Bundle bundle) {
        e eVar = new e();
        String str = h;
        if (bundle.containsKey(str)) {
            eVar.c(bundle.getInt(str));
        }
        String str2 = i;
        if (bundle.containsKey(str2)) {
            eVar.d(bundle.getInt(str2));
        }
        String str3 = j;
        if (bundle.containsKey(str3)) {
            eVar.f(bundle.getInt(str3));
        }
        String str4 = k;
        if (bundle.containsKey(str4)) {
            eVar.b(bundle.getInt(str4));
        }
        String str5 = l;
        if (bundle.containsKey(str5)) {
            eVar.e(bundle.getInt(str5));
        }
        return eVar.a();
    }

    @RequiresApi(21)
    public d b() {
        if (this.f == null) {
            this.f = new d();
        }
        return this.f;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a.class != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        return this.f9301a == aVar.f9301a && this.f9302b == aVar.f9302b && this.f9303c == aVar.f9303c && this.d == aVar.d && this.e == aVar.e;
    }

    public int hashCode() {
        return ((((((((527 + this.f9301a) * 31) + this.f9302b) * 31) + this.f9303c) * 31) + this.d) * 31) + this.e;
    }

    @Override // com.google.android.exoplayer2.g
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt(h, this.f9301a);
        bundle.putInt(i, this.f9302b);
        bundle.putInt(j, this.f9303c);
        bundle.putInt(k, this.d);
        bundle.putInt(l, this.e);
        return bundle;
    }

    private a(int i2, int i3, int i4, int i5, int i6) {
        this.f9301a = i2;
        this.f9302b = i3;
        this.f9303c = i4;
        this.d = i5;
        this.e = i6;
    }
}
