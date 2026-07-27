package defpackage;

import defpackage.sm3;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/* JADX INFO: loaded from: classes3.dex */
public class sm3 {
    private static final Comparator<b> h = new Comparator() { // from class: qm3
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return sm3.g((sm3.b) obj, (sm3.b) obj2);
        }
    };
    private static final Comparator<b> i = new Comparator() { // from class: rm3
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return sm3.h((sm3.b) obj, (sm3.b) obj2);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f26267a;
    private int e;
    private int f;
    private int g;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b[] f26269c = new b[5];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayList<b> f26268b = new ArrayList<>();
    private int d = -1;

    /* JADX INFO: Access modifiers changed from: private */
    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f26270a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f26271b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f26272c;

        private b() {
        }
    }

    public sm3(int i2) {
        this.f26267a = i2;
    }

    private void d() {
        if (this.d != 1) {
            Collections.sort(this.f26268b, h);
            this.d = 1;
        }
    }

    private void e() {
        if (this.d != 0) {
            Collections.sort(this.f26268b, i);
            this.d = 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int g(b bVar, b bVar2) {
        return bVar.f26270a - bVar2.f26270a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int h(b bVar, b bVar2) {
        return Float.compare(bVar.f26272c, bVar2.f26272c);
    }

    public void c(int i2, float f) {
        b bVar;
        d();
        int i3 = this.g;
        if (i3 > 0) {
            b[] bVarArr = this.f26269c;
            int i4 = i3 - 1;
            this.g = i4;
            bVar = bVarArr[i4];
        } else {
            bVar = new b();
        }
        int i5 = this.e;
        this.e = i5 + 1;
        bVar.f26270a = i5;
        bVar.f26271b = i2;
        bVar.f26272c = f;
        this.f26268b.add(bVar);
        this.f += i2;
        while (true) {
            int i6 = this.f;
            int i7 = this.f26267a;
            if (i6 <= i7) {
                return;
            }
            int i8 = i6 - i7;
            b bVar2 = this.f26268b.get(0);
            int i9 = bVar2.f26271b;
            if (i9 <= i8) {
                this.f -= i9;
                this.f26268b.remove(0);
                int i10 = this.g;
                if (i10 < 5) {
                    b[] bVarArr2 = this.f26269c;
                    this.g = i10 + 1;
                    bVarArr2[i10] = bVar2;
                }
            } else {
                bVar2.f26271b = i9 - i8;
                this.f -= i8;
            }
        }
    }

    public float f(float f) {
        e();
        float f2 = f * this.f;
        int i2 = 0;
        for (int i3 = 0; i3 < this.f26268b.size(); i3++) {
            b bVar = this.f26268b.get(i3);
            i2 += bVar.f26271b;
            if (i2 >= f2) {
                return bVar.f26272c;
            }
        }
        if (this.f26268b.isEmpty()) {
            return Float.NaN;
        }
        return this.f26268b.get(r5.size() - 1).f26272c;
    }

    public void i() {
        this.f26268b.clear();
        this.d = -1;
        this.e = 0;
        this.f = 0;
    }
}
