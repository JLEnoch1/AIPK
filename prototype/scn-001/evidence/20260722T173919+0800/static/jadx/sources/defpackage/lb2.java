package defpackage;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.util.Queue;

/* JADX INFO: loaded from: classes2.dex */
public class lb2<A, B> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i02<b<A>, B> f23866a;

    class a extends i02<b<A>, B> {
        a(long j) {
            super(j);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // defpackage.i02
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public void j(@NonNull b<A> bVar, @Nullable B b2) {
            bVar.c();
        }
    }

    @VisibleForTesting
    static final class b<A> {
        private static final Queue<b<?>> d = o54.f(0);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f23867a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f23868b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private A f23869c;

        private b() {
        }

        static <A> b<A> a(A a2, int i, int i2) {
            b<A> bVar;
            Queue<b<?>> queue = d;
            synchronized (queue) {
                bVar = (b) queue.poll();
            }
            if (bVar == null) {
                bVar = new b<>();
            }
            bVar.b(a2, i, i2);
            return bVar;
        }

        private void b(A a2, int i, int i2) {
            this.f23869c = a2;
            this.f23868b = i;
            this.f23867a = i2;
        }

        public void c() {
            Queue<b<?>> queue = d;
            synchronized (queue) {
                queue.offer(this);
            }
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f23868b == bVar.f23868b && this.f23867a == bVar.f23867a && this.f23869c.equals(bVar.f23869c);
        }

        public int hashCode() {
            return (((this.f23867a * 31) + this.f23868b) * 31) + this.f23869c.hashCode();
        }
    }

    public lb2(long j) {
        this.f23866a = new a(j);
    }

    @Nullable
    public B a(A a2, int i, int i2) {
        b<A> bVarA = b.a(a2, i, i2);
        B bG = this.f23866a.g(bVarA);
        bVarA.c();
        return bG;
    }

    public void b(A a2, int i, int i2, B b2) {
        this.f23866a.k(b.a(a2, i, i2), b2);
    }
}
