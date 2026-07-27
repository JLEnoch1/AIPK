package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.util.e0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
public class e0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Comparator f4723h = new Comparator() { // from class: com.google.android.exoplayer2.util.c0
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return e0.g((e0.b) obj, (e0.b) obj2);
        }
    };

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Comparator f4724i = new Comparator() { // from class: com.google.android.exoplayer2.util.d0
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return e0.h((e0.b) obj, (e0.b) obj2);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f4725a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f4729e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f4730f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f4731g;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b[] f4727c = new b[5];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayList f4726b = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f4728d = -1;

    /* JADX INFO: Access modifiers changed from: private */
    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f4732a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f4733b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f4734c;

        private b() {
        }
    }

    public e0(int i6) {
        this.f4725a = i6;
    }

    private void d() {
        if (this.f4728d != 1) {
            Collections.sort(this.f4726b, f4723h);
            this.f4728d = 1;
        }
    }

    private void e() {
        if (this.f4728d != 0) {
            Collections.sort(this.f4726b, f4724i);
            this.f4728d = 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int g(b bVar, b bVar2) {
        return bVar.f4732a - bVar2.f4732a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int h(b bVar, b bVar2) {
        return Float.compare(bVar.f4734c, bVar2.f4734c);
    }

    public void c(int i6, float f6) {
        b bVar;
        int i7;
        b bVar2;
        int i8;
        d();
        int i9 = this.f4731g;
        if (i9 > 0) {
            b[] bVarArr = this.f4727c;
            int i10 = i9 - 1;
            this.f4731g = i10;
            bVar = bVarArr[i10];
        } else {
            bVar = new b();
        }
        int i11 = this.f4729e;
        this.f4729e = i11 + 1;
        bVar.f4732a = i11;
        bVar.f4733b = i6;
        bVar.f4734c = f6;
        this.f4726b.add(bVar);
        int i12 = this.f4730f + i6;
        while (true) {
            this.f4730f = i12;
            while (true) {
                int i13 = this.f4730f;
                int i14 = this.f4725a;
                if (i13 <= i14) {
                    return;
                }
                i7 = i13 - i14;
                bVar2 = (b) this.f4726b.get(0);
                i8 = bVar2.f4733b;
                if (i8 <= i7) {
                    this.f4730f -= i8;
                    this.f4726b.remove(0);
                    int i15 = this.f4731g;
                    if (i15 < 5) {
                        b[] bVarArr2 = this.f4727c;
                        this.f4731g = i15 + 1;
                        bVarArr2[i15] = bVar2;
                    }
                }
            }
            bVar2.f4733b = i8 - i7;
            i12 = this.f4730f - i7;
        }
    }

    public float f(float f6) {
        e();
        float f7 = f6 * this.f4730f;
        int i6 = 0;
        for (int i7 = 0; i7 < this.f4726b.size(); i7++) {
            b bVar = (b) this.f4726b.get(i7);
            i6 += bVar.f4733b;
            if (i6 >= f7) {
                return bVar.f4734c;
            }
        }
        if (this.f4726b.isEmpty()) {
            return Float.NaN;
        }
        return ((b) this.f4726b.get(r5.size() - 1)).f4734c;
    }

    public void i() {
        this.f4726b.clear();
        this.f4728d = -1;
        this.f4729e = 0;
        this.f4730f = 0;
    }
}
