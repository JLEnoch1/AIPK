package f2;

import com.google.android.exoplayer2.decoder.k;
import com.google.android.exoplayer2.util.s0;
import e2.g;
import e2.j;
import e2.k;
import f2.e;
import java.util.ArrayDeque;
import java.util.PriorityQueue;

/* JADX INFO: loaded from: classes.dex */
abstract class e implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayDeque f10076a = new ArrayDeque();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayDeque f10077b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final PriorityQueue f10078c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private b f10079d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f10080e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f10081f;

    private static final class b extends j implements Comparable {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private long f10082k;

        private b() {
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public int compareTo(b bVar) {
            if (isEndOfStream() != bVar.isEndOfStream()) {
                return isEndOfStream() ? 1 : -1;
            }
            long j6 = this.f3730d - bVar.f3730d;
            if (j6 == 0) {
                j6 = this.f10082k - bVar.f10082k;
                if (j6 == 0) {
                    return 0;
                }
            }
            return j6 > 0 ? 1 : -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class c extends k {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private k.a f10083c;

        public c(k.a aVar) {
            this.f10083c = aVar;
        }

        @Override // com.google.android.exoplayer2.decoder.k
        public final void release() {
            this.f10083c.a(this);
        }
    }

    public e() {
        for (int i6 = 0; i6 < 10; i6++) {
            this.f10076a.add(new b());
        }
        this.f10077b = new ArrayDeque();
        for (int i7 = 0; i7 < 2; i7++) {
            this.f10077b.add(new c(new k.a() { // from class: f2.d
                @Override // com.google.android.exoplayer2.decoder.k.a
                public final void a(com.google.android.exoplayer2.decoder.k kVar) {
                    this.f10075a.o((e.c) kVar);
                }
            }));
        }
        this.f10078c = new PriorityQueue();
    }

    private void n(b bVar) {
        bVar.clear();
        this.f10076a.add(bVar);
    }

    @Override // com.google.android.exoplayer2.decoder.g
    public void a() {
    }

    @Override // e2.g
    public void b(long j6) {
        this.f10080e = j6;
    }

    protected abstract e2.f f();

    @Override // com.google.android.exoplayer2.decoder.g
    public void flush() {
        this.f10081f = 0L;
        this.f10080e = 0L;
        while (!this.f10078c.isEmpty()) {
            n((b) s0.j((b) this.f10078c.poll()));
        }
        b bVar = this.f10079d;
        if (bVar != null) {
            n(bVar);
            this.f10079d = null;
        }
    }

    protected abstract void g(j jVar);

    @Override // com.google.android.exoplayer2.decoder.g
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public j e() {
        com.google.android.exoplayer2.util.a.g(this.f10079d == null);
        if (this.f10076a.isEmpty()) {
            return null;
        }
        b bVar = (b) this.f10076a.pollFirst();
        this.f10079d = bVar;
        return bVar;
    }

    @Override // com.google.android.exoplayer2.decoder.g
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public e2.k d() {
        e2.k kVar;
        if (this.f10077b.isEmpty()) {
            return null;
        }
        while (!this.f10078c.isEmpty() && ((b) s0.j((b) this.f10078c.peek())).f3730d <= this.f10080e) {
            b bVar = (b) s0.j((b) this.f10078c.poll());
            if (bVar.isEndOfStream()) {
                kVar = (e2.k) s0.j((e2.k) this.f10077b.pollFirst());
                kVar.addFlag(4);
            } else {
                g(bVar);
                if (l()) {
                    e2.f fVarF = f();
                    kVar = (e2.k) s0.j((e2.k) this.f10077b.pollFirst());
                    kVar.e(bVar.f3730d, fVarF, Long.MAX_VALUE);
                } else {
                    n(bVar);
                }
            }
            n(bVar);
            return kVar;
        }
        return null;
    }

    protected final e2.k j() {
        return (e2.k) this.f10077b.pollFirst();
    }

    protected final long k() {
        return this.f10080e;
    }

    protected abstract boolean l();

    @Override // com.google.android.exoplayer2.decoder.g
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public void c(j jVar) {
        com.google.android.exoplayer2.util.a.a(jVar == this.f10079d);
        b bVar = (b) jVar;
        if (bVar.isDecodeOnly()) {
            n(bVar);
        } else {
            long j6 = this.f10081f;
            this.f10081f = 1 + j6;
            bVar.f10082k = j6;
            this.f10078c.add(bVar);
        }
        this.f10079d = null;
    }

    protected void o(e2.k kVar) {
        kVar.clear();
        this.f10077b.add(kVar);
    }
}
