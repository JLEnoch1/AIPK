package cn.sharesdk.dingding.friends;

import android.text.TextUtils;
import cn.sharesdk.framework.Platform;
import cn.sharesdk.framework.PlatformActionListener;
import cn.sharesdk.framework.authorize.AuthorizeHelper;
import cn.sharesdk.framework.authorize.AuthorizeListener;
import cn.sharesdk.framework.authorize.SSOListener;
import cn.sharesdk.framework.authorize.e;
import cn.sharesdk.framework.authorize.g;
import cn.sharesdk.framework.utils.SSDKLog;
import com.baidu.location.LocationConst;
import com.icinfo.fastjson.support.spring.FastJsonJsonView;
import com.mob.tools.network.KVPair;
import com.mob.tools.utils.Hashon;
import com.mob.tools.utils.ResHelper;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class d implements AuthorizeHelper {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile d f2617c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected PlatformActionListener f2618a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Platform f2619b;
    private String d;
    private String e;
    private String f;
    private String g = "suiteTicket";
    private AuthorizeListener h;

    public void a(Platform platform) {
        this.f2619b = platform;
    }

    public void b(String str) {
        this.e = str;
    }

    public void c(String str) {
        this.f = str;
    }

    @Override // cn.sharesdk.framework.authorize.AuthorizeHelper
    public AuthorizeListener getAuthorizeListener() {
        return this.h;
    }

    @Override // cn.sharesdk.framework.authorize.AuthorizeHelper
    public String getAuthorizeUrl() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new KVPair("appid", a()));
        arrayList.add(new KVPair("response_type", "code"));
        arrayList.add(new KVPair("scope", "snsapi_login"));
        arrayList.add(new KVPair(LocationConst.HDYawConst.KEY_HD_YAW_STATE, "STATE"));
        arrayList.add(new KVPair("redirect_uri", getRedirectUri()));
        String str = "https://oapi.dingtalk.com/connect/oauth2/sns_authorize?" + ResHelper.encodeUrl((ArrayList<KVPair<String>>) arrayList);
        SSDKLog.b().w("Dingding auth for webclient url is: " + str);
        return str;
    }

    @Override // cn.sharesdk.framework.authorize.AuthorizeHelper
    public cn.sharesdk.framework.authorize.c getAuthorizeWebviewClient(g gVar) {
        return new c(gVar);
    }

    @Override // cn.sharesdk.framework.authorize.AuthorizeHelper
    public Platform getPlatform() {
        return this.f2619b;
    }

    @Override // cn.sharesdk.framework.authorize.AuthorizeHelper
    public String getRedirectUri() {
        return b();
    }

    @Override // cn.sharesdk.framework.authorize.AuthorizeHelper
    public SSOListener getSSOListener() {
        return null;
    }

    @Override // cn.sharesdk.framework.authorize.AuthorizeHelper
    public e getSSOProcessor(cn.sharesdk.framework.authorize.d dVar) {
        return null;
    }

    public static d c() {
        if (f2617c == null) {
            synchronized (d.class) {
                if (f2617c == null) {
                    f2617c = new d();
                }
            }
        }
        return f2617c;
    }

    public String a() {
        return this.d;
    }

    public String b() {
        return this.f;
    }

    private void b(AuthorizeListener authorizeListener) {
        g gVar = new g();
        gVar.a(authorizeListener);
        gVar.a(this);
    }

    public void a(String str) {
        this.d = str;
    }

    public void a(PlatformActionListener platformActionListener) {
        this.f2618a = platformActionListener;
    }

    public void a(AuthorizeListener authorizeListener) {
        this.h = authorizeListener;
        b(authorizeListener);
    }

    public HashMap<String, Object> a(String str, int i) throws Throwable {
        if (!TextUtils.isEmpty(this.d) && !TextUtils.isEmpty(this.e)) {
            ArrayList<KVPair<String>> arrayList = new ArrayList<>();
            arrayList.add(new KVPair<>("tmp_auth_code", str));
            String str2 = this.g;
            arrayList.add(new KVPair<>(str2, str2));
            Long lValueOf = Long.valueOf(System.currentTimeMillis());
            String strA = b.a(this.e, b.a(lValueOf, (String) null));
            HashMap map = new HashMap();
            map.put("accessKey", this.d);
            map.put("timestamp", lValueOf + "");
            map.put(com.umeng.ccg.a.A, strA);
            ArrayList<KVPair<String>> arrayList2 = new ArrayList<>();
            arrayList2.add(new KVPair<>("Content-Type", FastJsonJsonView.DEFAULT_CONTENT_TYPE));
            String str3 = "https://oapi.dingtalk.com/sns/getuserinfo_bycode?" + b.a(map, "utf-8");
            SSDKLog.b().w("DingdingHelper getUserinfo url: " + str3);
            String strB = cn.sharesdk.framework.a.b.a().b(str3, arrayList, arrayList2, null, "/sns/getuserinfo_bycode", i);
            if (strB != null && strB.length() > 0) {
                return new Hashon().fromJson(strB);
            }
        } else if (this.f2618a != null) {
            this.f2618a.onError(getPlatform(), 8, new Throwable("appId and appSecret must not be empty!"));
        }
        return null;
    }
}
