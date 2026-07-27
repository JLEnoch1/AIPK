package com.ss.android.socialbase.downloader.az;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.SparseArray;
import androidx.core.view.PointerIconCompat;
import com.bytedance.sdk.component.utils.vl;
import com.ss.android.socialbase.downloader.ae.j;
import com.ss.android.socialbase.downloader.r.a;
import com.ss.android.socialbase.downloader.r.ae;
import com.ss.android.socialbase.downloader.r.av;
import com.ss.android.socialbase.downloader.r.az;
import com.ss.android.socialbase.downloader.r.ch;
import com.ss.android.socialbase.downloader.r.ed;
import com.ss.android.socialbase.downloader.r.f;
import com.ss.android.socialbase.downloader.r.g;
import com.ss.android.socialbase.downloader.r.gx;
import com.ss.android.socialbase.downloader.r.h;
import com.ss.android.socialbase.downloader.r.i;
import com.ss.android.socialbase.downloader.r.jy;
import com.ss.android.socialbase.downloader.r.kt;
import com.ss.android.socialbase.downloader.r.l;
import com.ss.android.socialbase.downloader.r.m;
import com.ss.android.socialbase.downloader.r.mi;
import com.ss.android.socialbase.downloader.r.n;
import com.ss.android.socialbase.downloader.r.oq;
import com.ss.android.socialbase.downloader.r.p;
import com.ss.android.socialbase.downloader.r.qv;
import com.ss.android.socialbase.downloader.r.rn;
import com.ss.android.socialbase.downloader.r.s;
import com.ss.android.socialbase.downloader.r.tj;
import com.ss.android.socialbase.downloader.r.tl;
import com.ss.android.socialbase.downloader.r.v;
import com.ss.android.socialbase.downloader.r.w;
import com.ss.android.socialbase.downloader.r.wq;
import com.ss.android.socialbase.downloader.r.ws;
import com.ss.android.socialbase.downloader.r.x;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class ae {
    private static Handler j = new Handler(Looper.getMainLooper());

    public static com.ss.android.socialbase.downloader.ae.j j(final com.ss.android.socialbase.downloader.ae.r rVar) {
        if (rVar == null) {
            return null;
        }
        return new j.AbstractBinderC0607j() { // from class: com.ss.android.socialbase.downloader.az.ae.1
            @Override // com.ss.android.socialbase.downloader.ae.j
            public v ae() throws RemoteException {
                return ae.j(rVar.tl());
            }

            @Override // com.ss.android.socialbase.downloader.ae.j
            public p cw() throws RemoteException {
                return ae.j(rVar.oq());
            }

            @Override // com.ss.android.socialbase.downloader.ae.j
            public i g() throws RemoteException {
                return ae.j(rVar.g());
            }

            @Override // com.ss.android.socialbase.downloader.ae.j
            public com.ss.android.socialbase.downloader.ae.cw j() throws RemoteException {
                return rVar.j();
            }

            @Override // com.ss.android.socialbase.downloader.ae.j
            public com.ss.android.socialbase.downloader.r.ae m() throws RemoteException {
                return ae.j(rVar.r());
            }

            @Override // com.ss.android.socialbase.downloader.ae.j
            public qv oq() throws RemoteException {
                return ae.j(rVar.up());
            }

            @Override // com.ss.android.socialbase.downloader.ae.j
            public com.ss.android.socialbase.downloader.r.tl qv() throws RemoteException {
                return ae.j(rVar.ws());
            }

            @Override // com.ss.android.socialbase.downloader.ae.j
            public rn r() throws RemoteException {
                return ae.j(rVar.qv());
            }

            @Override // com.ss.android.socialbase.downloader.ae.j
            public ed tl() throws RemoteException {
                return ae.j(rVar.ae());
            }

            @Override // com.ss.android.socialbase.downloader.ae.j
            public com.ss.android.socialbase.downloader.r.g up() throws RemoteException {
                return ae.j(rVar.cw());
            }

            @Override // com.ss.android.socialbase.downloader.ae.j
            public int vl() throws RemoteException {
                return rVar.tj().size();
            }

            @Override // com.ss.android.socialbase.downloader.ae.j
            public com.ss.android.socialbase.downloader.r.m xt() throws RemoteException {
                return ae.j(rVar.m());
            }

            @Override // com.ss.android.socialbase.downloader.ae.j
            public jy cw(int i) throws RemoteException {
                return ae.j(rVar.m(i));
            }

            @Override // com.ss.android.socialbase.downloader.ae.j
            public int j(int i) throws RemoteException {
                return rVar.xt(m.up(i));
            }

            @Override // com.ss.android.socialbase.downloader.ae.j
            public com.ss.android.socialbase.downloader.r.oq xt(int i) throws RemoteException {
                return ae.j(rVar.cw(m.up(i)), i != com.ss.android.socialbase.downloader.xt.tl.SUB.ordinal());
            }

            @Override // com.ss.android.socialbase.downloader.ae.j
            public com.ss.android.socialbase.downloader.r.oq j(int i, int i2) throws RemoteException {
                return ae.j(rVar.j(m.up(i), i2), i != com.ss.android.socialbase.downloader.xt.tl.SUB.ordinal());
            }
        };
    }

    public static com.ss.android.socialbase.downloader.r.oq j(final a aVar, final boolean z) {
        if (aVar == null) {
            return null;
        }
        return new oq.j() { // from class: com.ss.android.socialbase.downloader.az.ae.12
            @Override // com.ss.android.socialbase.downloader.r.oq
            public void ae(final com.ss.android.socialbase.downloader.ae.cw cwVar) throws RemoteException {
                if (z) {
                    ae.j.post(new Runnable() { // from class: com.ss.android.socialbase.downloader.az.ae.12.11
                        @Override // java.lang.Runnable
                        public void run() {
                            aVar.tl(cwVar);
                        }
                    });
                } else {
                    aVar.tl(cwVar);
                }
            }

            @Override // com.ss.android.socialbase.downloader.r.oq
            public void cw(final com.ss.android.socialbase.downloader.ae.cw cwVar) throws RemoteException {
                if (z) {
                    ae.j.post(new Runnable() { // from class: com.ss.android.socialbase.downloader.az.ae.12.6
                        @Override // java.lang.Runnable
                        public void run() {
                            aVar.cw(cwVar);
                        }
                    });
                } else {
                    aVar.cw(cwVar);
                }
            }

            @Override // com.ss.android.socialbase.downloader.r.oq
            public void g(final com.ss.android.socialbase.downloader.ae.cw cwVar) throws RemoteException {
                a aVar2 = aVar;
                if (aVar2 instanceof kt) {
                    if (z) {
                        ae.j.post(new Runnable() { // from class: com.ss.android.socialbase.downloader.az.ae.12.4
                            @Override // java.lang.Runnable
                            public void run() {
                                ((kt) aVar).ae(cwVar);
                            }
                        });
                    } else {
                        ((kt) aVar2).ae(cwVar);
                    }
                }
            }

            @Override // com.ss.android.socialbase.downloader.r.oq
            public int j() throws RemoteException {
                return aVar.hashCode();
            }

            @Override // com.ss.android.socialbase.downloader.r.oq
            public void m(final com.ss.android.socialbase.downloader.ae.cw cwVar) throws RemoteException {
                if (z) {
                    ae.j.post(new Runnable() { // from class: com.ss.android.socialbase.downloader.az.ae.12.10
                        @Override // java.lang.Runnable
                        public void run() {
                            aVar.m(cwVar);
                        }
                    });
                } else {
                    aVar.m(cwVar);
                }
            }

            @Override // com.ss.android.socialbase.downloader.r.oq
            public void r(final com.ss.android.socialbase.downloader.ae.cw cwVar) throws RemoteException {
                if (z) {
                    ae.j.post(new Runnable() { // from class: com.ss.android.socialbase.downloader.az.ae.12.7
                        @Override // java.lang.Runnable
                        public void run() {
                            aVar.r(cwVar);
                        }
                    });
                } else {
                    aVar.r(cwVar);
                }
            }

            @Override // com.ss.android.socialbase.downloader.r.oq
            public void tl(final com.ss.android.socialbase.downloader.ae.cw cwVar) throws RemoteException {
                if (z) {
                    ae.j.post(new Runnable() { // from class: com.ss.android.socialbase.downloader.az.ae.12.12
                        @Override // java.lang.Runnable
                        public void run() {
                            aVar.g(cwVar);
                        }
                    });
                } else {
                    aVar.g(cwVar);
                }
            }

            @Override // com.ss.android.socialbase.downloader.r.oq
            public void up(final com.ss.android.socialbase.downloader.ae.cw cwVar) throws RemoteException {
                if (z) {
                    ae.j.post(new Runnable() { // from class: com.ss.android.socialbase.downloader.az.ae.12.8
                        @Override // java.lang.Runnable
                        public void run() {
                            aVar.up(cwVar);
                        }
                    });
                } else {
                    aVar.up(cwVar);
                }
            }

            @Override // com.ss.android.socialbase.downloader.r.oq
            public void xt(final com.ss.android.socialbase.downloader.ae.cw cwVar) throws RemoteException {
                if (z) {
                    ae.j.post(new Runnable() { // from class: com.ss.android.socialbase.downloader.az.ae.12.5
                        @Override // java.lang.Runnable
                        public void run() {
                            aVar.xt(cwVar);
                        }
                    });
                } else {
                    aVar.xt(cwVar);
                }
            }

            @Override // com.ss.android.socialbase.downloader.r.oq
            public void j(final com.ss.android.socialbase.downloader.ae.cw cwVar) throws RemoteException {
                if (z) {
                    ae.j.post(new Runnable() { // from class: com.ss.android.socialbase.downloader.az.ae.12.1
                        @Override // java.lang.Runnable
                        public void run() {
                            aVar.j(cwVar);
                        }
                    });
                } else {
                    aVar.j(cwVar);
                }
            }

            @Override // com.ss.android.socialbase.downloader.r.oq
            public void cw(final com.ss.android.socialbase.downloader.ae.cw cwVar, final com.ss.android.socialbase.downloader.up.j jVar) throws RemoteException {
                if (z) {
                    ae.j.post(new Runnable() { // from class: com.ss.android.socialbase.downloader.az.ae.12.3
                        @Override // java.lang.Runnable
                        public void run() {
                            aVar.cw(cwVar, jVar);
                        }
                    });
                } else {
                    aVar.cw(cwVar, jVar);
                }
            }

            @Override // com.ss.android.socialbase.downloader.r.oq
            public void xt(final com.ss.android.socialbase.downloader.ae.cw cwVar, final com.ss.android.socialbase.downloader.up.j jVar) throws RemoteException {
                if (z) {
                    ae.j.post(new Runnable() { // from class: com.ss.android.socialbase.downloader.az.ae.12.2
                        @Override // java.lang.Runnable
                        public void run() {
                            aVar.xt(cwVar, jVar);
                        }
                    });
                } else {
                    aVar.xt(cwVar, jVar);
                }
            }

            @Override // com.ss.android.socialbase.downloader.r.oq
            public void j(final com.ss.android.socialbase.downloader.ae.cw cwVar, final com.ss.android.socialbase.downloader.up.j jVar) throws RemoteException {
                if (z) {
                    ae.j.post(new Runnable() { // from class: com.ss.android.socialbase.downloader.az.ae.12.9
                        @Override // java.lang.Runnable
                        public void run() {
                            aVar.j(cwVar, jVar);
                        }
                    });
                } else {
                    aVar.j(cwVar, jVar);
                }
            }
        };
    }

    public static p j(final h hVar) {
        if (hVar == null) {
            return null;
        }
        return new p.j() { // from class: com.ss.android.socialbase.downloader.az.ae.23
            @Override // com.ss.android.socialbase.downloader.r.p
            public void j(int i, com.ss.android.socialbase.downloader.ae.cw cwVar, String str, String str2) throws RemoteException {
                hVar.j(i, cwVar, str, str2);
            }

            @Override // com.ss.android.socialbase.downloader.r.p
            public boolean j(boolean z) throws RemoteException {
                return hVar.j(z);
            }

            @Override // com.ss.android.socialbase.downloader.r.p
            public String j() throws RemoteException {
                return hVar.j();
            }
        };
    }

    public static rn j(final wq wqVar) {
        if (wqVar == null) {
            return null;
        }
        return new rn.j() { // from class: com.ss.android.socialbase.downloader.az.ae.26
            @Override // com.ss.android.socialbase.downloader.r.rn
            public boolean cw(com.ss.android.socialbase.downloader.ae.cw cwVar) throws RemoteException {
                return wqVar.cw(cwVar);
            }

            @Override // com.ss.android.socialbase.downloader.r.rn
            public boolean j(com.ss.android.socialbase.downloader.ae.cw cwVar) throws RemoteException {
                return wqVar.j(cwVar);
            }

            @Override // com.ss.android.socialbase.downloader.r.rn
            public boolean xt(com.ss.android.socialbase.downloader.ae.cw cwVar) throws RemoteException {
                return wqVar.xt(cwVar);
            }
        };
    }

    public static ed j(final com.ss.android.socialbase.downloader.downloader.kt ktVar) {
        if (ktVar == null) {
            return null;
        }
        return new ed.j() { // from class: com.ss.android.socialbase.downloader.az.ae.27
            @Override // com.ss.android.socialbase.downloader.r.ed
            public long j(int i, int i2) throws RemoteException {
                return ktVar.j(i, i2);
            }
        };
    }

    public static v j(final ch chVar) {
        if (chVar == null) {
            return null;
        }
        return new v.j() { // from class: com.ss.android.socialbase.downloader.az.ae.28
            @Override // com.ss.android.socialbase.downloader.r.v
            public boolean j(f fVar) throws RemoteException {
                return chVar.j(ae.j(fVar));
            }
        };
    }

    public static com.ss.android.socialbase.downloader.r.tl j(final tj tjVar) {
        if (tjVar == null) {
            return null;
        }
        return new tl.j() { // from class: com.ss.android.socialbase.downloader.az.ae.29
            @Override // com.ss.android.socialbase.downloader.r.tl
            public Uri j(String str, String str2) throws RemoteException {
                return tjVar.j(str, str2);
            }
        };
    }

    public static x j(final f fVar) {
        if (fVar == null) {
            return null;
        }
        return new x() { // from class: com.ss.android.socialbase.downloader.az.ae.30
            @Override // com.ss.android.socialbase.downloader.r.x
            public void j(List<String> list) {
                try {
                    fVar.j(list);
                } catch (RemoteException e) {
                    vl.j(e);
                }
            }

            @Override // com.ss.android.socialbase.downloader.r.x
            public boolean j() {
                try {
                    return fVar.j();
                } catch (RemoteException e) {
                    vl.j(e);
                    return false;
                }
            }
        };
    }

    public static i j(final mi miVar) {
        if (miVar == null) {
            return null;
        }
        return new i.j() { // from class: com.ss.android.socialbase.downloader.az.ae.31
            @Override // com.ss.android.socialbase.downloader.r.i
            public boolean j(long j2, long j3, av avVar) throws RemoteException {
                return miVar.j(j2, j3, ae.j(avVar));
            }
        };
    }

    public static w j(final av avVar) {
        if (avVar == null) {
            return null;
        }
        return new w() { // from class: com.ss.android.socialbase.downloader.az.ae.2
            @Override // com.ss.android.socialbase.downloader.r.w
            public void j() {
                try {
                    avVar.j();
                } catch (RemoteException e) {
                    vl.j(e);
                }
            }
        };
    }

    public static com.ss.android.socialbase.downloader.r.ae j(final az azVar) {
        if (azVar == null) {
            return null;
        }
        return new ae.j() { // from class: com.ss.android.socialbase.downloader.az.ae.3
            @Override // com.ss.android.socialbase.downloader.r.ae
            public void j(com.ss.android.socialbase.downloader.ae.cw cwVar, com.ss.android.socialbase.downloader.up.j jVar, int i) throws RemoteException {
                azVar.j(cwVar, jVar, i);
            }
        };
    }

    public static qv j(final l lVar) {
        if (lVar == null) {
            return null;
        }
        return new qv.j() { // from class: com.ss.android.socialbase.downloader.az.ae.4
            @Override // com.ss.android.socialbase.downloader.r.qv
            public void j(String str) throws RemoteException {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                try {
                    lVar.j(new JSONObject(str));
                } catch (JSONException e) {
                    vl.j(e);
                }
            }

            @Override // com.ss.android.socialbase.downloader.r.qv
            public int[] xt() throws RemoteException {
                l lVar2 = lVar;
                if (lVar2 instanceof com.ss.android.socialbase.downloader.r.r) {
                    return ((com.ss.android.socialbase.downloader.r.r) lVar2).j();
                }
                return null;
            }

            @Override // com.ss.android.socialbase.downloader.r.qv
            public String j() throws RemoteException {
                return lVar.xt();
            }
        };
    }

    public static com.ss.android.socialbase.downloader.r.m j(final com.ss.android.socialbase.downloader.downloader.oq oqVar) {
        if (oqVar == null) {
            return null;
        }
        return new m.j() { // from class: com.ss.android.socialbase.downloader.az.ae.5
            @Override // com.ss.android.socialbase.downloader.r.m
            public int j(long j2) throws RemoteException {
                return oqVar.j(j2);
            }
        };
    }

    public static com.ss.android.socialbase.downloader.r.g j(final s sVar) {
        if (sVar == null) {
            return null;
        }
        return new g.j() { // from class: com.ss.android.socialbase.downloader.az.ae.6
            @Override // com.ss.android.socialbase.downloader.r.g
            public boolean j() throws RemoteException {
                return sVar.j();
            }
        };
    }

    public static com.ss.android.socialbase.downloader.ae.r j(com.ss.android.socialbase.downloader.ae.j jVar) {
        if (jVar == null) {
            return null;
        }
        try {
            com.ss.android.socialbase.downloader.ae.r rVar = new com.ss.android.socialbase.downloader.ae.r(jVar.j());
            rVar.j(j(jVar.xt())).j(j(jVar.cw())).j(j(jVar.up())).j(j(jVar.m())).j(j(jVar.oq())).j(j(jVar.ae())).j(j(jVar.g())).j(j(jVar.qv())).j(j(jVar.r())).j(j(jVar.tl()));
            com.ss.android.socialbase.downloader.xt.tl tlVar = com.ss.android.socialbase.downloader.xt.tl.MAIN;
            com.ss.android.socialbase.downloader.r.oq oqVarXt = jVar.xt(tlVar.ordinal());
            if (oqVarXt != null) {
                rVar.j(oqVarXt.hashCode(), j(oqVarXt));
            }
            com.ss.android.socialbase.downloader.xt.tl tlVar2 = com.ss.android.socialbase.downloader.xt.tl.SUB;
            com.ss.android.socialbase.downloader.r.oq oqVarXt2 = jVar.xt(tlVar2.ordinal());
            if (oqVarXt2 != null) {
                rVar.xt(oqVarXt2.hashCode(), j(oqVarXt2));
            }
            com.ss.android.socialbase.downloader.xt.tl tlVar3 = com.ss.android.socialbase.downloader.xt.tl.NOTIFICATION;
            com.ss.android.socialbase.downloader.r.oq oqVarXt3 = jVar.xt(tlVar3.ordinal());
            if (oqVarXt3 != null) {
                rVar.cw(oqVarXt3.hashCode(), j(oqVarXt3));
            }
            j(rVar, jVar, tlVar);
            j(rVar, jVar, tlVar2);
            j(rVar, jVar, tlVar3);
            j(rVar, jVar);
            return rVar;
        } catch (RemoteException e) {
            vl.j(e);
            return null;
        }
    }

    private static void j(com.ss.android.socialbase.downloader.ae.r rVar, com.ss.android.socialbase.downloader.ae.j jVar, com.ss.android.socialbase.downloader.xt.tl tlVar) throws RemoteException {
        SparseArray<a> sparseArray = new SparseArray<>();
        for (int i = 0; i < jVar.j(tlVar.ordinal()); i++) {
            com.ss.android.socialbase.downloader.r.oq oqVarJ = jVar.j(tlVar.ordinal(), i);
            if (oqVarJ != null) {
                sparseArray.put(oqVarJ.j(), j(oqVarJ));
            }
        }
        rVar.j(sparseArray, tlVar);
    }

    private static void j(com.ss.android.socialbase.downloader.ae.r rVar, com.ss.android.socialbase.downloader.ae.j jVar) throws RemoteException {
        for (int i = 0; i < jVar.vl(); i++) {
            jy jyVarCw = jVar.cw(i);
            if (jyVarCw != null) {
                rVar.j(j(jyVarCw));
            }
        }
    }

    public static h j(final p pVar) {
        if (pVar == null) {
            return null;
        }
        return new h() { // from class: com.ss.android.socialbase.downloader.az.ae.7
            @Override // com.ss.android.socialbase.downloader.r.h
            public void j(int i, com.ss.android.socialbase.downloader.ae.cw cwVar, String str, String str2) {
                try {
                    pVar.j(i, cwVar, str, str2);
                } catch (RemoteException e) {
                    vl.j(e);
                }
            }

            @Override // com.ss.android.socialbase.downloader.r.h
            public boolean j(boolean z) {
                try {
                    return pVar.j(z);
                } catch (RemoteException e) {
                    vl.j(e);
                    return false;
                }
            }

            @Override // com.ss.android.socialbase.downloader.r.h
            public String j() {
                try {
                    return pVar.j();
                } catch (RemoteException e) {
                    vl.j(e);
                    return null;
                }
            }
        };
    }

    public static ws j(final jy jyVar) {
        if (jyVar == null) {
            return null;
        }
        return new ws() { // from class: com.ss.android.socialbase.downloader.az.ae.8
            @Override // com.ss.android.socialbase.downloader.r.ws
            public void j(com.ss.android.socialbase.downloader.ae.cw cwVar) throws com.ss.android.socialbase.downloader.up.j {
                try {
                    jyVar.j(cwVar);
                } catch (RemoteException e) {
                    throw new com.ss.android.socialbase.downloader.up.j(PointerIconCompat.TYPE_TEXT, e);
                }
            }

            @Override // com.ss.android.socialbase.downloader.r.ws
            public boolean xt(com.ss.android.socialbase.downloader.ae.cw cwVar) {
                try {
                    return jyVar.xt(cwVar);
                } catch (RemoteException e) {
                    vl.j(e);
                    return false;
                }
            }
        };
    }

    public static jy j(final ws wsVar) {
        if (wsVar == null) {
            return null;
        }
        return new jy.j() { // from class: com.ss.android.socialbase.downloader.az.ae.9
            @Override // com.ss.android.socialbase.downloader.r.jy
            public void j(com.ss.android.socialbase.downloader.ae.cw cwVar) throws RemoteException {
                try {
                    wsVar.j(cwVar);
                } catch (com.ss.android.socialbase.downloader.up.j e) {
                    throw new IllegalArgumentException(e);
                }
            }

            @Override // com.ss.android.socialbase.downloader.r.jy
            public boolean xt(com.ss.android.socialbase.downloader.ae.cw cwVar) throws RemoteException {
                return wsVar.xt(cwVar);
            }
        };
    }

    public static wq j(final rn rnVar) {
        if (rnVar == null) {
            return null;
        }
        return new wq() { // from class: com.ss.android.socialbase.downloader.az.ae.10
            @Override // com.ss.android.socialbase.downloader.r.wq
            public boolean cw(com.ss.android.socialbase.downloader.ae.cw cwVar) {
                try {
                    return rnVar.cw(cwVar);
                } catch (RemoteException e) {
                    vl.j(e);
                    return false;
                }
            }

            @Override // com.ss.android.socialbase.downloader.r.wq
            public boolean j(com.ss.android.socialbase.downloader.ae.cw cwVar) {
                try {
                    return rnVar.j(cwVar);
                } catch (RemoteException e) {
                    vl.j(e);
                    return false;
                }
            }

            @Override // com.ss.android.socialbase.downloader.r.wq
            public boolean xt(com.ss.android.socialbase.downloader.ae.cw cwVar) {
                try {
                    return rnVar.xt(cwVar);
                } catch (RemoteException e) {
                    vl.j(e);
                    return false;
                }
            }
        };
    }

    public static com.ss.android.socialbase.downloader.downloader.oq j(final com.ss.android.socialbase.downloader.r.m mVar) {
        if (mVar == null) {
            return null;
        }
        return new com.ss.android.socialbase.downloader.downloader.oq() { // from class: com.ss.android.socialbase.downloader.az.ae.11
            @Override // com.ss.android.socialbase.downloader.downloader.oq
            public int j(long j2) {
                try {
                    return mVar.j(j2);
                } catch (RemoteException e) {
                    vl.j(e);
                    return 0;
                }
            }
        };
    }

    public static az j(final com.ss.android.socialbase.downloader.r.ae aeVar) {
        if (aeVar == null) {
            return null;
        }
        return new az() { // from class: com.ss.android.socialbase.downloader.az.ae.13
            @Override // com.ss.android.socialbase.downloader.r.az
            public void j(com.ss.android.socialbase.downloader.ae.cw cwVar, com.ss.android.socialbase.downloader.up.j jVar, int i) {
                if (cwVar == null) {
                    return;
                }
                try {
                    aeVar.j(cwVar, jVar, i);
                } catch (RemoteException e) {
                    vl.j(e);
                }
            }
        };
    }

    public static l j(final qv qvVar) {
        if (qvVar == null) {
            return null;
        }
        return new com.ss.android.socialbase.downloader.r.r() { // from class: com.ss.android.socialbase.downloader.az.ae.14
            @Override // com.ss.android.socialbase.downloader.r.l
            public void j(JSONObject jSONObject) {
                if (jSONObject == null) {
                    return;
                }
                try {
                    qvVar.j(jSONObject.toString());
                } catch (RemoteException e) {
                    vl.j(e);
                }
            }

            @Override // com.ss.android.socialbase.downloader.r.l
            public String xt() {
                try {
                    return qvVar.j();
                } catch (RemoteException e) {
                    vl.j(e);
                    return "";
                }
            }

            @Override // com.ss.android.socialbase.downloader.r.r
            public int[] j() {
                try {
                    return qvVar.xt();
                } catch (RemoteException e) {
                    vl.j(e);
                    return null;
                }
            }
        };
    }

    public static ch j(final v vVar) {
        if (vVar == null) {
            return null;
        }
        return new ch() { // from class: com.ss.android.socialbase.downloader.az.ae.15
            @Override // com.ss.android.socialbase.downloader.r.ch
            public boolean j(x xVar) {
                try {
                    return vVar.j(ae.j(xVar));
                } catch (RemoteException e) {
                    vl.j(e);
                    return false;
                }
            }
        };
    }

    public static f j(final x xVar) {
        if (xVar == null) {
            return null;
        }
        return new f.j() { // from class: com.ss.android.socialbase.downloader.az.ae.16
            @Override // com.ss.android.socialbase.downloader.r.f
            public void j(List<String> list) {
                xVar.j(list);
            }

            @Override // com.ss.android.socialbase.downloader.r.f
            public boolean j() {
                return xVar.j();
            }
        };
    }

    public static gx j(final n nVar) {
        if (nVar == null) {
            return null;
        }
        return new gx.j() { // from class: com.ss.android.socialbase.downloader.az.ae.17
            @Override // com.ss.android.socialbase.downloader.r.gx
            public void j(int i, int i2) {
                nVar.j(i, i2);
            }
        };
    }

    public static n j(final gx gxVar) {
        if (gxVar == null) {
            return null;
        }
        return new n() { // from class: com.ss.android.socialbase.downloader.az.ae.18
            @Override // com.ss.android.socialbase.downloader.r.n
            public void j(int i, int i2) {
                try {
                    gxVar.j(i, i2);
                } catch (RemoteException e) {
                    vl.j(e);
                }
            }
        };
    }

    public static mi j(final i iVar) {
        if (iVar == null) {
            return null;
        }
        return new mi() { // from class: com.ss.android.socialbase.downloader.az.ae.19
            @Override // com.ss.android.socialbase.downloader.r.mi
            public boolean j(long j2, long j3, w wVar) {
                try {
                    return iVar.j(j2, j3, ae.j(wVar));
                } catch (RemoteException e) {
                    vl.j(e);
                    return false;
                }
            }
        };
    }

    public static av j(final w wVar) {
        if (wVar == null) {
            return null;
        }
        return new av.j() { // from class: com.ss.android.socialbase.downloader.az.ae.20
            @Override // com.ss.android.socialbase.downloader.r.av
            public void j() throws RemoteException {
                wVar.j();
            }
        };
    }

    public static com.ss.android.socialbase.downloader.downloader.kt j(final ed edVar) {
        if (edVar == null) {
            return null;
        }
        return new com.ss.android.socialbase.downloader.downloader.kt() { // from class: com.ss.android.socialbase.downloader.az.ae.21
            @Override // com.ss.android.socialbase.downloader.downloader.kt
            public long j(int i, int i2) {
                try {
                    return edVar.j(i, i2);
                } catch (RemoteException e) {
                    vl.j(e);
                    return 0L;
                }
            }
        };
    }

    public static s j(final com.ss.android.socialbase.downloader.r.g gVar) {
        if (gVar == null) {
            return null;
        }
        return new s() { // from class: com.ss.android.socialbase.downloader.az.ae.22
            @Override // com.ss.android.socialbase.downloader.r.s
            public boolean j() {
                try {
                    return gVar.j();
                } catch (RemoteException e) {
                    vl.j(e);
                    return false;
                }
            }
        };
    }

    public static tj j(final com.ss.android.socialbase.downloader.r.tl tlVar) {
        if (tlVar == null) {
            return null;
        }
        return new tj() { // from class: com.ss.android.socialbase.downloader.az.ae.24
            @Override // com.ss.android.socialbase.downloader.r.tj
            public Uri j(String str, String str2) {
                try {
                    return tlVar.j(str, str2);
                } catch (RemoteException e) {
                    vl.j(e);
                    return null;
                }
            }
        };
    }

    public static a j(final com.ss.android.socialbase.downloader.r.oq oqVar) {
        if (oqVar == null) {
            return null;
        }
        return new kt() { // from class: com.ss.android.socialbase.downloader.az.ae.25
            @Override // com.ss.android.socialbase.downloader.r.kt
            public void ae(com.ss.android.socialbase.downloader.ae.cw cwVar) {
                try {
                    oqVar.g(cwVar);
                } catch (RemoteException e) {
                    vl.j(e);
                }
            }

            @Override // com.ss.android.socialbase.downloader.r.a
            public void cw(com.ss.android.socialbase.downloader.ae.cw cwVar) {
                try {
                    oqVar.cw(cwVar);
                } catch (RemoteException e) {
                    vl.j(e);
                }
            }

            @Override // com.ss.android.socialbase.downloader.r.a
            public void g(com.ss.android.socialbase.downloader.ae.cw cwVar) {
                try {
                    oqVar.tl(cwVar);
                } catch (RemoteException e) {
                    vl.j(e);
                }
            }

            @Override // com.ss.android.socialbase.downloader.r.a
            public void j(com.ss.android.socialbase.downloader.ae.cw cwVar) {
                try {
                    oqVar.j(cwVar);
                } catch (RemoteException e) {
                    vl.j(e);
                }
            }

            @Override // com.ss.android.socialbase.downloader.r.a
            public void m(com.ss.android.socialbase.downloader.ae.cw cwVar) {
                try {
                    oqVar.m(cwVar);
                } catch (RemoteException e) {
                    vl.j(e);
                }
            }

            @Override // com.ss.android.socialbase.downloader.r.a
            public void r(com.ss.android.socialbase.downloader.ae.cw cwVar) {
                try {
                    oqVar.r(cwVar);
                } catch (RemoteException e) {
                    vl.j(e);
                }
            }

            @Override // com.ss.android.socialbase.downloader.r.a
            public void tl(com.ss.android.socialbase.downloader.ae.cw cwVar) {
                try {
                    oqVar.ae(cwVar);
                } catch (RemoteException e) {
                    vl.j(e);
                }
            }

            @Override // com.ss.android.socialbase.downloader.r.a
            public void up(com.ss.android.socialbase.downloader.ae.cw cwVar) {
                try {
                    oqVar.up(cwVar);
                } catch (RemoteException e) {
                    vl.j(e);
                }
            }

            @Override // com.ss.android.socialbase.downloader.r.a
            public void xt(com.ss.android.socialbase.downloader.ae.cw cwVar) {
                try {
                    oqVar.xt(cwVar);
                } catch (RemoteException e) {
                    vl.j(e);
                }
            }

            @Override // com.ss.android.socialbase.downloader.r.a
            public void cw(com.ss.android.socialbase.downloader.ae.cw cwVar, com.ss.android.socialbase.downloader.up.j jVar) {
                try {
                    oqVar.cw(cwVar, jVar);
                } catch (RemoteException e) {
                    vl.j(e);
                }
            }

            @Override // com.ss.android.socialbase.downloader.r.a
            public void j(com.ss.android.socialbase.downloader.ae.cw cwVar, com.ss.android.socialbase.downloader.up.j jVar) {
                try {
                    oqVar.j(cwVar, jVar);
                } catch (RemoteException e) {
                    vl.j(e);
                }
            }

            @Override // com.ss.android.socialbase.downloader.r.a
            public void xt(com.ss.android.socialbase.downloader.ae.cw cwVar, com.ss.android.socialbase.downloader.up.j jVar) {
                try {
                    oqVar.xt(cwVar, jVar);
                } catch (RemoteException e) {
                    vl.j(e);
                }
            }
        };
    }
}
