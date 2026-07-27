package defpackage;

import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
abstract class pg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f25236a;

    static final class a extends pg {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f25237b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final List<b> f25238c;
        public final List<a> d;

        public a(int i, long j) {
            super(i);
            this.f25237b = j;
            this.f25238c = new ArrayList();
            this.d = new ArrayList();
        }

        public void d(a aVar) {
            this.d.add(aVar);
        }

        public void e(b bVar) {
            this.f25238c.add(bVar);
        }

        @Nullable
        public a f(int i) {
            int size = this.d.size();
            for (int i2 = 0; i2 < size; i2++) {
                a aVar = this.d.get(i2);
                if (aVar.f25236a == i) {
                    return aVar;
                }
            }
            return null;
        }

        @Nullable
        public b g(int i) {
            int size = this.f25238c.size();
            for (int i2 = 0; i2 < size; i2++) {
                b bVar = this.f25238c.get(i2);
                if (bVar.f25236a == i) {
                    return bVar;
                }
            }
            return null;
        }

        @Override // defpackage.pg
        public String toString() {
            return pg.a(this.f25236a) + " leaves: " + Arrays.toString(this.f25238c.toArray()) + " containers: " + Arrays.toString(this.d.toArray());
        }
    }

    static final class b extends pg {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final cq2 f25239b;

        public b(int i, cq2 cq2Var) {
            super(i);
            this.f25239b = cq2Var;
        }
    }

    public pg(int i) {
        this.f25236a = i;
    }

    public static String a(int i) {
        return "" + ((char) ((i >> 24) & 255)) + ((char) ((i >> 16) & 255)) + ((char) ((i >> 8) & 255)) + ((char) (i & 255));
    }

    public static int b(int i) {
        return i & ViewCompat.MEASURED_SIZE_MASK;
    }

    public static int c(int i) {
        return (i >> 24) & 255;
    }

    public String toString() {
        return a(this.f25236a);
    }
}
