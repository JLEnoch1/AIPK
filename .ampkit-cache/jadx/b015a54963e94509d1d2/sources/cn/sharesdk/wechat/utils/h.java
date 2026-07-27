package cn.sharesdk.wechat.utils;

import android.os.Bundle;
import android.text.TextUtils;
import cn.sharesdk.framework.Platform;
import cn.sharesdk.framework.PlatformActionListener;
import cn.sharesdk.framework.authorize.AuthorizeListener;
import cn.sharesdk.framework.utils.SSDKLog;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.mob.tools.network.KVPair;
import com.mob.tools.utils.Hashon;
import com.mob.tools.utils.ResHelper;
import com.umeng.analytics.pro.bt;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f3100a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f3101b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private cn.sharesdk.framework.a.b f3102c = cn.sharesdk.framework.a.b.a();
    private Platform d;
    private int e;

    public h(Platform platform, int i) {
        this.d = platform;
        this.e = i;
    }

    public void a(String str, String str2) {
        this.f3100a = str;
        this.f3101b = str2;
    }

    public void a(Bundle bundle, AuthorizeListener authorizeListener) {
        String string = bundle.getString("_wxapi_sendauth_resp_url");
        if (TextUtils.isEmpty(string)) {
            if (authorizeListener != null) {
                authorizeListener.onError(null);
                return;
            }
            return;
        }
        int iIndexOf = string.indexOf("://oauth?");
        if (iIndexOf >= 0) {
            string = string.substring(iIndexOf + 1);
        }
        try {
            a(ResHelper.urlToBundle(string).getString("code"), authorizeListener);
        } catch (Throwable th) {
            SSDKLog.b().d(th);
            if (authorizeListener != null) {
                authorizeListener.onError(th);
            }
        }
    }

    private void a(final String str, final AuthorizeListener authorizeListener) throws Throwable {
        SSDKLog.b().d("getAuthorizeToken ==>> " + str, new Object[0]);
        new Thread() { // from class: cn.sharesdk.wechat.utils.h.1
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                try {
                    ArrayList<KVPair<String>> arrayList = new ArrayList<>();
                    arrayList.add(new KVPair<>("appid", h.this.f3100a));
                    arrayList.add(new KVPair<>("secret", h.this.f3101b));
                    arrayList.add(new KVPair<>("code", str));
                    arrayList.add(new KVPair<>("grant_type", "authorization_code"));
                    try {
                        String strA = h.this.f3102c.a("https://api.weixin.qq.com/sns/oauth2/access_token", arrayList, "/sns/oauth2/access_token", h.this.e);
                        if (TextUtils.isEmpty(strA)) {
                            authorizeListener.onError(new Throwable("Authorize token is empty"));
                            return;
                        }
                        if (!strA.contains("errcode")) {
                            h.this.a(strA);
                            authorizeListener.onComplete(null);
                        } else {
                            AuthorizeListener authorizeListener2 = authorizeListener;
                            if (authorizeListener2 != null) {
                                authorizeListener2.onError(new Throwable(strA));
                            }
                        }
                    } catch (Throwable th) {
                        authorizeListener.onError(th);
                    }
                } catch (Throwable th2) {
                    SSDKLog.b().d(th2);
                }
            }
        }.start();
    }

    public boolean a() {
        String str = this.d.getDb().get("refresh_token");
        if (!TextUtils.isEmpty(this.f3100a) && !TextUtils.isEmpty(str)) {
            ArrayList<KVPair<String>> arrayList = new ArrayList<>();
            arrayList.add(new KVPair<>("appid", this.f3100a));
            arrayList.add(new KVPair<>("refresh_token", str));
            arrayList.add(new KVPair<>("grant_type", "refresh_token"));
            try {
                String strA = this.f3102c.a("https://api.weixin.qq.com/sns/oauth2/refresh_token", arrayList, "/sns/oauth2/refresh_token", this.e);
                if (TextUtils.isEmpty(strA) || strA.contains("errcode")) {
                    return false;
                }
                a(strA);
                return true;
            } catch (Throwable th) {
                SSDKLog.b().d(th);
            }
        }
        return false;
    }

    public void a(final PlatformActionListener platformActionListener) throws Throwable {
        new Thread() { // from class: cn.sharesdk.wechat.utils.h.2
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                int i;
                HashMap<String, Object> map;
                try {
                    ArrayList<KVPair<String>> arrayList = new ArrayList<>();
                    arrayList.add(new KVPair<>("access_token", h.this.d.getDb().getToken()));
                    arrayList.add(new KVPair<>("openid", h.this.d.getDb().get("openid")));
                    arrayList.add(new KVPair<>("lang", "zh_CN"));
                    String strA = h.this.f3102c.a("https://api.weixin.qq.com/sns/userinfo", arrayList, "/sns/userinfo", h.this.e);
                    if (TextUtils.isEmpty(strA)) {
                        PlatformActionListener platformActionListener2 = platformActionListener;
                        if (platformActionListener2 != null) {
                            platformActionListener2.onError(h.this.d, 8, new Throwable());
                            return;
                        }
                        return;
                    }
                    SSDKLog.b().d("getUserInfo ==>>" + strA, new Object[0]);
                    HashMap<String, Object> mapFromJson = new Hashon().fromJson(strA);
                    if (mapFromJson.containsKey("errcode") && ((Integer) mapFromJson.get("errcode")).intValue() != 0) {
                        if (platformActionListener != null) {
                            platformActionListener.onError(h.this.d, 8, new Throwable(new Hashon().fromHashMap(mapFromJson)));
                            return;
                        }
                        return;
                    }
                    String strValueOf = String.valueOf(mapFromJson.get("openid"));
                    String strValueOf2 = String.valueOf(mapFromJson.get("nickname"));
                    try {
                        i = ResHelper.parseInt(String.valueOf(mapFromJson.get("sex")));
                    } catch (Throwable th) {
                        SSDKLog.b().d(th);
                        i = 2;
                    }
                    String strValueOf3 = String.valueOf(mapFromJson.get("province"));
                    String strValueOf4 = String.valueOf(mapFromJson.get("city"));
                    String strValueOf5 = String.valueOf(mapFromJson.get(bt.O));
                    String strValueOf6 = String.valueOf(mapFromJson.get("headimgurl"));
                    String strValueOf7 = String.valueOf(mapFromJson.get("unionid"));
                    h.this.d.getDb().put("nickname", strValueOf2);
                    if (i == 1) {
                        h.this.d.getDb().put("gender", "0");
                    } else if (i == 2) {
                        h.this.d.getDb().put("gender", "1");
                    } else {
                        h.this.d.getDb().put("gender", "2");
                    }
                    h.this.d.getDb().putUserId(strValueOf);
                    h.this.d.getDb().put(RemoteMessageConst.Notification.ICON, strValueOf6);
                    h.this.d.getDb().put("province", strValueOf3);
                    h.this.d.getDb().put("city", strValueOf4);
                    h.this.d.getDb().put(bt.O, strValueOf5);
                    h.this.d.getDb().put("openid", strValueOf);
                    h.this.d.getDb().put("unionid", strValueOf7);
                    if (h.this.d.getDb().get("userTags") != null) {
                        map = mapFromJson;
                        map.put("userTags", h.this.d.getDb().get("userTags"));
                    } else {
                        map = mapFromJson;
                    }
                    platformActionListener.onComplete(h.this.d, 8, map);
                } catch (Throwable th2) {
                    SSDKLog.b().d(th2);
                }
            }
        }.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str) {
        SSDKLog.b().d("wechat getAuthorizeToken ==>>" + str, new Object[0]);
        HashMap mapFromJson = new Hashon().fromJson(str);
        String strValueOf = String.valueOf(mapFromJson.get("access_token"));
        String strValueOf2 = String.valueOf(mapFromJson.get("refresh_token"));
        String strValueOf3 = String.valueOf(mapFromJson.get("expires_in"));
        this.d.getDb().put("openid", String.valueOf(mapFromJson.get("openid")));
        this.d.getDb().putExpiresIn(Long.valueOf(strValueOf3).longValue());
        this.d.getDb().putToken(strValueOf);
        this.d.getDb().put("refresh_token", strValueOf2);
    }
}
