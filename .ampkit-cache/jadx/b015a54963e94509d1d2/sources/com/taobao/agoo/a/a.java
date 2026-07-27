package com.taobao.agoo.a;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.taobao.accs.AccsClientConfig;
import com.taobao.accs.common.Constants;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.UtilityImpl;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import org.android.agoo.common.Config;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class a {
    public static final String SP_AGOO_BIND_FILE_NAME = "EMAS_AGOO_BIND";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ConcurrentMap<String, Integer> f18079a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f18080b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Context f18081c;
    private String d;

    public a(Context context) {
        if (context == null) {
            throw new RuntimeException("Context is null!!");
        }
        this.f18081c = context.getApplicationContext();
        StringBuilder sb = new StringBuilder();
        try {
            sb.append("EMAS_AGOO_BIND");
            sb.append(Config.d(context));
            sb.append(AccsClientConfig.getConfigByTag(Config.d(context)).getInappHost());
            this.d = sb.toString();
        } catch (Throwable unused) {
        }
    }

    public void a(String str) {
        Integer num = this.f18079a.get(str);
        if (num == null || num.intValue() != 2) {
            this.f18079a.put(str, 2);
            a(this.f18081c, this.d, this.f18080b, this.f18079a);
        }
    }

    public boolean b(String str) {
        if (this.f18079a.isEmpty()) {
            b();
        }
        Integer num = this.f18079a.get(str);
        ALog.i("AgooBindCache", "isAgooRegistered", Constants.KEY_PACKAGE_NAME, str, "appStatus", num, "agooBindStatus", this.f18079a);
        return (UtilityImpl.utdidChanged(Config.PREFERENCES, this.f18081c) || num == null || num.intValue() != 2) ? false : true;
    }

    private void a(Context context, String str, long j, Map<String, Integer> map) {
        try {
            String[] strArr = (String[]) map.keySet().toArray(new String[0]);
            JSONArray jSONArray = new JSONArray();
            if (j > 0 && j < System.currentTimeMillis()) {
                jSONArray.put(j);
            } else {
                jSONArray.put(System.currentTimeMillis() - (Math.random() * 8.64E7d));
            }
            for (String str2 : strArr) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("p", str2);
                jSONObject.put("s", map.get(str2).intValue());
                jSONArray.put(jSONObject);
            }
            SharedPreferences.Editor editorEdit = context.getSharedPreferences(str, 0).edit();
            editorEdit.putString("bind_status", jSONArray.toString());
            editorEdit.apply();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void b() {
        try {
            String string = this.f18081c.getSharedPreferences(this.d, 0).getString("bind_status", null);
            if (TextUtils.isEmpty(string)) {
                ALog.w("AgooBindCache", "restoreAgooClients packs null return", new Object[0]);
                return;
            }
            JSONArray jSONArray = new JSONArray(string);
            this.f18080b = jSONArray.getLong(0);
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j = this.f18080b;
            if (jCurrentTimeMillis < 86400000 + j) {
                for (int i = 1; i < jSONArray.length(); i++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i);
                    this.f18079a.put(jSONObject.getString("p"), Integer.valueOf(jSONObject.getInt("s")));
                }
                ALog.i("AgooBindCache", "restoreAgooClients", "mAgooBindStatus", this.f18079a);
                return;
            }
            ALog.i("AgooBindCache", "restoreAgooClients expired", "agooLastFlushTime", Long.valueOf(j));
            this.f18080b = 0L;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void a() {
        this.f18079a.clear();
        this.f18080b = 0L;
        try {
            this.f18081c.getSharedPreferences(this.d, 0).edit().clear().commit();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
