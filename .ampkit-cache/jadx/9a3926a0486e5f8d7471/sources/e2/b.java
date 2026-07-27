package e2;

import android.graphics.Bitmap;
import android.text.Layout;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final b f9640p = new C0158b().m(HttpUrl.FRAGMENT_ENCODE_SET).a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CharSequence f9641a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Layout.Alignment f9642b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Bitmap f9643c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f9644d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f9645e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f9646f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f9647g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f9648h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f9649i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f9650j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f9651k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f9652l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f9653m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final float f9654n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f9655o;

    /* JADX INFO: renamed from: e2.b$b, reason: collision with other inner class name */
    public static final class C0158b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private CharSequence f9656a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Bitmap f9657b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Layout.Alignment f9658c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private float f9659d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f9660e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f9661f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private float f9662g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f9663h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f9664i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private float f9665j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private float f9666k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private float f9667l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private boolean f9668m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private int f9669n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private int f9670o;

        public C0158b() {
            this.f9656a = null;
            this.f9657b = null;
            this.f9658c = null;
            this.f9659d = -3.4028235E38f;
            this.f9660e = Integer.MIN_VALUE;
            this.f9661f = Integer.MIN_VALUE;
            this.f9662g = -3.4028235E38f;
            this.f9663h = Integer.MIN_VALUE;
            this.f9664i = Integer.MIN_VALUE;
            this.f9665j = -3.4028235E38f;
            this.f9666k = -3.4028235E38f;
            this.f9667l = -3.4028235E38f;
            this.f9668m = false;
            this.f9669n = -16777216;
            this.f9670o = Integer.MIN_VALUE;
        }

        public b a() {
            return new b(this.f9656a, this.f9658c, this.f9657b, this.f9659d, this.f9660e, this.f9661f, this.f9662g, this.f9663h, this.f9664i, this.f9665j, this.f9666k, this.f9667l, this.f9668m, this.f9669n, this.f9670o);
        }

        public C0158b b() {
            this.f9668m = false;
            return this;
        }

        public int c() {
            return this.f9661f;
        }

        public int d() {
            return this.f9663h;
        }

        public CharSequence e() {
            return this.f9656a;
        }

        public C0158b f(Bitmap bitmap) {
            this.f9657b = bitmap;
            return this;
        }

        public C0158b g(float f6) {
            this.f9667l = f6;
            return this;
        }

        public C0158b h(float f6, int i6) {
            this.f9659d = f6;
            this.f9660e = i6;
            return this;
        }

        public C0158b i(int i6) {
            this.f9661f = i6;
            return this;
        }

        public C0158b j(float f6) {
            this.f9662g = f6;
            return this;
        }

        public C0158b k(int i6) {
            this.f9663h = i6;
            return this;
        }

        public C0158b l(float f6) {
            this.f9666k = f6;
            return this;
        }

        public C0158b m(CharSequence charSequence) {
            this.f9656a = charSequence;
            return this;
        }

        public C0158b n(Layout.Alignment alignment) {
            this.f9658c = alignment;
            return this;
        }

        public C0158b o(float f6, int i6) {
            this.f9665j = f6;
            this.f9664i = i6;
            return this;
        }

        public C0158b p(int i6) {
            this.f9670o = i6;
            return this;
        }

        public C0158b q(int i6) {
            this.f9669n = i6;
            this.f9668m = true;
            return this;
        }

        private C0158b(b bVar) {
            this.f9656a = bVar.f9641a;
            this.f9657b = bVar.f9643c;
            this.f9658c = bVar.f9642b;
            this.f9659d = bVar.f9644d;
            this.f9660e = bVar.f9645e;
            this.f9661f = bVar.f9646f;
            this.f9662g = bVar.f9647g;
            this.f9663h = bVar.f9648h;
            this.f9664i = bVar.f9653m;
            this.f9665j = bVar.f9654n;
            this.f9666k = bVar.f9649i;
            this.f9667l = bVar.f9650j;
            this.f9668m = bVar.f9651k;
            this.f9669n = bVar.f9652l;
            this.f9670o = bVar.f9655o;
        }
    }

    private b(CharSequence charSequence, Layout.Alignment alignment, Bitmap bitmap, float f6, int i6, int i7, float f7, int i8, int i9, float f8, float f9, float f10, boolean z5, int i10, int i11) {
        if (charSequence == null) {
            com.google.android.exoplayer2.util.a.e(bitmap);
        } else {
            com.google.android.exoplayer2.util.a.a(bitmap == null);
        }
        this.f9641a = charSequence;
        this.f9642b = alignment;
        this.f9643c = bitmap;
        this.f9644d = f6;
        this.f9645e = i6;
        this.f9646f = i7;
        this.f9647g = f7;
        this.f9648h = i8;
        this.f9649i = f9;
        this.f9650j = f10;
        this.f9651k = z5;
        this.f9652l = i10;
        this.f9653m = i9;
        this.f9654n = f8;
        this.f9655o = i11;
    }

    public C0158b a() {
        return new C0158b();
    }
}
