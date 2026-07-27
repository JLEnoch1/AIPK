package com.bykv.vk.openvk.component.video.j.xt.xt;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import android.text.TextUtils;
import android.util.SparseArray;
import com.bytedance.sdk.component.oq.oq;
import java.util.Collection;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public class cw {
    private static volatile cw xt;
    private final r cw;
    private final SparseArray<Map<String, j>> j;
    private final Executor r;
    private volatile SQLiteStatement up;

    private cw(Context context) {
        SparseArray<Map<String, j>> sparseArray = new SparseArray<>(2);
        this.j = sparseArray;
        this.r = new com.bytedance.sdk.component.oq.r.r(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new oq(5, "video_proxy_db"));
        this.cw = new r(context.getApplicationContext());
        sparseArray.put(0, new ConcurrentHashMap());
        sparseArray.put(1, new ConcurrentHashMap());
    }

    public void delete(final String str, final int i) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Map<String, j> map = this.j.get(i);
        if (map != null) {
            map.remove(str);
        }
        this.r.execute(new Runnable() { // from class: com.bykv.vk.openvk.component.video.j.xt.xt.cw.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    cw.this.cw.getWritableDatabase().delete("video_http_header_t", "key=? AND flag=?", new String[]{str, String.valueOf(i)});
                } catch (Throwable unused) {
                }
            }
        });
    }

    public void insert(final j jVar) {
        if (jVar != null) {
            Map<String, j> map = this.j.get(jVar.r);
            if (map != null) {
                map.put(jVar.j, jVar);
            }
            this.r.execute(new Runnable() { // from class: com.bykv.vk.openvk.component.video.j.xt.xt.cw.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (cw.this.up == null) {
                            cw cwVar = cw.this;
                            cwVar.up = cwVar.cw.getWritableDatabase().compileStatement("INSERT INTO video_http_header_t (key,mime,contentLength,flag,extra) VALUES(?,?,?,?,?)");
                        } else {
                            cw.this.up.clearBindings();
                        }
                        cw.this.up.bindString(1, jVar.j);
                        cw.this.up.bindString(2, jVar.xt);
                        cw.this.up.bindLong(3, jVar.cw);
                        cw.this.up.bindLong(4, jVar.r);
                        cw.this.up.bindString(5, jVar.up);
                        cw.this.up.executeInsert();
                    } catch (Throwable unused) {
                    }
                }
            });
        }
    }

    public j query(String str, int i) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        Map<String, j> map = this.j.get(i);
        j jVar = map == null ? null : map.get(str);
        if (jVar != null) {
            return jVar;
        }
        try {
            Cursor cursorQuery = this.cw.getReadableDatabase().query("video_http_header_t", null, "key=? AND flag=?", new String[]{str, String.valueOf(i)}, null, null, null, "1");
            if (cursorQuery != null) {
                if (cursorQuery.getCount() > 0 && cursorQuery.moveToNext()) {
                    jVar = new j(cursorQuery.getString(cursorQuery.getColumnIndex("key")), cursorQuery.getString(cursorQuery.getColumnIndex("mime")), cursorQuery.getInt(cursorQuery.getColumnIndex("contentLength")), i, cursorQuery.getString(cursorQuery.getColumnIndex("extra")));
                }
                cursorQuery.close();
            }
            if (jVar != null && map != null) {
                map.put(str, jVar);
            }
            return jVar;
        } catch (Throwable unused) {
            return null;
        }
    }

    private String xt(int i) {
        if (i <= 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder(i << 1);
        sb.append("?");
        for (int i2 = 1; i2 < i; i2++) {
            sb.append(",?");
        }
        return sb.toString();
    }

    public static cw j(Context context) {
        if (xt == null) {
            synchronized (cw.class) {
                if (xt == null) {
                    xt = new cw(context);
                }
            }
        }
        return xt;
    }

    public void j(Collection<String> collection, int i) {
        if (collection == null || collection.isEmpty()) {
            return;
        }
        int size = collection.size() + 1;
        String[] strArr = new String[size];
        Map<String, j> map = this.j.get(i);
        int i2 = -1;
        for (String str : collection) {
            if (map != null) {
                map.remove(str);
            }
            i2++;
            strArr[i2] = str;
        }
        strArr[i2 + 1] = String.valueOf(i);
        try {
            this.cw.getWritableDatabase().delete("video_http_header_t", "key IN(" + xt(size) + ") AND flag=?", strArr);
        } catch (Throwable unused) {
        }
    }

    public void j(final int i) {
        Map<String, j> map = this.j.get(i);
        if (map != null) {
            map.clear();
        }
        this.r.execute(new Runnable() { // from class: com.bykv.vk.openvk.component.video.j.xt.xt.cw.3
            @Override // java.lang.Runnable
            public void run() {
                try {
                    cw.this.cw.getWritableDatabase().delete("video_http_header_t", "flag=?", new String[]{String.valueOf(i)});
                } catch (Throwable unused) {
                }
            }
        });
    }
}
