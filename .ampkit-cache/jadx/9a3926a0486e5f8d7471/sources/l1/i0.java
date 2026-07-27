package l1;

import android.util.SparseArray;
import java.util.Collections;
import java.util.List;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public interface i0 {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f11760a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f11761b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final byte[] f11762c;

        public a(String str, int i6, byte[] bArr) {
            this.f11760a = str;
            this.f11761b = i6;
            this.f11762c = bArr;
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f11763a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f11764b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final List f11765c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final byte[] f11766d;

        public b(int i6, String str, List list, byte[] bArr) {
            this.f11763a = i6;
            this.f11764b = str;
            this.f11765c = list == null ? Collections.emptyList() : Collections.unmodifiableList(list);
            this.f11766d = bArr;
        }
    }

    public interface c {
        SparseArray a();

        i0 b(int i6, b bVar);
    }

    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f11767a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f11768b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f11769c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f11770d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f11771e;

        public d(int i6, int i7) {
            this(Integer.MIN_VALUE, i6, i7);
        }

        private void d() {
            if (this.f11770d == Integer.MIN_VALUE) {
                throw new IllegalStateException("generateNewId() must be called before retrieving ids.");
            }
        }

        public void a() {
            int i6 = this.f11770d;
            int i7 = i6 == Integer.MIN_VALUE ? this.f11768b : i6 + this.f11769c;
            this.f11770d = i7;
            String str = this.f11767a;
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 11);
            sb.append(str);
            sb.append(i7);
            this.f11771e = sb.toString();
        }

        public String b() {
            d();
            return this.f11771e;
        }

        public int c() {
            d();
            return this.f11770d;
        }

        public d(int i6, int i7, int i8) {
            String string;
            if (i6 != Integer.MIN_VALUE) {
                StringBuilder sb = new StringBuilder(12);
                sb.append(i6);
                sb.append("/");
                string = sb.toString();
            } else {
                string = HttpUrl.FRAGMENT_ENCODE_SET;
            }
            this.f11767a = string;
            this.f11768b = i7;
            this.f11769c = i8;
            this.f11770d = Integer.MIN_VALUE;
            this.f11771e = HttpUrl.FRAGMENT_ENCODE_SET;
        }
    }

    void a();

    void b(com.google.android.exoplayer2.util.k0 k0Var, c1.k kVar, d dVar);

    void c(com.google.android.exoplayer2.util.y yVar, int i6);
}
