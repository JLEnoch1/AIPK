package cn.sharesdk.tencent.qzone.utils;

import android.annotation.SuppressLint;
import android.app.PendingIntent;
import android.content.ClipData;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import anet.channel.strategy.dispatch.DispatchConstants;
import cn.sharesdk.framework.Platform;
import cn.sharesdk.framework.PlatformActionListener;
import cn.sharesdk.framework.ShareSDK;
import cn.sharesdk.framework.ShareSDKCallback;
import cn.sharesdk.framework.authorize.AuthorizeListener;
import cn.sharesdk.framework.authorize.SSOAuthorizeActivity;
import cn.sharesdk.framework.authorize.SSOListener;
import cn.sharesdk.framework.authorize.WebAuthorizeActivity;
import cn.sharesdk.framework.f;
import cn.sharesdk.framework.network.SSDKNetworkHelper;
import cn.sharesdk.framework.utils.SSDKLog;
import cn.sharesdk.framework.utils.ShareSDKFileProvider;
import cn.sharesdk.framework.utils.i;
import cn.sharesdk.onekeyshare.OnekeyShare;
import com.baidu.mapapi.http.wrapper.annotation.BodyData;
import com.mob.MobSDK;
import com.mob.tools.RxMob;
import com.mob.tools.network.KVPair;
import com.mob.tools.network.NetworkHelper;
import com.mob.tools.utils.DH;
import com.mob.tools.utils.Data;
import com.mob.tools.utils.Hashon;
import com.mob.tools.utils.ReflectHelper;
import com.mob.tools.utils.ResHelper;
import com.sun.jna.Callback;
import com.taobao.accs.utl.UtilityImpl;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: classes.dex */
public class b extends f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String[] f3059b = {"get_user_info", "get_simple_userinfo", "get_user_profile", "get_app_friends", "add_share", "list_album", "upload_pic", "add_album", "set_user_face", "get_vip_info", "get_vip_rich_info", "get_intimate_friends_weibo", "match_nick_tips_weibo", "add_t", "add_pic_t"};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static b f3060c;
    private String d;
    private String e;
    private String f;
    private String g;
    private SSDKNetworkHelper h;
    private String[] i;
    private boolean j;

    private b(Platform platform) {
        super(platform);
        this.h = SSDKNetworkHelper.getInstance();
    }

    public String getAuthorizeUrl() {
        String redirectUri;
        ShareSDK.logApiEvent("/oauth2.0/authorize", b());
        String strC = c();
        try {
            redirectUri = Data.urlEncode(getRedirectUri(), "utf-8");
        } catch (Throwable th) {
            SSDKLog.b().a(th);
            redirectUri = getRedirectUri();
        }
        return "https://graph.qq.com/oauth2.0/m_authorize?response_type=token&client_id=" + this.d + "&redirect_uri=" + redirectUri + "&display=mobile&scope=" + strC;
    }

    public cn.sharesdk.framework.authorize.b getAuthorizeWebviewClient(WebAuthorizeActivity webAuthorizeActivity) {
        return new a(webAuthorizeActivity);
    }

    public String getRedirectUri() {
        return "auth://tauth.qq.com/";
    }

    public cn.sharesdk.framework.authorize.c getSSOProcessor(SSOAuthorizeActivity sSOAuthorizeActivity) {
        c cVar = new c(sSOAuthorizeActivity);
        cVar.a(5656);
        cVar.a(this.d, c());
        return cVar;
    }

    private String c() {
        String[] strArr = this.i;
        if (strArr == null) {
            strArr = f3059b;
        }
        StringBuilder sb = new StringBuilder();
        int i = 0;
        for (String str : strArr) {
            if (i > 0) {
                sb.append(',');
            }
            sb.append(str);
            i++;
        }
        return sb.toString();
    }

    public static byte[] f(String str) {
        try {
            return str.getBytes("UTF-8");
        } catch (UnsupportedEncodingException e) {
            SSDKLog.b().b("getBytesUTF8: UnsupportedEncodingException" + e);
            return new byte[0];
        }
    }

    private String g(String str) {
        try {
            Class<?> cls = ReflectHelper.getClass("android.media.MediaMetadataRetriever");
            Object objNewInstance = cls.newInstance();
            cls.getMethod("setDataSource", String.class).invoke(objNewInstance, str);
            return (String) ReflectHelper.invokeInstanceMethod(objNewInstance, "extractMetadata", 9);
        } catch (Throwable unused) {
            return "";
        }
    }

    private String h(String str) {
        try {
            File file = new File(str);
            Uri uriA = ShareSDKFileProvider.a(MobSDK.getContext(), MobSDK.getContext().getPackageName() + ".cn.sharesdk.ShareSDKFileProvider", file);
            MobSDK.getContext().grantUriPermission("com.tencent.mobileqq", uriA, 3);
            MobSDK.getContext().grantUriPermission("com.tencent.tim", uriA, 3);
            MobSDK.getContext().grantUriPermission("com.tencent.minihd.qq", uriA, 3);
            MobSDK.getContext().grantUriPermission("com.tencent.qqlite", uriA, 3);
            if (uriA == null) {
                return null;
            }
            return uriA.toString();
        } catch (Throwable th) {
            SSDKLog.b().b("pathToUrl" + th);
            return null;
        }
    }

    public HashMap<String, Object> d(String str) throws Throwable {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new KVPair("access_token", this.f));
        arrayList.add(new KVPair("oauth_consumer_key", this.d));
        arrayList.add(new KVPair("openid", this.e));
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new KVPair("User-Agent", System.getProperties().getProperty("http.agent") + " ArzenAndroidSDK"));
        String strHttpGet = this.h.httpGet("https://graph.qq.com/user/get_simple_userinfo", arrayList, arrayList2, (NetworkHelper.NetworkTimeOut) null, "/user/get_simple_userinfo", b());
        if (strHttpGet == null || strHttpGet.length() <= 0) {
            return null;
        }
        return new Hashon().fromJson(strHttpGet);
    }

    public HashMap<String, Object> e(String str) throws Throwable {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new KVPair("access_token", str));
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new KVPair("User-Agent", System.getProperties().getProperty("http.agent") + " ArzenAndroidSDK"));
        String strHttpGet = this.h.httpGet("https://graph.qq.com/oauth2.0/me", arrayList, arrayList2, (NetworkHelper.NetworkTimeOut) null, "/oauth2.0/me", b());
        if (strHttpGet.startsWith(Callback.METHOD_NAME)) {
            while (!strHttpGet.startsWith("{") && strHttpGet.length() > 0) {
                strHttpGet = strHttpGet.substring(1);
            }
            while (!strHttpGet.endsWith("}") && strHttpGet.length() > 0) {
                strHttpGet = strHttpGet.substring(0, strHttpGet.length() - 1);
            }
        }
        if (strHttpGet.length() > 0) {
            return new Hashon().fromJson(strHttpGet);
        }
        return null;
    }

    @Override // cn.sharesdk.framework.f
    public void b(String str) {
        this.e = str;
    }

    public static b a(Platform platform) {
        if (f3060c == null) {
            f3060c = new b(platform);
        }
        return f3060c;
    }

    public HashMap<String, Object> b(String str, String str2) throws Throwable {
        String strHttpPost;
        boolean z = !TextUtils.isEmpty(str);
        String str3 = z ? "/t/add_pic_t" : "/t/add_t";
        String str4 = "https://graph.qq.com" + str3;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new KVPair("oauth_consumer_key", this.d));
        arrayList.add(new KVPair("access_token", this.f));
        arrayList.add(new KVPair("openid", this.e));
        arrayList.add(new KVPair("format", BodyData.TYPE_JSON));
        arrayList.add(new KVPair("content", str2));
        if (z) {
            strHttpPost = this.h.httpPost(str4, arrayList, new KVPair("pic", str), str3, b());
        } else {
            strHttpPost = this.h.httpPost(str4, arrayList, str3, b());
        }
        if (strHttpPost == null || strHttpPost.length() <= 0) {
            return null;
        }
        HashMap<String, Object> mapFromJson = new Hashon().fromJson(strHttpPost);
        if (((Integer) mapFromJson.get("ret")).intValue() == 0) {
            return mapFromJson;
        }
        throw new Throwable(strHttpPost);
    }

    @Override // cn.sharesdk.framework.f
    public void a(boolean z) {
        this.j = z;
    }

    @Override // cn.sharesdk.framework.f
    public void a(String str) {
        this.d = str;
    }

    @Override // cn.sharesdk.framework.f
    public void c(String str) {
        this.f = str;
    }

    @Override // cn.sharesdk.framework.f
    public void a(String[] strArr) {
        this.i = strArr;
    }

    public void a(final AuthorizeListener authorizeListener, boolean z) {
        a(new SSOListener() { // from class: cn.sharesdk.tencent.qzone.utils.b.1
            @Override // cn.sharesdk.framework.authorize.SSOListener
            public void onCancel() {
                authorizeListener.onCancel();
            }

            @Override // cn.sharesdk.framework.authorize.SSOListener
            public void onComplete(Bundle bundle) {
                authorizeListener.onComplete(bundle);
            }

            @Override // cn.sharesdk.framework.authorize.SSOListener
            public void onFailed(Throwable th) {
                if (th != null) {
                    authorizeListener.onError(th);
                } else {
                    authorizeListener.onError(new Throwable("Unknown Throwable!"));
                }
            }
        });
    }

    public void a() {
        RxMob.Subscribable subscribableCreate = RxMob.create(new RxMob.OnSubscribe() { // from class: cn.sharesdk.tencent.qzone.utils.QZoneHelper$2
            @Override // com.mob.tools.RxMob.OnSubscribe
            public void call(RxMob.Subscriber subscriber) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(new KVPair("access_token", this.this$0.f));
                arrayList.add(new KVPair("unionid", "1"));
                NetworkHelper.NetworkTimeOut networkTimeOut = new NetworkHelper.NetworkTimeOut();
                networkTimeOut.readTimout = 10000;
                networkTimeOut.connectionTimeout = 10000;
                SSDKNetworkHelper sSDKNetworkHelper = SSDKNetworkHelper.getInstance();
                try {
                    this.this$0.g = sSDKNetworkHelper.httpPost("https://graph.qq.com/oauth2.0/me", arrayList, (KVPair) null, (ArrayList) null, networkTimeOut);
                    subscriber.onCompleted();
                } catch (Throwable unused) {
                    this.this$0.f2740a.getDb().put("unionid", "");
                    SSDKLog.b().a("qq auth, get unionId fail", new Object[0]);
                }
            }
        });
        subscribableCreate.subscribeOn(RxMob.Thread.NEW_THREAD);
        subscribableCreate.observeOn(RxMob.Thread.IMMEDIATE);
        subscribableCreate.subscribe(new RxMob.Subscriber() { // from class: cn.sharesdk.tencent.qzone.utils.QZoneHelper$3
            @Override // com.mob.tools.RxMob.Subscriber
            public void onCompleted() {
                if (this.this$0.g == null || this.this$0.g.length() <= 0) {
                    return;
                }
                b bVar = this.this$0;
                bVar.g = bVar.g.replace("callback( ", "");
                b bVar2 = this.this$0;
                bVar2.g = bVar2.g.replace(" );", "");
                HashMap mapFromJson = new Hashon().fromJson(this.this$0.g);
                if (!mapFromJson.containsKey("unionid")) {
                    this.this$0.f2740a.getDb().put("unionid", "");
                } else {
                    this.this$0.f2740a.getDb().put("unionid", (String) mapFromJson.get("unionid"));
                }
            }

            @Override // com.mob.tools.RxMob.Subscriber
            public void onError(Throwable th) {
                this.this$0.f2740a.getDb().put("unionid", "");
                SSDKLog.b().a("qq auth, get unionId fail", new Object[0]);
            }
        });
    }

    public void a(final int i, final String str, final String str2, final String str3, final String str4, final String str5, final String str6, String str7, String str8, String str9, String str10, final PlatformActionListener platformActionListener) throws Throwable {
        DH.requester(MobSDK.getContext()).getAppName().request(new DH.DHResponder() { // from class: cn.sharesdk.tencent.qzone.utils.b.2
            @Override // com.mob.tools.utils.DH.DHResponder
            public void onResponse(DH.DHResponse dHResponse) {
                try {
                    String appName = dHResponse.getAppName();
                    String str11 = str5;
                    String strSubstring = str;
                    if (!TextUtils.isEmpty(str11)) {
                        appName = str11;
                    }
                    if (appName.length() > 20) {
                        appName = appName.substring(0, 20) + "...";
                    }
                    String str12 = appName;
                    if (!TextUtils.isEmpty(strSubstring) && strSubstring.length() > 200) {
                        strSubstring = strSubstring.substring(0, 200);
                    }
                    b.this.a(i, strSubstring, str2, str3, str4, str12, str6, platformActionListener);
                } catch (Throwable th) {
                    SSDKLog.b().a("qzone share " + th, new Object[0]);
                }
            }
        });
    }

    public void a(int i, String str, String str2, String str3, String str4, String str5, String str6, PlatformActionListener platformActionListener) throws Throwable {
        String str7;
        if (!TextUtils.isEmpty(str6)) {
            str7 = "4";
        } else if (TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) {
            str7 = "3";
        } else {
            if (TextUtils.isEmpty(str2)) {
                if (platformActionListener != null) {
                    platformActionListener.onError(null, 9, new Throwable("The param of title or titleUrl is null !"));
                    return;
                }
                return;
            }
            str7 = "1";
        }
        a(str7, str, str2, str3, str4, str5, str6, platformActionListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"WrongConstant"})
    public void b(Intent intent) {
        try {
            if (intent.getClipData() == null) {
                intent.setClipData(ClipData.newPlainText(null, null));
            }
            intent.setFlags(intent.getFlags() & (-196));
        } catch (Throwable th) {
            SSDKLog.b().d("setActivityIntent security catch exception", new Object[]{th});
        }
    }

    private void a(String str, String str2, String str3, String str4, String str5, String str6, String str7, final PlatformActionListener platformActionListener) {
        String str8 = str5;
        try {
            final StringBuilder sb = new StringBuilder();
            if (str != "3" && str != "4") {
                sb.append("mqqapi://share/to_qzone?src_type=app&version=1&file_type=news");
            } else {
                sb.append("mqqapi://qzone/publish?src_type=app&version=1&file_type=news");
            }
            if (!TextUtils.isEmpty(str5)) {
                if (!str8.startsWith("http") && !str8.startsWith("https")) {
                    File file = new File(str8);
                    if (file.exists() && str8.startsWith("/data/")) {
                        String absolutePath = new File(ResHelper.getCachePath(MobSDK.getContext(), "images"), System.currentTimeMillis() + file.getName()).getAbsolutePath();
                        if (ResHelper.copyFile(str8, absolutePath)) {
                            str8 = absolutePath;
                        }
                    }
                    try {
                        File file2 = new File(str8);
                        Uri uriA = ShareSDKFileProvider.a(MobSDK.getContext(), MobSDK.getContext().getPackageName() + ".cn.sharesdk.ShareSDKFileProvider", file2);
                        MobSDK.getContext().grantUriPermission("com.tencent.mobileqq", uriA, 3);
                        sb.append("&image_uri=");
                        sb.append(Base64.encodeToString(String.valueOf(uriA).getBytes("utf-8"), 2));
                    } catch (Throwable th) {
                        SSDKLog.b().a(OnekeyShare.SHARESDK_TAG, new Object[]{"doShareToQzone() getUriForFile exception:" + th});
                    }
                } else {
                    sb.append("&image_url=");
                    sb.append(Base64.encodeToString(str8.getBytes("utf-8"), 2));
                }
            }
            String strSubstring = (TextUtils.isEmpty(str4) || str4.length() <= 600) ? str4 : str4.substring(0, 600);
            if (!TextUtils.isEmpty(str7) && str.equals("4")) {
                ResHelper.getFileSize(str7);
                String strValueOf = String.valueOf(str6);
                String strG = g(str7);
                sb.append("&videoPath=");
                sb.append(Base64.encodeToString(str7.getBytes("utf-8"), 2));
                sb.append("&videoSize=");
                sb.append(Base64.encodeToString(strValueOf.getBytes("utf-8"), 2));
                if (!TextUtils.isEmpty(strG)) {
                    sb.append("&videoDuration=");
                    sb.append(Base64.encodeToString(strG.getBytes("utf-8"), 2));
                }
            }
            if (!TextUtils.isEmpty(str2)) {
                sb.append("&title=");
                sb.append(Base64.encodeToString(str2.getBytes("utf-8"), 2));
            }
            if (!TextUtils.isEmpty(strSubstring)) {
                sb.append("&description=");
                sb.append(Base64.encodeToString(strSubstring.getBytes("utf-8"), 2));
            }
            sb.append("&share_id=");
            sb.append(this.d);
            if (!TextUtils.isEmpty(str3)) {
                sb.append("&url=");
                sb.append(Base64.encodeToString(str3.getBytes("utf-8"), 2));
            }
            sb.append("&app_name=");
            sb.append(Base64.encodeToString(str6.getBytes("utf-8"), 2));
            if (!TextUtils.isEmpty(strSubstring)) {
                sb.append("&share_qq_ext_str=");
                sb.append(Base64.encodeToString(strSubstring.getBytes(), 2));
            }
            sb.append("&req_type=");
            sb.append(Base64.encodeToString(str.getBytes("utf-8"), 2));
            sb.append("&cflag=");
            sb.append(Base64.encodeToString("1".getBytes("utf-8"), 2));
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(Uri.parse(sb.toString()));
            DH.requester(MobSDK.getContext()).resolveActivity(intent, 1).request(new DH.DHResponder() { // from class: cn.sharesdk.tencent.qzone.utils.b.3
                @Override // com.mob.tools.utils.DH.DHResponder
                public void onResponse(DH.DHResponse dHResponse) {
                    if (dHResponse.resolveActivity(new int[0]) != null) {
                        ShareActivity shareActivity = new ShareActivity();
                        shareActivity.setDisableNewTask(b.this.j);
                        shareActivity.setScheme(sb.toString(), true);
                        shareActivity.setSharedCallback(platformActionListener);
                        shareActivity.setAppId(b.this.d);
                        shareActivity.show(MobSDK.getContext(), null);
                    }
                }
            });
        } catch (Throwable th2) {
            SSDKLog.b().a(th2);
            SSDKLog.b().a(OnekeyShare.SHARESDK_TAG, new Object[]{" QQ ShareActivity run catch " + th2});
        }
    }

    public void a(final ShareSDKCallback<Boolean> shareSDKCallback) {
        DH.requester(MobSDK.getContext()).getPInfoForce(true, "com.tencent.mobileqq", 0).getPInfoForce(true, "com.tencent.tim", 0).getPInfoForce(true, "com.tencent.minihd.qq", 0).request(new DH.DHResponder() { // from class: cn.sharesdk.tencent.qzone.utils.b.4
            @Override // com.mob.tools.utils.DH.DHResponder
            public void onResponse(DH.DHResponse dHResponse) {
                boolean z = true;
                try {
                    PackageInfo pInfoForce = dHResponse.getPInfoForce(0);
                    if (pInfoForce == null) {
                        pInfoForce = i.a("com.tencent.mobileqq", 0);
                    }
                    PackageInfo pInfoForce2 = dHResponse.getPInfoForce(1);
                    if (pInfoForce2 == null) {
                        pInfoForce2 = i.a("com.tencent.tim", 0);
                    }
                    PackageInfo pInfoForce3 = dHResponse.getPInfoForce(2);
                    if (pInfoForce3 == null) {
                        pInfoForce3 = i.a("com.tencent.minihd.qq", 0);
                    }
                    ShareSDKCallback shareSDKCallback2 = shareSDKCallback;
                    if (shareSDKCallback2 != null) {
                        if (pInfoForce == null && pInfoForce2 == null && pInfoForce3 == null) {
                            z = false;
                        }
                        shareSDKCallback2.onCallback(Boolean.valueOf(z));
                    }
                } catch (Throwable unused) {
                    ShareSDKCallback shareSDKCallback3 = shareSDKCallback;
                    if (shareSDKCallback3 != null) {
                        shareSDKCallback3.onCallback(Boolean.FALSE);
                    }
                }
            }
        });
    }

    public HashMap<String, Object> a(String str, String str2) throws Throwable {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new KVPair("access_token", this.f));
        arrayList.add(new KVPair("oauth_consumer_key", this.d));
        arrayList.add(new KVPair("openid", this.e));
        arrayList.add(new KVPair("format", BodyData.TYPE_JSON));
        if (!TextUtils.isEmpty(str2)) {
            if (str2.length() > 200) {
                str2 = str2.substring(0, 199) + MobSDK.getContext().getString(ResHelper.getStringRes(MobSDK.getContext(), "ssdk_symbol_ellipsis"));
            }
            arrayList.add(new KVPair("photodesc", str2));
        }
        arrayList.add(new KVPair(UtilityImpl.NET_TYPE_MOBILE, "1"));
        KVPair kVPair = new KVPair("picture", str);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new KVPair("User-Agent", System.getProperties().getProperty("http.agent") + " ArzenAndroidSDK"));
        String strHttpPost = this.h.httpPost("https://graph.qq.com/photo/upload_pic", arrayList, kVPair, arrayList2, "/photo/upload_pic", b());
        if (strHttpPost == null || strHttpPost.length() <= 0) {
            return null;
        }
        return new Hashon().fromJson(strHttpPost);
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x00fe, code lost:
    
        r8 = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public HashMap<String, Object> a(String str, String str2, HashMap<String, Object> map, HashMap<String, String> map2) {
        KVPair<String> kVPair;
        String strHttpPost;
        if (str2 == null) {
            return null;
        }
        ArrayList<KVPair<String>> arrayList = new ArrayList<>();
        if (map != null && map.size() > 0) {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                arrayList.add(new KVPair<>(entry.getKey(), String.valueOf(entry.getValue())));
            }
        }
        arrayList.add(new KVPair<>("access_token", this.f));
        arrayList.add(new KVPair<>("oauth_consumer_key", this.d));
        arrayList.add(new KVPair<>("openid", this.e));
        arrayList.add(new KVPair<>("format", BodyData.TYPE_JSON));
        if (map2 == null || map2.size() <= 0) {
            kVPair = null;
        } else {
            KVPair<String> kVPair2 = null;
            for (Map.Entry<String, String> entry2 : map2.entrySet()) {
                kVPair2 = new KVPair<>(entry2.getKey(), entry2.getValue());
            }
            kVPair = kVPair2;
        }
        ArrayList<KVPair<String>> arrayList2 = new ArrayList<>();
        arrayList2.add(new KVPair<>("User-Agent", System.getProperties().getProperty("http.agent") + " ArzenAndroidSDK"));
        try {
        } catch (Throwable th) {
            SSDKLog.b().a(th);
        }
        if ("GET".equals(str2.toUpperCase())) {
            strHttpPost = new NetworkHelper().httpGet(str, arrayList, arrayList2, null);
        } else {
            strHttpPost = "POST".equals(str2.toUpperCase()) ? new NetworkHelper().httpPost(str, arrayList, kVPair, arrayList2, (NetworkHelper.NetworkTimeOut) null) : null;
        }
        if (strHttpPost == null || strHttpPost.length() <= 0) {
            return null;
        }
        return new Hashon().fromJson(strHttpPost);
    }

    public void a(String[] strArr, final PlatformActionListener platformActionListener) {
        final StringBuilder sb = new StringBuilder();
        final StringBuilder sb2 = new StringBuilder();
        int length = strArr.length;
        for (int i = 0; i < length; i++) {
            try {
                sb.append(URLEncoder.encode(strArr[i]));
                String strH = h(strArr[i]);
                if (!TextUtils.isEmpty(strH)) {
                    sb2.append(strH);
                }
                if (i != length - 1) {
                    sb.append(";");
                    sb2.append(";");
                }
            } catch (Throwable th) {
                SSDKLog.b().a("imgArray:" + th, new Object[0]);
            }
        }
        final Bundle bundle = new Bundle();
        bundle.putString("openid", "");
        bundle.putString("report_type", AgooConstants.ACK_BODY_NULL);
        bundle.putString("act_type", "3");
        bundle.putString("via", "ANDROIDQQ.SHARETOQZ.XX");
        bundle.putString("app_id", this.d);
        bundle.putString("type", "3");
        bundle.putString("login_status", "");
        bundle.putString("need_user_auth", "");
        bundle.putString("to_uin", "0");
        bundle.putString("call_source", "1");
        bundle.putString("to_type", "0");
        bundle.putString(DispatchConstants.PLATFORM, "1");
        DH.requester(MobSDK.getContext()).getAppName().request(new DH.DHResponder() { // from class: cn.sharesdk.tencent.qzone.utils.b.5
            @Override // com.mob.tools.utils.DH.DHResponder
            public void onResponse(DH.DHResponse dHResponse) {
                try {
                    StringBuilder sb3 = new StringBuilder("mqqapi://qzone/publish?src_type=app&version=1&file_type=news");
                    sb3.append("&image_url=");
                    sb3.append(Base64.encodeToString(b.f(sb.toString()), 2));
                    if (!TextUtils.isEmpty(sb2.toString())) {
                        sb3.append("&image_uri=");
                        sb3.append(Base64.encodeToString(b.f(sb2.toString()), 2));
                    }
                    if (!TextUtils.isEmpty(b.this.d)) {
                        sb3.append("&share_id=");
                        sb3.append(b.this.d);
                    }
                    String appName = dHResponse.getAppName();
                    if (!TextUtils.isEmpty(appName)) {
                        sb3.append("&app_name=");
                        sb3.append(Base64.encodeToString(b.f(appName), 2));
                    }
                    sb3.append("&req_type=");
                    sb3.append(Base64.encodeToString(b.f(String.valueOf(3)), 2));
                    Intent intent = new Intent("android.intent.action.VIEW");
                    intent.setPackage("com.tencent.mobileqq");
                    intent.setData(Uri.parse(sb3.toString()));
                    intent.putExtra("pkg_name", DH.SyncMtd.getPackageName());
                    intent.putExtra("key_pass", bundle);
                    b.this.b(intent);
                    Intent intent2 = new Intent();
                    intent2.putExtra("key_extra_pending_intent", b.this.a(intent));
                    QzoneShareImgArrayActivity qzoneShareImgArrayActivity = new QzoneShareImgArrayActivity();
                    qzoneShareImgArrayActivity.setAppid(b.this.d);
                    qzoneShareImgArrayActivity.setSharedCallback(platformActionListener);
                    qzoneShareImgArrayActivity.show(MobSDK.getContext(), intent2);
                } catch (Throwable th2) {
                    SSDKLog.b().a("QZONE imgs share" + th2, new Object[0]);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public PendingIntent a(Intent intent) {
        try {
            if (Build.VERSION.SDK_INT >= 23) {
                return PendingIntent.getActivity(MobSDK.getContext(), 10104, intent, 1140850688);
            }
            return PendingIntent.getActivity(MobSDK.getContext(), 10104, intent, 1073741824);
        } catch (Throwable th) {
            SSDKLog.b().d("create pI exception", new Object[]{th});
            return null;
        }
    }
}
