package com.bytedance.j.xt.xt.xt;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.bytedance.j.xt.tl.oq;
import com.netease.nimlib.sdk.msg.attachment.FileAttachment;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class xt extends j<com.bytedance.j.xt.xt.j.j> {
    public xt() {
        super("duplicatelog");
    }

    @Override // com.bytedance.j.xt.xt.xt.j
    public void insert(SQLiteDatabase sQLiteDatabase, com.bytedance.j.xt.xt.j.j jVar) {
        if (jVar == null || j(sQLiteDatabase, jVar.j)) {
            return;
        }
        super.insert(sQLiteDatabase, jVar);
        try {
            sQLiteDatabase.execSQL("delete from " + this.xt + " where _id in (select _id from " + this.xt + " order by insert_time desc limit 1000 offset 500)");
        } catch (Exception e) {
            oq.xt(e);
        }
    }

    public boolean j(SQLiteDatabase sQLiteDatabase, String str) {
        int count;
        Cursor cursorQuery;
        if (sQLiteDatabase != null && !TextUtils.isEmpty(str)) {
            try {
                cursorQuery = sQLiteDatabase.query(this.xt, null, "path=?", new String[]{str}, null, null, null);
                count = cursorQuery.getCount();
            } catch (Exception e) {
                e = e;
                count = 0;
            }
            try {
                cursorQuery.close();
            } catch (Exception e2) {
                e = e2;
                oq.xt(e);
            }
            if (count > 0) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bytedance.j.xt.xt.xt.j
    protected HashMap<String, String> j() {
        HashMap<String, String> map = new HashMap<>();
        map.put(FileAttachment.KEY_PATH, "TEXT");
        map.put("insert_time", "INTEGER");
        map.put("ext1", "TEXT");
        map.put("ext2", "TEXT");
        return map;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.j.xt.xt.xt.j
    public ContentValues j(com.bytedance.j.xt.xt.j.j jVar) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(FileAttachment.KEY_PATH, jVar.j);
        contentValues.put("insert_time", Long.valueOf(jVar.xt));
        return contentValues;
    }
}
