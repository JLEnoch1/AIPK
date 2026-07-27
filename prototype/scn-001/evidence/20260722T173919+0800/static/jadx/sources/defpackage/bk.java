package defpackage;

import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.Rect;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class bk {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final kk f2135a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final Rect f2136b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private final Point[] f2137c;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f2138a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String[] f2139b;

        public a(int i, @NonNull String[] strArr) {
            this.f2138a = i;
            this.f2139b = strArr;
        }

        @NonNull
        public String[] a() {
            return this.f2139b;
        }

        public int getType() {
            return this.f2138a;
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f2140a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f2141b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f2142c;
        private final int d;
        private final int e;
        private final int f;
        private final boolean g;

        @Nullable
        private final String h;

        public b(int i, int i2, int i3, int i4, int i5, int i6, boolean z, @Nullable String str) {
            this.f2140a = i;
            this.f2141b = i2;
            this.f2142c = i3;
            this.d = i4;
            this.e = i5;
            this.f = i6;
            this.g = z;
            this.h = str;
        }

        @Nullable
        public String a() {
            return this.h;
        }
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        private final String f2143a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        private final String f2144b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        private final String f2145c;

        @Nullable
        private final String d;

        @Nullable
        private final String e;

        @Nullable
        private final b f;

        @Nullable
        private final b g;

        public c(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable b bVar, @Nullable b bVar2) {
            this.f2143a = str;
            this.f2144b = str2;
            this.f2145c = str3;
            this.d = str4;
            this.e = str5;
            this.f = bVar;
            this.g = bVar2;
        }

        @Nullable
        public String a() {
            return this.f2144b;
        }

        @Nullable
        public b b() {
            return this.g;
        }

        @Nullable
        public String c() {
            return this.f2145c;
        }

        @Nullable
        public String d() {
            return this.d;
        }

        @Nullable
        public b e() {
            return this.f;
        }

        @Nullable
        public String f() {
            return this.e;
        }

        @Nullable
        public String g() {
            return this.f2143a;
        }
    }

    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        private final h f2146a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        private final String f2147b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        private final String f2148c;
        private final List d;
        private final List e;
        private final List f;
        private final List g;

        public d(@Nullable h hVar, @Nullable String str, @Nullable String str2, @NonNull List<i> list, @NonNull List<f> list2, @NonNull List<String> list3, @NonNull List<a> list4) {
            this.f2146a = hVar;
            this.f2147b = str;
            this.f2148c = str2;
            this.d = list;
            this.e = list2;
            this.f = list3;
            this.g = list4;
        }

        @NonNull
        public List<a> a() {
            return this.g;
        }

        @NonNull
        public List<f> b() {
            return this.e;
        }

        @Nullable
        public h c() {
            return this.f2146a;
        }

        @Nullable
        public String d() {
            return this.f2147b;
        }

        @NonNull
        public List<i> e() {
            return this.d;
        }

        @NonNull
        public List<String> f() {
            return this.f;
        }
    }

    public static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        private final String f2149a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        private final String f2150b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        private final String f2151c;

        @Nullable
        private final String d;

        @Nullable
        private final String e;

        @Nullable
        private final String f;

        @Nullable
        private final String g;

        @Nullable
        private final String h;

        @Nullable
        private final String i;

        @Nullable
        private final String j;

        @Nullable
        private final String k;

        @Nullable
        private final String l;

        @Nullable
        private final String m;

        @Nullable
        private final String n;

        public e(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable String str11, @Nullable String str12, @Nullable String str13, @Nullable String str14) {
            this.f2149a = str;
            this.f2150b = str2;
            this.f2151c = str3;
            this.d = str4;
            this.e = str5;
            this.f = str6;
            this.g = str7;
            this.h = str8;
            this.i = str9;
            this.j = str10;
            this.k = str11;
            this.l = str12;
            this.m = str13;
            this.n = str14;
        }

        @Nullable
        public String a() {
            return this.g;
        }

        @Nullable
        public String b() {
            return this.h;
        }

        @Nullable
        public String c() {
            return this.f;
        }

        @Nullable
        public String d() {
            return this.i;
        }

        @Nullable
        public String e() {
            return this.m;
        }

        @Nullable
        public String f() {
            return this.l;
        }

        @Nullable
        public String g() {
            return this.f2150b;
        }

        @Nullable
        public String h() {
            return this.e;
        }

        @Nullable
        public String i() {
            return this.k;
        }

        @Nullable
        public String j() {
            return this.n;
        }

        @Nullable
        public String k() {
            return this.d;
        }

        @Nullable
        public String l() {
            return this.j;
        }
    }

    public static class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f2152a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        private final String f2153b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        private final String f2154c;

        @Nullable
        private final String d;

        public f(int i, @Nullable String str, @Nullable String str2, @Nullable String str3) {
            this.f2152a = i;
            this.f2153b = str;
            this.f2154c = str2;
            this.d = str3;
        }

        @Nullable
        public String a() {
            return this.f2153b;
        }

        @Nullable
        public String b() {
            return this.d;
        }

        @Nullable
        public String c() {
            return this.f2154c;
        }

        public int getType() {
            return this.f2152a;
        }
    }

    public static class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final double f2155a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final double f2156b;

        public g(double d, double d2) {
            this.f2155a = d;
            this.f2156b = d2;
        }

        public double a() {
            return this.f2155a;
        }

        public double b() {
            return this.f2156b;
        }
    }

    public static class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        private final String f2157a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        private final String f2158b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        private final String f2159c;

        @Nullable
        private final String d;

        @Nullable
        private final String e;

        @Nullable
        private final String f;

        @Nullable
        private final String g;

        public h(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7) {
            this.f2157a = str;
            this.f2158b = str2;
            this.f2159c = str3;
            this.d = str4;
            this.e = str5;
            this.f = str6;
            this.g = str7;
        }

        @Nullable
        public String a() {
            return this.d;
        }

        @Nullable
        public String b() {
            return this.f2157a;
        }

        @Nullable
        public String c() {
            return this.f;
        }
    }

    public static class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        private final String f2160a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f2161b;

        public i(@Nullable String str, int i) {
            this.f2160a = str;
            this.f2161b = i;
        }

        @Nullable
        public String a() {
            return this.f2160a;
        }

        public int getType() {
            return this.f2161b;
        }
    }

    public static class j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        private final String f2162a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        private final String f2163b;

        public j(@Nullable String str, @Nullable String str2) {
            this.f2162a = str;
            this.f2163b = str2;
        }

        @Nullable
        public String a() {
            return this.f2162a;
        }

        @Nullable
        public String b() {
            return this.f2163b;
        }
    }

    public static class k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        private final String f2164a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        private final String f2165b;

        public k(@Nullable String str, @Nullable String str2) {
            this.f2164a = str;
            this.f2165b = str2;
        }

        @Nullable
        public String a() {
            return this.f2164a;
        }

        @Nullable
        public String b() {
            return this.f2165b;
        }
    }

    public static class l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        private final String f2166a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        private final String f2167b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f2168c;

        public l(@Nullable String str, @Nullable String str2, int i) {
            this.f2166a = str;
            this.f2167b = str2;
            this.f2168c = i;
        }

        public int a() {
            return this.f2168c;
        }

        @Nullable
        public String b() {
            return this.f2167b;
        }

        @Nullable
        public String c() {
            return this.f2166a;
        }
    }

    public bk(@NonNull kk kkVar, @Nullable Matrix matrix) {
        this.f2135a = (kk) mz2.k(kkVar);
        Rect rectE = kkVar.e();
        if (rectE != null && matrix != null) {
            sz.c(rectE, matrix);
        }
        this.f2136b = rectE;
        Point[] pointArrK = kkVar.k();
        if (pointArrK != null && matrix != null) {
            sz.b(pointArrK, matrix);
        }
        this.f2137c = pointArrK;
    }

    @Nullable
    public Rect a() {
        return this.f2136b;
    }

    @Nullable
    public c b() {
        return this.f2135a.a();
    }

    @Nullable
    public d c() {
        return this.f2135a.i();
    }

    @Nullable
    public Point[] d() {
        return this.f2137c;
    }

    @Nullable
    public String e() {
        return this.f2135a.b();
    }

    @Nullable
    public e f() {
        return this.f2135a.d();
    }

    @Nullable
    public f g() {
        return this.f2135a.getEmail();
    }

    public int h() {
        int format = this.f2135a.getFormat();
        if (format > 4096 || format == 0) {
            return -1;
        }
        return format;
    }

    @Nullable
    public g i() {
        return this.f2135a.l();
    }

    @Nullable
    public i j() {
        return this.f2135a.c();
    }

    @Nullable
    public byte[] k() {
        byte[] bArrJ = this.f2135a.j();
        if (bArrJ != null) {
            return Arrays.copyOf(bArrJ, bArrJ.length);
        }
        return null;
    }

    @Nullable
    public String l() {
        return this.f2135a.f();
    }

    @Nullable
    public j m() {
        return this.f2135a.h();
    }

    @Nullable
    public k n() {
        return this.f2135a.getUrl();
    }

    public int o() {
        return this.f2135a.g();
    }

    @Nullable
    public l p() {
        return this.f2135a.m();
    }
}
