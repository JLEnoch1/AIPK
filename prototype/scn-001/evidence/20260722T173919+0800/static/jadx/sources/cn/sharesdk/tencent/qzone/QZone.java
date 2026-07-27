package cn.sharesdk.tencent.qzone;

import android.os.Bundle;
import android.text.TextUtils;
import anetwork.channel.util.RequestConstant;
import cn.sharesdk.framework.Platform;
import cn.sharesdk.framework.PlatformActionListener;
import cn.sharesdk.framework.ShareSDKCallback;
import cn.sharesdk.framework.a.b.j;
import cn.sharesdk.framework.authorize.AuthorizeListener;
import cn.sharesdk.framework.utils.SSDKLog;
import cn.sharesdk.framework.utils.g;
import cn.sharesdk.tencent.qzone.utils.QQClientNotExistException;
import cn.sharesdk.tencent.qzone.utils.b;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.mob.MobSDK;
import com.mob.tools.utils.BitmapHelper;
import com.mob.tools.utils.Hashon;
import com.mob.tools.utils.ResHelper;
import java.io.File;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class QZone extends Platform {
    public static final String NAME = "QZone";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f3035a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f3036b;

    @Override // cn.sharesdk.framework.Platform
    protected boolean checkAuthorize(int i, Object obj) {
        b bVarA = b.a(this);
        if (this.isClientValid && this.f3036b && i == 9) {
            return true;
        }
        if (!isAuthValid() && i != 9) {
            innerAuthorize(i, obj);
            return false;
        }
        bVarA.a(this.f3035a);
        bVarA.b(this.db.getUserId());
        bVarA.c(this.db.getToken());
        return true;
    }

    @Override // cn.sharesdk.framework.Platform
    protected void doAuthorize(String[] strArr) {
        final b bVarA = b.a(this);
        bVarA.a(this.f3035a);
        bVarA.a(strArr);
        bVarA.a(new AuthorizeListener() { // from class: cn.sharesdk.tencent.qzone.QZone.1
            @Override // cn.sharesdk.framework.authorize.AuthorizeListener
            public void onCancel() {
                if (((Platform) QZone.this).listener != null) {
                    ((Platform) QZone.this).listener.onCancel(QZone.this, 1);
                }
            }

            @Override // cn.sharesdk.framework.authorize.AuthorizeListener
            public void onComplete(Bundle bundle) {
                String string = bundle.getString("open_id");
                String string2 = bundle.getString("access_token");
                String string3 = bundle.getString("expires_in");
                ((Platform) QZone.this).db.putToken(string2);
                ((Platform) QZone.this).db.putTokenSecret("");
                try {
                    ((Platform) QZone.this).db.putExpiresIn(ResHelper.parseLong(string3));
                } catch (Throwable th) {
                    SSDKLog.b().a(th);
                }
                ((Platform) QZone.this).db.putUserId(string);
                String string4 = bundle.getString("pf");
                String string5 = bundle.getString("pfkey");
                String string6 = bundle.getString("pay_token");
                ((Platform) QZone.this).db.put("pf", string4);
                ((Platform) QZone.this).db.put("pfkey", string5);
                ((Platform) QZone.this).db.put("pay_token", string6);
                bVarA.b(string);
                bVarA.c(string2);
                bVarA.a();
                QZone.this.afterRegister(1, null);
            }

            @Override // cn.sharesdk.framework.authorize.AuthorizeListener
            public void onError(Throwable th) {
                if (((Platform) QZone.this).listener != null) {
                    ((Platform) QZone.this).listener.onError(QZone.this, 1, th);
                }
            }
        }, isSSODisable());
    }

    @Override // cn.sharesdk.framework.Platform
    protected void doCustomerProtocol(String str, String str2, int i, HashMap<String, Object> map, HashMap<String, String> map2) {
        HashMap<String, Object> mapA = b.a(this).a(str, str2, map, map2);
        if (mapA == null || mapA.size() <= 0) {
            PlatformActionListener platformActionListener = this.listener;
            if (platformActionListener != null) {
                platformActionListener.onError(this, i, new Throwable());
                return;
            }
            return;
        }
        if (!mapA.containsKey("ret")) {
            PlatformActionListener platformActionListener2 = this.listener;
            if (platformActionListener2 != null) {
                platformActionListener2.onError(this, i, new Throwable());
                return;
            }
            return;
        }
        if (((Integer) mapA.get("ret")).intValue() != 0) {
            if (this.listener != null) {
                this.listener.onError(this, i, new Throwable(new Hashon().fromHashMap(mapA)));
                return;
            }
            return;
        }
        PlatformActionListener platformActionListener3 = this.listener;
        if (platformActionListener3 != null) {
            platformActionListener3.onComplete(this, i, mapA);
        }
    }

    @Override // cn.sharesdk.framework.Platform
    protected void doShare(Platform.ShareParams shareParams) {
        b.a(this);
        SSDKLog.b().a("QZone start Share with Appid:" + this.f3035a + "bypassApproval:" + this.f3036b, new Object[0]);
        SSDKLog sSDKLogB = SSDKLog.b();
        StringBuilder sb = new StringBuilder();
        sb.append("QZone ShareParams:");
        sb.append(shareParams.toString());
        sSDKLogB.a(sb.toString(), new Object[0]);
        if (!this.isClientValid || !this.f3036b) {
            if (shareParams.isShareTencentWeibo()) {
                b(shareParams);
                return;
            } else {
                c(shareParams);
                return;
            }
        }
        try {
            a(shareParams);
        } catch (Throwable th) {
            if (this.listener != null) {
                this.listener.onError(this, 9, th);
            }
        }
    }

    @Override // cn.sharesdk.framework.Platform
    protected HashMap<String, Object> filterFriendshipInfo(int i, HashMap<String, Object> map) {
        return null;
    }

    protected j.a filterShareContent(Platform.ShareParams shareParams, HashMap<String, Object> map) {
        j.a aVar = new j.a();
        aVar.b = shareParams.getText();
        String imageUrl = shareParams.getImageUrl();
        String imagePath = shareParams.getImagePath();
        if (imagePath != null) {
            aVar.e.add(imagePath);
        } else if (map.get("large_url") != null) {
            aVar.d.add(String.valueOf(map.get("large_url")));
        } else if (map.get("small_url") != null) {
            aVar.d.add(String.valueOf(map.get("small_url")));
        } else if (imageUrl != null) {
            aVar.d.add(imageUrl);
        }
        String titleUrl = shareParams.getTitleUrl();
        if (titleUrl != null) {
            aVar.c.add(titleUrl);
        }
        HashMap map2 = new HashMap();
        map2.put("title", shareParams.getTitle());
        map2.put("titleUrl", shareParams.getTitleUrl());
        map2.put("site", shareParams.getSite());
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
        return 6;
    }

    @Override // cn.sharesdk.framework.Platform
    public int getVersion() {
        return 2;
    }

    @Override // cn.sharesdk.framework.Platform
    public boolean hasShareCallback() {
        return true;
    }

    @Override // cn.sharesdk.framework.Platform
    protected void initDevInfo(String str) {
        this.f3035a = getDevinfo("AppId");
        this.f3036b = RequestConstant.TRUE.equals(getDevinfo("BypassApproval"));
        String str2 = this.f3035a;
        if (str2 == null || str2.length() <= 0) {
            String devinfo = getDevinfo("QQ", "AppId");
            this.f3035a = devinfo;
            if (devinfo == null || devinfo.length() <= 0) {
                return;
            }
            copyDevinfo("QQ", NAME);
            this.f3035a = getDevinfo("AppId");
            SSDKLog.b().a("Try to use the dev info of QQ, this will cause Id and SortId field are always 0.", new Object[0]);
        }
    }

    public void isClientValid(ShareSDKCallback<Boolean> shareSDKCallback) {
        try {
            b bVarA = b.a(this);
            bVarA.a(this.f3035a);
            bVarA.a(shareSDKCallback);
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
        this.f3035a = networkDevinfo;
        if (networkDevinfo == null || networkDevinfo.length() <= 0) {
            String networkDevinfo2 = getNetworkDevinfo(24, "app_id", "AppId");
            this.f3035a = networkDevinfo2;
            if (networkDevinfo2 == null || networkDevinfo2.length() <= 0) {
                return;
            }
            copyNetworkDevinfo(24, 6);
            this.f3035a = getNetworkDevinfo("app_id", "AppId");
            SSDKLog.b().a("Try to use the dev info of QQ, this will cause Id and SortId field are always 0.", new Object[0]);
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
            HashMap<String, Object> mapD = b.a(this).d(str);
            if (mapD != null && mapD.size() > 0) {
                if (!mapD.containsKey("ret")) {
                    PlatformActionListener platformActionListener2 = this.listener;
                    if (platformActionListener2 != null) {
                        platformActionListener2.onError(this, 8, new Throwable());
                        return;
                    }
                    return;
                }
                if (((Integer) mapD.get("ret")).intValue() != 0) {
                    if (this.listener != null) {
                        this.listener.onError(this, 8, new Throwable(new Hashon().fromHashMap(mapD)));
                        return;
                    }
                    return;
                }
                if (str == this.db.getUserId()) {
                    this.db.put("nickname", String.valueOf(mapD.get("nickname")));
                    if (mapD.containsKey("figureurl_qq_2")) {
                        this.db.put("iconQQ", String.valueOf(mapD.get("figureurl_qq_2")));
                    } else if (mapD.containsKey("figureurl_qq_1")) {
                        this.db.put("iconQQ", String.valueOf(mapD.get("figureurl_qq_1")));
                    }
                    if (mapD.containsKey("figureurl_2")) {
                        this.db.put(RemoteMessageConst.Notification.ICON, String.valueOf(mapD.get("figureurl_2")));
                    } else if (mapD.containsKey("figureurl_1")) {
                        this.db.put(RemoteMessageConst.Notification.ICON, String.valueOf(mapD.get("figureurl_1")));
                    } else if (mapD.containsKey("figureurl")) {
                        this.db.put(RemoteMessageConst.Notification.ICON, String.valueOf(mapD.get("figureurl")));
                    }
                    this.db.put("secretType", String.valueOf(mapD.get("is_yellow_vip")));
                    if (String.valueOf(mapD.get("is_yellow_vip")).equals("1")) {
                        this.db.put("snsUserLevel", String.valueOf(mapD.get(MapBundleKey.MapObjKey.OBJ_LEVEL)));
                    }
                    String strValueOf = String.valueOf(mapD.get("gender"));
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
                        mapD.put("userTags", this.db.get("userTags"));
                    }
                    this.listener.onComplete(this, 8, mapD);
                    return;
                }
                return;
            }
            PlatformActionListener platformActionListener3 = this.listener;
            if (platformActionListener3 != null) {
                platformActionListener3.onError(this, 8, new Throwable());
            }
        } catch (Throwable th) {
            PlatformActionListener platformActionListener4 = this.listener;
            if (platformActionListener4 != null) {
                platformActionListener4.onError(this, 8, th);
            }
        }
    }

    private void b(final Platform.ShareParams shareParams) {
        String imageUrl = shareParams.getImageUrl();
        final String imagePath = shareParams.getImagePath();
        final boolean zIsShareTencentWeibo = shareParams.isShareTencentWeibo();
        try {
            if (TextUtils.isEmpty(imagePath) && !TextUtils.isEmpty(imageUrl)) {
                shareParams.setImagePath(BitmapHelper.downloadBitmap(MobSDK.getContext(), imageUrl));
                doShare(shareParams);
                return;
            }
            if (!isAuthValid()) {
                final PlatformActionListener platformActionListener = getPlatformActionListener();
                setPlatformActionListener(new PlatformActionListener() { // from class: cn.sharesdk.tencent.qzone.QZone.2
                    @Override // cn.sharesdk.framework.PlatformActionListener
                    public void onCancel(Platform platform, int i) {
                        PlatformActionListener platformActionListener2 = platformActionListener;
                        if (platformActionListener2 != null) {
                            platformActionListener2.onCancel(platform, 9);
                        }
                    }

                    @Override // cn.sharesdk.framework.PlatformActionListener
                    public void onComplete(Platform platform, int i, HashMap<String, Object> map) {
                        QZone.this.setPlatformActionListener(platformActionListener);
                        QZone.this.doShare(shareParams);
                    }

                    @Override // cn.sharesdk.framework.PlatformActionListener
                    public void onError(Platform platform, int i, Throwable th) {
                        PlatformActionListener platformActionListener2 = platformActionListener;
                        if (platformActionListener2 != null) {
                            platformActionListener2.onError(platform, 9, th);
                        }
                    }
                });
                authorize();
                return;
            }
            String text = shareParams.getText();
            if (!TextUtils.isEmpty(text)) {
                getShortLintk(text, false, new ShareSDKCallback<String>() { // from class: cn.sharesdk.tencent.qzone.QZone.3
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public void onCallback(String str) {
                        try {
                            shareParams.setText(str);
                            b bVarA = b.a(QZone.this);
                            HashMap<String, Object> mapB = zIsShareTencentWeibo ? bVarA.b(imagePath, str) : bVarA.a(imagePath, str);
                            if (mapB == null && ((Platform) QZone.this).listener != null) {
                                ((Platform) QZone.this).listener.onError(QZone.this, 9, new Throwable("response is empty"));
                            }
                            mapB.put("ShareParams", shareParams);
                            if (((Platform) QZone.this).listener != null) {
                                ((Platform) QZone.this).listener.onComplete(QZone.this, 9, mapB);
                            }
                        } catch (Throwable th) {
                            if (((Platform) QZone.this).listener != null) {
                                ((Platform) QZone.this).listener.onError(QZone.this, 9, th);
                            }
                        }
                    }
                });
                return;
            }
            PlatformActionListener platformActionListener2 = this.listener;
            if (platformActionListener2 != null) {
                platformActionListener2.onError(this, 9, new Throwable("share params' value of text is empty!"));
            }
        } catch (Throwable th) {
            PlatformActionListener platformActionListener3 = this.listener;
            if (platformActionListener3 != null) {
                platformActionListener3.onError(this, 9, th);
            }
        }
    }

    private void c(final Platform.ShareParams shareParams) {
        try {
            String imageUrl = shareParams.getImageUrl();
            String imagePath = shareParams.getImagePath();
            if (!this.isClientValid) {
                PlatformActionListener platformActionListener = this.listener;
                if (platformActionListener != null) {
                    platformActionListener.onError(this, 9, new QQClientNotExistException());
                    return;
                }
                return;
            }
            String str = (TextUtils.isEmpty(imagePath) || !new File(imagePath).exists()) ? imageUrl : imagePath;
            String title = shareParams.getTitle();
            String titleUrl = shareParams.getTitleUrl();
            String site = shareParams.getSite();
            String text = shareParams.getText();
            String filePath = shareParams.getFilePath();
            String[] imageArray = shareParams.getImageArray();
            int shareType = shareParams.getShareType();
            String qQMiniProgramAppid = shareParams.getQQMiniProgramAppid();
            String qQMiniProgramPath = shareParams.getQQMiniProgramPath();
            String qQMiniProgramType = shareParams.getQQMiniProgramType();
            String imageUrl2 = shareParams.getImageUrl();
            b bVarA = b.a(this);
            bVarA.a(shareParams.isDisableNewTask());
            PlatformActionListener platformActionListener2 = new PlatformActionListener() { // from class: cn.sharesdk.tencent.qzone.QZone.4
                @Override // cn.sharesdk.framework.PlatformActionListener
                public void onCancel(Platform platform, int i) {
                    if (((Platform) QZone.this).listener != null) {
                        ((Platform) QZone.this).listener.onCancel(QZone.this, 9);
                    }
                }

                @Override // cn.sharesdk.framework.PlatformActionListener
                public void onComplete(Platform platform, int i, HashMap<String, Object> map) {
                    if (((Platform) QZone.this).listener != null) {
                        map.put("ShareParams", shareParams);
                        ((Platform) QZone.this).listener.onComplete(QZone.this, 9, map);
                    }
                }

                @Override // cn.sharesdk.framework.PlatformActionListener
                public void onError(Platform platform, int i, Throwable th) {
                    if (((Platform) QZone.this).listener != null) {
                        ((Platform) QZone.this).listener.onError(QZone.this, 9, th);
                    }
                }
            };
            if (imagePath != null || str != null || imageArray == null) {
                bVarA.a(shareType, title, titleUrl, text, str, site, filePath, qQMiniProgramAppid, qQMiniProgramPath, qQMiniProgramType, imageUrl2, platformActionListener2);
                return;
            }
            if (imageArray.length != 0) {
                bVarA.a(imageArray, platformActionListener2);
                return;
            }
            PlatformActionListener platformActionListener3 = this.listener;
            if (platformActionListener3 != null) {
                platformActionListener3.onError(this, 9, new Throwable("imageArray is Empty"));
            }
        } catch (Throwable th) {
            PlatformActionListener platformActionListener4 = this.listener;
            if (platformActionListener4 != null) {
                platformActionListener4.onError(this, 9, th);
            }
        }
    }

    private void a(Platform.ShareParams shareParams) throws Throwable {
        g gVar = new g();
        gVar.a("com.qzone", "com.qzonex.module.operation.ui.QZonePublishMoodActivity");
        gVar.a(shareParams, this);
        HashMap<String, Object> map = new HashMap<>();
        map.put("ShareParams", shareParams);
        this.listener.onComplete(this, 9, map);
    }
}
