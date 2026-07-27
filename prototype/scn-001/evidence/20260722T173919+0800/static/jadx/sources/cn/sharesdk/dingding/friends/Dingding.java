package cn.sharesdk.dingding.friends;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import anetwork.channel.util.RequestConstant;
import cn.sharesdk.framework.Platform;
import cn.sharesdk.framework.PlatformActionListener;
import cn.sharesdk.framework.authorize.AuthorizeListener;
import cn.sharesdk.framework.b.b.f;
import cn.sharesdk.framework.utils.SSDKLog;
import com.mob.tools.utils.Hashon;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class Dingding extends Platform {
    public static final String NAME = "Dingding";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f2609a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f2610b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f2611c;
    private boolean d;

    @Override // cn.sharesdk.framework.Platform
    protected boolean checkAuthorize(int i, Object obj) {
        if (i == 9) {
            return true;
        }
        if (this.db.get("tmp_auth_code") != null && this.db.get("tmp_auth_code").length() > 0) {
            return true;
        }
        innerAuthorize(i, obj);
        return false;
    }

    @Override // cn.sharesdk.framework.Platform
    protected void doAuthorize(String[] strArr) {
        if (TextUtils.isEmpty(this.f2609a) || TextUtils.isEmpty(this.f2611c)) {
            if (this.listener != null) {
                this.listener.onError(this, 1, new Throwable("The params of appId or redirectUrl is empty"));
                return;
            }
            return;
        }
        d dVarC = d.c();
        dVarC.a(this);
        dVarC.a(this.f2609a);
        dVarC.c(this.f2611c);
        dVarC.a(new AuthorizeListener() { // from class: cn.sharesdk.dingding.friends.Dingding.1
            @Override // cn.sharesdk.framework.authorize.AuthorizeListener
            public void onCancel() {
                if (((Platform) Dingding.this).listener != null) {
                    ((Platform) Dingding.this).listener.onCancel(Dingding.this, 1);
                }
            }

            @Override // cn.sharesdk.framework.authorize.AuthorizeListener
            public void onComplete(Bundle bundle) {
                ((Platform) Dingding.this).db.put("tmp_auth_code", bundle.getString("tmp_auth_code"));
                Dingding.this.afterRegister(1, null);
            }

            @Override // cn.sharesdk.framework.authorize.AuthorizeListener
            public void onError(Throwable th) {
                if (((Platform) Dingding.this).listener != null) {
                    ((Platform) Dingding.this).listener.onError(Dingding.this, 1, th);
                }
            }
        });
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
        shareParams.set(com.umeng.ccg.a.j, 0);
        cn.sharesdk.dingding.utils.c cVarA = cn.sharesdk.dingding.utils.c.a();
        cVarA.a(this.f2609a);
        cn.sharesdk.dingding.utils.b bVar = new cn.sharesdk.dingding.utils.b(this);
        bVar.a(shareParams, this.listener);
        if (!this.d) {
            try {
                cVarA.a(bVar);
                return;
            } catch (Throwable th) {
                if (this.listener != null) {
                    this.listener.onError(this, 9, th);
                    return;
                }
                return;
            }
        }
        try {
            cVarA.a(bVar, shareParams, this.listener);
        } catch (Throwable th2) {
            PlatformActionListener platformActionListener = this.listener;
            if (platformActionListener != null) {
                platformActionListener.onError(this, 9, th2);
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
        aVar.f2713b = shareParams.getText();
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
    protected int getPlatformId() {
        return 52;
    }

    @Override // cn.sharesdk.framework.Platform
    public int getVersion() {
        return 1;
    }

    @Override // cn.sharesdk.framework.Platform
    public boolean hasShareCallback() {
        return !this.d;
    }

    @Override // cn.sharesdk.framework.Platform
    protected void initDevInfo(String str) {
        this.f2609a = getDevinfo("AppId");
        this.f2610b = getDevinfo("AppSecret");
        this.f2611c = getDevinfo("RedirectUrl");
        this.d = RequestConstant.TRUE.equals(getDevinfo("BypassApproval"));
        String str2 = this.f2609a;
        if (str2 == null || str2.length() <= 0) {
            String devinfo = getDevinfo("DingDing", "AppId");
            this.f2609a = devinfo;
            if (devinfo == null || devinfo.length() > 0) {
                return;
            }
            copyDevinfo("DingDing", NAME);
            this.f2609a = getDevinfo("AppId");
            this.d = RequestConstant.TRUE.equals(getDevinfo("BypassApproval"));
            SSDKLog.b().d("Try to use the dev info of DingDing,this will cause Id and SortId field are always 0.", new Object[0]);
        }
    }

    @Override // cn.sharesdk.framework.Platform
    public boolean isClientValid() {
        cn.sharesdk.dingding.utils.c cVarA = cn.sharesdk.dingding.utils.c.a();
        cVarA.a(this.f2609a);
        return cVarA.b();
    }

    @Override // cn.sharesdk.framework.Platform
    protected void setNetworkDevinfo() {
        String networkDevinfo = getNetworkDevinfo("app_id", "AppId");
        this.f2609a = networkDevinfo;
        if (networkDevinfo == null || networkDevinfo.length() <= 0) {
            String networkDevinfo2 = getNetworkDevinfo(39, "app_id", "AppId");
            this.f2609a = networkDevinfo2;
            if (networkDevinfo2 == null || networkDevinfo2.length() <= 0) {
                return;
            }
            copyNetworkDevinfo(39, 52);
            this.f2609a = getNetworkDevinfo("app_id", "AppId");
            SSDKLog.b().d("Try to use the dev info of DingDing,this will cause Id and SortId field are always 0.", new Object[0]);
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
        if (TextUtils.isEmpty(this.f2609a) || TextUtils.isEmpty(this.f2610b)) {
            PlatformActionListener platformActionListener = this.listener;
            if (platformActionListener != null) {
                platformActionListener.onError(this, 8, new Throwable("The params of appId or appSecret is missing !"));
                return;
            }
            return;
        }
        d dVarC = d.c();
        dVarC.a(this.f2609a);
        dVarC.b(this.f2610b);
        dVarC.a(this);
        dVarC.a(this.listener);
        try {
            HashMap<String, Object> mapA = dVarC.a(this.db.get("tmp_auth_code"), 52);
            if (mapA != null && mapA.size() > 0) {
                if (mapA.containsKey("errcode")) {
                    int iIntValue = ((Integer) mapA.get("errcode")).intValue();
                    if (iIntValue == 40078) {
                        if (this.listener != null) {
                            HashMap<String, Object> map = new HashMap<>();
                            map.put("nick", this.db.get("nick"));
                            map.put("openid", this.db.get("openid"));
                            map.put("unionid", this.db.get("unionid"));
                            this.listener.onComplete(this, 8, map);
                            return;
                        }
                    } else if (iIntValue != 0) {
                        if (this.listener != null) {
                            this.listener.onError(this, 8, new Throwable(new Hashon().fromHashMap(mapA)));
                            return;
                        }
                        return;
                    }
                }
                if (mapA.containsKey("user_info")) {
                    HashMap map2 = (HashMap) mapA.get("user_info");
                    if (map2.containsKey("nick")) {
                        this.db.put("nick", String.valueOf(map2.get("nick")));
                    }
                    if (map2.containsKey("openid")) {
                        this.db.put("openid", String.valueOf(map2.get("openid")));
                    }
                    if (map2.containsKey("unionid")) {
                        this.db.put("unionid", String.valueOf(map2.get("unionid")));
                    }
                }
                PlatformActionListener platformActionListener2 = this.listener;
                if (platformActionListener2 != null) {
                    platformActionListener2.onComplete(this, 8, mapA);
                    return;
                }
                return;
            }
            if (this.listener != null) {
                this.listener.onError(this, 8, new Throwable("Dingding get userInfor is null"));
            }
        } catch (Throwable th) {
            this.listener.onError(this, 8, th);
        }
    }
}
