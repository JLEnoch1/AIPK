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
import androidx.core.location.LocationRequestCompat;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.UUID;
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
    */
    public synchronized ArrayList<zz> j(JSONObject jSONObject) {
        ArrayList<zz> arrayList;
        SQLiteDatabase sQLiteDatabase;
        JSONArray[] jSONArrayArr;
        long[] jArr;
        SQLiteDatabase writableDatabase;
        Cursor cursorRawQuery;
        Cursor cursor;
        SQLiteDatabase sQLiteDatabase2;
        String strJ;
        boolean zXt;
        JSONObject jSONObject2;
        long j2;
        long j3;
        JSONObject jSONObject3;
        String str;
        SQLiteDatabase sQLiteDatabase3;
        long[] jArr2;
        HashMap<String, ya> map = xt;
        ry ryVar = (ry) map.get("launch");
        aq aqVar = (aq) map.get("terminate");
        kc kcVar = (kc) map.get("page");
        zz zzVar = (zz) map.get("pack");
        arrayList = new ArrayList<>();
        Cursor cursor2 = null;
        try {
            jSONArrayArr = new JSONArray[3];
            jArr = new long[3];
            writableDatabase = this.up.getWritableDatabase();
            try {
                writableDatabase.beginTransaction();
                cursorRawQuery = writableDatabase.rawQuery("SELECT * FROM launch ORDER BY _id LIMIT 5", null);
                try {
                    ch chVarAe = this.r.ae();
                    strJ = chVarAe.j();
                    zXt = chVarAe.xt();
                    jSONObject2 = jSONObject;
                    j2 = Long.MIN_VALUE;
                    j3 = Long.MAX_VALUE;
                } catch (Throwable th) {
                    th = th;
                    cursor = cursorRawQuery;
                    sQLiteDatabase2 = writableDatabase;
                }
            } catch (Throwable th2) {
                th = th2;
                sQLiteDatabase = writableDatabase;
            }
        } catch (Throwable th3) {
            th = th3;
            sQLiteDatabase = null;
        }
        while (true) {
            if (!cursorRawQuery.moveToNext()) {
                break;
            }
            try {
                ryVar.j(cursorRawQuery);
                zzVar.r = ryVar.r;
                JSONObject jSONObjectJ = j(ryVar, jSONObject);
                if (TextUtils.equals(ryVar.r, strJ)) {
                    try {
                        ryVar.ws = zXt ? false : true;
                        jSONObject3 = jSONObjectJ;
                        str = strJ;
                        cursor = cursorRawQuery;
                        sQLiteDatabase3 = writableDatabase;
                        try {
                            j(jSONObjectJ, ryVar, zzVar, writableDatabase, jSONArrayArr, jArr, arrayList);
                            jArr2 = jArr;
                        } catch (Throwable th4) {
                            th = th4;
                            cursor2 = cursor;
                            sQLiteDatabase = sQLiteDatabase3;
                            uc.xt(th);
                            if (cursor2 != null) {
                            }
                            ri.j(sQLiteDatabase);
                            return arrayList;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        cursor = cursorRawQuery;
                        sQLiteDatabase3 = writableDatabase;
                    }
                } else {
                    jSONObject3 = jSONObjectJ;
                    str = strJ;
                    cursor = cursorRawQuery;
                    sQLiteDatabase3 = writableDatabase;
                    try {
                        long j4 = ryVar.j;
                        if (j4 < j3) {
                            j3 = j4;
                        }
                        if (j4 > j2) {
                            j2 = j4;
                        }
                        jArr2 = jArr;
                        j(jSONObject3, ryVar, zzVar, kcVar, aqVar, sQLiteDatabase3, jSONArrayArr, jArr);
                    } catch (Throwable th6) {
                        th = th6;
                        sQLiteDatabase = sQLiteDatabase3;
                    }
                }
                JSONObject jSONObject4 = jSONObject3;
                sQLiteDatabase = sQLiteDatabase3;
                try {
                    j(jSONObject4, true, zzVar, sQLiteDatabase);
                    jSONObject2 = jSONObject4;
                    writableDatabase = sQLiteDatabase;
                    strJ = str;
                    cursorRawQuery = cursor;
                    jArr = jArr2;
                } catch (Throwable th7) {
                    th = th7;
                }
            } catch (Throwable th8) {
                th = th8;
                cursor = cursorRawQuery;
                sQLiteDatabase = writableDatabase;
            }
            cursor2 = cursor;
            try {
                uc.xt(th);
                if (cursor2 != null) {
                    try {
                        cursor2.close();
                    } catch (Throwable th9) {
                        uc.xt(th9);
                    }
                }
                ri.j(sQLiteDatabase);
            } finally {
            }
        }
        String str2 = strJ;
        cursor = cursorRawQuery;
        long[] jArr3 = jArr;
        sQLiteDatabase = writableDatabase;
        if (j3 != LocationRequestCompat.PASSIVE_INTERVAL && j2 != Long.MIN_VALUE) {
            sQLiteDatabase.execSQL("DELETE FROM launch WHERE _id>=? AND _id<=?", new String[]{String.valueOf(j3), String.valueOf(j2)});
        }
        if (cursor.getCount() < 5) {
            if (!TextUtils.isEmpty(str2)) {
                JSONObject jSONObject5 = jSONObject2;
                sQLiteDatabase2 = sQLiteDatabase;
                try {
                    j(jSONObject2, ryVar, aqVar, kcVar, zzVar, sQLiteDatabase, str2, jSONArrayArr, jArr3);
                    j(jSONObject5, false, zzVar, sQLiteDatabase2);
                } catch (Throwable th10) {
                    th = th10;
                    sQLiteDatabase = sQLiteDatabase2;
                    cursor2 = cursor;
                    uc.xt(th);
                    if (cursor2 != null) {
                    }
                    ri.j(sQLiteDatabase);
                }
            }
            sQLiteDatabase2.setTransactionSuccessful();
            cursor.close();
            ri.j(sQLiteDatabase2);
        }
        sQLiteDatabase2 = sQLiteDatabase;
        sQLiteDatabase2.setTransactionSuccessful();
        cursor.close();
        ri.j(sQLiteDatabase2);
        return arrayList;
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
    */
    private void j(JSONObject jSONObject, ry ryVar, aq aqVar, kc kcVar, zz zzVar, SQLiteDatabase sQLiteDatabase, String str, JSONArray[] jSONArrayArr, long[] jArr) {
        JSONObject jSONObject2;
        JSONArray[] jSONArrayArr2;
        int i;
        sm smVar;
        aq aqVar2;
        zz zzVar2;
        long[] jArr2;
        SQLiteDatabase sQLiteDatabase2;
        int iJ;
        sm smVar2;
        uc.j("packLostData, ".concat(String.valueOf(str)));
        ryVar.r = str;
        ryVar.kt = false;
        zzVar.r = str;
        JSONArray jSONArrayJ = j(ryVar, false, aqVar, kcVar, sQLiteDatabase);
        int iJ2 = j(0, sQLiteDatabase, str, false, 0, jSONArrayArr, jArr);
        ryVar.ws = jSONArrayJ.length() == 0;
        if (j(jArr) || !ryVar.ws) {
            boolean z = ryVar.ws;
            aq aqVar3 = !z ? aqVar : null;
            if (!z) {
                iJ = iJ2;
                smVar2 = this;
                zzVar2 = zzVar;
                jSONObject2 = jSONObject;
                zzVar2.j(jSONObject2, null, aqVar3, jSONArrayJ, jSONArrayArr, jArr, 0);
                smVar2.j(zzVar2, false, sQLiteDatabase, true);
                sQLiteDatabase2 = sQLiteDatabase;
                jSONArrayArr2 = jSONArrayArr;
                jArr2 = jArr;
            } else {
                jSONObject2 = jSONObject;
                jSONArrayArr2 = jSONArrayArr;
                i = iJ2;
                smVar = this;
                aqVar2 = aqVar3;
                zzVar2 = zzVar;
                jArr2 = jArr;
                sQLiteDatabase2 = sQLiteDatabase;
                smVar2 = smVar;
                iJ = i;
                JSONArray[] jSONArrayArr3 = jSONArrayArr2;
                SQLiteDatabase sQLiteDatabase3 = sQLiteDatabase2;
                aq aqVar4 = aqVar2;
                long[] jArr3 = jArr2;
                zzVar2.j(jSONObject2, null, aqVar4, null, jSONArrayArr3, jArr3, 0);
                smVar2.j(zzVar2, false, sQLiteDatabase3, true);
                sQLiteDatabase2 = sQLiteDatabase3;
                jSONArrayArr2 = jSONArrayArr3;
                jArr2 = jArr3;
            }
        } else {
            jSONObject2 = jSONObject;
            jSONArrayArr2 = jSONArrayArr;
            iJ = iJ2;
            smVar2 = this;
            jArr2 = jArr;
            zzVar2 = zzVar;
            sQLiteDatabase2 = sQLiteDatabase;
        }
        while (iJ < m.length) {
            iJ = smVar2.j(iJ, sQLiteDatabase2, str, false, 0, jSONArrayArr2, jArr2);
            if (smVar2.j(jArr2)) {
                aqVar2 = null;
                i = iJ;
                smVar = smVar2;
                smVar2 = smVar;
                iJ = i;
                JSONArray[] jSONArrayArr32 = jSONArrayArr2;
                SQLiteDatabase sQLiteDatabase32 = sQLiteDatabase2;
                aq aqVar42 = aqVar2;
                long[] jArr32 = jArr2;
                zzVar2.j(jSONObject2, null, aqVar42, null, jSONArrayArr32, jArr32, 0);
                smVar2.j(zzVar2, false, sQLiteDatabase32, true);
                sQLiteDatabase2 = sQLiteDatabase32;
                jSONArrayArr2 = jSONArrayArr32;
                jArr2 = jArr32;
                while (iJ < m.length) {
                }
            }
        }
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
    */
    private JSONArray j(ry ryVar, boolean z, aq aqVar, kc kcVar, SQLiteDatabase sQLiteDatabase) {
        Cursor cursorRawQuery;
        String str;
        String str2;
        long j2;
        JSONArray jSONArray = new JSONArray();
        try {
            cursorRawQuery = sQLiteDatabase.rawQuery(j(ryVar.r, z), null);
            try {
                HashMap map = new HashMap(8);
                boolean z2 = false;
                str = null;
                str2 = null;
                j2 = 0;
                while (cursorRawQuery.moveToNext()) {
                    try {
                        kcVar.j(cursorRawQuery);
                        if (uc.xt) {
                            uc.j("queryPage, ".concat(String.valueOf(kcVar)), null);
                        }
                        Integer num = (Integer) map.get(kcVar.ws);
                        z2 = true;
                        if (!kcVar.oq()) {
                            map.put(kcVar.ws, Integer.valueOf(num != null ? num.intValue() + 1 : 1));
                            long j3 = kcVar.vl;
                            j2 = j3 >= 1000 ? j2 + j3 : j2 + 1000;
                            jSONArray.put(kcVar.m());
                            if (TextUtils.isEmpty(kcVar.kt)) {
                                continue;
                            } else {
                                String str3 = kcVar.kt;
                                try {
                                    str = str3;
                                    str2 = kcVar.m;
                                } catch (Throwable th) {
                                    th = th;
                                    str = str3;
                                    try {
                                        uc.xt(th);
                                        if (cursorRawQuery != null) {
                                        }
                                        String str4 = str;
                                        String str5 = str2;
                                        if (jSONArray.length() > 0) {
                                        }
                                        return jSONArray;
                                    } finally {
                                    }
                                }
                            }
                        } else if (num != null) {
                            Integer numValueOf = Integer.valueOf(num.intValue() - 1);
                            if (numValueOf.intValue() > 0) {
                                map.put(kcVar.ws, numValueOf);
                            } else {
                                map.remove(kcVar.ws);
                            }
                        } else {
                            kcVar.vl = 1000L;
                            j2 += 1000;
                            jSONArray.put(kcVar.m());
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
                if (z2) {
                    sQLiteDatabase.execSQL(xt(ryVar.r, z));
                }
            } catch (Throwable th3) {
                th = th3;
                str = null;
                str2 = str;
                j2 = 0;
                uc.xt(th);
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
                String str42 = str;
                String str52 = str2;
                if (jSONArray.length() > 0) {
                }
                return jSONArray;
            }
        } catch (Throwable th4) {
            th = th4;
            cursorRawQuery = null;
            str = null;
        }
        cursorRawQuery.close();
        String str422 = str;
        String str522 = str2;
        if (jSONArray.length() > 0) {
            long j4 = j2 > 1000 ? j2 : 1000L;
            aqVar.vl = j4;
            if (z) {
                aqVar.r = ryVar.r;
                aqVar.j(ryVar.xt + j4);
            } else {
                aqVar.r = UUID.randomUUID().toString();
                aqVar.j(0L);
            }
            aqVar.up = ryVar.up;
            aqVar.m = ryVar.m;
            aqVar.ae = ryVar.ae;
            aqVar.tl = ryVar.tl;
            aqVar.jy = aqVar.xt;
            aqVar.cw = ch.r();
            aqVar.ws = null;
            if (!TextUtils.isEmpty(ryVar.az)) {
                aqVar.ws = ryVar.az;
            } else if (!TextUtils.isEmpty(str422)) {
                aqVar.ws = str422;
                aqVar.m = str522;
            }
        }
        return jSONArray;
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
