package cn.sharesdk.wechat.friends;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import anetwork.channel.util.RequestConstant;
import cn.sharesdk.framework.Platform;
import cn.sharesdk.framework.PlatformActionListener;
import cn.sharesdk.framework.authorize.AuthorizeListener;
import cn.sharesdk.framework.b.b.f;
import cn.sharesdk.framework.utils.SSDKLog;
import cn.sharesdk.onekeyshare.OnekeyShare;
import cn.sharesdk.wechat.utils.WechatClientNotExistException;
import cn.sharesdk.wechat.utils.h;
import cn.sharesdk.wechat.utils.k;
import cn.sharesdk.wechat.utils.l;
import com.netease.nimlib.sdk.msg.attachment.FileAttachment;
import com.umeng.ccg.a;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class Wechat extends Platform {
    public static final String NAME = "Wechat";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f3079a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f3080b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f3081c;
    private String d;
    private String e;
    private boolean f;
    private int g;

    @Override // cn.sharesdk.framework.Platform
    protected boolean checkAuthorize(int i, Object obj) {
        if (!isClientValid()) {
            PlatformActionListener platformActionListener = this.listener;
            if (platformActionListener != null) {
                platformActionListener.onError(this, i, new WechatClientNotExistException());
            }
            return false;
        }
        if (i == 9 || isAuthValid() || c()) {
            return true;
        }
        if (!TextUtils.isEmpty(getDb().get("refresh_token"))) {
            try {
                h hVar = new h(this, 22);
                hVar.a(this.f3079a, this.f3080b);
                if (hVar.a()) {
                    return true;
                }
            } catch (Exception e) {
                SSDKLog.b().d(e);
            }
        }
        innerAuthorize(i, obj);
        return false;
    }

    @Override // cn.sharesdk.framework.Platform
    protected void doAuthorize(String[] strArr) {
        if (TextUtils.isEmpty(this.f3079a) || TextUtils.isEmpty(this.f3080b)) {
            PlatformActionListener platformActionListener = this.listener;
            if (platformActionListener != null) {
                platformActionListener.onError(this, 8, new Throwable("The params of appID or appSecret is missing !"));
                return;
            }
            return;
        }
        l lVarA = l.a();
        lVarA.c(this.f3079a);
        if (!lVarA.c()) {
            PlatformActionListener platformActionListener2 = this.listener;
            if (platformActionListener2 != null) {
                platformActionListener2.onError(this, 1, new WechatClientNotExistException());
                return;
            }
            return;
        }
        h hVar = new h(this, 22);
        hVar.a(this.f3079a, this.f3080b);
        k kVar = new k(this);
        kVar.a(hVar);
        kVar.a(new AuthorizeListener() { // from class: cn.sharesdk.wechat.friends.Wechat.1
            @Override // cn.sharesdk.framework.authorize.AuthorizeListener
            public void onCancel() {
                if (((Platform) Wechat.this).listener != null) {
                    ((Platform) Wechat.this).listener.onCancel(Wechat.this, 1);
                }
            }

            @Override // cn.sharesdk.framework.authorize.AuthorizeListener
            public void onComplete(Bundle bundle) {
                Wechat.this.afterRegister(1, null);
            }

            @Override // cn.sharesdk.framework.authorize.AuthorizeListener
            public void onError(Throwable th) {
                if (((Platform) Wechat.this).listener != null) {
                    ((Platform) Wechat.this).listener.onError(Wechat.this, 1, th);
                }
            }
        });
        try {
            lVarA.a(kVar);
        } catch (Throwable th) {
            if (this.listener != null) {
                this.listener.onError(this, 1, th);
            }
        }
    }

    @Override // cn.sharesdk.framework.Platform
    protected void doCustomerProtocol(String str, String str2, int i, HashMap<String, Object> map, HashMap<String, String> map2) {
        PlatformActionListener platformActionListener = this.listener;
        if (platformActionListener != null) {
            platformActionListener.onCancel(this, i);
        }
    }

    @Override // cn.sharesdk.framework.Platform
    protected void doShare(Platform.ShareParams shareParams) {
        shareParams.set(a.j, 0);
        l lVarA = l.a();
        this.e = TextUtils.isEmpty(shareParams.getWxPath()) ? this.e : shareParams.getWxPath();
        this.d = TextUtils.isEmpty(shareParams.getWxUserName()) ? this.d : shareParams.getWxUserName();
        this.f = !shareParams.toMap().containsKey("wxWithShareTicket") ? this.f : shareParams.getWxWithShareTicket();
        this.g = !shareParams.toMap().containsKey("wxMiniProgramType") ? this.g : shareParams.getWxMiniProgramType();
        lVarA.a(this.e);
        lVarA.b(this.d);
        lVarA.a(this.f);
        lVarA.a(this.g);
        lVarA.c(this.f3079a);
        k kVar = new k(this);
        if (this.f3081c) {
            try {
                lVarA.a(kVar, shareParams, this.listener);
                return;
            } catch (Throwable th) {
                PlatformActionListener platformActionListener = this.listener;
                if (platformActionListener != null) {
                    platformActionListener.onError(this, 9, th);
                    return;
                }
                return;
            }
        }
        kVar.a(shareParams, this.listener);
        try {
            lVarA.c(kVar);
        } catch (Throwable th2) {
            if (this.listener != null) {
                this.listener.onError(this, 9, th2);
            }
        }
    }

    @Override // cn.sharesdk.framework.Platform
    protected HashMap<String, Object> filterFriendshipInfo(int i, HashMap<String, Object> map) {
        return null;
    }

    @Override // cn.sharesdk.framework.Platform
    protected f.a filterShareContent(Platform.ShareParams shareParams, HashMap<String, Object> map) {
        f.a aVar = new f.a();
        String text = shareParams.getText();
        aVar.f2713b = text;
        String imageUrl = shareParams.getImageUrl();
        String imagePath = shareParams.getImagePath();
        Bitmap imageData = shareParams.getImageData();
        if (!TextUtils.isEmpty(imageUrl)) {
            aVar.d.add(imageUrl);
        } else if (imagePath != null) {
            aVar.e.add(imagePath);
        } else if (imageData != null) {
            aVar.f.add(imageData);
        }
        String url = shareParams.getUrl();
        if (url != null) {
            aVar.f2714c.add(url);
        }
        HashMap<String, Object> map2 = new HashMap<>();
        map2.put("title", shareParams.getTitle());
        map2.put("url", url);
        map2.put("extInfo", null);
        map2.put("content", text);
        map2.put("image", aVar.d);
        map2.put("musicFileUrl", url);
        aVar.g = map2;
        return aVar;
    }

    @Override // cn.sharesdk.framework.Platform
    protected void follow(String str) {
        PlatformActionListener platformActionListener = this.listener;
        if (platformActionListener != null) {
            platformActionListener.onCancel(this, 6);
        }
    }

    @Override // cn.sharesdk.framework.Platform
    protected HashMap<String, Object> getBilaterals(int i, int i2, String str) {
        return null;
    }

    @Override // cn.sharesdk.framework.Platform
    protected HashMap<String, Object> getFollowers(int i, int i2, String str) {
        return null;
    }

    @Override // cn.sharesdk.framework.Platform
    protected HashMap<String, Object> getFollowings(int i, int i2, String str) {
        return null;
    }

    @Override // cn.sharesdk.framework.Platform
    protected void getFriendList(int i, int i2, String str) {
        PlatformActionListener platformActionListener = this.listener;
        if (platformActionListener != null) {
            platformActionListener.onCancel(this, 2);
        }
    }

    @Override // cn.sharesdk.framework.Platform
    public String getName() {
        return NAME;
    }

    @Override // cn.sharesdk.framework.Platform
    public int getPlatformId() {
        return 22;
    }

    @Override // cn.sharesdk.framework.Platform
    public int getVersion() {
        return 1;
    }

    @Override // cn.sharesdk.framework.Platform
    public boolean hasShareCallback() {
        return !this.f3081c;
    }

    @Override // cn.sharesdk.framework.Platform
    protected void initDevInfo(String str) {
        this.f3079a = getDevinfo("AppId");
        this.f3080b = getDevinfo("AppSecret");
        this.f3081c = RequestConstant.TRUE.equals(getDevinfo("BypassApproval"));
        this.d = getDevinfo(TextUtils.isEmpty(getDevinfo("UserName")) ? "userName" : "UserName");
        this.e = getDevinfo(TextUtils.isEmpty(getDevinfo("Path")) ? FileAttachment.KEY_PATH : "Path");
        this.f = RequestConstant.TRUE.equals(getDevinfo("WithShareTicket"));
        try {
            this.g = Integer.valueOf(getDevinfo("MiniprogramType")).intValue();
        } catch (Throwable unused) {
            this.g = 0;
        }
        String str2 = this.f3079a;
        if (str2 == null || str2.length() <= 0) {
            this.f3079a = getDevinfo("WechatMoments", "AppId");
            this.f3081c = RequestConstant.TRUE.equals(getDevinfo("WechatMoments", "BypassApproval"));
            String str3 = this.f3079a;
            if (str3 != null && str3.length() > 0) {
                copyDevinfo("WechatMoments", NAME);
                this.f3079a = getDevinfo("AppId");
                this.f3081c = RequestConstant.TRUE.equals(getDevinfo("BypassApproval"));
                SSDKLog.b().d("Try to use the dev info of WechatMoments, this will cause Id and SortId field are always 0.", new Object[0]);
                return;
            }
            String devinfo = getDevinfo("WechatFavorite", "AppId");
            this.f3079a = devinfo;
            if (devinfo == null || devinfo.length() <= 0) {
                return;
            }
            copyDevinfo("WechatFavorite", NAME);
            this.f3079a = getDevinfo("AppId");
            SSDKLog.b().d("Try to use the dev info of WechatFavorite, this will cause Id and SortId field are always 0.", new Object[0]);
        }
    }

    @Override // cn.sharesdk.framework.Platform
    public boolean isClientValid() {
        l lVarA = l.a();
        lVarA.c(this.f3079a);
        return lVarA.c();
    }

    @Override // cn.sharesdk.framework.Platform
    protected void setNetworkDevinfo() {
        this.f3079a = getNetworkDevinfo("app_id", "AppId");
        this.f3080b = getNetworkDevinfo("app_secret", "AppSecret");
        String str = this.f3079a;
        if (str == null || str.length() <= 0) {
            String networkDevinfo = getNetworkDevinfo(23, "app_id", "AppId");
            this.f3079a = networkDevinfo;
            if (networkDevinfo == null || networkDevinfo.length() <= 0) {
                String networkDevinfo2 = getNetworkDevinfo(37, "app_id", "AppId");
                this.f3079a = networkDevinfo2;
                if (networkDevinfo2 != null && networkDevinfo2.length() > 0) {
                    copyNetworkDevinfo(37, 22);
                    this.f3079a = getNetworkDevinfo("app_id", "AppId");
                    SSDKLog.b().d("Try to use the dev info of WechatFavorite, this will cause Id and SortId field are always 0.", new Object[0]);
                }
            } else {
                copyNetworkDevinfo(23, 22);
                this.f3079a = getNetworkDevinfo("app_id", "AppId");
                SSDKLog.b().d("Try to use the dev info of WechatMoments, this will cause Id and SortId field are always 0.", new Object[0]);
            }
        }
        String str2 = this.f3080b;
        if (str2 == null || str2.length() <= 0) {
            String networkDevinfo3 = getNetworkDevinfo(23, "app_secret", "AppSecret");
            this.f3080b = networkDevinfo3;
            if (networkDevinfo3 != null && networkDevinfo3.length() > 0) {
                copyNetworkDevinfo(23, 22);
                this.f3080b = getNetworkDevinfo("app_secret", "AppSecret");
                SSDKLog.b().d("Try to use the dev info of WechatMoments, this will cause Id and SortId field are always 0.", new Object[0]);
                return;
            }
            String networkDevinfo4 = getNetworkDevinfo(37, "app_secret", "AppSecret");
            this.f3080b = networkDevinfo4;
            if (networkDevinfo4 == null || networkDevinfo4.length() <= 0) {
                return;
            }
            copyNetworkDevinfo(37, 22);
            this.f3080b = getNetworkDevinfo("app_secret", "AppSecret");
            SSDKLog.b().d("Try to use the dev info of WechatFavorite, this will cause Id and SortId field are always 0.", new Object[0]);
        }
    }

    @Override // cn.sharesdk.framework.Platform
    public void subscribeAuth(Platform.ShareParams shareParams) {
        if (TextUtils.isEmpty(this.f3079a) || TextUtils.isEmpty(this.f3080b)) {
            PlatformActionListener platformActionListener = this.listener;
            if (platformActionListener != null) {
                platformActionListener.onError(this, 8, new Throwable("The params of appID or appSecret is missing !"));
                return;
            }
            return;
        }
        l lVarA = l.a();
        lVarA.c(this.f3079a);
        if (!lVarA.c()) {
            PlatformActionListener platformActionListener2 = this.listener;
            if (platformActionListener2 != null) {
                platformActionListener2.onError(this, 1, new WechatClientNotExistException());
                return;
            }
            return;
        }
        k kVar = new k(this);
        kVar.a(shareParams, this.listener);
        try {
            lVarA.b(kVar);
            PlatformActionListener platformActionListener3 = this.listener;
            if (platformActionListener3 != null) {
                platformActionListener3.onComplete(this, 9, null);
            }
            SSDKLog.b().d(OnekeyShare.SHARESDK_TAG, "subscribeAuth start on Wechat");
        } catch (Throwable th) {
            PlatformActionListener platformActionListener4 = this.listener;
            if (platformActionListener4 != null) {
                platformActionListener4.onError(this, 1, th);
            }
        }
    }

    @Override // cn.sharesdk.framework.Platform
    protected void timeline(int i, int i2, String str) {
        PlatformActionListener platformActionListener = this.listener;
        if (platformActionListener != null) {
            platformActionListener.onCancel(this, 7);
        }
    }

    @Override // cn.sharesdk.framework.Platform
    protected void userInfor(String str) {
        if (TextUtils.isEmpty(this.f3079a) || TextUtils.isEmpty(this.f3080b)) {
            PlatformActionListener platformActionListener = this.listener;
            if (platformActionListener != null) {
                platformActionListener.onError(this, 8, new Throwable("The params of appID or appSecret is missing !"));
                return;
            }
            return;
        }
        h hVar = new h(this, 22);
        hVar.a(this.f3079a, this.f3080b);
        try {
            hVar.a(this.listener);
        } catch (Throwable th) {
            SSDKLog.b().d(th);
            PlatformActionListener platformActionListener2 = this.listener;
            if (platformActionListener2 != null) {
                platformActionListener2.onError(this, 8, th);
            }
        }
    }

    private boolean c() {
        if (TextUtils.isEmpty(getDb().get("refresh_token"))) {
            return false;
        }
        h hVar = new h(this, 22);
        hVar.a(this.f3079a, this.f3080b);
        return hVar.a();
    }
}
