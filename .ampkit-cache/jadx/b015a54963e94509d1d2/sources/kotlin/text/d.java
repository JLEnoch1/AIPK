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
        */
        private final void a() {
            Pair pair;
            if (this.f23504c < 0) {
                this.f23502a = 0;
                this.d = null;
                return;
            }
            if (d.this.f23501c > 0) {
                int i = this.e + 1;
                this.e = i;
                if (i >= d.this.f23501c) {
                    this.d = new em1(this.f23503b, StringsKt__StringsKt.F(d.this.f23499a));
                    this.f23504c = -1;
                } else if (this.f23504c <= d.this.f23499a.length() && (pair = (Pair) d.this.d.invoke(d.this.f23499a, Integer.valueOf(this.f23504c))) != null) {
                    int iIntValue = ((Number) pair.component1()).intValue();
                    int iIntValue2 = ((Number) pair.component2()).intValue();
                    this.d = z33.i(this.f23503b, iIntValue);
                    int i2 = iIntValue + iIntValue2;
                    this.f23503b = i2;
                    this.f23504c = i2 + (iIntValue2 == 0 ? 1 : 0);
                } else {
                    this.d = new em1(this.f23503b, StringsKt__StringsKt.F(d.this.f23499a));
                    this.f23504c = -1;
                }
            }
            this.f23502a = 1;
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
