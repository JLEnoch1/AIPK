package com.xiaomi.push.service;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.text.TextUtils;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.push.eq;
import com.xiaomi.push.fz;
import com.xiaomi.push.ga;
import com.xiaomi.push.gb;
import com.xiaomi.push.ge;
import com.xiaomi.push.gn;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.apache.http.NameValuePair;

/* JADX INFO: loaded from: classes5.dex */
public class ServiceClient {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static ServiceClient f972a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static String f973a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Context f974a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private boolean f977a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private Messenger f978b;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f19701b = gn.a(5) + Constants.ACCEPT_TIME_SEPARATOR_SERVER;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static long f19700a = 0;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Messenger f975a = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private List<Message> f976a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private boolean f979b = false;

    private ServiceClient(Context context) {
        this.f977a = false;
        this.f974a = context.getApplicationContext();
        if (m684a()) {
            com.xiaomi.channel.commonutils.logger.b.c("use miui push service");
            this.f977a = true;
        }
    }

    private Intent a() {
        if (!isMiuiPushServiceEnabled()) {
            Intent intent = new Intent(this.f974a, (Class<?>) XMPushService.class);
            intent.putExtra(az.A, this.f974a.getPackageName());
            b();
            return intent;
        }
        Intent intent2 = new Intent();
        intent2.setPackage("com.xiaomi.xmsf");
        intent2.setClassName("com.xiaomi.xmsf", m680a());
        intent2.putExtra(az.A, this.f974a.getPackageName());
        m682a();
        return intent2;
    }

    private Message a(Intent intent) {
        Message messageObtain = Message.obtain();
        messageObtain.what = 17;
        messageObtain.obj = intent;
        return messageObtain;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private String m680a() {
        try {
            return this.f974a.getPackageManager().getPackageInfo("com.xiaomi.xmsf", 4).versionCode >= 106 ? "com.xiaomi.push.service.XMPushService" : "com.xiaomi.xmsf.push.service.XMPushService";
        } catch (Exception unused) {
            return "com.xiaomi.xmsf.push.service.XMPushService";
        }
    }

    private String a(Map<String, String> map) {
        StringBuilder sb = new StringBuilder();
        int i = 1;
        for (Map.Entry<String, String> entry : map.entrySet()) {
            sb.append(entry.getKey());
            sb.append(Constants.COLON_SEPARATOR);
            sb.append(entry.getValue());
            if (i < map.size()) {
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
            i++;
        }
        return sb.toString();
    }

    private Map<String, String> a(List<NameValuePair> list) {
        HashMap map = new HashMap();
        if (list != null && list.size() > 0) {
            for (NameValuePair nameValuePair : list) {
                if (nameValuePair != null) {
                    map.put(nameValuePair.getName(), nameValuePair.getValue());
                }
            }
        }
        return map;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private void m682a() {
        this.f974a.getPackageManager().setComponentEnabledSetting(new ComponentName(this.f974a, (Class<?>) XMPushService.class), 2, 1);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private synchronized void m683a(Intent intent) {
        if (this.f979b) {
            Message messageA = a(intent);
            if (this.f976a.size() >= 50) {
                this.f976a.remove(0);
            }
            this.f976a.add(messageA);
            return;
        }
        if (this.f978b == null) {
            this.f974a.bindService(intent, new bh(this), 1);
            this.f979b = true;
            this.f976a.clear();
            this.f976a.add(a(intent));
        } else {
            try {
                this.f978b.send(a(intent));
            } catch (RemoteException unused) {
                this.f978b = null;
                this.f979b = false;
            }
        }
    }

    private void a(Intent intent, String str, String str2, String str3, String str4, String str5, boolean z, Map<String, String> map, Map<String, String> map2) {
        intent.putExtra(az.p, str);
        intent.putExtra(az.s, str2);
        intent.putExtra(az.u, str3);
        intent.putExtra(az.w, str5);
        intent.putExtra(az.v, str4);
        intent.putExtra(az.x, z);
        intent.putExtra(az.D, f973a);
        intent.putExtra(az.H, this.f975a);
        if (map != null && map.size() > 0) {
            String strA = a(map);
            if (!TextUtils.isEmpty(strA)) {
                intent.putExtra(az.y, strA);
            }
        }
        if (map2 == null || map2.size() <= 0) {
            return;
        }
        String strA2 = a(map2);
        if (TextUtils.isEmpty(strA2)) {
            return;
        }
        intent.putExtra(az.z, strA2);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private boolean m684a() {
        if (com.xiaomi.push.ab.e) {
            return false;
        }
        try {
            PackageInfo packageInfo = this.f974a.getPackageManager().getPackageInfo("com.xiaomi.xmsf", 4);
            if (packageInfo == null) {
                return false;
            }
            return packageInfo.versionCode >= 104;
        } catch (Exception unused) {
            return false;
        }
    }

    private void b() {
        this.f974a.getPackageManager().setComponentEnabledSetting(new ComponentName(this.f974a, (Class<?>) XMPushService.class), 1, 1);
    }

    public static ServiceClient getInstance(Context context) {
        if (f972a == null) {
            f972a = new ServiceClient(context);
        }
        return f972a;
    }

    public static String getSession() {
        return f973a;
    }

    public static void setSession(String str) {
        f973a = str;
    }

    public boolean batchSendMessage(gb[] gbVarArr, boolean z) {
        if (!com.xiaomi.push.bg.b(this.f974a)) {
            return false;
        }
        Intent intentA = a();
        int length = gbVarArr.length;
        Bundle[] bundleArr = new Bundle[length];
        for (int i = 0; i < gbVarArr.length; i++) {
            String strA = eq.a();
            if (!TextUtils.isEmpty(strA)) {
                fz fzVar = new fz("pf", null, null, null);
                fz fzVar2 = new fz("sent", null, null, null);
                fzVar2.m472a(strA);
                fzVar.a(fzVar2);
                gbVarArr[i].a(fzVar);
            }
            com.xiaomi.channel.commonutils.logger.b.c("SEND:" + gbVarArr[i].mo481a());
            bundleArr[i] = gbVarArr[i].a();
        }
        if (length <= 0) {
            return false;
        }
        intentA.setAction(az.g);
        intentA.putExtra(az.D, f973a);
        intentA.putExtra("ext_packets", bundleArr);
        intentA.putExtra("ext_encrypt", z);
        return startServiceSafely(intentA);
    }

    public void checkAlive() {
        Intent intentA = a();
        intentA.setAction("com.xiaomi.push.check_alive");
        startServiceSafely(intentA);
    }

    public boolean closeChannel() {
        Intent intentA = a();
        intentA.setAction(az.i);
        return startServiceSafely(intentA);
    }

    public boolean closeChannel(String str) {
        Intent intentA = a();
        intentA.setAction(az.i);
        intentA.putExtra(az.s, str);
        return startServiceSafely(intentA);
    }

    public boolean closeChannel(String str, String str2) {
        Intent intentA = a();
        intentA.setAction(az.i);
        intentA.putExtra(az.s, str);
        intentA.putExtra(az.p, str2);
        return startServiceSafely(intentA);
    }

    @Deprecated
    public boolean forceReconnection(String str, String str2, String str3, String str4, String str5, boolean z, List<NameValuePair> list, List<NameValuePair> list2) {
        return forceReconnection(str, str2, str3, str4, str5, z, a(list), a(list2));
    }

    public boolean forceReconnection(String str, String str2, String str3, String str4, String str5, boolean z, Map<String, String> map, Map<String, String> map2) {
        Intent intentA = a();
        intentA.setAction(az.j);
        a(intentA, str, str2, str3, str4, str5, z, map, map2);
        return startServiceSafely(intentA);
    }

    public boolean isMiuiPushServiceEnabled() {
        return this.f977a;
    }

    public int openChannel(String str, String str2, String str3, String str4, String str5, Map<String, String> map, Map<String, String> map2, boolean z) {
        Intent intentA = a();
        intentA.setAction(az.d);
        a(intentA, str, str2, str3, str4, str5, z, map, map2);
        startServiceSafely(intentA);
        return 0;
    }

    @Deprecated
    public int openChannel(String str, String str2, String str3, String str4, String str5, boolean z, List<NameValuePair> list, List<NameValuePair> list2) {
        return openChannel(str, str2, str3, str4, str5, a(list), a(list2), z);
    }

    @Deprecated
    public void resetConnection(String str, String str2, String str3, String str4, String str5, boolean z, List<NameValuePair> list, List<NameValuePair> list2) {
        resetConnection(str, str2, str3, str4, str5, z, a(list), a(list2));
    }

    public void resetConnection(String str, String str2, String str3, String str4, String str5, boolean z, Map<String, String> map, Map<String, String> map2) {
        Intent intentA = a();
        intentA.setAction(az.k);
        a(intentA, str, str2, str3, str4, str5, z, map, map2);
        startServiceSafely(intentA);
    }

    public boolean sendIQ(ga gaVar) {
        if (!com.xiaomi.push.bg.b(this.f974a)) {
            return false;
        }
        Intent intentA = a();
        Bundle bundleA = gaVar.a();
        if (bundleA == null) {
            return false;
        }
        com.xiaomi.channel.commonutils.logger.b.c("SEND:" + gaVar.mo481a());
        intentA.setAction(az.f);
        intentA.putExtra(az.D, f973a);
        intentA.putExtra("ext_packet", bundleA);
        return startServiceSafely(intentA);
    }

    public boolean sendMessage(gb gbVar, boolean z) {
        if (!com.xiaomi.push.bg.b(this.f974a)) {
            return false;
        }
        Intent intentA = a();
        String strA = eq.a();
        if (!TextUtils.isEmpty(strA)) {
            fz fzVar = new fz("pf", null, null, null);
            fz fzVar2 = new fz("sent", null, null, null);
            fzVar2.m472a(strA);
            fzVar.a(fzVar2);
            gbVar.a(fzVar);
        }
        Bundle bundleA = gbVar.a();
        if (bundleA == null) {
            return false;
        }
        com.xiaomi.channel.commonutils.logger.b.c("SEND:" + gbVar.mo481a());
        intentA.setAction(az.e);
        intentA.putExtra(az.D, f973a);
        intentA.putExtra("ext_packet", bundleA);
        intentA.putExtra("ext_encrypt", z);
        return startServiceSafely(intentA);
    }

    public boolean sendMessage(byte[] bArr, String str, String str2) {
        String strSubstring;
        if (!com.xiaomi.push.bg.b(this.f974a) || bArr == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            com.xiaomi.channel.commonutils.logger.b.m148a("Failed to send message: message|userId|chid may be empty, or the network is unavailable.");
            return false;
        }
        Intent intentA = a();
        intentA.setAction(az.e);
        intentA.putExtra(az.D, f973a);
        intentA.putExtra("ext_raw_packet", bArr);
        int iIndexOf = str.indexOf("@");
        String strSubstring2 = null;
        String strSubstring3 = iIndexOf != -1 ? str.substring(0, iIndexOf) : null;
        int iLastIndexOf = str.lastIndexOf(HXBridgeUtil.SPLIT_MARK);
        if (iLastIndexOf != -1) {
            strSubstring2 = str.substring(iIndexOf + 1, iLastIndexOf);
            strSubstring = str.substring(iLastIndexOf + 1);
        } else {
            strSubstring = null;
        }
        intentA.putExtra(az.p, strSubstring3);
        intentA.putExtra(az.q, strSubstring2);
        intentA.putExtra(az.r, strSubstring);
        StringBuilder sb = new StringBuilder();
        sb.append(f19701b);
        long j = f19700a;
        f19700a = 1 + j;
        sb.append(j);
        String string = sb.toString();
        intentA.putExtra("ext_pkt_id", string);
        intentA.putExtra("ext_chid", str2);
        com.xiaomi.channel.commonutils.logger.b.e("SEND: chid=" + str2 + ", packetId=" + string);
        return startServiceSafely(intentA);
    }

    public boolean sendPresence(ge geVar) {
        if (!com.xiaomi.push.bg.b(this.f974a)) {
            return false;
        }
        Intent intentA = a();
        Bundle bundleA = geVar.a();
        if (bundleA == null) {
            return false;
        }
        com.xiaomi.channel.commonutils.logger.b.c("SEND:" + geVar.mo481a());
        intentA.setAction(az.h);
        intentA.putExtra(az.D, f973a);
        intentA.putExtra("ext_packet", bundleA);
        return startServiceSafely(intentA);
    }

    public void setMessenger(Messenger messenger) {
        this.f975a = messenger;
    }

    public boolean startServiceSafely(Intent intent) {
        try {
            if (com.xiaomi.push.l.m674a() || Build.VERSION.SDK_INT < 26) {
                this.f974a.startService(intent);
                return true;
            }
            m683a(intent);
            return true;
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
            return false;
        }
    }

    @Deprecated
    public void updateChannelInfo(String str, List<NameValuePair> list, List<NameValuePair> list2) {
        updateChannelInfo(str, a(list), a(list2));
    }

    public void updateChannelInfo(String str, Map<String, String> map, Map<String, String> map2) {
        Intent intentA = a();
        intentA.setAction(az.l);
        if (map != null) {
            String strA = a(map);
            if (!TextUtils.isEmpty(strA)) {
                intentA.putExtra(az.y, strA);
            }
        }
        if (map2 != null) {
            String strA2 = a(map2);
            if (!TextUtils.isEmpty(strA2)) {
                intentA.putExtra(az.z, strA2);
            }
        }
        intentA.putExtra(az.s, str);
        startServiceSafely(intentA);
    }
}
