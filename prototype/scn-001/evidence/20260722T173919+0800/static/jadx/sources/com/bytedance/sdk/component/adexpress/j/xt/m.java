package com.bytedance.sdk.component.adexpress.j.xt;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import android.util.LruCache;
import com.netease.nimlib.sdk.msg.attachment.FileAttachment;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public class m {
    public static int j = 2000;
    private static volatile m xt;
    private volatile ConcurrentHashMap<String, com.bytedance.sdk.component.adexpress.j.cw.cw> up;
    private final Object r = new Object();
    private AtomicBoolean m = new AtomicBoolean(false);
    private LruCache<String, com.bytedance.sdk.component.adexpress.j.cw.xt> ae = new LruCache<String, com.bytedance.sdk.component.adexpress.j.cw.xt>(j) { // from class: com.bytedance.sdk.component.adexpress.j.xt.m.1
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.util.LruCache
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public int sizeOf(String str, com.bytedance.sdk.component.adexpress.j.cw.xt xtVar) {
            return 1;
        }
    };
    private Set<String> cw = Collections.synchronizedSet(new HashSet());

    private m() {
    }

    public static m j() {
        if (xt == null) {
            synchronized (m.class) {
                if (xt == null) {
                    xt = new m();
                }
            }
        }
        return xt;
    }

    private void r(String str) {
        LruCache<String, com.bytedance.sdk.component.adexpress.j.cw.xt> lruCache;
        if (TextUtils.isEmpty(str) || (lruCache = this.ae) == null || lruCache.size() <= 0) {
            return;
        }
        synchronized (this.r) {
            this.ae.remove(str);
        }
    }

    void cw(String str) {
        com.bytedance.sdk.component.adexpress.j.cw.cw cwVar;
        try {
            if (this.up == null || this.up.isEmpty() || (cwVar = this.up.get(str)) == null) {
                return;
            }
            String strJ = cwVar.j();
            if (!TextUtils.isEmpty(strJ) && com.bytedance.sdk.component.adexpress.j.j.j.j().m() != null) {
                com.bytedance.sdk.component.adexpress.j.j.j.j().m().delete(strJ, str);
            }
            this.up.remove(str);
        } catch (Throwable unused) {
        }
    }

    Set<com.bytedance.sdk.component.adexpress.j.cw.xt> xt(String str) {
        com.bytedance.sdk.component.adexpress.j.cw.xt xtVar;
        if (TextUtils.isEmpty(str) || com.bytedance.sdk.component.adexpress.j.j.j.j().xt() == null) {
            return null;
        }
        HashSet hashSet = new HashSet();
        Cursor cursorQuery = com.bytedance.sdk.component.adexpress.j.j.j.j().xt().query("template_diff_new", null, "rit=?", new String[]{str}, null, null, null);
        if (cursorQuery != null) {
            try {
                if (cursorQuery.moveToFirst()) {
                    do {
                        String string = cursorQuery.getString(cursorQuery.getColumnIndex("id"));
                        if (!TextUtils.isEmpty(string)) {
                            synchronized (this.r) {
                                xtVar = this.ae.get(string);
                            }
                            if (xtVar != null) {
                                hashSet.add(xtVar);
                            } else {
                                String string2 = cursorQuery.getString(cursorQuery.getColumnIndex(FileAttachment.KEY_MD5));
                                String string3 = cursorQuery.getString(cursorQuery.getColumnIndex("url"));
                                String string4 = cursorQuery.getString(cursorQuery.getColumnIndex("data"));
                                com.bytedance.sdk.component.adexpress.j.cw.xt xtVarJ = new com.bytedance.sdk.component.adexpress.j.cw.xt().j(str).xt(string).cw(string2).r(string3).up(string4).m(cursorQuery.getString(cursorQuery.getColumnIndex("version"))).j(Long.valueOf(cursorQuery.getLong(cursorQuery.getColumnIndex("update_time"))));
                                hashSet.add(xtVarJ);
                                synchronized (this.r) {
                                    this.ae.put(string, xtVarJ);
                                }
                                this.cw.add(string);
                            }
                        }
                    } while (cursorQuery.moveToNext());
                }
            } catch (Exception unused) {
            } catch (Throwable th) {
                cursorQuery.close();
                throw th;
            }
            cursorQuery.close();
        }
        return hashSet;
    }

    public static String cw() {
        return new StringBuilder("CREATE TABLE IF NOT EXISTS template_diff_new (_id INTEGER PRIMARY KEY AUTOINCREMENT,rit TEXT ,id TEXT UNIQUE,md5 TEXT ,url TEXT , data TEXT , version TEXT , update_time TEXT)").toString();
    }

    com.bytedance.sdk.component.adexpress.j.cw.xt j(String str) {
        com.bytedance.sdk.component.adexpress.j.cw.xt xtVar;
        com.bytedance.sdk.component.adexpress.j.cw.xt xtVarJ;
        if (TextUtils.isEmpty(str) || com.bytedance.sdk.component.adexpress.j.j.j.j().xt() == null) {
            return null;
        }
        synchronized (this.r) {
            xtVar = this.ae.get(String.valueOf(str));
        }
        if (xtVar != null) {
            return xtVar;
        }
        Cursor cursorQuery = com.bytedance.sdk.component.adexpress.j.j.j.j().xt().query("template_diff_new", null, "id=?", new String[]{str}, null, null, null);
        if (cursorQuery != null) {
            try {
                if (cursorQuery.moveToFirst()) {
                    do {
                        String string = cursorQuery.getString(cursorQuery.getColumnIndex("rit"));
                        String string2 = cursorQuery.getString(cursorQuery.getColumnIndex("id"));
                        String string3 = cursorQuery.getString(cursorQuery.getColumnIndex(FileAttachment.KEY_MD5));
                        String string4 = cursorQuery.getString(cursorQuery.getColumnIndex("url"));
                        String string5 = cursorQuery.getString(cursorQuery.getColumnIndex("data"));
                        xtVarJ = new com.bytedance.sdk.component.adexpress.j.cw.xt().j(string).xt(string2).cw(string3).r(string4).up(string5).m(cursorQuery.getString(cursorQuery.getColumnIndex("version"))).j(Long.valueOf(cursorQuery.getLong(cursorQuery.getColumnIndex("update_time"))));
                        synchronized (this.r) {
                            this.ae.put(string2, xtVarJ);
                        }
                        this.cw.add(string2);
                    } while (cursorQuery.moveToNext());
                    return xtVarJ;
                }
            } finally {
                try {
                } finally {
                }
            }
        }
        return null;
    }

    List<com.bytedance.sdk.component.adexpress.j.cw.xt> xt() {
        if (com.bytedance.sdk.component.adexpress.j.j.j.j().xt() == null) {
            return null;
        }
        boolean z = this.m.get();
        this.m.set(true);
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = com.bytedance.sdk.component.adexpress.j.j.j.j().xt().query("template_diff_new", null, null, null, null, null, null);
        if (cursorQuery != null) {
            while (cursorQuery.moveToNext()) {
                try {
                    String string = cursorQuery.getString(cursorQuery.getColumnIndex("rit"));
                    String string2 = cursorQuery.getString(cursorQuery.getColumnIndex("id"));
                    String string3 = cursorQuery.getString(cursorQuery.getColumnIndex(FileAttachment.KEY_MD5));
                    String string4 = cursorQuery.getString(cursorQuery.getColumnIndex("url"));
                    String string5 = cursorQuery.getString(cursorQuery.getColumnIndex("data"));
                    String string6 = cursorQuery.getString(cursorQuery.getColumnIndex("version"));
                    arrayList.add(new com.bytedance.sdk.component.adexpress.j.cw.xt().j(string).xt(string2).cw(string3).r(string4).up(string5).m(string6).j(Long.valueOf(cursorQuery.getLong(cursorQuery.getColumnIndex("update_time")))));
                    synchronized (this.r) {
                        this.ae.put(string2, (com.bytedance.sdk.component.adexpress.j.cw.xt) arrayList.get(arrayList.size() - 1));
                    }
                    this.cw.add(string2);
                    if (!z && com.bytedance.sdk.component.adexpress.j.j.j.j().m() != null) {
                        if (this.up == null) {
                            this.up = new ConcurrentHashMap<>();
                        }
                        if (string2 != null && !this.up.contains(string2)) {
                            this.up.put(string2, new com.bytedance.sdk.component.adexpress.j.cw.cw(string, string2, string3));
                        }
                    }
                } finally {
                    try {
                    } finally {
                    }
                }
            }
        }
        return arrayList;
    }

    void j(com.bytedance.sdk.component.adexpress.j.cw.xt xtVar, boolean z) {
        if (xtVar == null || com.bytedance.sdk.component.adexpress.j.j.j.j().xt() == null || TextUtils.isEmpty(xtVar.xt())) {
            return;
        }
        Cursor cursorQuery = com.bytedance.sdk.component.adexpress.j.j.j.j().xt().query("template_diff_new", null, "id=?", new String[]{xtVar.xt()}, null, null, null);
        boolean z2 = cursorQuery != null && cursorQuery.getCount() > 0;
        if (cursorQuery != null) {
            try {
                string = cursorQuery.moveToFirst() ? cursorQuery.getString(cursorQuery.getColumnIndex("rit")) : null;
                cursorQuery.close();
            } catch (Throwable unused) {
            }
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("rit", xtVar.j());
        contentValues.put("id", xtVar.xt());
        contentValues.put(FileAttachment.KEY_MD5, xtVar.cw());
        contentValues.put("url", xtVar.r());
        contentValues.put("data", xtVar.up());
        contentValues.put("version", xtVar.m());
        contentValues.put("update_time", xtVar.ae());
        if (z2) {
            com.bytedance.sdk.component.adexpress.j.j.j.j().xt().update("template_diff_new", contentValues, "id=?", new String[]{xtVar.xt()});
        } else {
            com.bytedance.sdk.component.adexpress.j.j.j.j().xt().insert("template_diff_new", contentValues);
        }
        synchronized (this.r) {
            this.ae.put(xtVar.xt(), xtVar);
        }
        this.cw.add(xtVar.xt());
        if (z) {
            return;
        }
        try {
            if (com.bytedance.sdk.component.adexpress.j.j.j.j().m() == null) {
                return;
            }
            if (this.up == null) {
                this.up = new ConcurrentHashMap<>();
            }
            com.bytedance.sdk.component.adexpress.j.cw.cw cwVar = new com.bytedance.sdk.component.adexpress.j.cw.cw(xtVar.j(), xtVar.xt(), xtVar.cw());
            this.up.put(xtVar.xt(), cwVar);
            if (string != null) {
                com.bytedance.sdk.component.adexpress.j.j.j.j().m().delete(string, cwVar.xt());
            }
            com.bytedance.sdk.component.adexpress.j.j.j.j().m().update(xtVar.j(), cwVar);
        } catch (Throwable unused2) {
        }
    }

    void j(Set<String> set) {
        if (set == null || set.isEmpty() || com.bytedance.sdk.component.adexpress.j.j.j.j().xt() == null) {
            return;
        }
        String[] strArr = (String[]) set.toArray(new String[set.size()]);
        if (strArr.length > 0) {
            for (int i = 0; i < strArr.length; i++) {
                r(strArr[i]);
                com.bytedance.sdk.component.adexpress.j.j.j.j().xt().delete("template_diff_new", "id=?", new String[]{strArr[i]});
                cw(strArr[i]);
            }
        }
    }
}
