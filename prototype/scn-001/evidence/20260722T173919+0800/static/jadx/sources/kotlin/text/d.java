package kotlin.text;

import defpackage.em1;
import defpackage.nh3;
import defpackage.os1;
import defpackage.pn1;
import defpackage.s31;
import defpackage.z33;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Pair;

/* JADX INFO: loaded from: classes5.dex */
final class d implements nh3<em1> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CharSequence f23499a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f23500b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f23501c;
    private final s31<CharSequence, Integer, Pair<Integer, Integer>> d;

    public static final class a implements Iterator<em1>, os1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f23502a = -1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f23503b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f23504c;
        private em1 d;
        private int e;

        a() {
            int iF = z33.f(d.this.f23500b, 0, d.this.f23499a.length());
            this.f23503b = iF;
            this.f23504c = iF;
        }

        /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private final void a() {
            /*
                r6 = this;
                int r0 = r6.f23504c
                r1 = 0
                if (r0 >= 0) goto Lc
                r6.f23502a = r1
                r0 = 0
                r6.d = r0
                goto L9e
            Lc:
                kotlin.text.d r0 = kotlin.text.d.this
                int r0 = kotlin.text.d.c(r0)
                r2 = -1
                r3 = 1
                if (r0 <= 0) goto L23
                int r0 = r6.e
                int r0 = r0 + r3
                r6.e = r0
                kotlin.text.d r4 = kotlin.text.d.this
                int r4 = kotlin.text.d.c(r4)
                if (r0 >= r4) goto L31
            L23:
                int r0 = r6.f23504c
                kotlin.text.d r4 = kotlin.text.d.this
                java.lang.CharSequence r4 = kotlin.text.d.b(r4)
                int r4 = r4.length()
                if (r0 <= r4) goto L47
            L31:
                em1 r0 = new em1
                int r1 = r6.f23503b
                kotlin.text.d r4 = kotlin.text.d.this
                java.lang.CharSequence r4 = kotlin.text.d.b(r4)
                int r4 = kotlin.text.StringsKt__StringsKt.F(r4)
                r0.<init>(r1, r4)
                r6.d = r0
                r6.f23504c = r2
                goto L9c
            L47:
                kotlin.text.d r0 = kotlin.text.d.this
                s31 r0 = kotlin.text.d.a(r0)
                kotlin.text.d r4 = kotlin.text.d.this
                java.lang.CharSequence r4 = kotlin.text.d.b(r4)
                int r5 = r6.f23504c
                java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
                java.lang.Object r0 = r0.invoke(r4, r5)
                kotlin.Pair r0 = (kotlin.Pair) r0
                if (r0 != 0) goto L77
                em1 r0 = new em1
                int r1 = r6.f23503b
                kotlin.text.d r4 = kotlin.text.d.this
                java.lang.CharSequence r4 = kotlin.text.d.b(r4)
                int r4 = kotlin.text.StringsKt__StringsKt.F(r4)
                r0.<init>(r1, r4)
                r6.d = r0
                r6.f23504c = r2
                goto L9c
            L77:
                java.lang.Object r2 = r0.component1()
                java.lang.Number r2 = (java.lang.Number) r2
                int r2 = r2.intValue()
                java.lang.Object r0 = r0.component2()
                java.lang.Number r0 = (java.lang.Number) r0
                int r0 = r0.intValue()
                int r4 = r6.f23503b
                em1 r4 = defpackage.x33.i(r4, r2)
                r6.d = r4
                int r2 = r2 + r0
                r6.f23503b = r2
                if (r0 != 0) goto L99
                r1 = 1
            L99:
                int r2 = r2 + r1
                r6.f23504c = r2
            L9c:
                r6.f23502a = r3
            L9e:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.text.d.a.a():void");
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public em1 next() {
            if (this.f23502a == -1) {
                a();
            }
            if (this.f23502a == 0) {
                throw new NoSuchElementException();
            }
            em1 em1Var = this.d;
            pn1.d(em1Var, "null cannot be cast to non-null type kotlin.ranges.IntRange");
            this.d = null;
            this.f23502a = -1;
            return em1Var;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f23502a == -1) {
                a();
            }
            return this.f23502a == 1;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public d(CharSequence charSequence, int i, int i2, s31<? super CharSequence, ? super Integer, Pair<Integer, Integer>> s31Var) {
        pn1.f(charSequence, "input");
        pn1.f(s31Var, "getNextMatch");
        this.f23499a = charSequence;
        this.f23500b = i;
        this.f23501c = i2;
        this.d = s31Var;
    }

    @Override // defpackage.nh3
    public Iterator<em1> iterator() {
        return new a();
    }
}
