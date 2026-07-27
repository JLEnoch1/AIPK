package com.ss.android.socialbase.downloader.cw;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import android.text.TextUtils;
import android.util.SparseArray;
import com.bytedance.sdk.component.utils.vl;
import com.ss.android.socialbase.downloader.cw.cw;
import com.ss.android.socialbase.downloader.downloader.jy;
import com.ss.android.socialbase.downloader.downloader.tj;
import com.ss.android.socialbase.downloader.qv.g;
import com.umeng.analytics.pro.bx;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes5.dex */
public class up extends cw.j implements tj {
    private static volatile SQLiteDatabase xt;
    private ae cw;
    xt j;
    private volatile boolean m;
    private ae r;
    private ae up;

    public up() {
        this(false);
    }

    private void g() {
        xt.beginTransaction();
    }

    private void oq() {
        try {
            if (xt == null || !xt.inTransaction()) {
                return;
            }
            xt.endTransaction();
        } catch (Throwable th) {
            vl.j(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void qv() {
        try {
            g();
            xt.delete("downloader", null, null);
            xt.delete("downloadChunk", null, null);
            xt.setTransactionSuccessful();
        } catch (Throwable th) {
            try {
                vl.j(th);
            } finally {
                oq();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void tl() {
        if (xt == null) {
            synchronized (up.class) {
                if (xt == null) {
                    try {
                        xt = j.j().getWritableDatabase();
                        this.cw = new ae(xt, "downloader", com.ss.android.socialbase.downloader.xt.cw.j, com.ss.android.socialbase.downloader.xt.cw.xt);
                        this.r = new ae(xt, "downloadChunk", com.ss.android.socialbase.downloader.xt.cw.cw, com.ss.android.socialbase.downloader.xt.cw.r);
                        this.up = new ae(xt, "segments", com.ss.android.socialbase.downloader.xt.cw.up, com.ss.android.socialbase.downloader.xt.cw.m);
                    } catch (Throwable th) {
                        vl.j(th);
                    }
                }
            }
        }
    }

    private void update(final int i, final ContentValues contentValues) {
        tl();
        if (xt == null) {
            return;
        }
        com.ss.android.socialbase.downloader.downloader.cw.cw(new Runnable() { // from class: com.ss.android.socialbase.downloader.cw.up.3
            @Override // java.lang.Runnable
            public void run() {
                up.this.j(i, contentValues);
            }
        });
    }

    @Override // com.ss.android.socialbase.downloader.cw.cw
    public com.ss.android.socialbase.downloader.ae.cw ae(int i) {
        return null;
    }

    @Override // com.ss.android.socialbase.downloader.cw.cw
    public List<com.ss.android.socialbase.downloader.ae.cw> cw(String str) {
        return null;
    }

    @Override // com.ss.android.socialbase.downloader.cw.cw
    public void j(int i, List<com.ss.android.socialbase.downloader.ae.xt> list) {
    }

    @Override // com.ss.android.socialbase.downloader.downloader.vl
    public void jy(int i) {
        tl();
        if (xt == null) {
            return;
        }
        try {
            j(i, this.up.xt());
        } catch (Throwable th) {
            vl.j(th);
        }
    }

    @Override // com.ss.android.socialbase.downloader.cw.cw
    public boolean m(final int i) {
        com.ss.android.socialbase.downloader.downloader.cw.cw(new Runnable() { // from class: com.ss.android.socialbase.downloader.cw.up.11
            @Override // java.lang.Runnable
            public void run() {
                up.this.up(i);
                up.this.r(i);
                up.this.jy(i);
            }
        });
        return true;
    }

    @Override // com.ss.android.socialbase.downloader.cw.cw
    public List<com.ss.android.socialbase.downloader.ae.cw> r(String str) {
        return null;
    }

    @Override // com.ss.android.socialbase.downloader.cw.cw
    public boolean up() {
        return false;
    }

    @Override // com.ss.android.socialbase.downloader.cw.cw
    public boolean up(int i) {
        ae aeVar;
        tl();
        if (xt != null && (aeVar = this.cw) != null) {
            try {
                j(i, aeVar.xt());
                return true;
            } catch (Throwable th) {
                vl.j(th);
            }
        }
        return false;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.vl
    public Map<Long, g> vl(int i) {
        Cursor cursorRawQuery;
        tl();
        if (xt != null) {
            try {
                cursorRawQuery = xt.rawQuery(String.format("SELECT * FROM %s WHERE %s = ?", "segments", bx.d), new String[]{Integer.toString(i)});
                try {
                    if (cursorRawQuery.moveToNext()) {
                        int columnIndex = cursorRawQuery.getColumnIndex("info");
                        String string = columnIndex >= 0 ? cursorRawQuery.getString(columnIndex) : null;
                        HashMap map = new HashMap();
                        JSONArray jSONArray = new JSONArray(string);
                        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                            g gVar = new g(jSONArray.getJSONObject(i2));
                            map.put(Long.valueOf(gVar.cw()), gVar);
                        }
                        com.ss.android.socialbase.downloader.az.m.j(cursorRawQuery);
                        return map;
                    }
                    com.ss.android.socialbase.downloader.az.m.j(cursorRawQuery);
                } catch (Throwable th) {
                    th = th;
                    try {
                        vl.j(th);
                        com.ss.android.socialbase.downloader.az.m.j(cursorRawQuery);
                    } catch (Throwable th2) {
                        com.ss.android.socialbase.downloader.az.m.j(cursorRawQuery);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                cursorRawQuery = null;
            }
        }
        return null;
    }

    @Override // com.ss.android.socialbase.downloader.cw.cw
    public List<com.ss.android.socialbase.downloader.ae.cw> xt() {
        return null;
    }

    @Override // com.ss.android.socialbase.downloader.cw.cw
    public List<com.ss.android.socialbase.downloader.ae.cw> xt(String str) {
        return null;
    }

    @Override // com.ss.android.socialbase.downloader.cw.cw
    public void xt(com.ss.android.socialbase.downloader.ae.cw cwVar) {
    }

    public up(boolean z) {
        this.j = null;
        if (z) {
            this.m = false;
            j();
        }
    }

    @Override // com.ss.android.socialbase.downloader.cw.cw
    public List<com.ss.android.socialbase.downloader.ae.xt> cw(int i) {
        ArrayList arrayList = new ArrayList();
        tl();
        if (xt != null) {
            Cursor cursorRawQuery = null;
            try {
                cursorRawQuery = xt.rawQuery(String.format("SELECT * FROM %s WHERE %s = ?", "downloadChunk", bx.d), new String[]{Integer.toString(i)});
                while (cursorRawQuery.moveToNext()) {
                    arrayList.add(new com.ss.android.socialbase.downloader.ae.xt(cursorRawQuery));
                }
                com.ss.android.socialbase.downloader.az.m.j(cursorRawQuery);
            } catch (Throwable th) {
                try {
                    vl.j(th);
                    com.ss.android.socialbase.downloader.az.m.j(cursorRawQuery);
                } catch (Throwable th2) {
                    com.ss.android.socialbase.downloader.az.m.j(cursorRawQuery);
                    throw th2;
                }
            }
        }
        return arrayList;
    }

    @Override // com.ss.android.socialbase.downloader.cw.cw
    public com.ss.android.socialbase.downloader.ae.cw g(int i) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("status", (Integer) 1);
        update(i, contentValues);
        return null;
    }

    @Override // com.ss.android.socialbase.downloader.cw.cw
    public void r(final int i) {
        tl();
        if (xt == null || this.r == null) {
            return;
        }
        com.ss.android.socialbase.downloader.downloader.cw.cw(new Runnable() { // from class: com.ss.android.socialbase.downloader.cw.up.4
            @Override // java.lang.Runnable
            public void run() {
                try {
                    up.this.j(i, up.this.r.xt());
                } catch (Throwable th) {
                    vl.j(th);
                }
            }
        });
    }

    @Override // com.ss.android.socialbase.downloader.cw.cw
    public com.ss.android.socialbase.downloader.ae.cw xt(int i) {
        Cursor cursorRawQuery;
        tl();
        if (xt != null) {
            try {
                cursorRawQuery = xt.rawQuery(String.format("SELECT * FROM %s WHERE %s = ?", "downloader", bx.d), new String[]{Integer.toString(i)});
                try {
                    if (cursorRawQuery.moveToNext()) {
                        com.ss.android.socialbase.downloader.ae.cw cwVar = new com.ss.android.socialbase.downloader.ae.cw(cursorRawQuery);
                        com.ss.android.socialbase.downloader.az.m.j(cursorRawQuery);
                        return cwVar;
                    }
                    com.ss.android.socialbase.downloader.az.m.j(cursorRawQuery);
                } catch (Throwable th) {
                    th = th;
                    try {
                        vl.j(th);
                        com.ss.android.socialbase.downloader.az.m.j(cursorRawQuery);
                    } catch (Throwable th2) {
                        com.ss.android.socialbase.downloader.az.m.j(cursorRawQuery);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                cursorRawQuery = null;
            }
        }
        return null;
    }

    @Override // com.ss.android.socialbase.downloader.cw.cw
    public com.ss.android.socialbase.downloader.ae.cw oq(int i) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("status", (Integer) (-7));
        update(i, contentValues);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void r(com.ss.android.socialbase.downloader.ae.cw cwVar) {
        if (cwVar == null) {
            return;
        }
        try {
            if (!j(cwVar.ae())) {
                cw(cwVar);
                return;
            }
            ae aeVar = this.cw;
            if (aeVar == null) {
                return;
            }
            try {
                xt(cwVar, aeVar.cw());
            } catch (Throwable th) {
                vl.j(th);
            }
        } catch (Throwable th2) {
            vl.j(th2);
        }
    }

    @Override // com.ss.android.socialbase.downloader.cw.cw
    public com.ss.android.socialbase.downloader.ae.cw up(int i, long j) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("status", (Integer) (-4));
        contentValues.put("curBytes", Long.valueOf(j));
        update(i, contentValues);
        return null;
    }

    @Override // com.ss.android.socialbase.downloader.cw.cw
    public com.ss.android.socialbase.downloader.ae.cw tl(int i) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("status", (Integer) 5);
        contentValues.put("isFirstDownload", (Integer) 0);
        update(i, contentValues);
        return null;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.vl
    /* JADX INFO: renamed from: qv, reason: merged with bridge method [inline-methods] */
    public ArrayList<g> ws(int i) {
        Map<Long, g> mapVl = vl(i);
        if (mapVl == null || mapVl.isEmpty()) {
            return null;
        }
        return new ArrayList<>(mapVl.values());
    }

    @Override // com.ss.android.socialbase.downloader.cw.cw
    public void xt(com.ss.android.socialbase.downloader.ae.xt xtVar) {
        j(xtVar);
    }

    private void xt(com.ss.android.socialbase.downloader.ae.cw cwVar, SQLiteStatement sQLiteStatement) {
        if (cwVar == null || sQLiteStatement == null) {
            return;
        }
        try {
            synchronized (sQLiteStatement) {
                cwVar.j(sQLiteStatement);
                sQLiteStatement.bindLong(cwVar.m() + 1, cwVar.ae());
                sQLiteStatement.execute();
            }
        } catch (Throwable th) {
            vl.j(th);
        }
    }

    @Override // com.ss.android.socialbase.downloader.cw.cw
    public void j() {
        j(new SparseArray<>(), new SparseArray<>(), (r) null);
    }

    private void cw(final com.ss.android.socialbase.downloader.ae.cw cwVar) {
        tl();
        if (xt == null || this.cw == null) {
            return;
        }
        com.ss.android.socialbase.downloader.downloader.cw.cw(new Runnable() { // from class: com.ss.android.socialbase.downloader.cw.up.9
            @Override // java.lang.Runnable
            public void run() {
                try {
                    up upVar = up.this;
                    upVar.j(cwVar, upVar.cw.j());
                } catch (Throwable th) {
                    vl.j(th);
                }
            }
        });
    }

    @Override // com.ss.android.socialbase.downloader.downloader.tj
    public void j(final SparseArray<com.ss.android.socialbase.downloader.ae.cw> sparseArray, final SparseArray<List<com.ss.android.socialbase.downloader.ae.xt>> sparseArray2, final r rVar) {
        try {
            Runnable runnable = new Runnable() { // from class: com.ss.android.socialbase.downloader.cw.up.1
                /* JADX WARN: Removed duplicated region for block: B:170:0x0349 A[PHI: r0
                  0x0349: PHI (r0v14 com.ss.android.socialbase.downloader.cw.r) = (r0v13 com.ss.android.socialbase.downloader.cw.r), (r0v18 com.ss.android.socialbase.downloader.cw.r) binds: [B:169:0x0347, B:164:0x033e] A[DONT_GENERATE, DONT_INLINE]] */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public void run() {
                    r rVar2;
                    r rVar3;
                    boolean z;
                    int iJ;
                    up.this.tl();
                    if (up.xt == null) {
                        return;
                    }
                    jy jyVarL = com.ss.android.socialbase.downloader.downloader.cw.l();
                    SparseArray sparseArray3 = new SparseArray();
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    Cursor cursorRawQuery = null;
                    int i = 0;
                    try {
                        cursorRawQuery = up.xt.rawQuery("SELECT * FROM downloader", null);
                        while (cursorRawQuery.moveToNext()) {
                            com.ss.android.socialbase.downloader.ae.cw cwVar = new com.ss.android.socialbase.downloader.ae.cw(cursorRawQuery);
                            cwVar.av(cwVar.v());
                            if (cwVar.vr()) {
                                cwVar.r(-5);
                                if (com.ss.android.socialbase.downloader.jy.j.cw().xt("status_not_update_to_db", true)) {
                                    sparseArray3.put(cwVar.ae(), cwVar);
                                }
                            }
                            if (TextUtils.isEmpty(cwVar.qv()) || TextUtils.isEmpty(cwVar.tl())) {
                                z = true;
                            } else {
                                if (cwVar.i() != 1 || cwVar.uq() > 0) {
                                    if (cwVar.i() != -3 && cwVar.i() != 11 && !cwVar.fk()) {
                                        cwVar.so();
                                    }
                                    z = false;
                                } else {
                                    z = true;
                                }
                                if (cwVar.i() == 11) {
                                    cwVar.r(-5);
                                }
                                if (com.ss.android.socialbase.downloader.az.m.j(cwVar.i(), cwVar.qv(), cwVar.tl())) {
                                    if (com.ss.android.socialbase.downloader.az.j.j(33554432)) {
                                        z = true;
                                    } else {
                                        cwVar.ot();
                                    }
                                }
                            }
                            if (z) {
                                arrayList.add(Integer.valueOf(cwVar.ae()));
                                arrayList2.add(cwVar);
                            } else {
                                int iAe = cwVar.ae();
                                if (jyVarL != null) {
                                    String strS = cwVar.s();
                                    if (TextUtils.isEmpty(strS)) {
                                        strS = cwVar.oq();
                                    }
                                    iJ = jyVarL.j(strS, cwVar.qv());
                                } else {
                                    iJ = 0;
                                }
                                if (iJ != iAe) {
                                    cwVar.oq(iJ);
                                    sparseArray3.put(iAe, cwVar);
                                }
                                sparseArray.put(cwVar.ae(), cwVar);
                            }
                        }
                        com.ss.android.socialbase.downloader.az.m.j(cursorRawQuery);
                        up.this.j(arrayList2);
                        up.this.j(arrayList2, arrayList, (SparseArray<com.ss.android.socialbase.downloader.ae.cw>) sparseArray3, (SparseArray<com.ss.android.socialbase.downloader.ae.cw>) sparseArray, (SparseArray<List<com.ss.android.socialbase.downloader.ae.xt>>) sparseArray2);
                        try {
                            ArrayList arrayList3 = new ArrayList();
                            if (sparseArray != null) {
                                while (i < sparseArray.size()) {
                                    int iKeyAt = sparseArray.keyAt(i);
                                    if (iKeyAt != 0) {
                                        com.ss.android.socialbase.downloader.ae.cw cwVar2 = (com.ss.android.socialbase.downloader.ae.cw) sparseArray.get(iKeyAt);
                                        if (com.ss.android.socialbase.downloader.az.j.j(8192)) {
                                            if (cwVar2 != null && !cwVar2.ve() && cwVar2.i() != -3) {
                                                arrayList3.add(Integer.valueOf(cwVar2.ae()));
                                                sparseArray2.remove(cwVar2.ae());
                                            }
                                        } else if (cwVar2 != null && !cwVar2.ve()) {
                                            arrayList3.add(Integer.valueOf(cwVar2.ae()));
                                            sparseArray2.remove(cwVar2.ae());
                                        }
                                    }
                                    Iterator it = arrayList3.iterator();
                                    while (it.hasNext()) {
                                        sparseArray.remove(((Integer) it.next()).intValue());
                                    }
                                    i++;
                                }
                            }
                            rVar3 = rVar;
                        } catch (Throwable th) {
                            try {
                                vl.j(th);
                                rVar3 = rVar;
                                if (rVar3 != null) {
                                }
                            } finally {
                            }
                        }
                    } catch (Throwable th2) {
                        try {
                            vl.j(th2);
                            com.ss.android.socialbase.downloader.az.m.j(cursorRawQuery);
                            up.this.j(arrayList2);
                            up.this.j(arrayList2, arrayList, (SparseArray<com.ss.android.socialbase.downloader.ae.cw>) sparseArray3, (SparseArray<com.ss.android.socialbase.downloader.ae.cw>) sparseArray, (SparseArray<List<com.ss.android.socialbase.downloader.ae.xt>>) sparseArray2);
                            try {
                                ArrayList arrayList4 = new ArrayList();
                                if (sparseArray != null) {
                                    while (i < sparseArray.size()) {
                                        int iKeyAt2 = sparseArray.keyAt(i);
                                        if (iKeyAt2 != 0) {
                                            com.ss.android.socialbase.downloader.ae.cw cwVar3 = (com.ss.android.socialbase.downloader.ae.cw) sparseArray.get(iKeyAt2);
                                            if (com.ss.android.socialbase.downloader.az.j.j(8192)) {
                                                if (cwVar3 != null && !cwVar3.ve() && cwVar3.i() != -3) {
                                                    arrayList4.add(Integer.valueOf(cwVar3.ae()));
                                                    sparseArray2.remove(cwVar3.ae());
                                                }
                                            } else if (cwVar3 != null && !cwVar3.ve()) {
                                                arrayList4.add(Integer.valueOf(cwVar3.ae()));
                                                sparseArray2.remove(cwVar3.ae());
                                            }
                                        }
                                        Iterator it2 = arrayList4.iterator();
                                        while (it2.hasNext()) {
                                            sparseArray.remove(((Integer) it2.next()).intValue());
                                        }
                                        i++;
                                    }
                                }
                                rVar3 = rVar;
                                if (rVar3 != null) {
                                }
                            } catch (Throwable th3) {
                                try {
                                    vl.j(th3);
                                    rVar3 = rVar;
                                    if (rVar3 != null) {
                                    }
                                } finally {
                                }
                            }
                        } catch (Throwable th4) {
                            com.ss.android.socialbase.downloader.az.m.j(cursorRawQuery);
                            up.this.j(arrayList2);
                            up.this.j(arrayList2, arrayList, (SparseArray<com.ss.android.socialbase.downloader.ae.cw>) sparseArray3, (SparseArray<com.ss.android.socialbase.downloader.ae.cw>) sparseArray, (SparseArray<List<com.ss.android.socialbase.downloader.ae.xt>>) sparseArray2);
                            try {
                                ArrayList arrayList5 = new ArrayList();
                                if (sparseArray != null) {
                                    while (i < sparseArray.size()) {
                                        int iKeyAt3 = sparseArray.keyAt(i);
                                        if (iKeyAt3 != 0) {
                                            com.ss.android.socialbase.downloader.ae.cw cwVar4 = (com.ss.android.socialbase.downloader.ae.cw) sparseArray.get(iKeyAt3);
                                            if (com.ss.android.socialbase.downloader.az.j.j(8192)) {
                                                if (cwVar4 != null && !cwVar4.ve() && cwVar4.i() != -3) {
                                                    arrayList5.add(Integer.valueOf(cwVar4.ae()));
                                                    sparseArray2.remove(cwVar4.ae());
                                                }
                                            } else if (cwVar4 != null && !cwVar4.ve()) {
                                                arrayList5.add(Integer.valueOf(cwVar4.ae()));
                                                sparseArray2.remove(cwVar4.ae());
                                            }
                                        }
                                        Iterator it3 = arrayList5.iterator();
                                        while (it3.hasNext()) {
                                            sparseArray.remove(((Integer) it3.next()).intValue());
                                        }
                                        i++;
                                    }
                                }
                                rVar2 = rVar;
                                if (rVar2 != null) {
                                }
                            } catch (Throwable th5) {
                                try {
                                    vl.j(th5);
                                    rVar2 = rVar;
                                    if (rVar2 != null) {
                                        rVar2.j();
                                        up.this.m = true;
                                    }
                                } finally {
                                    if (rVar != null) {
                                        rVar.j();
                                        up.this.m = true;
                                    }
                                    up.this.j(sparseArray, sparseArray2);
                                }
                            }
                            up.this.j(sparseArray, sparseArray2);
                            throw th4;
                        }
                    }
                    if (rVar3 != null) {
                        rVar3.j();
                        up.this.m = true;
                    }
                    up.this.j(sparseArray, sparseArray2);
                }
            };
            ExecutorService executorServiceI = com.ss.android.socialbase.downloader.downloader.cw.i();
            if (executorServiceI != null) {
                executorServiceI.execute(runnable);
            }
        } catch (Throwable th) {
            vl.j(th);
        }
    }

    @Override // com.ss.android.socialbase.downloader.cw.cw
    public com.ss.android.socialbase.downloader.ae.cw r(int i, long j) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("status", (Integer) (-2));
        contentValues.put("curBytes", Long.valueOf(j));
        update(i, contentValues);
        return null;
    }

    @Override // com.ss.android.socialbase.downloader.cw.cw
    public void cw() {
        tl();
        if (xt == null) {
            return;
        }
        com.ss.android.socialbase.downloader.downloader.cw.cw(new Runnable() { // from class: com.ss.android.socialbase.downloader.cw.up.2
            @Override // java.lang.Runnable
            public void run() {
                up.this.qv();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(List<com.ss.android.socialbase.downloader.ae.cw> list) {
        if (list == null) {
            return;
        }
        try {
            for (com.ss.android.socialbase.downloader.ae.cw cwVar : list) {
                if (cwVar != null && cwVar.ag()) {
                    com.ss.android.socialbase.downloader.az.m.xt(cwVar);
                }
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.ss.android.socialbase.downloader.cw.cw
    public com.ss.android.socialbase.downloader.ae.cw cw(int i, long j) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("status", (Integer) (-3));
        contentValues.put("curBytes", Long.valueOf(j));
        contentValues.put("isFirstDownload", (Integer) 0);
        contentValues.put("isFirstSuccess", (Integer) 0);
        update(i, contentValues);
        return null;
    }

    @Override // com.ss.android.socialbase.downloader.cw.cw
    public boolean r() {
        return this.m;
    }

    @Override // com.ss.android.socialbase.downloader.cw.cw
    public com.ss.android.socialbase.downloader.ae.cw xt(int i, long j) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("status", (Integer) (-1));
        contentValues.put("curBytes", Long.valueOf(j));
        if (j > 0) {
            contentValues.put("isFirstDownload", (Integer) 0);
        }
        update(i, contentValues);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(List<com.ss.android.socialbase.downloader.ae.cw> list, List<Integer> list2, SparseArray<com.ss.android.socialbase.downloader.ae.cw> sparseArray, SparseArray<com.ss.android.socialbase.downloader.ae.cw> sparseArray2, SparseArray<List<com.ss.android.socialbase.downloader.ae.xt>> sparseArray3) {
        int size = sparseArray.size();
        if (size < 0 || xt == null) {
            return;
        }
        synchronized (xt) {
            try {
                try {
                    g();
                    if (!list.isEmpty()) {
                        if (com.ss.android.socialbase.downloader.jy.j.cw().j("clear_invalid_task_error")) {
                            String[] strArr = new String[list.size()];
                            for (int i = 0; i < list.size(); i++) {
                                strArr[i] = String.valueOf(list.get(i));
                            }
                            String str = "CAST(_id AS TEXT) IN (" + new String(new char[list.size() - 1]).replace("\u0000", "?,") + "?)";
                            xt.delete("downloader", str, strArr);
                            xt.delete("downloadChunk", str, strArr);
                        } else {
                            String strJoin = TextUtils.join(", ", list2);
                            xt.delete("downloader", "_id IN (?)", new String[]{strJoin});
                            xt.delete("downloadChunk", "_id IN (?)", new String[]{strJoin});
                        }
                    }
                    for (int i2 = 0; i2 < size; i2++) {
                        int iKeyAt = sparseArray.keyAt(i2);
                        com.ss.android.socialbase.downloader.ae.cw cwVar = sparseArray.get(iKeyAt);
                        xt.delete("downloader", "_id = ?", new String[]{String.valueOf(iKeyAt)});
                        xt.insert("downloader", null, cwVar.up());
                        if (cwVar.kj() > 1) {
                            List<com.ss.android.socialbase.downloader.ae.xt> listCw = cw(iKeyAt);
                            if (listCw.size() > 0) {
                                xt.delete("downloadChunk", "_id = ?", new String[]{String.valueOf(iKeyAt)});
                                for (com.ss.android.socialbase.downloader.ae.xt xtVar : listCw) {
                                    xtVar.xt(cwVar.ae());
                                    xt.insert("downloadChunk", null, xtVar.j());
                                }
                            }
                        }
                    }
                    if (sparseArray2 != null && sparseArray3 != null) {
                        int size2 = sparseArray2.size();
                        for (int i3 = 0; i3 < size2; i3++) {
                            int iAe = sparseArray2.valueAt(i3).ae();
                            List<com.ss.android.socialbase.downloader.ae.xt> listJ = com.ss.android.socialbase.downloader.az.m.j(cw(iAe));
                            if (listJ != null && listJ.size() > 0) {
                                sparseArray3.put(iAe, listJ);
                            }
                        }
                    }
                    xt.setTransactionSuccessful();
                } finally {
                    try {
                    } finally {
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.ss.android.socialbase.downloader.cw.cw
    public void xt(int i, List<com.ss.android.socialbase.downloader.ae.xt> list) {
        try {
            r(i);
            if (list != null) {
                for (com.ss.android.socialbase.downloader.ae.xt xtVar : list) {
                    if (xtVar != null) {
                        j(xtVar);
                        if (xtVar.m()) {
                            Iterator<com.ss.android.socialbase.downloader.ae.xt> it = xtVar.ae().iterator();
                            while (it.hasNext()) {
                                j(it.next());
                            }
                        }
                    }
                }
            }
        } catch (Throwable th) {
            vl.j(th);
        }
    }

    @Override // com.ss.android.socialbase.downloader.cw.cw
    public boolean j(int i) {
        try {
            return xt(i) != null;
        } catch (Throwable th) {
            vl.j(th);
            return false;
        }
    }

    @Override // com.ss.android.socialbase.downloader.cw.cw
    public List<com.ss.android.socialbase.downloader.ae.cw> j(String str) {
        tl();
        ArrayList arrayList = new ArrayList();
        if (xt != null) {
            Cursor cursorRawQuery = null;
            try {
                cursorRawQuery = xt.rawQuery(String.format("SELECT * FROM %s WHERE %s = ?", "downloader", "url"), new String[]{str});
                if (cursorRawQuery.moveToNext()) {
                    arrayList.add(new com.ss.android.socialbase.downloader.ae.cw(cursorRawQuery));
                }
                com.ss.android.socialbase.downloader.az.m.j(cursorRawQuery);
            } catch (Throwable th) {
                try {
                    vl.j(th);
                    com.ss.android.socialbase.downloader.az.m.j(cursorRawQuery);
                } catch (Throwable th2) {
                    com.ss.android.socialbase.downloader.az.m.j(cursorRawQuery);
                    throw th2;
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(int i, SQLiteStatement sQLiteStatement) {
        if (sQLiteStatement == null) {
            return;
        }
        try {
            synchronized (sQLiteStatement) {
                sQLiteStatement.bindLong(1, i);
                sQLiteStatement.execute();
            }
        } catch (Throwable th) {
            vl.j(th);
        }
    }

    @Override // com.ss.android.socialbase.downloader.cw.cw
    public void j(final com.ss.android.socialbase.downloader.ae.xt xtVar) {
        tl();
        if (xt == null || this.r == null) {
            return;
        }
        com.ss.android.socialbase.downloader.downloader.cw.cw(new Runnable() { // from class: com.ss.android.socialbase.downloader.cw.up.5
            @Override // java.lang.Runnable
            public void run() {
                try {
                    up.this.j(xtVar, up.this.r.j());
                } catch (Throwable th) {
                    vl.j(th);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(com.ss.android.socialbase.downloader.ae.cw cwVar, SQLiteStatement sQLiteStatement) {
        if (cwVar == null || sQLiteStatement == null) {
            return;
        }
        try {
            synchronized (sQLiteStatement) {
                cwVar.j(sQLiteStatement);
                sQLiteStatement.executeInsert();
            }
        } catch (Throwable th) {
            vl.j(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(com.ss.android.socialbase.downloader.ae.xt xtVar, SQLiteStatement sQLiteStatement) {
        if (xtVar == null || sQLiteStatement == null) {
            return;
        }
        try {
            synchronized (sQLiteStatement) {
                xtVar.j(sQLiteStatement);
                sQLiteStatement.executeInsert();
            }
        } catch (Throwable th) {
            vl.j(th);
        }
    }

    @Override // com.ss.android.socialbase.downloader.cw.cw
    public void j(final int i, final int i2, final long j) {
        tl();
        if (i == 0 || i2 < 0 || j < 0 || xt == null || this.r == null) {
            return;
        }
        com.ss.android.socialbase.downloader.downloader.cw.cw(new Runnable() { // from class: com.ss.android.socialbase.downloader.cw.up.6
            @Override // java.lang.Runnable
            public void run() {
                try {
                    up.this.j(i, i2, j, up.this.r.cw());
                } catch (Throwable th) {
                    vl.j(th);
                }
            }
        });
    }

    @Override // com.ss.android.socialbase.downloader.cw.cw
    public void j(final int i, final int i2, final int i3, final long j) {
        tl();
        if (i == 0 || i2 < 0 || i3 < 0 || j < 0 || xt == null || this.r == null) {
            return;
        }
        com.ss.android.socialbase.downloader.downloader.cw.cw(new Runnable() { // from class: com.ss.android.socialbase.downloader.cw.up.7
            @Override // java.lang.Runnable
            public void run() {
                try {
                    up.this.j(i, i2, i3, j, up.this.r.cw());
                } catch (Throwable th) {
                    vl.j(th);
                }
            }
        });
    }

    @Override // com.ss.android.socialbase.downloader.cw.cw
    public void j(final int i, final int i2, final int i3, final int i4) {
        tl();
        if (i == 0 || i3 < 0 || i4 == i2 || i4 < 0 || xt == null || this.r == null) {
            return;
        }
        com.ss.android.socialbase.downloader.downloader.cw.cw(new Runnable() { // from class: com.ss.android.socialbase.downloader.cw.up.8
            @Override // java.lang.Runnable
            public void run() {
                try {
                    up.this.j(i, i2, i3, i4, up.this.r.cw());
                } catch (Throwable th) {
                    vl.j(th);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(int i, int i2, int i3, int i4, SQLiteStatement sQLiteStatement) {
        try {
            synchronized (sQLiteStatement) {
                ContentValues contentValues = new ContentValues();
                contentValues.put("chunkIndex", Integer.valueOf(i4));
                xt.update("downloadChunk", contentValues, "_id = ? AND chunkIndex = ? AND hostChunkIndex = ?", new String[]{Integer.toString(i), Integer.toString(i2), Integer.toString(i3)});
            }
        } catch (Throwable th) {
            vl.j(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(int i, int i2, long j, SQLiteStatement sQLiteStatement) {
        try {
            synchronized (sQLiteStatement) {
                ContentValues contentValues = new ContentValues();
                contentValues.put("curOffset", Long.valueOf(j));
                xt.update("downloadChunk", contentValues, "_id = ? AND chunkIndex = ?", new String[]{Integer.toString(i), Integer.toString(i2)});
            }
        } catch (Throwable th) {
            vl.j(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(int i, int i2, int i3, long j, SQLiteStatement sQLiteStatement) {
        try {
            synchronized (sQLiteStatement) {
                ContentValues contentValues = new ContentValues();
                contentValues.put("curOffset", Long.valueOf(j));
                xt.update("downloadChunk", contentValues, "_id = ? AND chunkIndex = ? AND hostChunkIndex = ?", new String[]{Integer.toString(i), Integer.toString(i2), Integer.toString(i3)});
            }
        } catch (Throwable th) {
            vl.j(th);
        }
    }

    @Override // com.ss.android.socialbase.downloader.cw.cw
    public com.ss.android.socialbase.downloader.ae.cw j(int i, int i2) {
        tl();
        if (xt == null) {
            return null;
        }
        int i3 = 10;
        while (xt.isDbLockedByCurrentThread() && i3 - 1 >= 0) {
            try {
                try {
                    Thread.sleep(5L);
                } catch (Throwable th) {
                    vl.j(th);
                }
            } catch (Throwable th2) {
                vl.j(th2);
            }
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("chunkCount", Integer.valueOf(i2));
        xt.update("downloader", contentValues, "_id = ? ", new String[]{Integer.toString(i)});
        return null;
    }

    @Override // com.ss.android.socialbase.downloader.cw.cw
    public boolean j(final com.ss.android.socialbase.downloader.ae.cw cwVar) {
        tl();
        if (cwVar == null || xt == null) {
            return false;
        }
        com.ss.android.socialbase.downloader.downloader.cw.cw(new Runnable() { // from class: com.ss.android.socialbase.downloader.cw.up.10
            @Override // java.lang.Runnable
            public void run() {
                up.this.r(cwVar);
            }
        });
        return true;
    }

    @Override // com.ss.android.socialbase.downloader.cw.cw
    public com.ss.android.socialbase.downloader.ae.cw j(int i, long j, String str, String str2) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("status", (Integer) 3);
        contentValues.put("totalBytes", Long.valueOf(j));
        contentValues.put("eTag", str);
        if (!TextUtils.isEmpty(str2)) {
            contentValues.put("name", str2);
        }
        update(i, contentValues);
        return null;
    }

    @Override // com.ss.android.socialbase.downloader.cw.cw
    public com.ss.android.socialbase.downloader.ae.cw j(int i, long j) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("status", (Integer) 4);
        contentValues.put("curBytes", Long.valueOf(j));
        update(i, contentValues);
        return null;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.vl
    public boolean j(int i, Map<Long, g> map) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        tl();
        if (xt == null) {
            return false;
        }
        JSONArray jSONArray = new JSONArray();
        try {
            Iterator<Long> it = map.keySet().iterator();
            while (it.hasNext()) {
                jSONArray.put(map.get(Long.valueOf(it.next().longValue())).qv());
            }
        } catch (Throwable th) {
            vl.j(th);
        }
        SQLiteStatement sQLiteStatementR = this.up.r();
        synchronized (sQLiteStatementR) {
            sQLiteStatementR.clearBindings();
            sQLiteStatementR.bindLong(1, i);
            sQLiteStatementR.bindString(2, jSONArray.toString());
            sQLiteStatementR.execute();
        }
        com.ss.android.socialbase.downloader.m.j.xt("SqlDownloadCache", "updateSegments cost=" + com.ss.android.socialbase.downloader.az.m.cw(jCurrentTimeMillis));
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(int i, ContentValues contentValues) {
        int i2 = 10;
        while (xt.isDbLockedByCurrentThread() && i2 - 1 >= 0) {
            try {
                try {
                    Thread.sleep(5L);
                } catch (Throwable th) {
                    vl.j(th);
                }
            } catch (Throwable th2) {
                vl.j(th2);
                return;
            }
        }
        try {
            xt.update("downloader", contentValues, "_id = ? ", new String[]{String.valueOf(i)});
        } catch (Throwable th3) {
            vl.j(th3);
        }
    }

    @Override // com.ss.android.socialbase.downloader.cw.cw
    public void j(xt xtVar) {
        this.j = xtVar;
    }

    public void j(SparseArray<com.ss.android.socialbase.downloader.ae.cw> sparseArray, SparseArray<List<com.ss.android.socialbase.downloader.ae.xt>> sparseArray2) {
        try {
            HashMap mapJ = com.ss.android.socialbase.downloader.az.m.j(sparseArray);
            HashMap mapJ2 = com.ss.android.socialbase.downloader.az.m.j(sparseArray2);
            xt xtVar = this.j;
            if (xtVar != null) {
                xtVar.j(mapJ, mapJ2);
            }
        } catch (Throwable unused) {
        }
    }
}
