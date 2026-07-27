package b2;

import android.net.Uri;
import com.google.android.exoplayer2.s0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public final class e extends g {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final e f3067n = new e(HttpUrl.FRAGMENT_ENCODE_SET, Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), null, Collections.emptyList(), false, Collections.emptyMap(), Collections.emptyList());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f3068d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f3069e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f3070f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List f3071g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List f3072h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final List f3073i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final s0 f3074j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final List f3075k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Map f3076l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final List f3077m;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Uri f3078a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final s0 f3079b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f3080c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f3081d;

        public a(Uri uri, s0 s0Var, String str, String str2) {
            this.f3078a = uri;
            this.f3079b = s0Var;
            this.f3080c = str;
            this.f3081d = str2;
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Uri f3082a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final s0 f3083b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f3084c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f3085d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final String f3086e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final String f3087f;

        public b(Uri uri, s0 s0Var, String str, String str2, String str3, String str4) {
            this.f3082a = uri;
            this.f3083b = s0Var;
            this.f3084c = str;
            this.f3085d = str2;
            this.f3086e = str3;
            this.f3087f = str4;
        }

        public static b b(Uri uri) {
            return new b(uri, new s0.b().S("0").K("application/x-mpegURL").E(), null, null, null, null);
        }

        public b a(s0 s0Var) {
            return new b(this.f3082a, s0Var, this.f3084c, this.f3085d, this.f3086e, this.f3087f);
        }
    }

    public e(String str, List list, List list2, List list3, List list4, List list5, List list6, s0 s0Var, List list7, boolean z5, Map map, List list8) {
        super(str, list, z5);
        this.f3068d = Collections.unmodifiableList(f(list2, list3, list4, list5, list6));
        this.f3069e = Collections.unmodifiableList(list2);
        this.f3070f = Collections.unmodifiableList(list3);
        this.f3071g = Collections.unmodifiableList(list4);
        this.f3072h = Collections.unmodifiableList(list5);
        this.f3073i = Collections.unmodifiableList(list6);
        this.f3074j = s0Var;
        this.f3075k = list7 != null ? Collections.unmodifiableList(list7) : null;
        this.f3076l = Collections.unmodifiableMap(map);
        this.f3077m = Collections.unmodifiableList(list8);
    }

    private static void b(List list, List list2) {
        for (int i6 = 0; i6 < list.size(); i6++) {
            Uri uri = ((a) list.get(i6)).f3078a;
            if (uri != null && !list2.contains(uri)) {
                list2.add(uri);
            }
        }
    }

    private static List d(List list, int i6, List list2) {
        ArrayList arrayList = new ArrayList(list2.size());
        for (int i7 = 0; i7 < list.size(); i7++) {
            Object obj = list.get(i7);
            int i8 = 0;
            while (true) {
                if (i8 < list2.size()) {
                    u1.e eVar = (u1.e) list2.get(i8);
                    if (eVar.f13696b == i6 && eVar.f13697c == i7) {
                        arrayList.add(obj);
                        break;
                    }
                    i8++;
                }
            }
        }
        return arrayList;
    }

    public static e e(String str) {
        return new e(HttpUrl.FRAGMENT_ENCODE_SET, Collections.emptyList(), Collections.singletonList(b.b(Uri.parse(str))), Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), null, null, false, Collections.emptyMap(), Collections.emptyList());
    }

    private static List f(List list, List list2, List list3, List list4, List list5) {
        ArrayList arrayList = new ArrayList();
        for (int i6 = 0; i6 < list.size(); i6++) {
            Uri uri = ((b) list.get(i6)).f3082a;
            if (!arrayList.contains(uri)) {
                arrayList.add(uri);
            }
        }
        b(list2, arrayList);
        b(list3, arrayList);
        b(list4, arrayList);
        b(list5, arrayList);
        return arrayList;
    }

    @Override // u1.c
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public e a(List list) {
        return new e(this.f3113a, this.f3114b, d(this.f3069e, 0, list), Collections.emptyList(), d(this.f3071g, 1, list), d(this.f3072h, 2, list), Collections.emptyList(), this.f3074j, this.f3075k, this.f3115c, this.f3076l, this.f3077m);
    }
}
