package com.bytedance.sdk.component.tl.xt.m;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class m implements up {
    private com.bytedance.sdk.component.tl.j.up j;
    private Context xt;

    public m(com.bytedance.sdk.component.tl.j.up upVar) {
        this.xt = upVar.getContext();
        this.j = upVar;
    }

    public static String cw() {
        return "ALTER TABLE trackurl ADD COLUMN extra TEXT";
    }

    public static String r() {
        return "ALTER TABLE trackurl ADD COLUMN encrypt INTEGER default 0";
    }

    public static String xt() {
        return new StringBuilder("CREATE TABLE IF NOT EXISTS trackurl (_id INTEGER PRIMARY KEY AUTOINCREMENT,id TEXT UNIQUE,url TEXT ,replaceholder INTEGER default 0,retry INTEGER default 0,extra TEXT ,encrypt INTEGER default 0)").toString();
    }

    @Override // com.bytedance.sdk.component.tl.xt.m.up
    public void delete(r rVar) {
        com.bytedance.sdk.component.tl.xt.j.j.xt.delete(this.xt, "trackurl", "id=?", new String[]{rVar.xt()}, this.j);
    }

    @Override // com.bytedance.sdk.component.tl.xt.m.up
    public void insert(r rVar) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", rVar.xt());
        contentValues.put("url", rVar.cw());
        contentValues.put("replaceholder", Integer.valueOf(rVar.r() ? 1 : 0));
        contentValues.put("retry", Integer.valueOf(rVar.up()));
        contentValues.put("extra", com.bytedance.sdk.component.utils.j.xt(rVar.j().toString()));
        contentValues.put("encrypt", (Integer) 1);
        com.bytedance.sdk.component.tl.xt.j.j.xt.insert(this.xt, "trackurl", contentValues, this.j);
    }

    @Override // com.bytedance.sdk.component.tl.xt.m.up
    public List<r> j() {
        JSONObject jSONObject;
        LinkedList linkedList = new LinkedList();
        Cursor cursorQuery = com.bytedance.sdk.component.tl.xt.j.j.xt.query(this.xt, "trackurl", null, null, null, null, null, null, this.j);
        if (cursorQuery != null) {
            while (cursorQuery.moveToNext()) {
                try {
                    try {
                        String string = cursorQuery.getString(cursorQuery.getColumnIndex("id"));
                        String string2 = cursorQuery.getString(cursorQuery.getColumnIndex("url"));
                        boolean z = cursorQuery.getInt(cursorQuery.getColumnIndex("replaceholder")) > 0;
                        int i = cursorQuery.getInt(cursorQuery.getColumnIndex("retry"));
                        String string3 = cursorQuery.getString(cursorQuery.getColumnIndex("extra"));
                        int i2 = cursorQuery.getInt(cursorQuery.getColumnIndex("encrypt"));
                        if (i2 > 0) {
                            string3 = com.bytedance.sdk.component.utils.j.cw(string3);
                        }
                        try {
                            jSONObject = new JSONObject(string3);
                        } catch (Exception unused) {
                            jSONObject = null;
                        }
                        linkedList.add(new r(string, string2, z, i, jSONObject, i2));
                    } finally {
                        cursorQuery.close();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
        return linkedList;
    }

    @Override // com.bytedance.sdk.component.tl.xt.m.up
    public void update(r rVar) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", rVar.xt());
        contentValues.put("url", rVar.cw());
        contentValues.put("replaceholder", Integer.valueOf(rVar.r() ? 1 : 0));
        contentValues.put("retry", Integer.valueOf(rVar.up()));
        contentValues.put("extra", com.bytedance.sdk.component.utils.j.xt(rVar.j().toString()));
        contentValues.put("encrypt", (Integer) 1);
        com.bytedance.sdk.component.tl.xt.j.j.xt.update(this.xt, "trackurl", contentValues, "id=?", new String[]{rVar.xt()}, this.j);
    }
}
