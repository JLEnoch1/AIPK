package kotlin.text;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
final class e implements t4.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CharSequence f11541a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f11542b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f11543c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p4.p f11544d;

    public static final class a implements Iterator, q4.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f11545a = -1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f11546b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f11547c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private r4.c f11548d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f11549e;

        a() {
            int iD = r4.f.d(e.this.f11542b, 0, e.this.f11541a.length());
            this.f11546b = iD;
            this.f11547c = iD;
        }

        /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private final void a() {
            h4.j jVar;
            r4.c cVar;
            if (this.f11547c < 0) {
                this.f11545a = 0;
                this.f11548d = null;
                return;
            }
            int i6 = -1;
            if (e.this.f11543c > 0) {
                int i7 = this.f11549e + 1;
                this.f11549e = i7;
                if (i7 >= e.this.f11543c) {
                    cVar = new r4.c(this.f11546b, x.I(e.this.f11541a));
                    this.f11548d = cVar;
                } else if (this.f11547c <= e.this.f11541a.length() && (jVar = (h4.j) e.this.f11544d.invoke(e.this.f11541a, Integer.valueOf(this.f11547c))) != null) {
                    int iIntValue = ((Number) jVar.component1()).intValue();
                    int iIntValue2 = ((Number) jVar.component2()).intValue();
                    this.f11548d = r4.f.g(this.f11546b, iIntValue);
                    int i8 = iIntValue + iIntValue2;
                    this.f11546b = i8;
                    i6 = i8 + (iIntValue2 == 0 ? 1 : 0);
                } else {
                    cVar = new r4.c(this.f11546b, x.I(e.this.f11541a));
                    this.f11548d = cVar;
                }
            }
            this.f11547c = i6;
            this.f11545a = 1;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public r4.c next() {
            if (this.f11545a == -1) {
                a();
            }
            if (this.f11545a == 0) {
                throw new NoSuchElementException();
            }
            r4.c cVar = this.f11548d;
            if (cVar == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.ranges.IntRange");
            }
            this.f11548d = null;
            this.f11545a = -1;
            return cVar;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f11545a == -1) {
                a();
            }
            return this.f11545a == 1;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public e(CharSequence charSequence, int i6, int i7, p4.p pVar) {
        kotlin.jvm.internal.l.d(charSequence, "input");
        kotlin.jvm.internal.l.d(pVar, "getNextMatch");
        this.f11541a = charSequence;
        this.f11542b = i6;
        this.f11543c = i7;
        this.f11544d = pVar;
    }

    @Override // t4.d
    public Iterator iterator() {
        return new a();
    }
}
