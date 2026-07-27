package com.bytedance.embedapplog;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.app.NotificationCompat;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class sm {
    static final xt[] cw;
    private static final ya[] m;
    private String ae;
    private final f r;
    private final j up;
    public static final int[] j = {1};
    static final HashMap<String, ya> xt = new HashMap<>();

    static class j extends SQLiteOpenHelper {
        j(@Nullable Context context, @Nullable String str, @Nullable SQLiteDatabase.CursorFactory cursorFactory, int i) {
            super(new com.bytedance.sdk.openadsdk.api.plugin.j(context), str, cursorFactory, i);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase sQLiteDatabase) {
            try {
                sQLiteDatabase.beginTransaction();
                Iterator<ya> it = sm.xt.values().iterator();
                while (it.hasNext()) {
                    String strCw = it.next().cw();
                    if (strCw != null) {
                        sQLiteDatabase.execSQL(strCw);
                    }
                }
                sQLiteDatabase.setTransactionSuccessful();
            } catch (Throwable th) {
                try {
                    uc.xt(th);
                } finally {
                    ri.j(sQLiteDatabase);
                }
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
            onUpgrade(sQLiteDatabase, i, i2);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
            uc.r("onUpgrade, " + i + ", " + i2, null);
            try {
                sQLiteDatabase.beginTransaction();
                Iterator<ya> it = sm.xt.values().iterator();
                while (it.hasNext()) {
                    sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + it.next().r());
                }
                sQLiteDatabase.setTransactionSuccessful();
            } finally {
                try {
                } catch (Throwable th) {
                }
            }
            ri.j(sQLiteDatabase);
            onCreate(sQLiteDatabase);
        }
    }

    static class xt {
        int cw;
        String j;
        int xt;

        xt() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void xt() {
            for (xt xtVar : sm.cw) {
                xtVar.j = "";
                xtVar.xt = 0;
                xtVar.cw = 0;
            }
        }

        public String toString() {
            StringBuilder sb = new StringBuilder(this.cw);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            sb.append(this.j);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            sb.append(this.xt);
            return sb.toString();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void j(ya yaVar) {
            String strG = yaVar.g();
            if (strG == null || strG.length() <= this.xt) {
                return;
            }
            this.j = yaVar.tl();
            this.xt = strG.length();
        }
    }

    static {
        j(new kc());
        j(new ry(true));
        j(new aq());
        j(new zz());
        ya[] yaVarArr = {new xq(), new ff(null, false, null), new k("", new JSONObject())};
        m = yaVarArr;
        for (int i = 0; i < 3; i++) {
            j(yaVarArr[i]);
        }
        cw = new xt[]{new xt(), new xt(), new xt()};
    }

    public sm(f fVar) {
        this.up = new j(fVar.xt(), "bd_embed_tea_agent.db", null, 30);
        this.r = fVar;
    }

    private String j(String str, boolean z) {
        StringBuilder sb = new StringBuilder("SELECT * FROM page WHERE session_id");
        sb.append(z ? "='" : "!='");
        sb.append(str);
        sb.append("' ORDER BY ");
        sb.append(z ? "session_id," : "");
        sb.append("duration DESC LIMIT 500");
        return sb.toString();
    }

    private String xt(String str, boolean z) {
        StringBuilder sb = new StringBuilder("DELETE FROM page WHERE session_id");
        sb.append(z ? "='" : "!='");
        sb.append(str);
        sb.append("'");
        return sb.toString();
    }

    private String j(ya yaVar, String str, boolean z, int i, int i2) {
        StringBuilder sb = new StringBuilder("SELECT * FROM ");
        sb.append(yaVar.r());
        sb.append(" WHERE session_id");
        sb.append(z ? "='" : "!='");
        sb.append(str);
        sb.append("' AND event_type='");
        sb.append(i2);
        sb.append("' ORDER BY _id LIMIT ");
        sb.append(i);
        return sb.toString();
    }

    private String j(String str, int i, String str2, boolean z, long j2) {
        StringBuilder sb = new StringBuilder("DELETE FROM ");
        sb.append(str);
        sb.append(" WHERE session_id");
        sb.append(z ? "='" : "!='");
        sb.append(str2);
        sb.append("' AND event_type='");
        sb.append(i);
        sb.append("' AND _id<=");
        sb.append(j2);
        return sb.toString();
    }

    private String j(long j2, int i) {
        return "UPDATE pack SET _fail=" + i + " WHERE _id=" + j2;
    }

    private static void j(ya yaVar) {
        xt.put(yaVar.r(), yaVar);
    }

    private boolean j(String str) {
        uc.j("needLaunch, " + this.ae + ", " + str);
        if (TextUtils.equals(str, this.ae)) {
            return false;
        }
        this.ae = str;
        return true;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(16:121|4|5|(6:111|6|107|7|101|8)|(9:9|10|(6:124|12|(7:(1:15)|115|16|17|113|18|19)(7:25|119|26|(1:28)|29|(1:31)|32)|33|105|34)(1:126)|69|103|74|(2:122|76)|81|82)|39|(1:43)|99|47|(7:49|(3:51|97|52)|54|117|55|60|82)|53|54|117|55|60|82) */
    /* JADX WARN: Can't wrap try/catch for region: R(21:121|4|5|111|6|107|7|101|8|(9:9|10|(6:124|12|(7:(1:15)|115|16|17|113|18|19)(7:25|119|26|(1:28)|29|(1:31)|32)|33|105|34)(1:126)|69|103|74|(2:122|76)|81|82)|39|(1:43)|99|47|(7:49|(3:51|97|52)|54|117|55|60|82)|53|54|117|55|60|82) */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x013a, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x013c, code lost:
    
        com.bytedance.embedapplog.uc.xt(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0145, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Removed duplicated region for block: B:122:0x015b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized java.util.ArrayList<com.bytedance.embedapplog.zz> j(org.json.JSONObject r31) {
        /*
            Method dump skipped, instruction units count: 381
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.embedapplog.sm.j(org.json.JSONObject):java.util.ArrayList");
    }

    private void j(JSONObject jSONObject, boolean z, zz zzVar, SQLiteDatabase sQLiteDatabase) {
        for (int i : j) {
            JSONArray[] jSONArrayArr = new JSONArray[3];
            long[] jArr = new long[3];
            int iJ = j(0, sQLiteDatabase, zzVar.r, z, i, jSONArrayArr, jArr);
            if (j(jArr)) {
                int i2 = iJ;
                while (true) {
                    zzVar.j(jSONObject, null, null, null, jSONArrayArr, jArr, i);
                    j(zzVar, z, sQLiteDatabase, true);
                    int iJ2 = i2;
                    while (iJ2 < m.length) {
                        iJ2 = j(iJ2, sQLiteDatabase, zzVar.r, z, i, jSONArrayArr, jArr);
                        if (j(jArr)) {
                            break;
                        }
                    }
                    i2 = iJ2;
                }
            }
        }
    }

    private JSONObject j(ry ryVar, JSONObject jSONObject) {
        if (TextUtils.equals(ryVar.jy, this.r.up().cw()) && ryVar.vl == this.r.up().xt()) {
            return jSONObject;
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            ri.xt(jSONObject2, jSONObject);
            jSONObject2.put("app_version", ryVar.jy);
            jSONObject2.put("version_code", ryVar.vl);
            return jSONObject2;
        } catch (JSONException e) {
            uc.xt(e);
            return jSONObject;
        }
    }

    private void j(JSONObject jSONObject, ry ryVar, zz zzVar, SQLiteDatabase sQLiteDatabase, JSONArray[] jSONArrayArr, long[] jArr, ArrayList<zz> arrayList) {
        SQLiteDatabase sQLiteDatabase2;
        JSONArray[] jSONArrayArr2;
        long[] jArr2;
        sm smVar;
        JSONObject jSONObject2;
        zz zzVar2;
        int iJ;
        uc.j("packCurrentData, " + ryVar.r);
        boolean zJ = j(ryVar.r);
        int iJ2 = j(0, sQLiteDatabase, ryVar.r, true, 0, jSONArrayArr, jArr);
        if (zJ || j(jArr)) {
            zzVar.j(jSONObject, zJ ? ryVar : null, null, null, jSONArrayArr, jArr, 0);
            if (iJ2 >= m.length) {
                zz zzVar3 = (zz) zzVar.clone();
                zzVar3.oq();
                arrayList.add(zzVar3);
                sQLiteDatabase2 = sQLiteDatabase;
                jSONArrayArr2 = jSONArrayArr;
                iJ = iJ2;
                jArr2 = jArr;
                smVar = this;
                jSONObject2 = jSONObject;
                zzVar2 = zzVar;
            } else {
                sQLiteDatabase2 = sQLiteDatabase;
                jSONArrayArr2 = jSONArrayArr;
                jArr2 = jArr;
                smVar = this;
                jSONObject2 = jSONObject;
                zzVar2 = zzVar;
                smVar.j(zzVar2, true, sQLiteDatabase2, true);
                iJ = iJ2;
            }
        } else {
            sQLiteDatabase2 = sQLiteDatabase;
            jSONArrayArr2 = jSONArrayArr;
            iJ = iJ2;
            jArr2 = jArr;
            smVar = this;
            jSONObject2 = jSONObject;
            zzVar2 = zzVar;
        }
        while (iJ < m.length) {
            iJ = smVar.j(iJ, sQLiteDatabase2, ryVar.r, true, 0, jSONArrayArr2, jArr2);
            if (smVar.j(jArr2)) {
                zzVar2.j(jSONObject2, smVar.j(ryVar.r) ? ryVar : null, null, null, jSONArrayArr2, jArr2, 0);
                smVar.j(zzVar2, true, sQLiteDatabase2, true);
                iJ = iJ;
            }
        }
    }

    private void j(JSONObject jSONObject, ry ryVar, zz zzVar, kc kcVar, aq aqVar, SQLiteDatabase sQLiteDatabase, JSONArray[] jSONArrayArr, long[] jArr) {
        boolean z;
        uc.j("packHistoryData, " + ryVar.r);
        JSONArray jSONArrayJ = j(ryVar, true, aqVar, kcVar, sQLiteDatabase);
        ryVar.ws = jSONArrayJ.length() == 0;
        int iJ = j(0, sQLiteDatabase, ryVar.r, true, 0, jSONArrayArr, jArr);
        if (ryVar.ws) {
            zzVar.j(jSONObject, j(ryVar.r) ? ryVar : null, null, null, jSONArrayArr, jArr, 0);
            z = true;
        } else {
            z = true;
            zzVar.j(jSONObject, null, aqVar, jSONArrayJ, jSONArrayArr, jArr, 0);
        }
        zz zzVar2 = zzVar;
        SQLiteDatabase sQLiteDatabase2 = sQLiteDatabase;
        while (true) {
            j(zzVar2, z, sQLiteDatabase2, z);
            int iJ2 = iJ;
            while (iJ2 < m.length) {
                iJ2 = j(iJ2, sQLiteDatabase, ryVar.r, true, 0, jSONArrayArr, jArr);
                if (j(jArr)) {
                    break;
                }
            }
            return;
            zzVar.j(jSONObject, null, null, null, jSONArrayArr, jArr, 0);
            zzVar2 = zzVar;
            sQLiteDatabase2 = sQLiteDatabase;
            iJ = iJ2;
            z = true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00b1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void j(org.json.JSONObject r18, com.bytedance.embedapplog.ry r19, com.bytedance.embedapplog.aq r20, com.bytedance.embedapplog.kc r21, com.bytedance.embedapplog.zz r22, android.database.sqlite.SQLiteDatabase r23, java.lang.String r24, org.json.JSONArray[] r25, long[] r26) {
        /*
            Method dump skipped, instruction units count: 210
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.embedapplog.sm.j(org.json.JSONObject, com.bytedance.embedapplog.ry, com.bytedance.embedapplog.aq, com.bytedance.embedapplog.kc, com.bytedance.embedapplog.zz, android.database.sqlite.SQLiteDatabase, java.lang.String, org.json.JSONArray[], long[]):void");
    }

    private boolean j(long[] jArr) {
        return jArr[0] > 0 || jArr[1] > 0 || jArr[2] > 0;
    }

    public void j(zz zzVar, boolean z, SQLiteDatabase sQLiteDatabase, boolean z2) {
        boolean z3;
        if (sQLiteDatabase == null) {
            sQLiteDatabase = this.up.getWritableDatabase();
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3) {
            try {
                sQLiteDatabase.beginTransaction();
            } catch (Throwable th) {
                try {
                    uc.xt(th);
                    if (z3) {
                        ri.j(sQLiteDatabase);
                        return;
                    }
                    return;
                } finally {
                    if (z3) {
                        ri.j(sQLiteDatabase);
                    }
                }
            }
        }
        if (z2 && sQLiteDatabase.insert("pack", null, zzVar.xt((ContentValues) null)) < 0) {
            if (zzVar.mi != null) {
                j((String) null);
            }
            if (z3) {
                return;
            } else {
                return;
            }
        }
        long j2 = zzVar.av;
        if (j2 > 0) {
            sQLiteDatabase.execSQL(j(NotificationCompat.CATEGORY_EVENT, zzVar.oq, zzVar.r, z, j2));
        }
        long j3 = zzVar.w;
        if (j3 > 0) {
            sQLiteDatabase.execSQL(j("eventv3", zzVar.oq, zzVar.r, z, j3));
        }
        long j4 = zzVar.tj;
        if (j4 > 0) {
            sQLiteDatabase.execSQL(j("event_misc", zzVar.oq, zzVar.r, z, j4));
        }
        if (z3) {
            sQLiteDatabase.setTransactionSuccessful();
        }
        if (z3) {
            ri.j(sQLiteDatabase);
        }
    }

    private int j(int i, SQLiteDatabase sQLiteDatabase, String str, boolean z, int i2, JSONArray[] jSONArrayArr, long[] jArr) {
        xt.xt();
        int i3 = 0;
        while (i3 < i) {
            jSONArrayArr[i3] = null;
            jArr[i3] = 0;
            i3++;
        }
        int i4 = i3;
        int i5 = 200;
        while (i5 > 0 && i4 < m.length) {
            j(sQLiteDatabase, str, i5, i4, z, jSONArrayArr, jArr, i2);
            int length = jSONArrayArr[i4].length();
            i5 -= length;
            cw[i4].cw = length;
            if (i5 > 0) {
                i4++;
            }
        }
        for (int i6 = i4 + 1; i6 < jSONArrayArr.length; i6++) {
            jSONArrayArr[i6] = null;
            jArr[i6] = 0;
        }
        return i4;
    }

    private void j(SQLiteDatabase sQLiteDatabase, String str, int i, int i2, boolean z, JSONArray[] jSONArrayArr, long[] jArr, int i3) {
        ya yaVar = m[i2];
        JSONArray jSONArray = new JSONArray();
        Cursor cursor = null;
        long j2 = 0;
        try {
            Cursor cursorRawQuery = sQLiteDatabase.rawQuery(j(yaVar, str, z, i, i3), null);
            for (int i4 = 0; cursorRawQuery.moveToNext() && i4 <= 200; i4++) {
                try {
                    yaVar.j(cursorRawQuery);
                    cw[i2].j(yaVar);
                    if (uc.xt) {
                        uc.j("queryEvent, ".concat(String.valueOf(yaVar)), null);
                    }
                    jSONArray.put(yaVar.m());
                    long j3 = yaVar.j;
                    if (j3 > j2) {
                        j2 = j3;
                    }
                } catch (Throwable th) {
                    th = th;
                    cursor = cursorRawQuery;
                    try {
                        uc.xt(th);
                        if (cursor != null) {
                            cursor.close();
                        }
                    } finally {
                    }
                }
            }
            cursorRawQuery.close();
        } catch (Throwable th2) {
            th = th2;
        }
        jSONArrayArr[i2] = jSONArray;
        jArr[i2] = j2;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00d4 A[PHI: r12 r15 r17 r18
      0x00d4: PHI (r12v2 android.database.Cursor) = (r12v3 android.database.Cursor), (r12v6 android.database.Cursor), (r12v6 android.database.Cursor) binds: [B:45:0x00d2, B:34:0x00b5, B:35:0x00b7] A[DONT_GENERATE, DONT_INLINE]
      0x00d4: PHI (r15v2 long) = (r15v3 long), (r15v5 long), (r15v5 long) binds: [B:45:0x00d2, B:34:0x00b5, B:35:0x00b7] A[DONT_GENERATE, DONT_INLINE]
      0x00d4: PHI (r17v3 java.lang.String) = (r17v4 java.lang.String), (r17v7 java.lang.String), (r17v7 java.lang.String) binds: [B:45:0x00d2, B:34:0x00b5, B:35:0x00b7] A[DONT_GENERATE, DONT_INLINE]
      0x00d4: PHI (r18v2 java.lang.String) = (r18v3 java.lang.String), (r18v5 java.lang.String), (r18v5 java.lang.String) binds: [B:45:0x00d2, B:34:0x00b5, B:35:0x00b7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00e1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private org.json.JSONArray j(com.bytedance.embedapplog.ry r22, boolean r23, com.bytedance.embedapplog.aq r24, com.bytedance.embedapplog.kc r25, android.database.sqlite.SQLiteDatabase r26) {
        /*
            Method dump skipped, instruction units count: 320
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.embedapplog.sm.j(com.bytedance.embedapplog.ry, boolean, com.bytedance.embedapplog.aq, com.bytedance.embedapplog.kc, android.database.sqlite.SQLiteDatabase):org.json.JSONArray");
    }

    @NonNull
    public ArrayList<zz> j() {
        Cursor cursorRawQuery;
        ArrayList<zz> arrayList = new ArrayList<>();
        zz zzVar = (zz) xt.get("pack");
        try {
            cursorRawQuery = this.up.getWritableDatabase().rawQuery("SELECT * FROM pack ORDER BY _id DESC LIMIT 8", null);
            while (cursorRawQuery.moveToNext()) {
                try {
                    zzVar = (zz) zzVar.clone();
                    zzVar.j(cursorRawQuery);
                    arrayList.add(zzVar);
                } catch (Throwable th) {
                    th = th;
                    try {
                        uc.xt(th);
                        uc.j("queryPack, ".concat(String.valueOf(arrayList)), null);
                        return arrayList;
                    } finally {
                        if (cursorRawQuery != null) {
                            cursorRawQuery.close();
                        }
                    }
                }
            }
        } catch (Throwable th2) {
            th = th2;
            cursorRawQuery = null;
        }
        uc.j("queryPack, ".concat(String.valueOf(arrayList)), null);
        return arrayList;
    }

    public void j(ArrayList<zz> arrayList, ArrayList<zz> arrayList2, ArrayList<zz> arrayList3) {
        SQLiteDatabase sQLiteDatabase = null;
        uc.j("setResult, " + arrayList + ", " + arrayList2, null);
        Iterator<zz> it = arrayList2.iterator();
        while (it.hasNext()) {
            zz next = it.next();
            if (!arrayList3.contains(next) && Math.abs(System.currentTimeMillis() - next.xt) > 864000000) {
                arrayList.add(next);
                it.remove();
            }
        }
        try {
            SQLiteDatabase writableDatabase = this.up.getWritableDatabase();
            try {
                writableDatabase.beginTransaction();
                try {
                    for (zz zzVar : arrayList) {
                        if (arrayList3.contains(zzVar)) {
                            j(zzVar, true, writableDatabase, false);
                        } else {
                            writableDatabase.execSQL("DELETE FROM pack WHERE _id=?", new String[]{String.valueOf(zzVar.j)});
                        }
                    }
                } catch (Throwable th) {
                    uc.xt(th);
                }
                for (zz zzVar2 : arrayList2) {
                    if (zzVar2.mi != null) {
                        j((String) null);
                    }
                    if (!arrayList3.contains(zzVar2)) {
                        long j2 = zzVar2.j;
                        int i = zzVar2.jy + 1;
                        zzVar2.jy = i;
                        writableDatabase.execSQL(j(j2, i));
                    }
                }
                writableDatabase.setTransactionSuccessful();
                ri.j(writableDatabase);
            } catch (Throwable th2) {
                th = th2;
                sQLiteDatabase = writableDatabase;
                try {
                    uc.xt(th);
                } finally {
                    ri.j(sQLiteDatabase);
                }
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public void j(@NonNull ArrayList<ya> arrayList) {
        ArrayList arrayList2 = new ArrayList(4);
        ArrayList arrayList3 = new ArrayList(4);
        SQLiteDatabase sQLiteDatabase = null;
        try {
            SQLiteDatabase writableDatabase = this.up.getWritableDatabase();
            try {
                writableDatabase.beginTransaction();
                ContentValues contentValuesXt = null;
                for (ya yaVar : arrayList) {
                    String strR = yaVar.r();
                    contentValuesXt = yaVar.xt(contentValuesXt);
                    yaVar.j = writableDatabase.insert(strR, null, contentValuesXt);
                    if (NotificationCompat.CATEGORY_EVENT.equals(yaVar.r())) {
                        arrayList3.add(yaVar);
                    } else if ("eventv3".equals(yaVar.r())) {
                        arrayList3.add(yaVar);
                    } else if (yaVar instanceof ry) {
                        arrayList2.add((ry) yaVar);
                    }
                }
                writableDatabase.setTransactionSuccessful();
                ri.j(writableDatabase);
            } catch (Throwable th) {
                th = th;
                sQLiteDatabase = writableDatabase;
                try {
                    uc.xt(th);
                } finally {
                    ri.j(sQLiteDatabase);
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
