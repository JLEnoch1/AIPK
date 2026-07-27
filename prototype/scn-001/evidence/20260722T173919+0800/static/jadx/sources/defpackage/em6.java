package defpackage;

import android.graphics.Point;
import android.graphics.Rect;
import androidx.annotation.Nullable;
import com.google.android.gms.internal.mlkit_vision_barcode.zzi;
import com.google.android.gms.internal.mlkit_vision_barcode.zzj;
import com.google.android.gms.internal.mlkit_vision_barcode.zzk;
import com.google.android.gms.internal.mlkit_vision_barcode.zzl;
import com.google.android.gms.internal.mlkit_vision_barcode.zzm;
import com.google.android.gms.internal.mlkit_vision_barcode.zzn;
import com.google.android.gms.internal.mlkit_vision_barcode.zzo;
import com.google.android.gms.internal.mlkit_vision_barcode.zzp;
import com.google.android.gms.internal.mlkit_vision_barcode.zzq;
import com.google.android.gms.internal.mlkit_vision_barcode.zzr;
import com.google.android.gms.internal.mlkit_vision_barcode.zzs;
import com.google.android.gms.internal.mlkit_vision_barcode.zzt;
import com.google.android.gms.internal.mlkit_vision_barcode.zzu;
import defpackage.bk;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class em6 implements kk {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final zzu f20521a;

    public em6(zzu zzuVar) {
        this.f20521a = zzuVar;
    }

    @Nullable
    private static bk.b n(@Nullable zzj zzjVar) {
        if (zzjVar == null) {
            return null;
        }
        return new bk.b(zzjVar.f10702a, zzjVar.f10703b, zzjVar.f10704c, zzjVar.d, zzjVar.e, zzjVar.f, zzjVar.g, zzjVar.h);
    }

    @Override // defpackage.kk
    @Nullable
    public final bk.c a() {
        zzk zzkVar = this.f20521a.l;
        if (zzkVar == null) {
            return null;
        }
        return new bk.c(zzkVar.f10705a, zzkVar.f10706b, zzkVar.f10707c, zzkVar.d, zzkVar.e, n(zzkVar.f), n(zzkVar.g));
    }

    @Override // defpackage.kk
    @Nullable
    public final String b() {
        return this.f20521a.f10733c;
    }

    @Override // defpackage.kk
    @Nullable
    public final bk.i c() {
        zzq zzqVar = this.f20521a.g;
        if (zzqVar != null) {
            return new bk.i(zzqVar.f10723b, zzqVar.f10722a);
        }
        return null;
    }

    @Override // defpackage.kk
    @Nullable
    public final bk.e d() {
        zzm zzmVar = this.f20521a.n;
        if (zzmVar == null) {
            return null;
        }
        return new bk.e(zzmVar.f10711a, zzmVar.f10712b, zzmVar.f10713c, zzmVar.d, zzmVar.e, zzmVar.f, zzmVar.g, zzmVar.h, zzmVar.i, zzmVar.j, zzmVar.k, zzmVar.l, zzmVar.m, zzmVar.n);
    }

    @Override // defpackage.kk
    @Nullable
    public final Rect e() {
        zzu zzuVar = this.f20521a;
        if (zzuVar.e == null) {
            return null;
        }
        int i = 0;
        int iMax = Integer.MIN_VALUE;
        int iMax2 = Integer.MIN_VALUE;
        int iMin = Integer.MAX_VALUE;
        int iMin2 = Integer.MAX_VALUE;
        while (true) {
            Point[] pointArr = zzuVar.e;
            if (i >= pointArr.length) {
                return new Rect(iMin, iMin2, iMax, iMax2);
            }
            Point point = pointArr[i];
            iMin = Math.min(iMin, point.x);
            iMax = Math.max(iMax, point.x);
            iMin2 = Math.min(iMin2, point.y);
            iMax2 = Math.max(iMax2, point.y);
            i++;
        }
    }

    @Override // defpackage.kk
    @Nullable
    public final String f() {
        return this.f20521a.f10732b;
    }

    @Override // defpackage.kk
    public final int g() {
        return this.f20521a.d;
    }

    @Override // defpackage.kk
    @Nullable
    public final bk.f getEmail() {
        zzn zznVar = this.f20521a.f;
        if (zznVar != null) {
            return new bk.f(zznVar.f10714a, zznVar.f10715b, zznVar.f10716c, zznVar.d);
        }
        return null;
    }

    @Override // defpackage.kk
    public final int getFormat() {
        return this.f20521a.f10731a;
    }

    @Override // defpackage.kk
    @Nullable
    public final bk.k getUrl() {
        zzs zzsVar = this.f20521a.j;
        if (zzsVar != null) {
            return new bk.k(zzsVar.f10726a, zzsVar.f10727b);
        }
        return null;
    }

    @Override // defpackage.kk
    @Nullable
    public final bk.j h() {
        zzr zzrVar = this.f20521a.h;
        if (zzrVar != null) {
            return new bk.j(zzrVar.f10724a, zzrVar.f10725b);
        }
        return null;
    }

    @Override // defpackage.kk
    @Nullable
    public final bk.d i() {
        zzl zzlVar = this.f20521a.m;
        if (zzlVar == null) {
            return null;
        }
        zzp zzpVar = zzlVar.f10708a;
        bk.h hVar = zzpVar != null ? new bk.h(zzpVar.f10719a, zzpVar.f10720b, zzpVar.f10721c, zzpVar.d, zzpVar.e, zzpVar.f, zzpVar.g) : null;
        String str = zzlVar.f10709b;
        String str2 = zzlVar.f10710c;
        zzq[] zzqVarArr = zzlVar.d;
        ArrayList arrayList = new ArrayList();
        if (zzqVarArr != null) {
            for (zzq zzqVar : zzqVarArr) {
                if (zzqVar != null) {
                    arrayList.add(new bk.i(zzqVar.f10723b, zzqVar.f10722a));
                }
            }
        }
        zzn[] zznVarArr = zzlVar.e;
        ArrayList arrayList2 = new ArrayList();
        if (zznVarArr != null) {
            for (zzn zznVar : zznVarArr) {
                if (zznVar != null) {
                    arrayList2.add(new bk.f(zznVar.f10714a, zznVar.f10715b, zznVar.f10716c, zznVar.d));
                }
            }
        }
        String[] strArr = zzlVar.f;
        List listAsList = strArr != null ? Arrays.asList(strArr) : new ArrayList();
        zzi[] zziVarArr = zzlVar.g;
        ArrayList arrayList3 = new ArrayList();
        if (zziVarArr != null) {
            for (zzi zziVar : zziVarArr) {
                if (zziVar != null) {
                    arrayList3.add(new bk.a(zziVar.f10700a, zziVar.f10701b));
                }
            }
        }
        return new bk.d(hVar, str, str2, arrayList, arrayList2, listAsList, arrayList3);
    }

    @Override // defpackage.kk
    @Nullable
    public final byte[] j() {
        return this.f20521a.o;
    }

    @Override // defpackage.kk
    @Nullable
    public final Point[] k() {
        return this.f20521a.e;
    }

    @Override // defpackage.kk
    @Nullable
    public final bk.g l() {
        zzo zzoVar = this.f20521a.k;
        if (zzoVar != null) {
            return new bk.g(zzoVar.f10717a, zzoVar.f10718b);
        }
        return null;
    }

    @Override // defpackage.kk
    @Nullable
    public final bk.l m() {
        zzt zztVar = this.f20521a.i;
        if (zztVar != null) {
            return new bk.l(zztVar.f10728a, zztVar.f10729b, zztVar.f10730c);
        }
        return null;
    }
}
