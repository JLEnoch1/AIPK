package c1;

import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public interface x {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final y f3376a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final y f3377b;

        public a(y yVar) {
            this(yVar, yVar);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || a.class != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            return this.f3376a.equals(aVar.f3376a) && this.f3377b.equals(aVar.f3377b);
        }

        public int hashCode() {
            return (this.f3376a.hashCode() * 31) + this.f3377b.hashCode();
        }

        public String toString() {
            String string;
            String strValueOf = String.valueOf(this.f3376a);
            if (this.f3376a.equals(this.f3377b)) {
                string = HttpUrl.FRAGMENT_ENCODE_SET;
            } else {
                String strValueOf2 = String.valueOf(this.f3377b);
                StringBuilder sb = new StringBuilder(strValueOf2.length() + 2);
                sb.append(", ");
                sb.append(strValueOf2);
                string = sb.toString();
            }
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 2 + String.valueOf(string).length());
            sb2.append("[");
            sb2.append(strValueOf);
            sb2.append(string);
            sb2.append("]");
            return sb2.toString();
        }

        public a(y yVar, y yVar2) {
            this.f3376a = (y) com.google.android.exoplayer2.util.a.e(yVar);
            this.f3377b = (y) com.google.android.exoplayer2.util.a.e(yVar2);
        }
    }

    public static class b implements x {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f3378a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final a f3379b;

        public b(long j6) {
            this(j6, 0L);
        }

        @Override // c1.x
        public boolean f() {
            return false;
        }

        @Override // c1.x
        public a i(long j6) {
            return this.f3379b;
        }

        @Override // c1.x
        public long j() {
            return this.f3378a;
        }

        public b(long j6, long j7) {
            this.f3378a = j6;
            this.f3379b = new a(j7 == 0 ? y.f3380c : new y(0L, j7));
        }
    }

    boolean f();

    a i(long j6);

    long j();
}
