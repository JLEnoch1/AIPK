package com.xiaomi.push;

import android.content.Context;
import android.content.SharedPreferences;
import com.xiaomi.push.al;
import java.io.File;
import java.io.IOException;
import java.util.Date;
import java.util.HashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class db {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile db f19365a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Context f360a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final ConcurrentLinkedQueue<b> f361a;

    class a extends b {
        a() {
            super();
        }

        @Override // com.xiaomi.push.db.b, com.xiaomi.push.al.b
        public void b() {
            db.this.b();
        }
    }

    class b extends al.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        long f19367a = System.currentTimeMillis();

        b() {
        }

        public boolean a() {
            return true;
        }

        @Override // com.xiaomi.push.al.b
        public void b() {
        }

        /* JADX INFO: renamed from: b, reason: collision with other method in class */
        final boolean m321b() {
            return System.currentTimeMillis() - this.f19367a > 172800000;
        }
    }

    class c extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f19369a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        File f363a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        String f364a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        boolean f365a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f19370b;

        /* JADX INFO: renamed from: b, reason: collision with other field name */
        boolean f366b;

        c(String str, String str2, File file, boolean z) {
            super();
            this.f364a = str;
            this.f19370b = str2;
            this.f363a = file;
            this.f366b = z;
        }

        private boolean c() {
            int i;
            int i2 = 0;
            SharedPreferences sharedPreferences = db.this.f360a.getSharedPreferences("log.timestamp", 0);
            String string = sharedPreferences.getString("log.requst", "");
            long jCurrentTimeMillis = System.currentTimeMillis();
            try {
                JSONObject jSONObject = new JSONObject(string);
                jCurrentTimeMillis = jSONObject.getLong("time");
                i = jSONObject.getInt("times");
            } catch (JSONException unused) {
                i = 0;
            }
            if (System.currentTimeMillis() - jCurrentTimeMillis >= 86400000) {
                jCurrentTimeMillis = System.currentTimeMillis();
            } else {
                if (i > 10) {
                    return false;
                }
                i2 = i;
            }
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("time", jCurrentTimeMillis);
                jSONObject2.put("times", i2 + 1);
                sharedPreferences.edit().putString("log.requst", jSONObject2.toString()).commit();
            } catch (JSONException e) {
                com.xiaomi.channel.commonutils.logger.b.c("JSONException on put " + e.getMessage());
            }
            return true;
        }

        @Override // com.xiaomi.push.db.b
        public boolean a() {
            return bg.e(db.this.f360a) || (this.f366b && bg.b(db.this.f360a));
        }

        @Override // com.xiaomi.push.db.b, com.xiaomi.push.al.b
        public void b() {
            try {
                if (c()) {
                    HashMap map = new HashMap();
                    map.put("uid", com.xiaomi.push.service.bi.m750a());
                    map.put("token", this.f19370b);
                    map.put("net", bg.m251a(db.this.f360a));
                    bg.a(this.f364a, map, this.f363a, "file");
                }
                this.f365a = true;
            } catch (IOException unused) {
            }
        }

        @Override // com.xiaomi.push.al.b
        /* JADX INFO: renamed from: c, reason: collision with other method in class */
        public void mo322c() {
            if (!this.f365a) {
                int i = this.f19369a + 1;
                this.f19369a = i;
                if (i < 3) {
                    db.this.f361a.add(this);
                }
            }
            if (this.f365a || this.f19369a >= 3) {
                this.f363a.delete();
            }
            db.this.a((1 << this.f19369a) * 1000);
        }
    }

    private db(Context context) {
        ConcurrentLinkedQueue<b> concurrentLinkedQueue = new ConcurrentLinkedQueue<>();
        this.f361a = concurrentLinkedQueue;
        this.f360a = context;
        concurrentLinkedQueue.add(new a());
        b(0L);
    }

    public static db a(Context context) {
        if (f19365a == null) {
            synchronized (db.class) {
                if (f19365a == null) {
                    f19365a = new db(context);
                }
            }
        }
        f19365a.f360a = context;
        return f19365a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(long j) {
        b bVarPeek = this.f361a.peek();
        if (bVarPeek == null || !bVarPeek.a()) {
            return;
        }
        b(j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        if (aa.b() || aa.m216a()) {
            return;
        }
        try {
            File file = new File(this.f360a.getExternalFilesDir(null) + "/.logcache");
            if (file.exists() && file.isDirectory()) {
                for (File file2 : file.listFiles()) {
                    file2.delete();
                }
            }
        } catch (NullPointerException unused) {
        }
    }

    private void b(long j) {
        if (this.f361a.isEmpty()) {
            return;
        }
        go.a(new dd(this), j);
    }

    private void c() {
        while (!this.f361a.isEmpty()) {
            b bVarPeek = this.f361a.peek();
            if (bVarPeek != null) {
                if (!bVarPeek.m321b() && this.f361a.size() <= 6) {
                    return;
                }
                com.xiaomi.channel.commonutils.logger.b.c("remove Expired task");
                this.f361a.remove(bVarPeek);
            }
        }
    }

    public void a() {
        c();
        a(0L);
    }

    public void a(String str, String str2, Date date, Date date2, int i, boolean z) {
        this.f361a.add(new dc(this, i, date, date2, str, str2, z));
        b(0L);
    }
}
