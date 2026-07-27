package defpackage;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.annotation.CheckResult;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.g;
import com.google.android.exoplayer2.v0;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class xy3 implements g {
    private static final String f = p54.t0(0);
    private static final String g = p54.t0(1);
    public static final g.a<xy3> h = new g.a() { // from class: wy3
        @Override // com.google.android.exoplayer2.g.a
        public final g a(Bundle bundle) {
            return xy3.e(bundle);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27904a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f27905b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f27906c;
    private final v0[] d;
    private int e;

    public xy3(v0... v0VarArr) {
        this("", v0VarArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ xy3 e(Bundle bundle) {
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(f);
        return new xy3(bundle.getString(g, ""), (v0[]) (parcelableArrayList == null ? ImmutableList.of() : pq.b(v0.B0, parcelableArrayList)).toArray(new v0[0]));
    }

    private static void f(String str, @Nullable String str2, @Nullable String str3, int i) {
        yy1.d("TrackGroup", "", new IllegalStateException("Different " + str + " combined in one TrackGroup: '" + str2 + "' (track 0) and '" + str3 + "' (track " + i + ")"));
    }

    private static String g(@Nullable String str) {
        return (str == null || str.equals("und")) ? "" : str;
    }

    private static int h(int i) {
        return i | 16384;
    }

    private void i() {
        String strG = g(this.d[0].f10201c);
        int iH = h(this.d[0].e);
        int i = 1;
        while (true) {
            v0[] v0VarArr = this.d;
            if (i >= v0VarArr.length) {
                return;
            }
            if (!strG.equals(g(v0VarArr[i].f10201c))) {
                v0[] v0VarArr2 = this.d;
                f("languages", v0VarArr2[0].f10201c, v0VarArr2[i].f10201c, i);
                return;
            } else {
                if (iH != h(this.d[i].e)) {
                    f("role flags", Integer.toBinaryString(this.d[0].e), Integer.toBinaryString(this.d[i].e), i);
                    return;
                }
                i++;
            }
        }
    }

    @CheckResult
    public xy3 b(String str) {
        return new xy3(str, this.d);
    }

    public v0 c(int i) {
        return this.d[i];
    }

    public int d(v0 v0Var) {
        int i = 0;
        while (true) {
            v0[] v0VarArr = this.d;
            if (i >= v0VarArr.length) {
                return -1;
            }
            if (v0Var == v0VarArr[i]) {
                return i;
            }
            i++;
        }
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || xy3.class != obj.getClass()) {
            return false;
        }
        xy3 xy3Var = (xy3) obj;
        return this.f27905b.equals(xy3Var.f27905b) && Arrays.equals(this.d, xy3Var.d);
    }

    public int hashCode() {
        if (this.e == 0) {
            this.e = ((527 + this.f27905b.hashCode()) * 31) + Arrays.hashCode(this.d);
        }
        return this.e;
    }

    @Override // com.google.android.exoplayer2.g
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(this.d.length);
        for (v0 v0Var : this.d) {
            arrayList.add(v0Var.i(true));
        }
        bundle.putParcelableArrayList(f, arrayList);
        bundle.putString(g, this.f27905b);
        return bundle;
    }

    public xy3(String str, v0... v0VarArr) {
        mf.a(v0VarArr.length > 0);
        this.f27905b = str;
        this.d = v0VarArr;
        this.f27904a = v0VarArr.length;
        int iK = eb2.k(v0VarArr[0].l);
        this.f27906c = iK == -1 ? eb2.k(v0VarArr[0].k) : iK;
        i();
    }
}
