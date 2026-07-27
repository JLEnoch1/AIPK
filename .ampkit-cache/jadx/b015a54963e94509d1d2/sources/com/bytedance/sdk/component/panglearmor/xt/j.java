package com.bytedance.sdk.component.panglearmor.xt;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.panglearmor.m;
import java.lang.reflect.Method;
import java.util.LinkedList;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class j {
    private static volatile j j;
    private ConnectivityManager cw;
    private volatile int r = -1;
    private TelephonyManager up;
    private volatile int xt;

    public j() {
        this.cw = null;
        this.up = null;
        Context contextR = m.r();
        if (contextR != null) {
            this.cw = (ConnectivityManager) contextR.getSystemService("connectivity");
            this.up = (TelephonyManager) contextR.getSystemService("phone");
        }
        j((int) (((up.j().cw() / 1000) / 60) / 60));
    }

    public static j j() {
        if (j == null) {
            synchronized (j.class) {
                if (j == null) {
                    j = new j();
                }
            }
        }
        return j;
    }

    private int m() {
        NetworkCapabilities networkCapabilities;
        try {
            ConnectivityManager connectivityManager = this.cw;
            NetworkInfo activeNetworkInfo = connectivityManager != null ? connectivityManager.getActiveNetworkInfo() : null;
            if (activeNetworkInfo != null && activeNetworkInfo.isAvailable()) {
                if (Build.VERSION.SDK_INT >= 23) {
                    Network activeNetwork = this.cw.getActiveNetwork();
                    if (activeNetwork != null && (networkCapabilities = this.cw.getNetworkCapabilities(activeNetwork)) != null) {
                        boolean zHasTransport = networkCapabilities.hasTransport(0);
                        boolean zHasTransport2 = networkCapabilities.hasTransport(1);
                        if (j(this.cw) && zHasTransport2) {
                            return 3;
                        }
                        if (zHasTransport2) {
                            return 1;
                        }
                        return zHasTransport ? 2 : 0;
                    }
                } else {
                    int type = activeNetworkInfo.getType();
                    if (type == 1) {
                        return j(this.cw) ? 3 : 1;
                    }
                    if (type == 0) {
                        return 2;
                    }
                }
            }
        } catch (Exception unused) {
        }
        return 0;
    }

    @NonNull
    public int[] cw() {
        int[] iArr = new int[this.xt];
        LinkedList<JSONObject> linkedListJ = xt.j().j("sp_screen");
        if (linkedListJ != null && linkedListJ.size() > 0) {
            int iCurrentTimeMillis = (int) (((System.currentTimeMillis() / 1000) / 60) / 60);
            for (JSONObject jSONObject : linkedListJ) {
                long jOptLong = jSONObject.optLong("t", 0L);
                int iOptInt = jSONObject.optInt("val", 0);
                int i = iCurrentTimeMillis - ((int) (((jOptLong / 1000) / 60) / 60));
                if (i >= 0 && i < this.xt) {
                    iArr[i] = iOptInt;
                }
            }
        }
        return iArr;
    }

    public int r() {
        this.r = m();
        return this.r;
    }

    public int up() {
        TelephonyManager telephonyManager = this.up;
        if (telephonyManager != null) {
            return telephonyManager.getSimState();
        }
        return -1;
    }

    @NonNull
    public int[] xt() {
        int[] iArr = new int[this.xt];
        LinkedList<JSONObject> linkedListJ = xt.j().j("sp_net");
        if (linkedListJ != null && linkedListJ.size() > 0) {
            int iOptLong = (int) (((linkedListJ.getLast().optLong("t", 0L) / 1000) / 60) / 60);
            for (JSONObject jSONObject : linkedListJ) {
                long jOptLong = jSONObject.optLong("t", 0L);
                int iOptInt = jSONObject.optInt("val", 0);
                int i = iOptLong - ((int) (((jOptLong / 1000) / 60) / 60));
                if (i >= 0 && i < this.xt) {
                    iArr[i] = iOptInt;
                }
            }
        }
        return iArr;
    }

    private static boolean j(ConnectivityManager connectivityManager) {
        try {
            Method declaredMethod = ConnectivityManager.class.getDeclaredMethod("getMobileDataEnabled", new Class[0]);
            declaredMethod.setAccessible(true);
            return ((Boolean) declaredMethod.invoke(connectivityManager, new Object[0])).booleanValue();
        } catch (Exception unused) {
            return false;
        }
    }

    public void j(int i) {
        if (i <= 0) {
            this.xt = 1;
        } else if (i > 168) {
            this.xt = 168;
        } else {
            this.xt = i;
        }
    }
}
