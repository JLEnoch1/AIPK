package com.bytedance.sdk.openadsdk.core.nativeexpress.j;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import android.util.LruCache;
import com.bytedance.sdk.openadsdk.core.v;
import com.netease.nimlib.sdk.msg.attachment.FileAttachment;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public class cw {
    public static int j = 20;
    private static volatile cw xt;
    private volatile ConcurrentHashMap<String, com.bytedance.sdk.component.adexpress.j.cw.cw> up;
    private final Object cw = new Object();
    private final LruCache<String, j> r = new LruCache<String, j>(j) { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.j.cw.1
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.util.LruCache
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public int sizeOf(String str, j jVar) {
            return 1;
        }
    };
    private AtomicBoolean m = new AtomicBoolean(false);

    private cw() {
    }

    private void cw(String str) {
        if (!TextUtils.isEmpty(str) && this.r.size() > 0) {
            synchronized (this.cw) {
                this.r.remove(str);
            }
        }
    }

    public static cw j() {
        if (xt == null) {
            synchronized (cw.class) {
                if (xt == null) {
                    xt = new cw();
                }
            }
        }
        return xt;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00dd A[DONT_GENERATE] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    List<j> xt() {
        boolean z = this.m.get();
        this.m.set(true);
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = com.bytedance.sdk.openadsdk.core.multipro.j.j.query(v.getContext(), "ugen_template", null, null, null, null, null, null);
        if (cursorQuery != null) {
            try {
                if (cursorQuery.moveToFirst()) {
                    do {
                        int columnIndex = cursorQuery.getColumnIndex("id");
                        int columnIndex2 = cursorQuery.getColumnIndex(FileAttachment.KEY_MD5);
                        int columnIndex3 = cursorQuery.getColumnIndex("url");
                        int columnIndex4 = cursorQuery.getColumnIndex("data");
                        int columnIndex5 = cursorQuery.getColumnIndex("update_time");
                        if (columnIndex != -1 && columnIndex2 != -1 && columnIndex3 != -1 && columnIndex5 != -1 && columnIndex4 != -1) {
                            int columnIndex6 = cursorQuery.getColumnIndex("rit");
                            String string = columnIndex6 != -1 ? cursorQuery.getString(columnIndex6) : null;
                            String string2 = cursorQuery.getString(columnIndex);
                            String string3 = cursorQuery.getString(columnIndex2);
                            String string4 = cursorQuery.getString(columnIndex3);
                            j jVarJ = new j().j(string2).xt(string3).cw(string4).r(cursorQuery.getString(columnIndex4)).up(string).j(Long.valueOf(cursorQuery.getLong(columnIndex5)));
                            arrayList.add(jVarJ);
                            synchronized (this.cw) {
                                this.r.put(string2, jVarJ);
                            }
                            if (!z) {
                                if (this.up == null) {
                                    this.up = new ConcurrentHashMap<>();
                                }
                                if (string2 != null && !this.up.contains(string2)) {
                                    this.up.put(string2, new com.bytedance.sdk.component.adexpress.j.cw.cw(string, string2, string3));
                                }
                            }
                        }
                    } while (cursorQuery.moveToNext());
                }
            } finally {
                try {
                } finally {
                }
            }
            if (cursorQuery != null) {
            }
        } else if (cursorQuery != null) {
        }
        return arrayList;
    }

    public static String cw() {
        return new StringBuilder("CREATE TABLE IF NOT EXISTS ugen_template (_id INTEGER PRIMARY KEY AUTOINCREMENT,id TEXT UNIQUE,md5 TEXT ,url TEXT , data TEXT , rit TEXT , update_time TEXT)").toString();
    }

    j j(String str, String str2) {
        j jVar;
        j jVarJ;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        synchronized (this.cw) {
            jVar = this.r.get(str);
        }
        if (jVar != null) {
            if (TextUtils.equals(str2, jVar.xt())) {
                return jVar;
            }
            cw(str2);
            return null;
        }
        Cursor cursorQuery = com.bytedance.sdk.openadsdk.core.multipro.j.j.query(v.getContext(), "ugen_template", null, "id=? AND md5=?", new String[]{str, str2}, null, null, null);
        if (cursorQuery == null) {
            return null;
        }
        try {
            if (cursorQuery.moveToFirst()) {
                do {
                    int columnIndex = cursorQuery.getColumnIndex("id");
                    int columnIndex2 = cursorQuery.getColumnIndex(FileAttachment.KEY_MD5);
                    int columnIndex3 = cursorQuery.getColumnIndex("url");
                    int columnIndex4 = cursorQuery.getColumnIndex("data");
                    int columnIndex5 = cursorQuery.getColumnIndex("update_time");
                    if (columnIndex != -1 && columnIndex2 != -1 && columnIndex3 != -1 && columnIndex5 != -1 && columnIndex4 != -1) {
                        int columnIndex6 = cursorQuery.getColumnIndex("rit");
                        String string = cursorQuery.getString(columnIndex);
                        String string2 = cursorQuery.getString(columnIndex2);
                        jVarJ = new j().j(string).xt(string2).r(cursorQuery.getString(columnIndex4)).cw(cursorQuery.getString(columnIndex3)).up(columnIndex6 != -1 ? cursorQuery.getString(columnIndex6) : null).j(Long.valueOf(cursorQuery.getLong(columnIndex5)));
                        synchronized (this.cw) {
                            this.r.put(string, jVarJ);
                        }
                    }
                    return null;
                } while (cursorQuery.moveToNext());
                return jVarJ;
            }
        } finally {
            try {
            } finally {
            }
        }
        return null;
    }

    void xt(String str) {
        com.bytedance.sdk.component.adexpress.j.cw.cw cwVar;
        try {
            if (this.up == null || this.up.isEmpty() || (cwVar = this.up.get(str)) == null) {
                return;
            }
            String strJ = cwVar.j();
            if (!TextUtils.isEmpty(strJ)) {
                com.bytedance.sdk.openadsdk.core.cw.xt.j().delete(strJ, str, true);
            }
            this.up.remove(str);
        } catch (Throwable unused) {
        }
    }

    void j(j jVar, boolean z) {
        if (jVar == null || TextUtils.isEmpty(jVar.j())) {
            return;
        }
        Cursor cursorQuery = com.bytedance.sdk.openadsdk.core.multipro.j.j.query(v.getContext(), "ugen_template", null, "id=?", new String[]{jVar.j()}, null, null, null);
        boolean z2 = cursorQuery != null && cursorQuery.getCount() > 0;
        if (z2) {
            try {
                string = cursorQuery.moveToFirst() ? cursorQuery.getString(cursorQuery.getColumnIndex("rit")) : null;
                cursorQuery.close();
            } catch (Throwable unused) {
            }
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", jVar.j());
        contentValues.put(FileAttachment.KEY_MD5, jVar.xt());
        contentValues.put("url", jVar.cw());
        contentValues.put("data", jVar.up());
        contentValues.put("rit", jVar.m());
        contentValues.put("update_time", jVar.r());
        if (z2) {
            com.bytedance.sdk.openadsdk.core.multipro.j.j.update(v.getContext(), "ugen_template", contentValues, "id=?", new String[]{jVar.j()});
        } else {
            com.bytedance.sdk.openadsdk.core.multipro.j.j.insert(v.getContext(), "ugen_template", contentValues);
        }
        synchronized (this.cw) {
            this.r.put(jVar.j(), jVar);
        }
        if (z) {
            return;
        }
        try {
            if (this.up == null) {
                this.up = new ConcurrentHashMap<>();
            }
            com.bytedance.sdk.component.adexpress.j.cw.cw cwVar = new com.bytedance.sdk.component.adexpress.j.cw.cw(jVar.m(), jVar.j(), jVar.xt());
            this.up.put(jVar.j(), cwVar);
            if (string != null) {
                com.bytedance.sdk.openadsdk.core.cw.xt.j().delete(string, cwVar.xt(), true);
            }
            com.bytedance.sdk.openadsdk.core.cw.xt.j().update(jVar.m(), cwVar, true);
        } catch (Throwable unused2) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x00cb A[DONT_GENERATE] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    Set<j> j(String str) {
        j jVar;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        HashSet hashSet = new HashSet();
        Cursor cursorQuery = com.bytedance.sdk.openadsdk.core.multipro.j.j.query(v.getContext(), "ugen_template", null, "rit=?", new String[]{str}, null, null, null);
        if (cursorQuery != null) {
            try {
                if (cursorQuery.moveToFirst()) {
                    do {
                        int columnIndex = cursorQuery.getColumnIndex("id");
                        if (columnIndex != -1) {
                            String string = cursorQuery.getString(columnIndex);
                            if (!TextUtils.isEmpty(string)) {
                                synchronized (this.cw) {
                                    jVar = this.r.get(string);
                                }
                                if (jVar != null) {
                                    hashSet.add(jVar);
                                } else {
                                    j jVar2 = new j();
                                    int columnIndex2 = cursorQuery.getColumnIndex("data");
                                    if (columnIndex2 != -1) {
                                        String string2 = cursorQuery.getString(columnIndex2);
                                        if (!TextUtils.isEmpty(string2)) {
                                            jVar2.r(string2);
                                            jVar2.j(string);
                                            jVar2.up(str);
                                            int columnIndex3 = cursorQuery.getColumnIndex(FileAttachment.KEY_MD5);
                                            int columnIndex4 = cursorQuery.getColumnIndex("url");
                                            int columnIndex5 = cursorQuery.getColumnIndex("update_time");
                                            if (columnIndex3 != -1) {
                                                jVar2.xt(cursorQuery.getString(columnIndex3));
                                            }
                                            if (columnIndex4 != -1) {
                                                jVar2.cw(cursorQuery.getString(columnIndex4));
                                            }
                                            if (columnIndex5 != -1) {
                                                jVar2.j(Long.valueOf(cursorQuery.getLong(columnIndex5)));
                                            }
                                            hashSet.add(jVar2);
                                            synchronized (this.cw) {
                                                this.r.put(string, jVar2);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } while (cursorQuery.moveToNext());
                }
            } finally {
                try {
                } finally {
                }
            }
            if (cursorQuery != null) {
            }
        } else if (cursorQuery != null) {
        }
        return hashSet;
    }

    void j(Set<String> set) {
        if (set == null || set.isEmpty()) {
            return;
        }
        String[] strArr = (String[]) set.toArray(new String[set.size()]);
        if (strArr.length > 0) {
            for (int i = 0; i < strArr.length; i++) {
                cw(strArr[i]);
                com.bytedance.sdk.openadsdk.core.multipro.j.j.delete(v.getContext(), "ugen_template", "id=?", new String[]{strArr[i]});
                xt(strArr[i]);
            }
        }
    }
}
