package defpackage;

import android.text.TextUtils;
import androidx.annotation.ColorInt;
import androidx.annotation.Nullable;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class gd4 {

    @ColorInt
    private int f;
    private int h;
    private float o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f21532a = "";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f21533b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Set<String> f21534c = Collections.emptySet();
    private String d = "";

    @Nullable
    private String e = null;
    private boolean g = false;
    private boolean i = false;
    private int j = -1;
    private int k = -1;
    private int l = -1;
    private int m = -1;
    private int n = -1;
    private int p = -1;
    private boolean q = false;

    private static int B(int i, String str, @Nullable String str2, int i2) {
        if (str.isEmpty() || i == -1) {
            return i;
        }
        if (str.equals(str2)) {
            return i + i2;
        }
        return -1;
    }

    @CanIgnoreReturnValue
    public gd4 A(boolean z) {
        this.k = z ? 1 : 0;
        return this;
    }

    public int a() {
        if (this.i) {
            return this.h;
        }
        throw new IllegalStateException("Background color not defined.");
    }

    public boolean b() {
        return this.q;
    }

    public int c() {
        if (this.g) {
            return this.f;
        }
        throw new IllegalStateException("Font color not defined");
    }

    @Nullable
    public String d() {
        return this.e;
    }

    public float e() {
        return this.o;
    }

    public int f() {
        return this.n;
    }

    public int g() {
        return this.p;
    }

    public int h(@Nullable String str, @Nullable String str2, Set<String> set, @Nullable String str3) {
        if (this.f21532a.isEmpty() && this.f21533b.isEmpty() && this.f21534c.isEmpty() && this.d.isEmpty()) {
            return TextUtils.isEmpty(str2) ? 1 : 0;
        }
        int iB = B(B(B(0, this.f21532a, str, 1073741824), this.f21533b, str2, 2), this.d, str3, 4);
        if (iB == -1 || !set.containsAll(this.f21534c)) {
            return 0;
        }
        return iB + (this.f21534c.size() * 4);
    }

    public int i() {
        int i = this.l;
        if (i == -1 && this.m == -1) {
            return -1;
        }
        return (i == 1 ? 1 : 0) | (this.m == 1 ? 2 : 0);
    }

    public boolean j() {
        return this.i;
    }

    public boolean k() {
        return this.g;
    }

    public boolean l() {
        return this.j == 1;
    }

    public boolean m() {
        return this.k == 1;
    }

    @CanIgnoreReturnValue
    public gd4 n(int i) {
        this.h = i;
        this.i = true;
        return this;
    }

    @CanIgnoreReturnValue
    public gd4 o(boolean z) {
        this.l = z ? 1 : 0;
        return this;
    }

    @CanIgnoreReturnValue
    public gd4 p(boolean z) {
        this.q = z;
        return this;
    }

    @CanIgnoreReturnValue
    public gd4 q(int i) {
        this.f = i;
        this.g = true;
        return this;
    }

    @CanIgnoreReturnValue
    public gd4 r(@Nullable String str) {
        this.e = str == null ? null : lf.e(str);
        return this;
    }

    @CanIgnoreReturnValue
    public gd4 s(float f) {
        this.o = f;
        return this;
    }

    @CanIgnoreReturnValue
    public gd4 t(int i) {
        this.n = i;
        return this;
    }

    @CanIgnoreReturnValue
    public gd4 u(boolean z) {
        this.m = z ? 1 : 0;
        return this;
    }

    @CanIgnoreReturnValue
    public gd4 v(int i) {
        this.p = i;
        return this;
    }

    public void w(String[] strArr) {
        this.f21534c = new HashSet(Arrays.asList(strArr));
    }

    public void x(String str) {
        this.f21532a = str;
    }

    public void y(String str) {
        this.f21533b = str;
    }

    public void z(String str) {
        this.d = str;
    }
}
