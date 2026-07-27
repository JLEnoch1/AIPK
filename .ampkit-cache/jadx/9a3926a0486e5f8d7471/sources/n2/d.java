package n2;

import android.text.TextUtils;
import com.google.android.exoplayer2.util.s0;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f12419f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f12421h;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f12428o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f12414a = HttpUrl.FRAGMENT_ENCODE_SET;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f12415b = HttpUrl.FRAGMENT_ENCODE_SET;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Set f12416c = Collections.emptySet();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f12417d = HttpUrl.FRAGMENT_ENCODE_SET;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f12418e = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f12420g = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f12422i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f12423j = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f12424k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f12425l = -1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f12426m = -1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f12427n = -1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f12429p = -1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f12430q = false;

    private static int z(int i6, String str, String str2, int i7) {
        if (str.isEmpty() || i6 == -1) {
            return i6;
        }
        if (str.equals(str2)) {
            return i6 + i7;
        }
        return -1;
    }

    public int a() {
        if (this.f12422i) {
            return this.f12421h;
        }
        throw new IllegalStateException("Background color not defined.");
    }

    public boolean b() {
        return this.f12430q;
    }

    public int c() {
        if (this.f12420g) {
            return this.f12419f;
        }
        throw new IllegalStateException("Font color not defined");
    }

    public String d() {
        return this.f12418e;
    }

    public float e() {
        return this.f12428o;
    }

    public int f() {
        return this.f12427n;
    }

    public int g() {
        return this.f12429p;
    }

    public int h(String str, String str2, Set set, String str3) {
        if (this.f12414a.isEmpty() && this.f12415b.isEmpty() && this.f12416c.isEmpty() && this.f12417d.isEmpty()) {
            return TextUtils.isEmpty(str2) ? 1 : 0;
        }
        int iZ = z(z(z(0, this.f12414a, str, 1073741824), this.f12415b, str2, 2), this.f12417d, str3, 4);
        if (iZ == -1 || !set.containsAll(this.f12416c)) {
            return 0;
        }
        return iZ + (this.f12416c.size() * 4);
    }

    public int i() {
        int i6 = this.f12425l;
        if (i6 == -1 && this.f12426m == -1) {
            return -1;
        }
        return (i6 == 1 ? 1 : 0) | (this.f12426m == 1 ? 2 : 0);
    }

    public boolean j() {
        return this.f12422i;
    }

    public boolean k() {
        return this.f12420g;
    }

    public boolean l() {
        return this.f12423j == 1;
    }

    public boolean m() {
        return this.f12424k == 1;
    }

    public d n(int i6) {
        this.f12421h = i6;
        this.f12422i = true;
        return this;
    }

    public d o(boolean z5) {
        this.f12425l = z5 ? 1 : 0;
        return this;
    }

    public d p(boolean z5) {
        this.f12430q = z5;
        return this;
    }

    public d q(int i6) {
        this.f12419f = i6;
        this.f12420g = true;
        return this;
    }

    public d r(String str) {
        this.f12418e = s0.S0(str);
        return this;
    }

    public d s(boolean z5) {
        this.f12426m = z5 ? 1 : 0;
        return this;
    }

    public d t(int i6) {
        this.f12429p = i6;
        return this;
    }

    public void u(String[] strArr) {
        this.f12416c = new HashSet(Arrays.asList(strArr));
    }

    public void v(String str) {
        this.f12414a = str;
    }

    public void w(String str) {
        this.f12415b = str;
    }

    public void x(String str) {
        this.f12417d = str;
    }

    public d y(boolean z5) {
        this.f12424k = z5 ? 1 : 0;
        return this;
    }
}
