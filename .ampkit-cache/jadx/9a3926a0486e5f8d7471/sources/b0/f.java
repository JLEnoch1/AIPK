package b0;

import android.content.Context;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Handler;
import d0.i;

/* JADX INFO: loaded from: classes.dex */
public abstract class f {

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f3002a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final b[] f3003b;

        public a(int i6, b[] bVarArr) {
            this.f3002a = i6;
            this.f3003b = bVarArr;
        }

        static a a(int i6, b[] bVarArr) {
            return new a(i6, bVarArr);
        }

        public b[] b() {
            return this.f3003b;
        }

        public int c() {
            return this.f3002a;
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Uri f3004a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f3005b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f3006c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final boolean f3007d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f3008e;

        public b(Uri uri, int i6, int i7, boolean z5, int i8) {
            this.f3004a = (Uri) i.c(uri);
            this.f3005b = i6;
            this.f3006c = i7;
            this.f3007d = z5;
            this.f3008e = i8;
        }

        static b a(Uri uri, int i6, int i7, boolean z5, int i8) {
            return new b(uri, i6, i7, z5, i8);
        }

        public int b() {
            return this.f3008e;
        }

        public int c() {
            return this.f3005b;
        }

        public Uri d() {
            return this.f3004a;
        }

        public int e() {
            return this.f3006c;
        }

        public boolean f() {
            return this.f3007d;
        }
    }

    public static class c {
        public abstract void a(int i6);

        public abstract void b(Typeface typeface);
    }

    public static Typeface a(Context context, d dVar, int i6, boolean z5, int i7, Handler handler, c cVar) {
        b0.a aVar = new b0.a(cVar, handler);
        return z5 ? e.e(context, dVar, aVar, i6, i7) : e.d(context, dVar, i6, null, aVar);
    }
}
