package com.bytedance.sdk.openadsdk.core.up.r;

import android.content.ContentValues;
import android.database.Cursor;
import com.bytedance.sdk.openadsdk.core.up.r.up;
import com.bytedance.sdk.openadsdk.core.v;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class xt implements j {

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.up.r.xt$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] j;

        static {
            int[] iArr = new int[up.j.xt.values().length];
            j = iArr;
            try {
                iArr[up.j.xt.TimeLast.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                j[up.j.xt.CustomPriority.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.up.r.j
    public void j(String str, up.xt xtVar, boolean z, long j, up.j jVar) {
        if (jVar.cw() <= 0) {
            return;
        }
        Cursor cursorQuery = com.bytedance.sdk.openadsdk.core.multipro.j.j.query(v.getContext(), "meta_cache", null, "rit =?", new String[]{str}, null, null, "create_time ASC");
        if (cursorQuery != null) {
            if (jVar.cw() > 0 && cursorQuery.getCount() >= jVar.cw()) {
                cursorQuery.moveToFirst();
                com.bytedance.sdk.openadsdk.core.multipro.j.j.delete(v.getContext(), "meta_cache", "rit=? AND uuid=?", new String[]{str, cursorQuery.getString(cursorQuery.getColumnIndex("uuid"))});
            }
            cursorQuery.close();
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("rit", str);
        contentValues.put("uuid", xtVar.up);
        contentValues.put("create_time", Long.valueOf(xtVar.j));
        contentValues.put("meta_data", xtVar.cw);
        contentValues.put("save_version", Integer.valueOf(xtVar.r));
        contentValues.put("expire_time", Long.valueOf(xtVar.xt));
        contentValues.put("slot_type", jVar.j());
        contentValues.put("is_using", Integer.valueOf(z ? 1 : 0));
        contentValues.put(RemoteMessageConst.Notification.PRIORITY, Long.valueOf(j));
        com.bytedance.sdk.openadsdk.core.multipro.j.j.insert(v.getContext(), "meta_cache", contentValues);
    }

    @Override // com.bytedance.sdk.openadsdk.core.up.r.j
    public void xt(String str) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("is_using", (Integer) 0);
        com.bytedance.sdk.openadsdk.core.multipro.j.j.update(v.getContext(), "meta_cache", contentValues, "rit =?", new String[]{str});
    }

    @Override // com.bytedance.sdk.openadsdk.core.up.r.j
    public up.xt j(String str, up.j jVar, long j) {
        Cursor cursorJ = j(jVar, str);
        if (cursorJ == null) {
            return null;
        }
        while (cursorJ.moveToNext()) {
            try {
                String string = cursorJ.getString(cursorJ.getColumnIndex("meta_data"));
                long j2 = cursorJ.getLong(cursorJ.getColumnIndex("create_time"));
                long j3 = cursorJ.getLong(cursorJ.getColumnIndex("expire_time"));
                if (j <= 0 || j2 >= j) {
                    return new up.xt(string, j2, j3, cursorJ.getString(cursorJ.getColumnIndex("uuid")));
                }
            } finally {
                cursorJ.close();
            }
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.core.up.r.j
    public up.xt j(String str, up.j jVar, long j, List<String> list) {
        Cursor cursorJ = j(jVar, str);
        if (cursorJ == null) {
            return null;
        }
        while (cursorJ.moveToNext()) {
            try {
                String string = cursorJ.getString(cursorJ.getColumnIndex("uuid"));
                if (string == null || list == null || !list.contains(string)) {
                    return new up.xt(cursorJ.getString(cursorJ.getColumnIndex("meta_data")), cursorJ.getLong(cursorJ.getColumnIndex("create_time")), cursorJ.getLong(cursorJ.getColumnIndex("expire_time")), string);
                }
            } finally {
                cursorJ.close();
            }
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.core.up.r.j
    public void j(String str) {
        com.bytedance.sdk.openadsdk.core.multipro.j.j.delete(v.getContext(), "meta_cache", "rit =?", new String[]{str});
    }

    @Override // com.bytedance.sdk.openadsdk.core.up.r.j
    public void j(up.j jVar) {
        com.bytedance.sdk.openadsdk.core.multipro.j.j.delete(v.getContext(), "meta_cache", "slot_type =?", new String[]{jVar.j()});
    }

    @Override // com.bytedance.sdk.openadsdk.core.up.r.j
    public void j(String str, up.j jVar) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jVar.xt()) {
            com.bytedance.sdk.openadsdk.core.multipro.j.j.delete(v.getContext(), "meta_cache", "rit =? AND (save_version!=? OR expire_time <?)", new String[]{str, "7012", String.valueOf(jCurrentTimeMillis)});
        } else {
            com.bytedance.sdk.openadsdk.core.multipro.j.j.delete(v.getContext(), "meta_cache", "rit =? AND expire_time <?", new String[]{str, String.valueOf(jCurrentTimeMillis)});
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.up.r.j
    public void j(String str, String str2) {
        com.bytedance.sdk.openadsdk.core.multipro.j.j.delete(v.getContext(), "meta_cache", "rit =? AND uuid =?", new String[]{str, str2});
    }

    @Override // com.bytedance.sdk.openadsdk.core.up.r.j
    public void j(String str, String str2, boolean z) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("is_using", Boolean.valueOf(z));
        com.bytedance.sdk.openadsdk.core.multipro.j.j.update(v.getContext(), "meta_cache", contentValues, "rit =? AND uuid =?", new String[]{str, str2});
    }

    private Cursor j(up.j jVar, String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i = AnonymousClass1.j[jVar.r().ordinal()];
        return i != 1 ? i != 2 ? jVar.xt() ? com.bytedance.sdk.openadsdk.core.multipro.j.j.query(v.getContext(), "meta_cache", null, "expire_time >? AND rit =? AND save_version =? AND is_using = 0", new String[]{String.valueOf(jCurrentTimeMillis), str, "7012"}, null, null, null) : com.bytedance.sdk.openadsdk.core.multipro.j.j.query(v.getContext(), "meta_cache", null, "expire_time >? AND rit =? AND is_using = 0", new String[]{String.valueOf(jCurrentTimeMillis), str}, null, null, null) : jVar.xt() ? com.bytedance.sdk.openadsdk.core.multipro.j.j.query(v.getContext(), "meta_cache", null, "expire_time >? AND rit =? AND save_version =? AND is_using = 0", new String[]{String.valueOf(jCurrentTimeMillis), str, "7012"}, null, null, "priority DESC") : com.bytedance.sdk.openadsdk.core.multipro.j.j.query(v.getContext(), "meta_cache", null, "expire_time >? AND rit =? AND is_using = 0", new String[]{String.valueOf(jCurrentTimeMillis), str}, null, null, "priority DESC") : jVar.xt() ? com.bytedance.sdk.openadsdk.core.multipro.j.j.query(v.getContext(), "meta_cache", null, "expire_time >? AND rit =? AND save_version =? AND is_using = 0", new String[]{String.valueOf(jCurrentTimeMillis), str, "7012"}, null, null, "create_time DESC") : com.bytedance.sdk.openadsdk.core.multipro.j.j.query(v.getContext(), "meta_cache", null, "expire_time >? AND rit =? AND is_using = 0", new String[]{String.valueOf(jCurrentTimeMillis), str}, null, null, "create_time DESC");
    }
}
