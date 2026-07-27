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
public class ae extends xt {
    protected List<String> cw;
    private com.bytedance.sdk.component.tl.xt.r.xt.j r;
    protected com.bytedance.sdk.component.tl.j.up xt;

    public ae(Context context, com.bytedance.sdk.component.tl.xt.r.xt.j jVar, com.bytedance.sdk.component.tl.j.up upVar) {
        super(context, upVar, jVar == null ? com.bytedance.sdk.component.tl.xt.r.xt.j.cw() : jVar);
        this.cw = new ArrayList();
        this.r = jVar;
        this.xt = upVar;
        if (jVar == null) {
            this.r = com.bytedance.sdk.component.tl.xt.r.xt.j.cw();
        }
    }

    public static String up(String str) {
        return "ALTER TABLE " + str + " ADD COLUMN encrypt INTEGER default 0";
    }

    public byte cw() {
        return (byte) 2;
    }

    protected void cw(List<String> list) {
        j();
        list.size();
        com.bytedance.sdk.component.tl.xt.j.j.xt.j(getContext(), "DELETE FROM " + j() + " WHERE " + j("id", (List<?>) list, 1000, true), this.xt);
        com.bytedance.sdk.component.tl.xt.cw.xt.j(com.bytedance.sdk.component.tl.xt.xt.xt.j.az(), list.size(), this.xt);
        j(list);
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
        return com.bytedance.sdk.component.tl.xt.cw.j.r(xtVar);
    }

    @Override // com.bytedance.sdk.component.tl.xt.j.j.xt.xt
    com.bytedance.sdk.component.tl.j.up r() {
        return this.xt;
    }

    public byte xt() {
        return (byte) 1;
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
        return this.xt.xt().r();
    }

    @Override // com.bytedance.sdk.component.tl.xt.j.j.xt.cw
    public List<com.bytedance.sdk.component.tl.j.xt> j(int i, String str, int i2, boolean z) {
        long j = com.bytedance.sdk.component.tl.xt.xt.j.j(i, getContext(), this.xt);
        if (j <= 0) {
            j = 1;
        } else if (j > 100) {
            j = 100;
        }
        ArrayList arrayList = new ArrayList();
        this.cw.clear();
        Cursor cursorQuery = com.bytedance.sdk.component.tl.xt.j.j.xt.query(getContext(), j(), new String[]{"id", "value", "encrypt"}, null, null, null, null, str + " DESC limit " + j, this.xt);
        if (cursorQuery != null) {
            while (true) {
                try {
                    if (cursorQuery.moveToNext()) {
                        try {
                            String string = cursorQuery.getString(cursorQuery.getColumnIndex("id"));
                            String string2 = cursorQuery.getString(cursorQuery.getColumnIndex("value"));
                            if (cursorQuery.getInt(cursorQuery.getColumnIndex("encrypt")) == 1) {
                                string2 = this.xt.r().j(string2);
                            }
                            if (TextUtils.isEmpty(string2)) {
                                this.cw.add(string);
                            } else {
                                if (arrayList.size() > 100) {
                                    break;
                                }
                                com.bytedance.sdk.component.tl.xt.r.j.j jVar = new com.bytedance.sdk.component.tl.xt.r.j.j(string, new JSONObject(string2));
                                jVar.xt(cw());
                                jVar.j(xt());
                                arrayList.add(jVar);
                            }
                        } catch (Throwable unused) {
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
                    } catch (Exception unused2) {
                    }
                }
            }
        }
        return arrayList;
    }

    public static String r(String str) {
        return "CREATE TABLE IF NOT EXISTS " + str + " (_id INTEGER PRIMARY KEY AUTOINCREMENT,id TEXT UNIQUE,value TEXT ,gen_time TEXT , retry INTEGER default 0 , encrypt INTEGER default 0)";
    }

    @Override // com.bytedance.sdk.component.tl.xt.j.j.xt.cw
    public List<com.bytedance.sdk.component.tl.j.xt> j(String str, int i, boolean z) {
        com.bytedance.sdk.component.tl.xt.r.xt.j jVar = this.r;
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
