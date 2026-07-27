package defpackage;

import com.google.common.primitives.Booleans;
import com.google.common.primitives.Ints;
import com.google.common.primitives.Longs;
import java.util.Comparator;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final zz f28823a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final zz f28824b = new b(-1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final zz f28825c = new b(1);

    class a extends zz {
        a() {
            super(null);
        }

        @Override // defpackage.zz
        public zz d(int i, int i2) {
            return l(Ints.e(i, i2));
        }

        @Override // defpackage.zz
        public zz e(long j, long j2) {
            return l(Longs.c(j, j2));
        }

        @Override // defpackage.zz
        public zz f(Comparable<?> comparable, Comparable<?> comparable2) {
            return l(comparable.compareTo(comparable2));
        }

        @Override // defpackage.zz
        public <T> zz g(T t, T t2, Comparator<T> comparator) {
            return l(comparator.compare(t, t2));
        }

        @Override // defpackage.zz
        public zz h(boolean z, boolean z2) {
            return l(Booleans.c(z, z2));
        }

        @Override // defpackage.zz
        public zz i(boolean z, boolean z2) {
            return l(Booleans.c(z2, z));
        }

        @Override // defpackage.zz
        public int j() {
            return 0;
        }

        zz l(int i) {
            return i < 0 ? zz.f28824b : i > 0 ? zz.f28825c : zz.f28823a;
        }
    }

    private static final class b extends zz {
        final int d;

        b(int i) {
            super(null);
            this.d = i;
        }

        @Override // defpackage.zz
        public zz d(int i, int i2) {
            return this;
        }

        @Override // defpackage.zz
        public zz e(long j, long j2) {
            return this;
        }

        @Override // defpackage.zz
        public zz f(Comparable<?> comparable, Comparable<?> comparable2) {
            return this;
        }

        @Override // defpackage.zz
        public <T> zz g(T t, T t2, Comparator<T> comparator) {
            return this;
        }

        @Override // defpackage.zz
        public zz h(boolean z, boolean z2) {
            return this;
        }

        @Override // defpackage.zz
        public zz i(boolean z, boolean z2) {
            return this;
        }

        @Override // defpackage.zz
        public int j() {
            return this.d;
        }
    }

    private zz() {
    }

    /* synthetic */ zz(a aVar) {
        this();
    }

    public static zz k() {
        return f28823a;
    }

    public abstract zz d(int i, int i2);

    public abstract zz e(long j, long j2);

    public abstract zz f(Comparable<?> comparable, Comparable<?> comparable2);

    public abstract <T> zz g(T t, T t2, Comparator<T> comparator);

    public abstract zz h(boolean z, boolean z2);

    public abstract zz i(boolean z, boolean z2);

    public abstract int j();
}
