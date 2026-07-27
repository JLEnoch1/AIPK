package b2;

import com.google.android.exoplayer2.drm.k;
import java.util.Collections;
import java.util.List;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public final class f extends g {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f3088d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f3089e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f3090f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f3091g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f3092h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f3093i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f3094j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f3095k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f3096l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f3097m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final k f3098n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final List f3099o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final long f3100p;

    public static final class a implements Comparable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f3101a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final a f3102b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f3103c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f3104d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f3105e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final long f3106f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final k f3107g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final String f3108h;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final String f3109k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public final long f3110l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final long f3111m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public final boolean f3112n;

        public a(String str, long j6, long j7, String str2, String str3) {
            this(str, null, HttpUrl.FRAGMENT_ENCODE_SET, 0L, -1, -9223372036854775807L, null, str2, str3, j6, j7, false);
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(Long l6) {
            if (this.f3106f > l6.longValue()) {
                return 1;
            }
            return this.f3106f < l6.longValue() ? -1 : 0;
        }

        public a(String str, a aVar, String str2, long j6, int i6, long j7, k kVar, String str3, String str4, long j8, long j9, boolean z5) {
            this.f3101a = str;
            this.f3102b = aVar;
            this.f3104d = str2;
            this.f3103c = j6;
            this.f3105e = i6;
            this.f3106f = j7;
            this.f3107g = kVar;
            this.f3108h = str3;
            this.f3109k = str4;
            this.f3110l = j8;
            this.f3111m = j9;
            this.f3112n = z5;
        }
    }

    public f(int i6, String str, List list, long j6, long j7, boolean z5, int i7, long j8, int i8, long j9, boolean z6, boolean z7, boolean z8, k kVar, List list2) {
        super(str, list, z6);
        this.f3088d = i6;
        this.f3090f = j7;
        this.f3091g = z5;
        this.f3092h = i7;
        this.f3093i = j8;
        this.f3094j = i8;
        this.f3095k = j9;
        this.f3096l = z7;
        this.f3097m = z8;
        this.f3098n = kVar;
        this.f3099o = Collections.unmodifiableList(list2);
        if (list2.isEmpty()) {
            this.f3100p = 0L;
        } else {
            a aVar = (a) list2.get(list2.size() - 1);
            this.f3100p = aVar.f3106f + aVar.f3103c;
        }
        this.f3089e = j6 == -9223372036854775807L ? -9223372036854775807L : j6 >= 0 ? j6 : this.f3100p + j6;
    }

    @Override // u1.c
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public f a(List list) {
        return this;
    }

    public f c(long j6, int i6) {
        return new f(this.f3088d, this.f3113a, this.f3114b, this.f3089e, j6, true, i6, this.f3093i, this.f3094j, this.f3095k, this.f3115c, this.f3096l, this.f3097m, this.f3098n, this.f3099o);
    }

    public f d() {
        return this.f3096l ? this : new f(this.f3088d, this.f3113a, this.f3114b, this.f3089e, this.f3090f, this.f3091g, this.f3092h, this.f3093i, this.f3094j, this.f3095k, this.f3115c, true, this.f3097m, this.f3098n, this.f3099o);
    }

    public long e() {
        return this.f3090f + this.f3100p;
    }

    public boolean f(f fVar) {
        if (fVar == null) {
            return true;
        }
        long j6 = this.f3093i;
        long j7 = fVar.f3093i;
        if (j6 > j7) {
            return true;
        }
        if (j6 < j7) {
            return false;
        }
        int size = this.f3099o.size();
        int size2 = fVar.f3099o.size();
        if (size <= size2) {
            return size == size2 && this.f3096l && !fVar.f3096l;
        }
        return true;
    }
}
