package cn.sharesdk.loopshare.utils;

import android.content.Context;
import android.text.TextUtils;
import cn.sharesdk.loopshare.MobLink;
import cn.sharesdk.loopshare.beans.ConfigData;
import cn.sharesdk.loopshare.beans.LinkData;
import cn.sharesdk.loopshare.beans.LogData;
import cn.sharesdk.loopshare.beans.SceneData;
import cn.sharesdk.loopshare.beans.ServerData;
import com.mob.MobCommunicator;
import com.mob.MobSDK;
import com.mob.commons.eventrecoder.EventRecorder;
import com.mob.tools.RxMob;
import com.mob.tools.utils.DH;
import com.mob.tools.utils.Hashon;
import com.netease.nimlib.sdk.msg.attachment.FileAttachment;
import com.taobao.accs.common.Constants;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f2935a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Hashon f2936b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static ConfigData f2937c;
    private static final String d;
    private static final String e;

    static {
        a(MobSDK.getContext());
        d = "http://api.applink.mob.com";
        e = "http://api.applink.mob.com";
    }

    private static String e() {
        return c(a()) + "/client/link";
    }

    private static String f() {
        return c(a()) + "/client/reco";
    }

    private static String g() {
        return d(a()) + "/client/log";
    }

    private static String h() {
        return d(a()) + "/client/ul";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String i() {
        if (TextUtils.isEmpty(f2935a)) {
            synchronized (e.class) {
                TextUtils.isEmpty(f2935a);
            }
        }
        return f2935a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String b(boolean z) {
        return (z ? d : c(a())) + "/client/conf";
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.lang.String c(cn.sharesdk.loopshare.beans.ConfigData r3) {
        /*
            boolean r0 = e(r3)
            if (r0 == 0) goto L38
            java.lang.String r0 = r3.b()
            int r3 = r3.c()
            java.lang.String r3 = java.lang.String.valueOf(r3)
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            if (r1 != 0) goto L38
            boolean r1 = android.text.TextUtils.isEmpty(r3)
            if (r1 != 0) goto L38
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "http://"
            r1.append(r2)
            r1.append(r0)
            java.lang.String r0 = ":"
            r1.append(r0)
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            goto L39
        L38:
            r3 = 0
        L39:
            boolean r0 = android.text.TextUtils.isEmpty(r3)
            if (r0 == 0) goto L41
            java.lang.String r3 = cn.sharesdk.loopshare.utils.e.d
        L41:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.sharesdk.loopshare.utils.e.c(cn.sharesdk.loopshare.beans.ConfigData):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.lang.String d(cn.sharesdk.loopshare.beans.ConfigData r3) {
        /*
            boolean r0 = e(r3)
            if (r0 == 0) goto L38
            java.lang.String r0 = r3.f()
            int r3 = r3.g()
            java.lang.String r3 = java.lang.String.valueOf(r3)
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            if (r1 != 0) goto L38
            boolean r1 = android.text.TextUtils.isEmpty(r3)
            if (r1 == 0) goto L38
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "http://"
            r1.append(r2)
            r1.append(r0)
            java.lang.String r0 = ":"
            r1.append(r0)
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            goto L39
        L38:
            r3 = 0
        L39:
            boolean r0 = android.text.TextUtils.isEmpty(r3)
            if (r0 == 0) goto L41
            java.lang.String r3 = cn.sharesdk.loopshare.utils.e.e
        L41:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.sharesdk.loopshare.utils.e.d(cn.sharesdk.loopshare.beans.ConfigData):java.lang.String");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean e(ConfigData configData) {
        return configData != null && ServerData.a(configData);
    }

    public static void a(Context context) {
        f2936b = new Hashon();
    }

    public static LinkData a(String str, HashMap<String, Object> map) {
        HashMap map2 = new HashMap();
        map2.put("appkey", MobSDK.getAppkey());
        map2.put("plat", 1);
        map2.put("sysver", DH.SyncMtd.getOSVersionName());
        map2.put("appver", DH.SyncMtd.getAppVersionName());
        map2.put("duid", i());
        map2.put(FileAttachment.KEY_PATH, str);
        map2.put("params", map);
        return (LinkData) b(map2, b(e()), LinkData.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <T extends ServerData> T b(HashMap<String, Object> map, String str, Class<T> cls) {
        HashMap map2 = new HashMap();
        MobLinkLog.getInstance().d(MobLinkLog.FORMAT, "url:" + str);
        try {
            Object objRequestSynchronized = new MobCommunicator(1024, "d6c42369216f886092bea6cc42977ec0b917508b9d21e2e3b3447d47f500551ddcf1b41a294f081da5fad98b270fd8b99479a5958db8528f9231a4156742b847", "160cb541521f5eafde6138e6c1a3583f529cba9c06618f373e7923460ec5adf715b1d49fda021d6f227e6c7f1c456d4914988d6748b6aab17226f91be6825a730dd0b6aed2f06c877d655bd8c165f60792c518280a46c1695da131f8e4a6c0d5bd1b1ab34f2ec96bae2d796272d1f099a05af736a81b1c6a5969b5a0618abde5").requestSynchronized(map, str, false);
            map2.put("status", 200);
            map2.put(Constants.SEND_TYPE_RES, objRequestSynchronized);
        } catch (Throwable th) {
            if (th instanceof MobCommunicator.NetworkError) {
                map2 = f2936b.fromJson(th.getMessage());
            } else {
                map2.put("status", 10000);
                map2.put("error", th.getMessage());
            }
        }
        return (T) f2936b.fromJson(f2936b.fromHashMap(map2), cls);
    }

    public static SceneData a(int i) {
        HashMap map = new HashMap();
        map.put("appkey", MobSDK.getAppkey());
        map.put("plat", "1");
        map.put("sysver", DH.SyncMtd.getOSVersionName());
        map.put("sdkver", Integer.valueOf(MobLink.getSdkVersion()));
        map.put("appver", DH.SyncMtd.getAppVersionName());
        map.put(Constants.KEY_MODEL, DH.SyncMtd.getModel());
        map.put("duid", i());
        map.put("run", Integer.valueOf(Math.min(2, i)));
        return (SceneData) b(map, b(f()), SceneData.class);
    }

    public static ConfigData b() {
        return f2937c;
    }

    public static String b(String str) {
        try {
            return MobSDK.checkRequestUrl(str);
        } catch (Throwable unused) {
            MobLinkLog.getInstance().d(MobLinkLog.FORMAT, "checkHttpRequestUrl method of MobSDK is exception");
            return "";
        }
    }

    public static LogData a(String str, int i, int i2) {
        HashMap map = new HashMap();
        map.put("appkey", MobSDK.getAppkey());
        map.put("plat", 1);
        map.put("link", str);
        map.put("sysver", DH.SyncMtd.getOSVersionName());
        map.put("sdkver", Integer.valueOf(MobLink.getSdkVersion()));
        map.put("appver", DH.SyncMtd.getAppVersionName());
        map.put("apppkg", DH.SyncMtd.getPackageName());
        map.put(Constants.KEY_MODEL, DH.SyncMtd.getModel());
        map.put("duid", i());
        map.put("source", Integer.valueOf(i));
        map.put("source", Integer.valueOf(i2));
        return (LogData) b(map, b(g()), LogData.class);
    }

    public static ConfigData a() {
        if (f2937c == null) {
            final String sdkTag = MobLink.getSdkTag();
            if ("event_id_config".equals(EventRecorder.checkRecord(sdkTag))) {
                f.a("");
            }
            EventRecorder.prepare();
            EventRecorder.clear();
            EventRecorder.addBegin(sdkTag, "event_id_config");
            String strB = f.b();
            ConfigData configData = !TextUtils.isEmpty(strB) ? (ConfigData) f2936b.fromJson(strB, ConfigData.class) : null;
            f2937c = configData;
            final boolean z = !e(configData);
            RxMob.Subscribable subscribableCreate = RxMob.create(new RxMob.QuickSubscribe<ConfigData>() { // from class: cn.sharesdk.loopshare.utils.Protocol$1
                @Override // com.mob.tools.RxMob.QuickSubscribe
                protected void doNext(RxMob.Subscriber<ConfigData> subscriber) throws Throwable {
                    boolean zB = AppStatus.a().b();
                    HashMap map = new HashMap();
                    map.put("appkey", MobSDK.getAppkey());
                    map.put("plat", "1");
                    map.put("sysver", DH.SyncMtd.getOSVersionName());
                    map.put("appver", DH.SyncMtd.getAppVersionName());
                    map.put("apppkg", DH.SyncMtd.getPackageName());
                    map.put(Constants.KEY_MODEL, DH.SyncMtd.getModel());
                    map.put("duid", e.i());
                    map.put("status", String.valueOf(zB));
                    subscriber.onNext((ConfigData) e.b(map, e.b(e.b(z)), ConfigData.class));
                }
            });
            subscribableCreate.subscribeOn(z ? RxMob.Thread.IMMEDIATE : RxMob.Thread.NEW_THREAD);
            subscribableCreate.observeOn(RxMob.Thread.IMMEDIATE);
            subscribableCreate.subscribe(new RxMob.Subscriber<ConfigData>() { // from class: cn.sharesdk.loopshare.utils.Protocol$2
                @Override // com.mob.tools.RxMob.Subscriber
                public void onNext(ConfigData configData2) {
                    if (e.e(configData2)) {
                        f.a(e.f2936b.fromObject(configData2));
                    }
                    EventRecorder.addEnd(sdkTag, "event_id_config");
                    ConfigData unused = e.f2937c = configData2;
                }
            });
        }
        return f2937c;
    }

    public static SceneData a(String str) {
        HashMap map = new HashMap();
        map.put("appkey", MobSDK.getAppkey());
        map.put("plat", 1);
        map.put("link", str);
        map.put("sysver", DH.SyncMtd.getOSVersionName());
        map.put("appver", DH.SyncMtd.getAppVersionName());
        map.put("duid", i());
        return (SceneData) b(map, b(h()), SceneData.class);
    }
}
