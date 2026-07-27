package com.bytedance.sdk.component.tl.xt.j.j.xt;

import android.content.Context;
import android.database.Cursor;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONObject;
import xyz.adscope.common.v2.persistent.db.IBaseDbHelper;

/* JADX INFO: loaded from: classes2.dex */
public class m extends xt {
    protected List<String> cw;
    private final Context r;
    private com.bytedance.sdk.component.tl.xt.r.xt.j up;
    protected com.bytedance.sdk.component.tl.j.up xt;

    public m(Context context, com.bytedance.sdk.component.tl.xt.r.xt.j jVar, com.bytedance.sdk.component.tl.j.up upVar) {
        super(context, upVar, jVar == null ? com.bytedance.sdk.component.tl.xt.r.xt.j.cw() : jVar);
        this.cw = new ArrayList();
        this.r = context;
        this.up = jVar;
        this.xt = upVar;
        if (jVar == null) {
            this.up = com.bytedance.sdk.component.tl.xt.r.xt.j.cw();
        }
    }

    public static String up(String str) {
        return "ALTER TABLE " + str + " ADD COLUMN encrypt INTEGER default 0";
    }

    public byte cw() {
        return (byte) 0;
    }

    protected String cw(List<String> list) {
        j();
        list.size();
        String strJ = com.bytedance.sdk.component.tl.xt.j.j.xt.j(getContext(), "DELETE FROM " + j() + " WHERE " + j("id", (List<?>) list, 1000, true), this.xt);
        com.bytedance.sdk.component.tl.xt.cw.xt.j(com.bytedance.sdk.component.tl.xt.xt.xt.j.az(), list.size(), this.xt);
        j(list);
        return strJ;
    }

    @Override // com.bytedance.sdk.component.tl.xt.j.j.xt.cw
    public String delete(List<com.bytedance.sdk.component.tl.j.xt> list) {
        if (list == null || list.size() == 0) {
            return "list is empty";
        }
        LinkedList linkedList = new LinkedList();
        Iterator<com.bytedance.sdk.component.tl.j.xt> it = list.iterator();
        while (it.hasNext()) {
            linkedList.add(it.next().cw());
        }
        com.bytedance.sdk.component.tl.xt.cw.j.j(list, this.xt, j());
        String strJ = com.bytedance.sdk.component.tl.xt.j.j.xt.j(getContext(), "DELETE FROM " + j() + " WHERE " + j("id", (List<?>) linkedList, 1000, true), this.xt);
        j(linkedList);
        return strJ;
    }

    @Override // com.bytedance.sdk.component.tl.xt.j.j
    public boolean j(com.bytedance.sdk.component.tl.j.xt xtVar) {
        return com.bytedance.sdk.component.tl.xt.cw.j.cw(xtVar);
    }

    @Override // com.bytedance.sdk.component.tl.xt.j.j.xt.xt
    com.bytedance.sdk.component.tl.j.up r() {
        return this.xt;
    }

    public byte xt() {
        return (byte) 2;
    }

    private void r(List<com.bytedance.sdk.component.tl.j.xt> list) {
        LinkedList linkedList = new LinkedList();
        Iterator<com.bytedance.sdk.component.tl.j.xt> it = list.iterator();
        while (it.hasNext()) {
            linkedList.add(it.next().cw());
        }
        com.bytedance.sdk.component.tl.xt.j.j.xt.j(getContext(), "UPDATE " + j() + " SET retry = retry+1 WHERE " + j("id", (List<?>) linkedList, 1000, true), this.xt);
    }

    @Override // com.bytedance.sdk.component.tl.xt.j.j.xt.xt
    public String j() {
        com.bytedance.sdk.component.tl.j.m mVarXt = this.xt.xt();
        if (mVarXt != null) {
            return mVarXt.xt();
        }
        return null;
    }

    @Override // com.bytedance.sdk.component.tl.xt.j.j.xt.cw
    public List<com.bytedance.sdk.component.tl.j.xt> j(int i, String str, int i2, boolean z) {
        String str2;
        com.bytedance.sdk.component.tl.j.r rVar;
        String string;
        String string2;
        int i3;
        long j = com.bytedance.sdk.component.tl.xt.xt.j.j(i, getContext(), this.xt);
        com.bytedance.sdk.component.tl.xt.cw.cw.xt(j() + " query db max :" + j + " limit:" + i, this.xt);
        if (j <= 0) {
            j = 1;
        } else if (j > 100) {
            j = 100;
        }
        String str3 = str + " DESC limit " + j;
        List<com.bytedance.sdk.component.tl.j.xt> arrayList = new ArrayList<>();
        this.cw.clear();
        String str4 = "ad_extra_data";
        Cursor cursorQuery = com.bytedance.sdk.component.tl.xt.j.j.xt.query(getContext(), j(), new String[]{"id", "value", "encrypt", "retry"}, null, null, null, null, str3, this.xt);
        if (cursorQuery != null) {
            try {
                com.bytedance.sdk.component.tl.j.r rVarR = this.xt.r();
                while (cursorQuery.moveToNext()) {
                    try {
                        string = cursorQuery.getString(cursorQuery.getColumnIndex("id"));
                        string2 = cursorQuery.getString(cursorQuery.getColumnIndex("value"));
                        int i4 = cursorQuery.getInt(cursorQuery.getColumnIndex("encrypt"));
                        i3 = cursorQuery.getInt(cursorQuery.getColumnIndex("retry"));
                        if (i4 == 1) {
                            string2 = rVarR.j(string2);
                        }
                    } catch (Throwable th) {
                        th = th;
                        str2 = str4;
                    }
                    if (TextUtils.isEmpty(string2)) {
                        this.cw.add(string);
                    } else {
                        if (arrayList.size() > 100) {
                            break;
                        }
                        JSONObject jSONObject = new JSONObject(string2);
                        str2 = str4;
                        try {
                            String strOptString = jSONObject.optString(str2);
                            if (TextUtils.isEmpty(strOptString)) {
                                rVar = rVarR;
                            } else {
                                JSONObject jSONObject2 = new JSONObject(strOptString);
                                jSONObject2.put("retry_count", i3);
                                rVar = rVarR;
                                try {
                                    jSONObject2.put("db_rd", System.currentTimeMillis());
                                    jSONObject.put(str2, jSONObject2.toString());
                                } catch (Throwable th2) {
                                    th = th2;
                                    com.bytedance.sdk.component.tl.xt.cw.cw.cw(th.getMessage(), this.xt);
                                }
                            }
                            com.bytedance.sdk.component.tl.xt.r.j.j jVar = new com.bytedance.sdk.component.tl.xt.r.j.j(string, jSONObject);
                            jVar.j(cw());
                            jVar.xt(xt());
                            com.bytedance.sdk.component.tl.xt.cw.j.j(jSONObject, jVar, this.xt, i3);
                            arrayList.add(jVar);
                        } catch (Throwable th3) {
                            th = th3;
                            rVar = rVarR;
                            com.bytedance.sdk.component.tl.xt.cw.cw.cw(th.getMessage(), this.xt);
                            rVarR = rVar;
                            str4 = str2;
                        }
                        rVarR = rVar;
                        str4 = str2;
                    }
                }
            } finally {
                try {
                    cursorQuery.close();
                    if (!this.cw.isEmpty()) {
                        cw(this.cw);
                        this.cw.clear();
                    }
                    if (com.bytedance.sdk.component.tl.xt.cw.j.j(i2) && !z) {
                        j(arrayList, 5, 604800000L);
                    }
                } catch (Exception unused) {
                }
            }
        }
        com.bytedance.sdk.component.tl.xt.cw.cw.xt(j() + " query db actually size :" + arrayList.size(), this.xt);
        return arrayList;
    }

    public static String r(String str) {
        return "CREATE TABLE IF NOT EXISTS " + str + " (_id INTEGER PRIMARY KEY AUTOINCREMENT,id TEXT UNIQUE,value TEXT ,gen_time TEXT , retry INTEGER default 0 , encrypt INTEGER default 0)";
    }

    @Override // com.bytedance.sdk.component.tl.xt.j.j.xt.cw
    public List<com.bytedance.sdk.component.tl.j.xt> j(String str, int i, boolean z) {
        com.bytedance.sdk.component.tl.xt.r.xt.j jVar = this.up;
        if (jVar == null) {
            return new ArrayList();
        }
        return j(jVar.xt(), str, i, z);
    }

    private void j(int i, long j) {
        long jCurrentTimeMillis = System.currentTimeMillis() - j;
        Context context = getContext();
        String strJ = j();
        StringBuilder sb = new StringBuilder();
        sb.append(jCurrentTimeMillis);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(i);
        com.bytedance.sdk.component.tl.xt.j.j.xt.delete(context, strJ, "gen_time <? OR retry >?", new String[]{sb.toString(), sb2.toString()}, this.xt);
    }

    public void j(List<com.bytedance.sdk.component.tl.j.xt> list, int i, long j) {
        if (list == null || list.size() == 0) {
            return;
        }
        try {
            r(list);
            j(i, j);
        } catch (Exception unused) {
        }
    }

    private static String j(String str, List<?> list, int i, boolean z) {
        int i2;
        String str2 = z ? IBaseDbHelper.CONDITION_IN : " NOT IN ";
        String str3 = z ? " OR " : " AND ";
        int iMin = Math.min(i, 1000);
        int size = list.size();
        if (size % iMin == 0) {
            i2 = size / iMin;
        } else {
            i2 = (size / iMin) + 1;
        }
        StringBuilder sb = new StringBuilder();
        for (int i3 = 0; i3 < i2; i3++) {
            int i4 = i3 * iMin;
            String strJ = j(TextUtils.join("','", list.subList(i4, Math.min(i4 + iMin, size))), "");
            if (i3 != 0) {
                sb.append(str3);
            }
            sb.append(str);
            sb.append(str2);
            sb.append("('");
            sb.append(strJ);
            sb.append("')");
        }
        return j(sb.toString(), str + str2 + "('')");
    }

    private static String j(String str, String str2) {
        return !TextUtils.isEmpty(str) ? str : str2;
    }
}
