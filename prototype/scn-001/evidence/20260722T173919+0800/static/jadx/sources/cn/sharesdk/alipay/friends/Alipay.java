package cn.sharesdk.alipay.friends;

import android.graphics.Bitmap;
import android.text.TextUtils;
import cn.sharesdk.alipay.utils.AlipayClientNotExistException;
import cn.sharesdk.alipay.utils.a;
import cn.sharesdk.alipay.utils.b;
import cn.sharesdk.alipay.utils.d;
import cn.sharesdk.framework.Platform;
import cn.sharesdk.framework.PlatformActionListener;
import cn.sharesdk.framework.ShareSDKCallback;
import cn.sharesdk.framework.a.b.j;
import cn.sharesdk.framework.utils.SSDKLog;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class Alipay extends Platform {
    public static final int ACTION_SEND = Integer.MAX_VALUE;
    public static final String ALIPAY_PACKAGE_NAME = "com.eg.android.AlipayGphone";
    public static final String NAME = "Alipay";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f2586a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f2587b;

    public Alipay() {
        this.pkgName = ALIPAY_PACKAGE_NAME;
    }

    private boolean c() {
        if (TextUtils.isEmpty(getDb().get("refresh_token"))) {
            return false;
        }
        a aVarA = a.a(this, 50);
        aVarA.a(this.f2586a, this.f2587b);
        return aVarA.a();
    }

    @Override // cn.sharesdk.framework.Platform
    protected boolean checkAuthorize(int i, Object obj) {
        if (this.isClientValid) {
            if (i == 9 || isAuthValid()) {
                return true;
            }
            c();
            return true;
        }
        PlatformActionListener platformActionListener = this.listener;
        if (platformActionListener == null) {
            return false;
        }
        platformActionListener.onError(this, i, new AlipayClientNotExistException());
        return false;
    }

    @Override // cn.sharesdk.framework.Platform
    protected void doAuthorize(String[] strArr) {
        afterRegister(1, null);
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
        SSDKLog.b().a("Alipay start Share with Appid:" + this.f2586a + " Uri:" + this.f2587b, new Object[0]);
        try {
            d dVarA = d.a();
            dVarA.a(this.f2586a);
            if (!this.isClientValid) {
                AlipayClientNotExistException alipayClientNotExistException = new AlipayClientNotExistException();
                PlatformActionListener platformActionListener = this.listener;
                if (platformActionListener != null) {
                    platformActionListener.onError(this, 9, alipayClientNotExistException);
                }
            }
            b bVar = new b(this);
            bVar.a(shareParams, this.listener);
            dVarA.a(bVar, 0, this.listener);
        } catch (Throwable th) {
            PlatformActionListener platformActionListener2 = this.listener;
            if (platformActionListener2 != null) {
                platformActionListener2.onError(this, 9, th);
            }
        }
    }

    @Override // cn.sharesdk.framework.Platform
    protected HashMap<String, Object> filterFriendshipInfo(int i, HashMap<String, Object> map) {
        return null;
    }

    protected j.a filterShareContent(Platform.ShareParams shareParams, HashMap<String, Object> map) {
        j.a aVar = new j.a();
        String text = shareParams.getText();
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
            aVar.c.add(url);
        }
        HashMap map2 = new HashMap();
        map2.put("title", shareParams.getTitle());
        map2.put("url", url);
        map2.put("content", text);
        map2.put("image", aVar.d);
        aVar.b = text;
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
    protected int getPlatformId() {
        return 50;
    }

    @Override // cn.sharesdk.framework.Platform
    public int getVersion() {
        return 1;
    }

    @Override // cn.sharesdk.framework.Platform
    public boolean hasShareCallback() {
        return true;
    }

    @Override // cn.sharesdk.framework.Platform
    protected void initDevInfo(String str) {
        this.f2586a = getDevinfo("AppId");
        this.f2587b = getDevinfo("RedirectUri");
        if (TextUtils.isEmpty(this.f2586a)) {
            this.f2586a = getDevinfo("AlipayMoments", "AppId");
        }
        if (TextUtils.isEmpty(this.f2587b)) {
            this.f2587b = getDevinfo("AlipayMoments", "RedirectUri");
        }
    }

    public void isClientValid(ShareSDKCallback<Boolean> shareSDKCallback) {
        try {
            d dVarA = d.a();
            dVarA.a(this.f2586a);
            dVarA.a(ALIPAY_PACKAGE_NAME, shareSDKCallback, 77);
        } catch (Throwable th) {
            SSDKLog.b().a(th);
            if (shareSDKCallback != null) {
                shareSDKCallback.onCallback(Boolean.FALSE);
            }
        }
    }

    @Override // cn.sharesdk.framework.Platform
    protected void setNetworkDevinfo() {
        this.f2586a = getNetworkDevinfo("app_id", "AppId");
        this.f2587b = getNetworkDevinfo(this.f2587b, "RedirectUri");
        if (TextUtils.isEmpty(this.f2586a)) {
            String networkDevinfo = getNetworkDevinfo(51, "app_id", "AppId");
            this.f2586a = networkDevinfo;
            if (!TextUtils.isEmpty(networkDevinfo)) {
                copyNetworkDevinfo(51, 50);
                this.f2586a = getNetworkDevinfo("app_id", "AppId");
                SSDKLog.b().a("Try to use the dev info of AlipayMoments, this will cause Id and SortId field are always 0.", new Object[0]);
            }
        }
        if (TextUtils.isEmpty(this.f2587b)) {
            String networkDevinfo2 = getNetworkDevinfo(51, "redirect_uri", "RedirectUri");
            this.f2587b = networkDevinfo2;
            if (TextUtils.isEmpty(networkDevinfo2)) {
                return;
            }
            copyNetworkDevinfo(51, 50);
            this.f2586a = getNetworkDevinfo("redirect_uri", "RedirectUri");
            SSDKLog.b().a("Try to use the dev info of AlipayMoments, this will cause Id and SortId field are always 0.", new Object[0]);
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
        PlatformActionListener platformActionListener = this.listener;
        if (platformActionListener != null) {
            platformActionListener.onCancel(this, 8);
        }
    }
}
