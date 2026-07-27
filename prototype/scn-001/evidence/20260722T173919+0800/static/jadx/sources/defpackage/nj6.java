package defpackage;

import android.graphics.Point;
import android.graphics.Rect;
import androidx.annotation.Nullable;
import com.google.android.gms.internal.mlkit_vision_barcode.zzxp;
import com.google.android.gms.internal.mlkit_vision_barcode.zzxq;
import com.google.android.gms.internal.mlkit_vision_barcode.zzxr;
import com.google.android.gms.internal.mlkit_vision_barcode.zzxs;
import com.google.android.gms.internal.mlkit_vision_barcode.zzxt;
import com.google.android.gms.internal.mlkit_vision_barcode.zzxu;
import com.google.android.gms.internal.mlkit_vision_barcode.zzxv;
import com.google.android.gms.internal.mlkit_vision_barcode.zzxw;
import com.google.android.gms.internal.mlkit_vision_barcode.zzxx;
import com.google.android.gms.internal.mlkit_vision_barcode.zzxy;
import com.google.android.gms.internal.mlkit_vision_barcode.zzxz;
import com.google.android.gms.internal.mlkit_vision_barcode.zzya;
import com.google.android.gms.internal.mlkit_vision_barcode.zzyb;
import defpackage.bk;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class nj6 implements kk {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final zzyb f24580a;

    public nj6(zzyb zzybVar) {
        this.f24580a = zzybVar;
    }

    @Nullable
    private static bk.b n(@Nullable zzxq zzxqVar) {
        if (zzxqVar == null) {
            return null;
        }
        return new bk.b(zzxqVar.F(), zzxqVar.D(), zzxqVar.q(), zzxqVar.w(), zzxqVar.A(), zzxqVar.E(), zzxqVar.I(), zzxqVar.H());
    }

    @Override // defpackage.kk
    @Nullable
    public final bk.c a() {
        zzxr zzxrVarA = this.f24580a.A();
        if (zzxrVarA != null) {
            return new bk.c(zzxrVarA.H(), zzxrVarA.A(), zzxrVarA.D(), zzxrVarA.E(), zzxrVarA.F(), n(zzxrVarA.w()), n(zzxrVarA.q()));
        }
        return null;
    }

    @Override // defpackage.kk
    @Nullable
    public final String b() {
        return this.f24580a.U();
    }

    @Override // defpackage.kk
    @Nullable
    public final bk.i c() {
        zzxx zzxxVarI = this.f24580a.I();
        if (zzxxVarI != null) {
            return new bk.i(zzxxVarI.w(), zzxxVarI.q());
        }
        return null;
    }

    @Override // defpackage.kk
    @Nullable
    public final bk.e d() {
        zzxt zzxtVarE = this.f24580a.E();
        if (zzxtVarE != null) {
            return new bk.e(zzxtVarE.F(), zzxtVarE.I(), zzxtVarE.b0(), zzxtVarE.U(), zzxtVarE.J(), zzxtVarE.A(), zzxtVarE.q(), zzxtVarE.w(), zzxtVarE.D(), zzxtVarE.V(), zzxtVarE.S(), zzxtVarE.H(), zzxtVarE.E(), zzxtVarE.T());
        }
        return null;
    }

    @Override // defpackage.kk
    @Nullable
    public final Rect e() {
        Point[] pointArrK0 = this.f24580a.k0();
        if (pointArrK0 == null) {
            return null;
        }
        int iMax = Integer.MIN_VALUE;
        int iMax2 = Integer.MIN_VALUE;
        int iMin = Integer.MAX_VALUE;
        int iMin2 = Integer.MAX_VALUE;
        for (Point point : pointArrK0) {
            iMin = Math.min(iMin, point.x);
            iMax = Math.max(iMax, point.x);
            iMin2 = Math.min(iMin2, point.y);
            iMax2 = Math.max(iMax2, point.y);
        }
        return new Rect(iMin, iMin2, iMax, iMax2);
    }

    @Override // defpackage.kk
    @Nullable
    public final String f() {
        return this.f24580a.V();
    }

    @Override // defpackage.kk
    public final int g() {
        return this.f24580a.w();
    }

    @Override // defpackage.kk
    @Nullable
    public final bk.f getEmail() {
        zzxu zzxuVarF = this.f24580a.F();
        if (zzxuVarF == null) {
            return null;
        }
        return new bk.f(zzxuVarF.q(), zzxuVarF.w(), zzxuVarF.D(), zzxuVarF.A());
    }

    @Override // defpackage.kk
    public final int getFormat() {
        return this.f24580a.q();
    }

    @Override // defpackage.kk
    @Nullable
    public final bk.k getUrl() {
        zzxz zzxzVarS = this.f24580a.S();
        if (zzxzVarS != null) {
            return new bk.k(zzxzVarS.q(), zzxzVarS.w());
        }
        return null;
    }

    @Override // defpackage.kk
    @Nullable
    public final bk.j h() {
        zzxy zzxyVarJ = this.f24580a.J();
        if (zzxyVarJ != null) {
            return new bk.j(zzxyVarJ.q(), zzxyVarJ.w());
        }
        return null;
    }

    @Override // defpackage.kk
    @Nullable
    public final bk.d i() {
        zzxs zzxsVarD = this.f24580a.D();
        if (zzxsVarD == null) {
            return null;
        }
        zzxw zzxwVarQ = zzxsVarD.q();
        bk.h hVar = zzxwVarQ != null ? new bk.h(zzxwVarQ.w(), zzxwVarQ.F(), zzxwVarQ.E(), zzxwVarQ.q(), zzxwVarQ.D(), zzxwVarQ.A(), zzxwVarQ.H()) : null;
        String strW = zzxsVarD.w();
        String strA = zzxsVarD.A();
        zzxx[] zzxxVarArrF = zzxsVarD.F();
        ArrayList arrayList = new ArrayList();
        if (zzxxVarArrF != null) {
            for (zzxx zzxxVar : zzxxVarArrF) {
                if (zzxxVar != null) {
                    arrayList.add(new bk.i(zzxxVar.w(), zzxxVar.q()));
                }
            }
        }
        zzxu[] zzxuVarArrE = zzxsVarD.E();
        ArrayList arrayList2 = new ArrayList();
        if (zzxuVarArrE != null) {
            for (zzxu zzxuVar : zzxuVarArrE) {
                if (zzxuVar != null) {
                    arrayList2.add(new bk.f(zzxuVar.q(), zzxuVar.w(), zzxuVar.D(), zzxuVar.A()));
                }
            }
        }
        List listAsList = zzxsVarD.H() != null ? Arrays.asList((String[]) mz2.k(zzxsVarD.H())) : new ArrayList();
        zzxp[] zzxpVarArrD = zzxsVarD.D();
        ArrayList arrayList3 = new ArrayList();
        if (zzxpVarArrD != null) {
            for (zzxp zzxpVar : zzxpVarArrD) {
                if (zzxpVar != null) {
                    arrayList3.add(new bk.a(zzxpVar.q(), zzxpVar.w()));
                }
            }
        }
        return new bk.d(hVar, strW, strA, arrayList, arrayList2, listAsList, arrayList3);
    }

    @Override // defpackage.kk
    @Nullable
    public final byte[] j() {
        return this.f24580a.b0();
    }

    @Override // defpackage.kk
    @Nullable
    public final Point[] k() {
        return this.f24580a.k0();
    }

    @Override // defpackage.kk
    @Nullable
    public final bk.g l() {
        zzxv zzxvVarH = this.f24580a.H();
        if (zzxvVarH != null) {
            return new bk.g(zzxvVarH.q(), zzxvVarH.w());
        }
        return null;
    }

    @Override // defpackage.kk
    @Nullable
    public final bk.l m() {
        zzya zzyaVarT = this.f24580a.T();
        if (zzyaVarT != null) {
            return new bk.l(zzyaVarT.A(), zzyaVarT.w(), zzyaVarT.q());
        }
        return null;
    }
}
