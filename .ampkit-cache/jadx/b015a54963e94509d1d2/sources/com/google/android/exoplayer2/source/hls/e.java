package com.google.android.exoplayer2.source.hls;

import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.drm.h;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.source.b0;
import com.google.android.exoplayer2.source.hls.i;
import com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker;
import com.google.android.exoplayer2.source.hls.playlist.e;
import com.google.android.exoplayer2.source.n;
import com.google.android.exoplayer2.source.p;
import com.google.android.exoplayer2.upstream.c;
import com.google.android.exoplayer2.v0;
import com.google.common.primitives.Ints;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.bs0;
import defpackage.eb2;
import defpackage.mf;
import defpackage.n10;
import defpackage.nb3;
import defpackage.p54;
import defpackage.pd1;
import defpackage.qd1;
import defpackage.qx2;
import defpackage.td3;
import defpackage.u5;
import defpackage.xx3;
import defpackage.xy3;
import defpackage.xz3;
import defpackage.zy3;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements n, HlsPlaylistTracker.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final qd1 f9787a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HlsPlaylistTracker f9788b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final pd1 f9789c;

    @Nullable
    private final xz3 d;
    private final com.google.android.exoplayer2.drm.i e;
    private final h.a f;
    private final com.google.android.exoplayer2.upstream.c g;
    private final p.a h;
    private final u5 i;
    private final n10 l;
    private final boolean m;
    private final int n;
    private final boolean o;
    private final qx2 p;

    @Nullable
    private n.a r;
    private int s;
    private zy3 t;
    private int x;
    private b0 y;
    private final i.b q = new b();
    private final IdentityHashMap<nb3, Integer> j = new IdentityHashMap<>();
    private final xx3 k = new xx3();
    private i[] u = new i[0];
    private i[] v = new i[0];
    private int[][] w = new int[0][];

    private class b implements i.b {
        private b() {
        }

        @Override // com.google.android.exoplayer2.source.b0.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void f(i iVar) {
            e.this.r.f(e.this);
        }

        @Override // com.google.android.exoplayer2.source.hls.i.b
        public void i(Uri uri) {
            e.this.f9788b.e(uri);
        }

        @Override // com.google.android.exoplayer2.source.hls.i.b
        public void onPrepared() {
            if (e.i(e.this) > 0) {
                return;
            }
            int i = 0;
            for (i iVar : e.this.u) {
                i += iVar.t().f28813a;
            }
            xy3[] xy3VarArr = new xy3[i];
            int i2 = 0;
            for (i iVar2 : e.this.u) {
                int i3 = iVar2.t().f28813a;
                int i4 = 0;
                while (i4 < i3) {
                    xy3VarArr[i2] = iVar2.t().b(i4);
                    i4++;
                    i2++;
                }
            }
            e.this.t = new zy3(xy3VarArr);
            e.this.r.k(e.this);
        }
    }

    public e(qd1 qd1Var, HlsPlaylistTracker hlsPlaylistTracker, pd1 pd1Var, @Nullable xz3 xz3Var, com.google.android.exoplayer2.drm.i iVar, h.a aVar, com.google.android.exoplayer2.upstream.c cVar, p.a aVar2, u5 u5Var, n10 n10Var, boolean z, int i, boolean z2, qx2 qx2Var) {
        this.f9787a = qd1Var;
        this.f9788b = hlsPlaylistTracker;
        this.f9789c = pd1Var;
        this.d = xz3Var;
        this.e = iVar;
        this.f = aVar;
        this.g = cVar;
        this.h = aVar2;
        this.i = u5Var;
        this.l = n10Var;
        this.m = z;
        this.n = i;
        this.o = z2;
        this.p = qx2Var;
        this.y = n10Var.a(new b0[0]);
    }

    private static v0 A(v0 v0Var) {
        String strL = p54.L(v0Var.i, 2);
        return new v0.b().U(v0Var.f10199a).W(v0Var.f10200b).M(v0Var.k).g0(eb2.g(strL)).K(strL).Z(v0Var.j).I(v0Var.f).b0(v0Var.g).n0(v0Var.q).S(v0Var.r).R(v0Var.s).i0(v0Var.d).e0(v0Var.e).G();
    }

    static /* synthetic */ int i(e eVar) {
        int i = eVar.s - 1;
        eVar.s = i;
        return i;
    }

    private void s(long j, List<e.a> list, List<i> list2, List<int[]> list3, Map<String, DrmInitData> map) {
        ArrayList arrayList = new ArrayList(list.size());
        ArrayList arrayList2 = new ArrayList(list.size());
        ArrayList arrayList3 = new ArrayList(list.size());
        HashSet hashSet = new HashSet();
        for (int i = 0; i < list.size(); i++) {
            String str = list.get(i).d;
            if (hashSet.add(str)) {
                arrayList.clear();
                arrayList2.clear();
                arrayList3.clear();
                boolean z = true;
                for (int i2 = 0; i2 < list.size(); i2++) {
                    if (p54.c(str, list.get(i2).d)) {
                        e.a aVar = list.get(i2);
                        arrayList3.add(Integer.valueOf(i2));
                        arrayList.add(aVar.f9826a);
                        arrayList2.add(aVar.f9827b);
                        z &= p54.K(aVar.f9827b.i, 1) == 1;
                    }
                }
                String str2 = "audio:" + str;
                i iVarX = x(str2, 1, (Uri[]) arrayList.toArray((Uri[]) p54.k(new Uri[0])), (v0[]) arrayList2.toArray(new v0[0]), null, Collections.emptyList(), map, j);
                list3.add(Ints.n(arrayList3));
                list2.add(iVarX);
                if (this.m && z) {
                    iVarX.d0(new xy3[]{new xy3(str2, (v0[]) arrayList2.toArray(new v0[0]))}, 0, new int[0]);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void v(com.google.android.exoplayer2.source.hls.playlist.e eVar, long j, List<i> list, List<int[]> list2, Map<String, DrmInitData> map) {
        boolean z;
        boolean z2;
        int i;
        int size = eVar.e.size();
        int[] iArr = new int[size];
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < eVar.e.size(); i4++) {
            v0 v0Var = eVar.e.get(i4).f9830b;
            if (v0Var.r > 0 || p54.L(v0Var.i, 2) != null) {
                iArr[i4] = 2;
                i2++;
            } else if (p54.L(v0Var.i, 1) != null) {
                iArr[i4] = 1;
                i3++;
            } else {
                iArr[i4] = -1;
            }
        }
        if (i2 > 0) {
            size = i2;
            z = true;
        } else {
            if (i3 < size) {
                size -= i3;
                z = false;
                z2 = true;
                Uri[] uriArr = new Uri[size];
                v0[] v0VarArr = new v0[size];
                int[] iArr2 = new int[size];
                int i5 = 0;
                for (i = 0; i < eVar.e.size(); i++) {
                    if ((!z || iArr[i] == 2) && (!z2 || iArr[i] != 1)) {
                        e.b bVar = eVar.e.get(i);
                        uriArr[i5] = bVar.f9829a;
                        v0VarArr[i5] = bVar.f9830b;
                        iArr2[i5] = i;
                        i5++;
                    }
                }
                String str = v0VarArr[0].i;
                int iK = p54.K(str, 2);
                int iK2 = p54.K(str, 1);
                boolean z3 = (iK2 != 1 || (iK2 == 0 && eVar.g.isEmpty())) && iK <= 1 && iK2 + iK > 0;
                i iVarX = x("main", (!z || iK2 <= 0) ? 0 : 1, uriArr, v0VarArr, eVar.j, eVar.k, map, j);
                list.add(iVarX);
                list2.add(iArr2);
                if (this.m || !z3) {
                }
                ArrayList arrayList = new ArrayList();
                if (iK > 0) {
                    v0[] v0VarArr2 = new v0[size];
                    for (int i6 = 0; i6 < size; i6++) {
                        v0VarArr2[i6] = A(v0VarArr[i6]);
                    }
                    arrayList.add(new xy3("main", v0VarArr2));
                    if (iK2 > 0 && (eVar.j != null || eVar.g.isEmpty())) {
                        arrayList.add(new xy3("main:audio", y(v0VarArr[0], eVar.j, false)));
                    }
                    List<v0> list3 = eVar.k;
                    if (list3 != null) {
                        for (int i7 = 0; i7 < list3.size(); i7++) {
                            arrayList.add(new xy3("main:cc:" + i7, list3.get(i7)));
                        }
                    }
                } else {
                    v0[] v0VarArr3 = new v0[size];
                    for (int i8 = 0; i8 < size; i8++) {
                        v0VarArr3[i8] = y(v0VarArr[i8], eVar.j, true);
                    }
                    arrayList.add(new xy3("main", v0VarArr3));
                }
                xy3 xy3Var = new xy3("main:id3", new v0.b().U("ID3").g0("application/id3").G());
                arrayList.add(xy3Var);
                iVarX.d0((xy3[]) arrayList.toArray(new xy3[0]), 0, arrayList.indexOf(xy3Var));
                return;
            }
            z = false;
        }
        z2 = false;
        Uri[] uriArr2 = new Uri[size];
        v0[] v0VarArr4 = new v0[size];
        int[] iArr22 = new int[size];
        int i52 = 0;
        while (i < eVar.e.size()) {
        }
        String str2 = v0VarArr4[0].i;
        int iK3 = p54.K(str2, 2);
        int iK22 = p54.K(str2, 1);
        if (iK22 != 1) {
        }
        i iVarX2 = x("main", (!z || iK22 <= 0) ? 0 : 1, uriArr2, v0VarArr4, eVar.j, eVar.k, map, j);
        list.add(iVarX2);
        list2.add(iArr22);
        if (this.m) {
        }
    }

    private void w(long j) {
        com.google.android.exoplayer2.source.hls.playlist.e eVar = (com.google.android.exoplayer2.source.hls.playlist.e) mf.e(this.f9788b.d());
        Map<String, DrmInitData> mapZ = this.o ? z(eVar.m) : Collections.emptyMap();
        boolean z = !eVar.e.isEmpty();
        List<e.a> list = eVar.g;
        List<e.a> list2 = eVar.h;
        this.s = 0;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (z) {
            v(eVar, j, arrayList, arrayList2, mapZ);
        }
        s(j, list, arrayList, arrayList2, mapZ);
        this.x = arrayList.size();
        int i = 0;
        while (i < list2.size()) {
            e.a aVar = list2.get(i);
            String str = "subtitle:" + i + Constants.COLON_SEPARATOR + aVar.d;
            ArrayList arrayList3 = arrayList2;
            int i2 = i;
            i iVarX = x(str, 3, new Uri[]{aVar.f9826a}, new v0[]{aVar.f9827b}, null, Collections.emptyList(), mapZ, j);
            arrayList3.add(new int[]{i2});
            arrayList.add(iVarX);
            iVarX.d0(new xy3[]{new xy3(str, aVar.f9827b)}, 0, new int[0]);
            i = i2 + 1;
            arrayList2 = arrayList3;
        }
        this.u = (i[]) arrayList.toArray(new i[0]);
        this.w = (int[][]) arrayList2.toArray(new int[0][]);
        this.s = this.u.length;
        for (int i3 = 0; i3 < this.x; i3++) {
            this.u[i3].m0(true);
        }
        for (i iVar : this.u) {
            iVar.B();
        }
        this.v = this.u;
    }

    private i x(String str, int i, Uri[] uriArr, v0[] v0VarArr, @Nullable v0 v0Var, @Nullable List<v0> list, Map<String, DrmInitData> map, long j) {
        return new i(str, i, this.q, new com.google.android.exoplayer2.source.hls.b(this.f9787a, this.f9788b, uriArr, v0VarArr, this.f9789c, this.d, this.k, list, this.p), map, this.i, j, v0Var, this.e, this.f, this.g, this.h, this.n);
    }

    private static v0 y(v0 v0Var, @Nullable v0 v0Var2, boolean z) {
        String strL;
        Metadata metadata;
        int i;
        String str;
        String str2;
        int i2;
        int i3;
        if (v0Var2 != null) {
            strL = v0Var2.i;
            metadata = v0Var2.j;
            i2 = v0Var2.y;
            i = v0Var2.d;
            i3 = v0Var2.e;
            str = v0Var2.f10201c;
            str2 = v0Var2.f10200b;
        } else {
            strL = p54.L(v0Var.i, 1);
            metadata = v0Var.j;
            if (z) {
                i2 = v0Var.y;
                i = v0Var.d;
                i3 = v0Var.e;
                str = v0Var.f10201c;
                str2 = v0Var.f10200b;
            } else {
                i = 0;
                str = null;
                str2 = null;
                i2 = -1;
                i3 = 0;
            }
        }
        return new v0.b().U(v0Var.f10199a).W(str2).M(v0Var.k).g0(eb2.g(strL)).K(strL).Z(metadata).I(z ? v0Var.f : -1).b0(z ? v0Var.g : -1).J(i2).i0(i).e0(i3).X(str).G();
    }

    private static Map<String, DrmInitData> z(List<DrmInitData> list) {
        ArrayList arrayList = new ArrayList(list);
        HashMap map = new HashMap();
        int i = 0;
        while (i < arrayList.size()) {
            DrmInitData drmInitDataF = list.get(i);
            String str = drmInitDataF.f9383c;
            i++;
            int i2 = i;
            while (i2 < arrayList.size()) {
                DrmInitData drmInitData = (DrmInitData) arrayList.get(i2);
                if (TextUtils.equals(drmInitData.f9383c, str)) {
                    drmInitDataF = drmInitDataF.f(drmInitData);
                    arrayList.remove(i2);
                } else {
                    i2++;
                }
            }
            map.put(str, drmInitDataF);
        }
        return map;
    }

    public void B() {
        this.f9788b.a(this);
        for (i iVar : this.u) {
            iVar.f0();
        }
        this.r = null;
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker.b
    public void a() {
        for (i iVar : this.u) {
            iVar.b0();
        }
        this.r.f(this);
    }

    @Override // com.google.android.exoplayer2.source.n, com.google.android.exoplayer2.source.b0
    public boolean b() {
        return this.y.b();
    }

    @Override // com.google.android.exoplayer2.source.n, com.google.android.exoplayer2.source.b0
    public long c() {
        return this.y.c();
    }

    @Override // com.google.android.exoplayer2.source.n
    public long d(long j, td3 td3Var) {
        for (i iVar : this.v) {
            if (iVar.R()) {
                return iVar.d(j, td3Var);
            }
        }
        return j;
    }

    @Override // com.google.android.exoplayer2.source.n, com.google.android.exoplayer2.source.b0
    public boolean e(long j) {
        if (this.t != null) {
            return this.y.e(j);
        }
        for (i iVar : this.u) {
            iVar.B();
        }
        return false;
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker.b
    public boolean f(Uri uri, c.C0438c c0438c, boolean z) {
        boolean zA0 = true;
        for (i iVar : this.u) {
            zA0 &= iVar.a0(uri, c0438c, z);
        }
        this.r.f(this);
        return zA0;
    }

    @Override // com.google.android.exoplayer2.source.n, com.google.android.exoplayer2.source.b0
    public long g() {
        return this.y.g();
    }

    @Override // com.google.android.exoplayer2.source.n, com.google.android.exoplayer2.source.b0
    public void h(long j) {
        this.y.h(j);
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x00df  */
    @Override // com.google.android.exoplayer2.source.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long j(bs0[] bs0VarArr, boolean[] zArr, nb3[] nb3VarArr, boolean[] zArr2, long j) {
        nb3[] nb3VarArr2 = nb3VarArr;
        int[] iArr = new int[bs0VarArr.length];
        int[] iArr2 = new int[bs0VarArr.length];
        for (int i = 0; i < bs0VarArr.length; i++) {
            nb3 nb3Var = nb3VarArr2[i];
            iArr[i] = nb3Var == null ? -1 : this.j.get(nb3Var).intValue();
            iArr2[i] = -1;
            bs0 bs0Var = bs0VarArr[i];
            if (bs0Var != null) {
                xy3 xy3VarD = bs0Var.d();
                int i2 = 0;
                while (true) {
                    i[] iVarArr = this.u;
                    if (i2 >= iVarArr.length) {
                        break;
                    }
                    if (iVarArr[i2].t().c(xy3VarD) != -1) {
                        iArr2[i] = i2;
                        break;
                    }
                    i2++;
                }
            }
        }
        this.j.clear();
        int length = bs0VarArr.length;
        nb3[] nb3VarArr3 = new nb3[length];
        nb3[] nb3VarArr4 = new nb3[bs0VarArr.length];
        bs0[] bs0VarArr2 = new bs0[bs0VarArr.length];
        i[] iVarArr2 = new i[this.u.length];
        int i3 = 0;
        int i4 = 0;
        boolean z = false;
        while (i4 < this.u.length) {
            for (int i5 = 0; i5 < bs0VarArr.length; i5++) {
                bs0 bs0Var2 = null;
                nb3VarArr4[i5] = iArr[i5] == i4 ? nb3VarArr2[i5] : null;
                if (iArr2[i5] == i4) {
                    bs0Var2 = bs0VarArr[i5];
                }
                bs0VarArr2[i5] = bs0Var2;
            }
            i iVar = this.u[i4];
            int i6 = i3;
            int i7 = length;
            int i8 = i4;
            bs0[] bs0VarArr3 = bs0VarArr2;
            i[] iVarArr3 = iVarArr2;
            boolean zJ0 = iVar.j0(bs0VarArr2, zArr, nb3VarArr4, zArr2, j, z);
            int i9 = 0;
            boolean z2 = false;
            while (true) {
                if (i9 >= bs0VarArr.length) {
                    break;
                }
                nb3 nb3Var2 = nb3VarArr4[i9];
                if (iArr2[i9] == i8) {
                    mf.e(nb3Var2);
                    nb3VarArr3[i9] = nb3Var2;
                    this.j.put(nb3Var2, Integer.valueOf(i8));
                    z2 = true;
                } else if (iArr[i9] == i8) {
                    mf.g(nb3Var2 == null);
                }
                i9++;
            }
            if (z2) {
                iVarArr3[i6] = iVar;
                i3 = i6 + 1;
                if (i6 == 0) {
                    iVar.m0(true);
                    if (!zJ0) {
                        i[] iVarArr4 = this.v;
                        if (iVarArr4.length == 0 || iVar != iVarArr4[0]) {
                            this.k.b();
                            z = true;
                        }
                    }
                } else {
                    iVar.m0(i8 < this.x);
                }
            } else {
                i3 = i6;
            }
            i4 = i8 + 1;
            nb3VarArr2 = nb3VarArr;
            iVarArr2 = iVarArr3;
            length = i7;
            bs0VarArr2 = bs0VarArr3;
        }
        System.arraycopy(nb3VarArr3, 0, nb3VarArr2, 0, length);
        i[] iVarArr5 = (i[]) p54.J0(iVarArr2, i3);
        this.v = iVarArr5;
        this.y = this.l.a(iVarArr5);
        return j;
    }

    @Override // com.google.android.exoplayer2.source.n
    public long l(long j) {
        i[] iVarArr = this.v;
        if (iVarArr.length > 0) {
            boolean zI0 = iVarArr[0].i0(j, false);
            int i = 1;
            while (true) {
                i[] iVarArr2 = this.v;
                if (i >= iVarArr2.length) {
                    break;
                }
                iVarArr2[i].i0(j, zI0);
                i++;
            }
            if (zI0) {
                this.k.b();
            }
        }
        return j;
    }

    @Override // com.google.android.exoplayer2.source.n
    public long m() {
        return -9223372036854775807L;
    }

    @Override // com.google.android.exoplayer2.source.n
    public void n(n.a aVar, long j) {
        this.r = aVar;
        this.f9788b.f(this);
        w(j);
    }

    @Override // com.google.android.exoplayer2.source.n
    public void r() throws IOException {
        for (i iVar : this.u) {
            iVar.r();
        }
    }

    @Override // com.google.android.exoplayer2.source.n
    public zy3 t() {
        return (zy3) mf.e(this.t);
    }

    @Override // com.google.android.exoplayer2.source.n
    public void u(long j, boolean z) {
        for (i iVar : this.v) {
            iVar.u(j, z);
        }
    }
}
