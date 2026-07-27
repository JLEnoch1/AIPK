package cn.sharesdk.tencent.qq;

import android.os.Bundle;
import android.text.TextUtils;
import anetwork.channel.util.RequestConstant;
import cn.sharesdk.framework.Platform;
import cn.sharesdk.framework.PlatformActionListener;
import cn.sharesdk.framework.ShareSDKCallback;
import cn.sharesdk.framework.a.b.j;
import cn.sharesdk.framework.authorize.AuthorizeListener;
import cn.sharesdk.framework.utils.SSDKLog;
import cn.sharesdk.framework.utils.k;
import cn.sharesdk.onekeyshare.OnekeyShare;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.mob.MobSDK;
import com.mob.tools.utils.DH;
import com.mob.tools.utils.Hashon;
import com.mob.tools.utils.ResHelper;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class QQ extends Platform {
    public static final String NAME = "QQ";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f2997a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f2999c;
    private String d = null;
    private final Object e = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f2998b = true;

    @Override // cn.sharesdk.framework.Platform
    protected boolean checkAuthorize(int i, Object obj) {
        cn.sharesdk.tencent.qq.utils.a aVarA = cn.sharesdk.tencent.qq.utils.a.a(this);
        if (this.isClientValid && this.f2999c && i == 9) {
            SSDKLog.b().a(OnekeyShare.SHARESDK_TAG, new Object[]{"QQ checkAuthorize qq.isQQInstalled() return true "});
            return true;
        }
        if (!isAuthValid() && (i != 9 || obj == null || !(obj instanceof Platform.ShareParams) || ((Platform.ShareParams) obj).isShareTencentWeibo())) {
            innerAuthorize(i, obj);
            return false;
        }
        aVarA.a(this.f2997a);
        aVarA.b(this.db.getUserId());
        aVarA.d(this.db.getToken());
        SSDKLog.b().a(OnekeyShare.SHARESDK_TAG, new Object[]{"QQ checkAuthorize isAuthValid return true "});
        return true;
    }

    @Override // cn.sharesdk.framework.Platform
    protected void doAuthorize(String[] strArr) {
        SSDKLog.b().a(OnekeyShare.SHARESDK_TAG, new Object[]{"QQ doAuthorize "});
        SSDKLog.b().a("QQ start Authorize with Appid:" + this.f2997a, new Object[0]);
        final cn.sharesdk.tencent.qq.utils.a aVarA = cn.sharesdk.tencent.qq.utils.a.a(this);
        aVarA.a(this.f2997a);
        aVarA.a(strArr);
        aVarA.a(new AuthorizeListener() { // from class: cn.sharesdk.tencent.qq.QQ.1
            @Override // cn.sharesdk.framework.authorize.AuthorizeListener
            public void onCancel() {
                if (((Platform) QQ.this).listener != null) {
                    ((Platform) QQ.this).listener.onCancel(QQ.this, 1);
                }
            }

            @Override // cn.sharesdk.framework.authorize.AuthorizeListener
            public void onComplete(Bundle bundle) {
                String string = bundle.getString("open_id");
                String string2 = bundle.getString("access_token");
                String string3 = bundle.getString("expires_in");
                ((Platform) QQ.this).db.putToken(string2);
                ((Platform) QQ.this).db.putTokenSecret("");
                try {
                    ((Platform) QQ.this).db.putExpiresIn(ResHelper.parseLong(string3));
                } catch (Throwable th) {
                    SSDKLog.b().b(th);
                }
                ((Platform) QQ.this).db.putUserId(string);
                String string4 = bundle.getString("pf");
                String string5 = bundle.getString("pfkey");
                String string6 = bundle.getString("pay_token");
                ((Platform) QQ.this).db.put("pf", string4);
                ((Platform) QQ.this).db.put("pfkey", string5);
                ((Platform) QQ.this).db.put("pay_token", string6);
                aVarA.b(string);
                aVarA.d(string2);
                aVarA.a();
                QQ.this.afterRegister(1, null);
            }

            @Override // cn.sharesdk.framework.authorize.AuthorizeListener
            public void onError(Throwable th) {
                if (((Platform) QQ.this).listener != null) {
                    ((Platform) QQ.this).listener.onError(QQ.this, 1, th);
                }
            }
        }, isSSODisable());
    }

    @Override // cn.sharesdk.framework.Platform
    protected void doCustomerProtocol(String str, String str2, int i, HashMap<String, Object> map, HashMap<String, String> map2) {
        PlatformActionListener platformActionListener = this.listener;
        if (platformActionListener != null) {
            platformActionListener.onCancel(this, i);
        }
    }

    @Override // cn.sharesdk.framework.Platform
    protected void doShare(final Platform.ShareParams shareParams) {
        SSDKLog.b().a(OnekeyShare.SHARESDK_TAG, new Object[]{" QQ doShare "});
        SSDKLog.b().a("QQ start Share with Appid:" + this.f2997a, new Object[0]);
        SSDKLog.b().a("QQ ShareParams:" + shareParams.toString(), new Object[0]);
        final cn.sharesdk.tencent.qq.utils.a aVarA = cn.sharesdk.tencent.qq.utils.a.a(this);
        if (this.f2999c && this.isClientValid) {
            try {
                aVarA.a(this, shareParams, this.listener);
                SSDKLog.b().a(OnekeyShare.SHARESDK_TAG, new Object[]{" QQ byPassShare "});
                return;
            } catch (Throwable th) {
                PlatformActionListener platformActionListener = this.listener;
                if (platformActionListener != null) {
                    platformActionListener.onError(this, 9, th);
                }
                SSDKLog.b().a(OnekeyShare.SHARESDK_TAG, new Object[]{" QQ doShare catch: " + th});
                return;
            }
        }
        final String title = shareParams.getTitle();
        final String text = shareParams.getText();
        final String imagePath = shareParams.getImagePath();
        final String imageUrl = shareParams.getImageUrl();
        final String musicUrl = shareParams.getMusicUrl();
        String titleUrl = shareParams.getTitleUrl();
        if (TextUtils.isEmpty(titleUrl)) {
            titleUrl = shareParams.getUrl();
        }
        String str = titleUrl;
        final boolean zIsShareTencentWeibo = shareParams.isShareTencentWeibo();
        final int hidden = shareParams.getHidden();
        final String qQMiniProgramAppid = shareParams.getQQMiniProgramAppid();
        final String qQMiniProgramPath = shareParams.getQQMiniProgramPath();
        final String qQMiniProgramType = shareParams.getQQMiniProgramType();
        final int shareType = shareParams.getShareType();
        if (TextUtils.isEmpty(title) && TextUtils.isEmpty(text) && TextUtils.isEmpty(imagePath) && TextUtils.isEmpty(imageUrl) && TextUtils.isEmpty(musicUrl) && TextUtils.isEmpty(qQMiniProgramAppid)) {
            PlatformActionListener platformActionListener2 = this.listener;
            if (platformActionListener2 != null) {
                platformActionListener2.onError(this, 9, new Throwable("qq share must have one param at least"));
                return;
            }
            return;
        }
        if (TextUtils.isEmpty(str)) {
            a(aVarA, title, str, text, imagePath, imageUrl, musicUrl, zIsShareTencentWeibo, hidden, qQMiniProgramAppid, qQMiniProgramPath, qQMiniProgramType, shareType, shareParams);
        } else {
            getShortLintk(str, false, new ShareSDKCallback<String>() { // from class: cn.sharesdk.tencent.qq.QQ.2
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public void onCallback(String str2) {
                    shareParams.setTitleUrl(str2);
                    QQ.this.a(aVarA, title, str2, text, imagePath, imageUrl, musicUrl, zIsShareTencentWeibo, hidden, qQMiniProgramAppid, qQMiniProgramPath, qQMiniProgramType, shareType, shareParams);
                }
            });
        }
    }

    @Override // cn.sharesdk.framework.Platform
    protected HashMap<String, Object> filterFriendshipInfo(int i, HashMap<String, Object> map) {
        return null;
    }

    protected j.a filterShareContent(Platform.ShareParams shareParams, HashMap<String, Object> map) {
        j.a aVar = new j.a();
        String titleUrl = shareParams.getTitleUrl();
        aVar.c.add(titleUrl);
        aVar.a = this.f2997a;
        String text = shareParams.getText();
        if (!TextUtils.isEmpty(text)) {
            aVar.b = text;
        }
        String imageUrl = shareParams.getImageUrl();
        String imagePath = shareParams.getImagePath();
        if (!TextUtils.isEmpty(imagePath)) {
            aVar.e.add(imagePath);
        } else if (!TextUtils.isEmpty(imageUrl)) {
            aVar.d.add(imageUrl);
        }
        HashMap map2 = new HashMap();
        map2.put("title", shareParams.getTitle());
        map2.put("url", titleUrl);
        map2.put("imageLocalUrl", imagePath);
        map2.put("summary", text);
        k.a(new k.a() { // from class: cn.sharesdk.tencent.qq.QQ.4
            public void a() throws Throwable {
                DH.requester(MobSDK.getContext()).getAppName().request(new DH.DHResponder() { // from class: cn.sharesdk.tencent.qq.QQ.4.1
                    @Override // com.mob.tools.utils.DH.DHResponder
                    public void onResponse(DH.DHResponse dHResponse) {
                        try {
                            synchronized (QQ.this.e) {
                                QQ.this.d = dHResponse.getAppName();
                                QQ.this.e.notifyAll();
                            }
                        } catch (Throwable th) {
                            SSDKLog.b().a(th);
                        }
                    }
                });
            }
        });
        synchronized (this.e) {
            try {
                this.e.wait(1000L);
            } finally {
            }
        }
        map2.put("appName", this.d);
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
        return 24;
    }

    @Override // cn.sharesdk.framework.Platform
    public int getVersion() {
        return 2;
    }

    @Override // cn.sharesdk.framework.Platform
    public boolean hasShareCallback() {
        return this.f2998b;
    }

    @Override // cn.sharesdk.framework.Platform
    protected void initDevInfo(String str) {
        this.f2997a = getDevinfo("AppId");
        this.f2999c = RequestConstant.TRUE.equals(getDevinfo("BypassApproval"));
        String str2 = this.f2997a;
        if (str2 == null || str2.length() <= 0) {
            String devinfo = getDevinfo("QZone", "AppId");
            this.f2997a = devinfo;
            if (devinfo == null || devinfo.length() <= 0) {
                return;
            }
            copyDevinfo("QZone", NAME);
            this.f2997a = getDevinfo("AppId");
            SSDKLog.b().a("Try to use the dev info of QZone, this will cause Id and SortId field are always 0.", new Object[0]);
        }
    }

    public void isClientValid(ShareSDKCallback<Boolean> shareSDKCallback) {
        try {
            cn.sharesdk.tencent.qq.utils.a aVarA = cn.sharesdk.tencent.qq.utils.a.a(this);
            aVarA.a(this.f2997a);
            aVarA.a(shareSDKCallback);
        } catch (Throwable th) {
            SSDKLog.b().a(th);
            if (shareSDKCallback != null) {
                shareSDKCallback.onCallback(Boolean.FALSE);
            }
        }
    }

    @Override // cn.sharesdk.framework.Platform
    protected void setNetworkDevinfo() {
        String networkDevinfo = getNetworkDevinfo("app_id", "AppId");
        this.f2997a = networkDevinfo;
        if (networkDevinfo == null || networkDevinfo.length() <= 0) {
            String networkDevinfo2 = getNetworkDevinfo(6, "app_id", "AppId");
            this.f2997a = networkDevinfo2;
            if (networkDevinfo2 == null || networkDevinfo2.length() <= 0) {
                return;
            }
            copyNetworkDevinfo(6, 24);
            this.f2997a = getNetworkDevinfo("app_id", "AppId");
            SSDKLog.b().a("Try to use the dev info of QZone, this will cause Id and SortId field are always 0.", new Object[0]);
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
    protected String uploadImageToFileServer(String str) {
        return super.uploadImageToFileServer(str);
    }

    @Override // cn.sharesdk.framework.Platform
    protected void userInfor(String str) {
        if (str == null || str.length() < 0) {
            str = this.db.getUserId();
        }
        if (str == null || str.length() < 0) {
            PlatformActionListener platformActionListener = this.listener;
            if (platformActionListener != null) {
                platformActionListener.onError(this, 8, new RuntimeException("qq account is null"));
                return;
            }
            return;
        }
        try {
            HashMap<String, Object> mapE = cn.sharesdk.tencent.qq.utils.a.a(this).e(str);
            if (mapE != null && mapE.size() > 0) {
                if (!mapE.containsKey("ret")) {
                    PlatformActionListener platformActionListener2 = this.listener;
                    if (platformActionListener2 != null) {
                        platformActionListener2.onError(this, 8, new Throwable("QQ userInfo no ret"));
                        return;
                    }
                    return;
                }
                if (((Integer) mapE.get("ret")).intValue() != 0) {
                    if (this.listener != null) {
                        this.listener.onError(this, 8, new Throwable(new Hashon().fromHashMap(mapE)));
                        return;
                    }
                    return;
                }
                if (str == this.db.getUserId()) {
                    this.db.put("nickname", String.valueOf(mapE.get("nickname")));
                    if (mapE.containsKey("figureurl_qq_2")) {
                        this.db.put(RemoteMessageConst.Notification.ICON, String.valueOf(mapE.get("figureurl_qq_2")));
                    } else if (mapE.containsKey("figureurl_qq_1")) {
                        this.db.put(RemoteMessageConst.Notification.ICON, String.valueOf(mapE.get("figureurl_qq_1")));
                    }
                    if (mapE.containsKey("figureurl_2")) {
                        this.db.put("iconQzone", String.valueOf(mapE.get("figureurl_2")));
                    } else if (mapE.containsKey("figureurl_1")) {
                        this.db.put("iconQzone", String.valueOf(mapE.get("figureurl_1")));
                    } else if (mapE.containsKey("figureurl")) {
                        this.db.put("iconQzone", String.valueOf(mapE.get("figureurl")));
                    }
                    this.db.put("secretType", String.valueOf(mapE.get("is_yellow_vip")));
                    if (String.valueOf(mapE.get("is_yellow_vip")).equals("1")) {
                        this.db.put("snsUserLevel", String.valueOf(mapE.get(MapBundleKey.MapObjKey.OBJ_LEVEL)));
                    }
                    String strValueOf = String.valueOf(mapE.get("gender"));
                    int stringRes = ResHelper.getStringRes(MobSDK.getContext(), "ssdk_gender_male");
                    int stringRes2 = ResHelper.getStringRes(MobSDK.getContext(), "ssdk_gender_female");
                    if (strValueOf.equals(MobSDK.getContext().getString(stringRes))) {
                        this.db.put("gender", "0");
                    } else if (strValueOf.equals(MobSDK.getContext().getString(stringRes2))) {
                        this.db.put("gender", "1");
                    } else {
                        this.db.put("gender", "2");
                    }
                }
                if (this.listener != null) {
                    if (this.db.get("userTags") != null) {
                        mapE.put("userTags", this.db.get("userTags"));
                    }
                    this.listener.onComplete(this, 8, mapE);
                    return;
                }
                return;
            }
            PlatformActionListener platformActionListener3 = this.listener;
            if (platformActionListener3 != null) {
                platformActionListener3.onError(this, 8, new Throwable("QQ userInfo null"));
            }
        } catch (Throwable th) {
            PlatformActionListener platformActionListener4 = this.listener;
            if (platformActionListener4 != null) {
                platformActionListener4.onError(this, 8, th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(cn.sharesdk.tencent.qq.utils.a aVar, String str, String str2, String str3, String str4, String str5, String str6, boolean z, int i, String str7, String str8, String str9, int i2, final Platform.ShareParams shareParams) {
        try {
            aVar.a(str, str2, str3, str4, str5, str6, new PlatformActionListener() { // from class: cn.sharesdk.tencent.qq.QQ.3
                @Override // cn.sharesdk.framework.PlatformActionListener
                public void onCancel(Platform platform, int i3) {
                    if (((Platform) QQ.this).listener != null) {
                        ((Platform) QQ.this).listener.onCancel(QQ.this, 9);
                    }
                }

                @Override // cn.sharesdk.framework.PlatformActionListener
                public void onComplete(Platform platform, int i3, HashMap<String, Object> map) {
                    HashMap<String, Object> map2 = new HashMap<>();
                    map2.put("ShareParams", shareParams);
                    if (((Platform) QQ.this).listener != null) {
                        ((Platform) QQ.this).listener.onComplete(QQ.this, 9, map2);
                    }
                }

                @Override // cn.sharesdk.framework.PlatformActionListener
                public void onError(Platform platform, int i3, Throwable th) {
                    if (((Platform) QQ.this).listener != null) {
                        ((Platform) QQ.this).listener.onError(QQ.this, 9, th);
                    }
                }
            }, z, i, str7, str8, str9, i2, this.isClientValid);
        } catch (Throwable th) {
            PlatformActionListener platformActionListener = this.listener;
            if (platformActionListener != null) {
                platformActionListener.onError(this, 9, th);
            }
        }
    }
}
