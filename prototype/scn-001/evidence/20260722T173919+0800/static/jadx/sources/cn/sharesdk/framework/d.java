package cn.sharesdk.framework;

import android.text.TextUtils;
import cn.sharesdk.framework.Platform;
import cn.sharesdk.framework.b.b.f;
import cn.sharesdk.framework.utils.SSDKLog;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.mob.tools.utils.Data;
import com.mob.tools.utils.Hashon;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class d implements PlatformActionListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private PlatformActionListener f2727a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private HashMap<Platform, Platform.ShareParams> f2728b = new HashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f2729c;

    d() {
    }

    private void b() {
        new Thread(new Runnable() { // from class: cn.sharesdk.framework.d.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    cn.sharesdk.framework.authorize.f.c().d();
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        }).start();
    }

    @Override // cn.sharesdk.framework.PlatformActionListener
    public void onCancel(Platform platform, int i) {
        PlatformActionListener platformActionListener = this.f2727a;
        if (platformActionListener != null) {
            platformActionListener.onCancel(platform, i);
            this.f2727a = null;
            this.f2729c = 0;
        }
    }

    @Override // cn.sharesdk.framework.PlatformActionListener
    public void onComplete(Platform platform, int i, HashMap<String, Object> map) {
        if (platform instanceof CustomPlatform) {
            PlatformActionListener platformActionListener = this.f2727a;
            if (platformActionListener != null) {
                platformActionListener.onComplete(platform, i, map);
                this.f2727a = null;
                this.f2729c = 0;
                return;
            }
            return;
        }
        if (i == 1) {
            a(platform, i, map);
            return;
        }
        if (i == 9) {
            b(platform, i, map);
            return;
        }
        PlatformActionListener platformActionListener2 = this.f2727a;
        if (platformActionListener2 != null) {
            platformActionListener2.onComplete(platform, i, map);
            if ("Wechat".equals(platform.getName())) {
                return;
            }
            int i2 = this.f2729c;
            if (i2 == 0 || i2 == i) {
                this.f2727a = null;
                this.f2729c = 0;
            }
        }
    }

    @Override // cn.sharesdk.framework.PlatformActionListener
    public void onError(Platform platform, int i, Throwable th) {
        PlatformActionListener platformActionListener = this.f2727a;
        if (platformActionListener != null) {
            platformActionListener.onError(platform, i, th);
            this.f2727a = null;
            this.f2729c = 0;
        }
    }

    private void b(Platform platform, int i, HashMap<String, Object> map) {
        HashMap<String, Object> map2;
        Platform platform2;
        Platform.ShareParams shareParamsRemove = this.f2728b.remove(platform);
        if (map != null) {
            shareParamsRemove = (Platform.ShareParams) map.remove("ShareParams");
        }
        try {
            map2 = (HashMap) map.clone();
        } catch (Throwable th) {
            SSDKLog.b().d(th);
            map2 = map;
        }
        if (shareParamsRemove != null) {
            cn.sharesdk.framework.b.b.f fVar = new cn.sharesdk.framework.b.b.f();
            fVar.n = shareParamsRemove.getCustomFlag();
            String userId = platform.getDb().getUserId();
            if (("WechatMoments".equals(platform.getName()) || "WechatFavorite".equals(platform.getName())) && TextUtils.isEmpty(userId)) {
                try {
                    platform2 = ShareSDK.getPlatform("Wechat");
                } catch (Throwable th2) {
                    SSDKLog.b().d(th2, "InnerPlatformActionListener wechat is null", new Object[0]);
                    platform2 = null;
                }
                if (platform2 != null) {
                    userId = platform2.getDb().getUserId();
                }
            } else if ("TencentWeibo".equals(platform.getName())) {
                userId = platform.getDb().get("name");
            }
            fVar.f2710b = userId;
            fVar.f2709a = platform.getPlatformId();
            f.a aVarFilterShareContent = platform.filterShareContent(shareParamsRemove, map2);
            if (aVarFilterShareContent != null) {
                fVar.f2711c = aVarFilterShareContent.f2712a;
                fVar.d = aVarFilterShareContent;
            }
            fVar.m = b(platform);
            cn.sharesdk.framework.b.d dVarA = cn.sharesdk.framework.b.d.a();
            if (dVarA != null) {
                dVarA.a(fVar);
            }
        }
        PlatformActionListener platformActionListener = this.f2727a;
        if (platformActionListener != null) {
            try {
                platformActionListener.onComplete(platform, i, map);
                this.f2727a = null;
                this.f2729c = 0;
            } catch (Throwable th3) {
                SSDKLog.b().d(th3);
            }
        }
    }

    void a(PlatformActionListener platformActionListener) {
        this.f2727a = platformActionListener;
    }

    PlatformActionListener a() {
        return this.f2727a;
    }

    public void a(Platform platform, Platform.ShareParams shareParams) {
        this.f2728b.put(platform, shareParams);
    }

    private void a(Platform platform, final int i, final HashMap<String, Object> map) {
        if (cn.sharesdk.framework.authorize.f.c().b() == null) {
            b();
        }
        final PlatformActionListener platformActionListener = this.f2727a;
        this.f2727a = new PlatformActionListener() { // from class: cn.sharesdk.framework.d.2
            @Override // cn.sharesdk.framework.PlatformActionListener
            public void onCancel(Platform platform2, int i2) {
                d.this.f2727a = platformActionListener;
                if (d.this.f2727a != null) {
                    d.this.f2727a.onComplete(platform2, i, map);
                }
            }

            @Override // cn.sharesdk.framework.PlatformActionListener
            public void onComplete(Platform platform2, int i2, HashMap<String, Object> map2) {
                d.this.f2727a = platformActionListener;
                if (d.this.f2727a != null) {
                    try {
                        if (ShareSDK.getEnableAuthTag()) {
                            String strFromHashMap = new Hashon().fromHashMap(cn.sharesdk.framework.authorize.f.c().b());
                            if (!TextUtils.isEmpty(strFromHashMap)) {
                                platform2.getDb().put("userTags", strFromHashMap);
                            }
                        }
                    } catch (Exception unused) {
                    }
                    d.this.f2727a.onComplete(platform2, i, map);
                }
                cn.sharesdk.framework.b.b.b bVar = new cn.sharesdk.framework.b.b.b();
                bVar.f2700a = platform2.getPlatformId();
                bVar.f2701b = "TencentWeibo".equals(platform2.getName()) ? platform2.getDb().get("name") : platform2.getDb().getUserId();
                bVar.f2702c = new Hashon().fromHashMap(map2);
                bVar.d = d.this.a(platform2);
                cn.sharesdk.framework.b.d dVarA = cn.sharesdk.framework.b.d.a();
                if (dVarA != null) {
                    dVarA.a(bVar);
                }
            }

            @Override // cn.sharesdk.framework.PlatformActionListener
            public void onError(Platform platform2, int i2, Throwable th) {
                SSDKLog.b().w(th);
                d.this.f2727a = platformActionListener;
                if (d.this.f2727a != null) {
                    d.this.f2727a.onComplete(platform2, i, map);
                }
            }
        };
        platform.showUser(null);
    }

    void a(Platform platform, final int i, final Object obj) {
        if (cn.sharesdk.framework.authorize.f.c().b() == null) {
            b();
        }
        this.f2729c = i;
        final PlatformActionListener platformActionListener = this.f2727a;
        this.f2727a = new PlatformActionListener() { // from class: cn.sharesdk.framework.d.3
            @Override // cn.sharesdk.framework.PlatformActionListener
            public void onCancel(Platform platform2, int i2) {
                d.this.f2727a = platformActionListener;
                if (d.this.f2727a != null) {
                    d.this.f2727a.onCancel(platform2, i);
                }
            }

            @Override // cn.sharesdk.framework.PlatformActionListener
            public void onComplete(Platform platform2, int i2, HashMap<String, Object> map) {
                if (ShareSDK.getEnableAuthTag()) {
                    String strFromHashMap = new Hashon().fromHashMap(cn.sharesdk.framework.authorize.f.c().b());
                    if (!TextUtils.isEmpty(strFromHashMap)) {
                        platform2.getDb().put("userTags", strFromHashMap);
                    }
                }
                d.this.f2727a = platformActionListener;
                platform2.afterRegister(i, obj);
            }

            @Override // cn.sharesdk.framework.PlatformActionListener
            public void onError(Platform platform2, int i2, Throwable th) {
                d.this.f2727a = platformActionListener;
                if (d.this.f2727a != null) {
                    d.this.f2727a.onError(platform2, i2, th);
                }
            }
        };
        platform.doAuthorize(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String a(Platform platform) {
        try {
        } catch (Throwable th) {
            th = th;
        }
        try {
            return a(platform.getDb(), new String[]{"nickname", RemoteMessageConst.Notification.ICON, "gender", "snsUserUrl", "resume", "secretType", "secret", "birthday", "followerCount", "favouriteCount", "shareCount", "snsregat", "snsUserLevel", "educationJSONArrayStr", "workJSONArrayStr"});
        } catch (Throwable th2) {
            th = th2;
            SSDKLog.b().w(th);
            return null;
        }
    }

    private String a(PlatformDb platformDb, String[] strArr) throws Throwable {
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        int i = 0;
        for (String str : strArr) {
            if (i > 0) {
                sb2.append('|');
                sb.append('|');
            }
            i++;
            String str2 = platformDb.get(str);
            if (!TextUtils.isEmpty(str2)) {
                sb.append(str2);
                sb2.append(Data.urlEncode(str2, "utf-8"));
            }
        }
        SSDKLog.b().i("======UserData: " + sb.toString(), new Object[0]);
        return sb2.toString();
    }

    private String b(Platform platform) {
        Platform platform2;
        PlatformDb db = platform.getDb();
        if (("WechatMoments".equals(platform.getName()) || "WechatFavorite".equals(platform.getName())) && TextUtils.isEmpty(db.getUserGender())) {
            try {
                platform2 = ShareSDK.getPlatform("Wechat");
            } catch (Throwable th) {
                SSDKLog.b().d(th, "InnerPlatformActionListener getUserDataBrief catch ", new Object[0]);
                platform2 = null;
            }
            if (platform2 != null) {
                db = platform2.getDb();
            }
        }
        try {
            return a(db, new String[]{"gender", "birthday", "secretType", "educationJSONArrayStr", "workJSONArrayStr"});
        } catch (Throwable th2) {
            SSDKLog.b().w(th2);
            return null;
        }
    }
}
