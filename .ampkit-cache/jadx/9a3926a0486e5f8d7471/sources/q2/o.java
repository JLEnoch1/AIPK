package q2;

import android.net.Uri;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uri f13022a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f13023b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f13024c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f13025d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Map f13026e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f13027f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f13028g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f13029h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f13030i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f13031j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Object f13032k;

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Uri f13033a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f13034b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f13035c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private byte[] f13036d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Map f13037e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f13038f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private long f13039g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private String f13040h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f13041i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private Object f13042j;

        public b() {
            this.f13035c = 1;
            this.f13037e = Collections.emptyMap();
            this.f13039g = -1L;
        }

        public o a() {
            com.google.android.exoplayer2.util.a.j(this.f13033a, "The uri must be set.");
            return new o(this.f13033a, this.f13034b, this.f13035c, this.f13036d, this.f13037e, this.f13038f, this.f13039g, this.f13040h, this.f13041i, this.f13042j);
        }

        public b b(int i6) {
            this.f13041i = i6;
            return this;
        }

        public b c(byte[] bArr) {
            this.f13036d = bArr;
            return this;
        }

        public b d(int i6) {
            this.f13035c = i6;
            return this;
        }

        public b e(Map map) {
            this.f13037e = map;
            return this;
        }

        public b f(String str) {
            this.f13040h = str;
            return this;
        }

        public b g(long j6) {
            this.f13039g = j6;
            return this;
        }

        public b h(long j6) {
            this.f13038f = j6;
            return this;
        }

        public b i(Uri uri) {
            this.f13033a = uri;
            return this;
        }

        public b j(String str) {
            this.f13033a = Uri.parse(str);
            return this;
        }

        public b k(long j6) {
            this.f13034b = j6;
            return this;
        }

        private b(o oVar) {
            this.f13033a = oVar.f13022a;
            this.f13034b = oVar.f13023b;
            this.f13035c = oVar.f13024c;
            this.f13036d = oVar.f13025d;
            this.f13037e = oVar.f13026e;
            this.f13038f = oVar.f13028g;
            this.f13039g = oVar.f13029h;
            this.f13040h = oVar.f13030i;
            this.f13041i = oVar.f13031j;
            this.f13042j = oVar.f13032k;
        }
    }

    public o(Uri uri) {
        this(uri, 0L, -1L);
    }

    public static String c(int i6) {
        if (i6 == 1) {
            return "GET";
        }
        if (i6 == 2) {
            return "POST";
        }
        if (i6 == 3) {
            return "HEAD";
        }
        throw new IllegalStateException();
    }

    public b a() {
        return new b();
    }

    public final String b() {
        return c(this.f13024c);
    }

    public boolean d(int i6) {
        return (this.f13031j & i6) == i6;
    }

    public o e(long j6) {
        long j7 = this.f13029h;
        return f(j6, j7 != -1 ? j7 - j6 : -1L);
    }

    public o f(long j6, long j7) {
        return (j6 == 0 && this.f13029h == j7) ? this : new o(this.f13022a, this.f13023b, this.f13024c, this.f13025d, this.f13026e, this.f13028g + j6, j7, this.f13030i, this.f13031j, this.f13032k);
    }

    public String toString() {
        String strB = b();
        String strValueOf = String.valueOf(this.f13022a);
        long j6 = this.f13028g;
        long j7 = this.f13029h;
        String str = this.f13030i;
        int i6 = this.f13031j;
        StringBuilder sb = new StringBuilder(String.valueOf(strB).length() + 70 + strValueOf.length() + String.valueOf(str).length());
        sb.append("DataSpec[");
        sb.append(strB);
        sb.append(" ");
        sb.append(strValueOf);
        sb.append(", ");
        sb.append(j6);
        sb.append(", ");
        sb.append(j7);
        sb.append(", ");
        sb.append(str);
        sb.append(", ");
        sb.append(i6);
        sb.append("]");
        return sb.toString();
    }

    private o(Uri uri, long j6, int i6, byte[] bArr, Map map, long j7, long j8, String str, int i7, Object obj) {
        byte[] bArr2 = bArr;
        long j9 = j6 + j7;
        boolean z5 = true;
        com.google.android.exoplayer2.util.a.a(j9 >= 0);
        com.google.android.exoplayer2.util.a.a(j7 >= 0);
        if (j8 <= 0 && j8 != -1) {
            z5 = false;
        }
        com.google.android.exoplayer2.util.a.a(z5);
        this.f13022a = uri;
        this.f13023b = j6;
        this.f13024c = i6;
        this.f13025d = (bArr2 == null || bArr2.length == 0) ? null : bArr2;
        this.f13026e = Collections.unmodifiableMap(new HashMap(map));
        this.f13028g = j7;
        this.f13027f = j9;
        this.f13029h = j8;
        this.f13030i = str;
        this.f13031j = i7;
        this.f13032k = obj;
    }

    public o(Uri uri, long j6, long j7) {
        this(uri, 0L, 1, null, Collections.emptyMap(), j6, j7, null, 0, null);
    }
}
