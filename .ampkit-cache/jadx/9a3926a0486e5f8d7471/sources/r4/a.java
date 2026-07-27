package r4;

import kotlin.collections.a0;
import kotlin.jvm.internal.g;

/* JADX INFO: loaded from: classes.dex */
public class a implements Iterable, q4.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C0212a f13283d = new C0212a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f13284a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f13285b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f13286c;

    /* JADX INFO: renamed from: r4.a$a, reason: collision with other inner class name */
    public static final class C0212a {
        private C0212a() {
        }

        public /* synthetic */ C0212a(g gVar) {
            this();
        }

        public final a a(int i6, int i7, int i8) {
            return new a(i6, i7, i8);
        }
    }

    public a(int i6, int i7, int i8) {
        if (i8 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        }
        if (i8 == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
        this.f13284a = i6;
        this.f13285b = k4.c.b(i6, i7, i8);
        this.f13286c = i8;
    }

    public final int a() {
        return this.f13284a;
    }

    public final int b() {
        return this.f13285b;
    }

    public final int c() {
        return this.f13286c;
    }

    @Override // java.lang.Iterable
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public a0 iterator() {
        return new b(this.f13284a, this.f13285b, this.f13286c);
    }

    public boolean equals(Object obj) {
        if (obj instanceof a) {
            if (!isEmpty() || !((a) obj).isEmpty()) {
                a aVar = (a) obj;
                if (this.f13284a != aVar.f13284a || this.f13285b != aVar.f13285b || this.f13286c != aVar.f13286c) {
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (((this.f13284a * 31) + this.f13285b) * 31) + this.f13286c;
    }

    public boolean isEmpty() {
        if (this.f13286c > 0) {
            if (this.f13284a > this.f13285b) {
                return true;
            }
        } else if (this.f13284a < this.f13285b) {
            return true;
        }
        return false;
    }

    public String toString() {
        StringBuilder sb;
        int i6;
        if (this.f13286c > 0) {
            sb = new StringBuilder();
            sb.append(this.f13284a);
            sb.append("..");
            sb.append(this.f13285b);
            sb.append(" step ");
            i6 = this.f13286c;
        } else {
            sb = new StringBuilder();
            sb.append(this.f13284a);
            sb.append(" downTo ");
            sb.append(this.f13285b);
            sb.append(" step ");
            i6 = -this.f13286c;
        }
        sb.append(i6);
        return sb.toString();
    }
}
