package com.bytedance.embedapplog;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
class x extends kt {
    private static final long[] xt = {60000};
    private long cw;
    private boolean r;

    x(f fVar) {
        super(fVar);
        this.r = true;
    }

    @Override // com.bytedance.embedapplog.kt
    public boolean cw() {
        Bundle bundleJ;
        long jCurrentTimeMillis = System.currentTimeMillis();
        ch chVarAe = this.j.ae();
        if (chVarAe != null && (bundleJ = chVarAe.j(jCurrentTimeMillis, 50000L)) != null) {
            j.j("play_session", bundleJ, 1);
            j.xt();
        }
        sm smVarCw = this.j.cw();
        wq wqVarUp = this.j.up();
        if (wqVarUp.qv() != 0) {
            JSONObject jSONObjectXt = ri.xt(wqVarUp.j());
            if (jSONObjectXt != null) {
                j(smVarCw.j(jSONObjectXt));
                this.cw = System.currentTimeMillis();
                return true;
            }
            uc.xt((Throwable) null);
        }
        return false;
    }

    public void j(boolean z) {
        this.r = z;
    }

    @Override // com.bytedance.embedapplog.kt
    String r() {
        return "s";
    }

    @Override // com.bytedance.embedapplog.kt
    long[] xt() {
        return xt;
    }

    @Override // com.bytedance.embedapplog.kt
    long j() {
        long jX = this.j.r().x();
        if (jX > 60000 || jX <= 0) {
            jX = 60000;
        }
        xt[0] = jX;
        return this.cw + jX;
    }

    private void j(ArrayList<zz> arrayList) {
        int iJ;
        sm smVarCw = this.j.cw();
        ArrayList<zz> arrayList2 = new ArrayList<>();
        ArrayList<zz> arrayList3 = new ArrayList<>();
        rn rnVarR = this.j.r();
        ArrayList arrayList4 = new ArrayList();
        if (!arrayList.isEmpty()) {
            arrayList4.addAll(arrayList);
        }
        ArrayList<zz> arrayListJ = smVarCw.j();
        if (!arrayListJ.isEmpty()) {
            arrayList4.addAll(arrayListJ);
        }
        if (arrayList4.size() > 0) {
            Iterator it = arrayList4.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                zz zzVar = (zz) it.next();
                byte[] bArr = zzVar.vl;
                if (bArr != null && bArr.length > 0) {
                    if (this.r) {
                        f fVar = this.j;
                        iJ = q.j(qb.j(fVar, fVar.xt(), this.j.up().j()), zzVar.vl, rnVarR);
                    } else {
                        iJ = 200;
                    }
                    if (q.j(iJ)) {
                        if (arrayList.contains(zzVar)) {
                            zzVar.ws = iJ;
                            arrayList3.add(zzVar);
                        }
                    } else if (iJ == 200) {
                        arrayList2.add(zzVar);
                    } else {
                        zzVar.ws = iJ;
                        arrayList3.add(zzVar);
                    }
                } else {
                    arrayList2.add(zzVar);
                }
            }
            if (arrayList2.size() > 0 || arrayList3.size() > 0) {
                smVarCw.j(arrayList2, arrayList3, arrayList);
            }
            uc.r(r() + " " + arrayList2.size() + " " + arrayList4.size(), null);
        }
    }
}
