package com.baidu.location.a;

import android.content.Context;
import com.baidu.lbsapi.auth.LBSAuthManager;
import com.baidu.lbsapi.auth.LBSAuthManagerListener;
import com.bykv.vk.component.ttvideo.ILivePlayer;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class a implements LBSAuthManagerListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Object f4028b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static a f4029c;
    private int d = 0;
    private Context e = null;
    private long f = 0;
    private String g = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4030a = 0;

    public static a a() {
        a aVar;
        synchronized (f4028b) {
            if (f4029c == null) {
                f4029c = new a();
            }
            aVar = f4029c;
        }
        return aVar;
    }

    public static String b(Context context) {
        try {
            return LBSAuthManager.getInstance(context).getPublicKey(context);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static String c(Context context) {
        try {
            return LBSAuthManager.getInstance(context).getMCode();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public void a(Context context) {
        this.e = context;
        LBSAuthManager.getInstance(context).authenticate(false, "lbs_locsdk", null, this);
        this.f = System.currentTimeMillis();
    }

    public void a(Context context, String str) {
        LBSAuthManager.getInstance(context).setKey(str);
    }

    public boolean b() {
        int i = this.d;
        boolean z = i == 0 || i == 602 || i == 601 || i == -10 || i == -11;
        if (this.e != null) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.f;
            if (!z ? jCurrentTimeMillis < 0 || jCurrentTimeMillis > ILivePlayer.RETRY_TIME_INTERVAL_DEFAULT : jCurrentTimeMillis > 86400000) {
                LBSAuthManager.getInstance(this.e).authenticate(false, "lbs_locsdk", null, this);
                this.f = System.currentTimeMillis();
            }
        }
        return z;
    }

    @Override // com.baidu.lbsapi.auth.LBSAuthManagerListener
    public void onAuthResult(int i, String str) {
        this.d = i;
        if (str != null) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has("token") && jSONObject.getString("token") != null) {
                    this.g = jSONObject.getString("token");
                }
                if (!jSONObject.has("ak_permission") || jSONObject.getInt("ak_permission") == 0) {
                    return;
                }
                this.f4030a = jSONObject.getInt("ak_permission");
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
