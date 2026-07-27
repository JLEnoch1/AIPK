package cn.sharesdk.framework;

import android.graphics.Bitmap;
import android.net.Uri;
import android.text.TextUtils;
import anetwork.channel.util.RequestConstant;
import cn.sharesdk.framework.AgreementDialog;
import cn.sharesdk.framework.Platform;
import cn.sharesdk.framework.ProvicyCanContinue;
import cn.sharesdk.framework.loopshare.MoblinkActionListener;
import cn.sharesdk.framework.utils.SSDKLog;
import cn.sharesdk.onekeyshare.OnekeyShare;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.mob.MobSDK;
import com.mob.commons.ForbThrowable;
import com.mob.commons.dialog.PolicyThrowable;
import com.mob.tools.utils.Data;
import com.mob.tools.utils.ResHelper;
import java.lang.reflect.Field;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Platform f2740a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private PlatformDb f2741b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private d f2742c;
    private int d;
    private int e;
    private boolean f;
    private boolean g = true;
    private boolean h;

    public f(Platform platform) {
        this.f2740a = platform;
        String name = platform.getName();
        this.f2741b = new PlatformDb(name, platform.getVersion());
        a(name);
        this.f2742c = new d();
        c.a();
    }

    private String b(int i) {
        if (i == 1) {
            return "ACTION_AUTHORIZING";
        }
        if (i == 2) {
            return "ACTION_GETTING_FRIEND_LIST";
        }
        switch (i) {
            case 5:
                return "ACTION_SENDING_DIRECT_MESSAGE";
            case 6:
                return "ACTION_FOLLOWING_USER";
            case 7:
                return "ACTION_TIMELINE";
            case 8:
                return "ACTION_USER_INFOR";
            case 9:
                return "ACTION_SHARE";
            case 10:
                return "ACTION_GETTING_BILATERAL_LIST";
            case 11:
                return "ACTION_GETTING_FOLLOWER_LIST";
            default:
                return "ACTION_CUSTOMER";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean j() {
        if (ShareSDK.a()) {
            this.g = !RequestConstant.FALSE.equals(a(this.f2740a.getPlatformId(), "covert_url", (String) null));
            this.f2740a.setNetworkDevinfo();
            return true;
        }
        try {
            if (!ShareSDK.b()) {
                return false;
            }
            this.g = !RequestConstant.FALSE.equals(a(this.f2740a.getPlatformId(), "covert_url", (String) null));
            this.f2740a.setNetworkDevinfo();
            return true;
        } catch (Throwable th) {
            SSDKLog.b().w(th);
            return false;
        }
    }

    private String k() {
        StringBuilder sb = new StringBuilder();
        try {
            if ("TencentWeibo".equals(this.f2740a.getName())) {
                SSDKLog.b().i("user id %s ==>>", g().getUserName());
                sb.append(Data.urlEncode(g().getUserName(), "utf-8"));
            } else {
                sb.append(Data.urlEncode(g().getUserId(), "utf-8"));
            }
            sb.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
            sb.append(Data.urlEncode(g().get("secretType"), "utf-8"));
            sb.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
            sb.append(Data.urlEncode(g().get("gender"), "utf-8"));
            sb.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
            sb.append(Data.urlEncode(g().get("birthday"), "utf-8"));
            sb.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
            sb.append(Data.urlEncode(g().get("educationJSONArrayStr"), "utf-8"));
            sb.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
            sb.append(Data.urlEncode(g().get("workJSONArrayStr"), "utf-8"));
        } catch (Throwable th) {
            SSDKLog.b().w(th);
        }
        return sb.toString();
    }

    public boolean d() {
        return this.f2741b.isValid();
    }

    public boolean e() {
        return this.f;
    }

    public boolean f() {
        return this.h;
    }

    public PlatformDb g() {
        return this.f2741b;
    }

    public void h() {
        this.f2741b.removeAccount();
    }

    protected PlatformActionListener i() {
        return this.f2742c;
    }

    public PlatformActionListener c() {
        return this.f2742c.a();
    }

    public String d(String str) {
        return ShareSDK.a(str);
    }

    public int b() {
        return this.e;
    }

    protected void c(final int i, final Object obj) {
        new Thread(a(i)) { // from class: cn.sharesdk.framework.f.3
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                try {
                } catch (Throwable th) {
                    SSDKLog.b().w("newThreadJob  " + th);
                }
                if (MobSDK.isForb() || !a.a()) {
                    return;
                }
                try {
                    int iIsAuth = MobSDK.isAuth();
                    if (iIsAuth == 1 || iIsAuth == 2) {
                        f.this.j();
                        SSDKLog.b().w("用户使用的是无弹框隐私版本 newThreadJob 001");
                        return;
                    }
                    return;
                } catch (Throwable th2) {
                    f.this.j();
                    SSDKLog.b().w("用户使用的是去二次弹框之前的版本 newThreadJob 001 " + th2);
                    return;
                }
                SSDKLog.b().w("newThreadJob  " + th);
            }
        }.start();
        new Thread() { // from class: cn.sharesdk.framework.f.4
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                try {
                    if (MobSDK.isForb()) {
                        f fVar = f.this;
                        fVar.a(fVar.f2742c, i);
                        return;
                    }
                    try {
                        try {
                            int iIsAuth = MobSDK.isAuth();
                            if (iIsAuth == 1 || iIsAuth == 2) {
                                if (!a.a()) {
                                    f fVar2 = f.this;
                                    fVar2.b(fVar2.f2742c, i);
                                } else if (f.this.f2740a.checkAuthorize(i, obj)) {
                                    f.this.b(i, obj);
                                    SSDKLog.b().w("用户使用的是无弹框隐私版本 newThreadJob 002");
                                }
                            } else if (f.this.f2742c != null) {
                                f.this.f2742c.onError(f.this.f2740a, i, new PolicyThrowable());
                            }
                        } catch (Throwable th) {
                            if (!a.a()) {
                                f fVar3 = f.this;
                                fVar3.b(fVar3.f2742c, i);
                            } else if (f.this.f2740a.checkAuthorize(i, obj)) {
                                f.this.b(i, obj);
                            }
                            SSDKLog.b().w("用户使用的是非隐私版本 newThreadJob 002 " + th);
                        }
                    } catch (Throwable unused) {
                        ProvicyCanContinue.a().a(new ProvicyCanContinue.OnBusinessListener() { // from class: cn.sharesdk.framework.f.4.1
                            @Override // cn.sharesdk.framework.ProvicyCanContinue.OnBusinessListener
                            public void onContinue() {
                                if (a.a()) {
                                    Platform platform = f.this.f2740a;
                                    AnonymousClass4 anonymousClass4 = AnonymousClass4.this;
                                    if (platform.checkAuthorize(i, obj)) {
                                        AnonymousClass4 anonymousClass42 = AnonymousClass4.this;
                                        f.this.b(i, obj);
                                    }
                                } else {
                                    f fVar4 = f.this;
                                    fVar4.b(fVar4.f2742c, i);
                                }
                                SSDKLog.b().w("用户使用的是带框隐私版本 newThreadJob 002");
                            }

                            @Override // cn.sharesdk.framework.ProvicyCanContinue.OnBusinessListener
                            public void onError(Throwable th2) {
                                if (f.this.f2742c != null) {
                                    f.this.f2742c.onError(f.this.f2740a, i, th2);
                                }
                            }

                            @Override // cn.sharesdk.framework.ProvicyCanContinue.OnBusinessListener
                            public void onStop() {
                                if (f.this.f2742c != null) {
                                    f.this.f2742c.onError(f.this.f2740a, i, new PolicyThrowable());
                                }
                            }
                        });
                    }
                } catch (Throwable th2) {
                    SSDKLog.b().d("new Thread(getThreadName(action)) " + th2, new Object[0]);
                }
            }
        }.start();
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x00f6 -> B:61:0x0166). Please report as a decompilation issue!!! */
    protected void b(int i, Object obj) {
        Object obj2;
        if (i == 1) {
            d dVar = this.f2742c;
            if (dVar != null) {
                dVar.onComplete(this.f2740a, 1, null);
                return;
            }
            return;
        }
        if (i != 2) {
            switch (i) {
                case 6:
                    this.f2740a.follow((String) obj);
                    break;
                case 7:
                    Object[] objArr = (Object[]) obj;
                    this.f2740a.timeline(((Integer) objArr[0]).intValue(), ((Integer) objArr[1]).intValue(), (String) objArr[2]);
                    break;
                case 8:
                    this.f2740a.userInfor(obj != null ? (String) obj : null);
                    break;
                case 9:
                    final Platform.ShareParams shareParams = (Platform.ShareParams) obj;
                    HashMap<String, Object> map = shareParams.toMap();
                    for (Field field : shareParams.getClass().getFields()) {
                        if (map.get(field.getName()) == null) {
                            field.setAccessible(true);
                            try {
                                obj2 = field.get(shareParams);
                            } catch (Throwable th) {
                                SSDKLog.b().w(th);
                                obj2 = null;
                            }
                            if (obj2 != null) {
                                map.put(field.getName(), obj2);
                            }
                            break;
                        }
                    }
                    d dVar2 = this.f2742c;
                    if (dVar2 instanceof d) {
                        dVar2.a(this.f2740a, shareParams);
                    }
                    try {
                        if (shareParams.getLoopshareCustomParams().size() > 0 && shareParams.getLoopshareCustomParams() != null) {
                            if (this.f2740a.getName().equals("QQ")) {
                                if (!TextUtils.isEmpty(shareParams.getTitleUrl())) {
                                    ShareSDK.mobLinkGetMobID(shareParams.getLoopshareCustomParams(), new MoblinkActionListener() { // from class: cn.sharesdk.framework.f.1
                                        @Override // cn.sharesdk.framework.loopshare.MoblinkActionListener
                                        public void onError(Throwable th2) {
                                            if (f.this.f2742c != null) {
                                                f.this.f2742c.onError(f.this.f2740a, 9, th2);
                                            }
                                        }

                                        @Override // cn.sharesdk.framework.loopshare.MoblinkActionListener
                                        public void onResult(Object obj3) {
                                            if (TextUtils.isEmpty(Uri.parse(shareParams.getTitleUrl()).getEncodedQuery())) {
                                                shareParams.setTitleUrl(shareParams.getTitleUrl() + "?mobid=" + obj3);
                                            } else {
                                                shareParams.setTitleUrl(shareParams.getTitleUrl() + "&mobid=" + obj3);
                                            }
                                            new Thread() { // from class: cn.sharesdk.framework.f.1.1
                                                @Override // java.lang.Thread, java.lang.Runnable
                                                public void run() {
                                                    super.run();
                                                    f.this.f2740a.doShare(shareParams);
                                                }
                                            }.start();
                                        }
                                    });
                                } else if (this.f2742c != null) {
                                    this.f2742c.onError(this.f2740a, 9, new Throwable("TitleUrl cannot be empty if setLoopshareCustomParams is used in QQ"));
                                }
                            } else if (!TextUtils.isEmpty(shareParams.getUrl())) {
                                if (this.f2742c != null) {
                                    ShareSDK.mobLinkGetMobID(shareParams.getLoopshareCustomParams(), new MoblinkActionListener() { // from class: cn.sharesdk.framework.f.2
                                        @Override // cn.sharesdk.framework.loopshare.MoblinkActionListener
                                        public void onError(Throwable th2) {
                                            if (f.this.f2742c != null) {
                                                f.this.f2742c.onError(f.this.f2740a, 9, th2);
                                            }
                                        }

                                        @Override // cn.sharesdk.framework.loopshare.MoblinkActionListener
                                        public void onResult(Object obj3) {
                                            if (TextUtils.isEmpty(Uri.parse(shareParams.getUrl()).getEncodedQuery())) {
                                                shareParams.setUrl(shareParams.getUrl() + "?mobid=" + obj3);
                                            } else {
                                                shareParams.setUrl(shareParams.getUrl() + "&mobid=" + obj3);
                                            }
                                            new Thread() { // from class: cn.sharesdk.framework.f.2.1
                                                @Override // java.lang.Thread, java.lang.Runnable
                                                public void run() {
                                                    super.run();
                                                    f.this.f2740a.doShare(shareParams);
                                                }
                                            }.start();
                                        }
                                    });
                                }
                            } else if (this.f2742c != null) {
                                this.f2742c.onError(this.f2740a, 9, new Throwable("SetUrl cannot be empty if setLoopshareCustomParams is used"));
                            }
                        } else {
                            this.f2740a.doShare(shareParams);
                        }
                    } catch (Throwable th2) {
                        SSDKLog.b().d("PlatformImpl platform.doshare() " + th2, new Object[0]);
                    }
                    break;
                default:
                    Object[] objArr2 = (Object[]) obj;
                    this.f2740a.doCustomerProtocol(String.valueOf(objArr2[0]), String.valueOf(objArr2[1]), i, (HashMap) objArr2[2], (HashMap) objArr2[3]);
                    break;
            }
            return;
        }
        Object[] objArr3 = (Object[]) obj;
        this.f2740a.getFriendList(((Integer) objArr3[0]).intValue(), ((Integer) objArr3[1]).intValue(), (String) objArr3[2]);
    }

    public void a(String str) {
        try {
            this.d = ResHelper.parseInt(String.valueOf(ShareSDK.getDevinfo(str, "Id")).trim());
        } catch (Throwable unused) {
            if (!(this.f2740a instanceof CustomPlatform)) {
                SSDKLog.b().d(this.f2740a.getName() + " failed to parse Id, this will cause method getId() always returens 0", new Object[0]);
            }
        }
        try {
            this.e = ResHelper.parseInt(String.valueOf(ShareSDK.getDevinfo(str, "SortId")).trim());
        } catch (Throwable unused2) {
            if (!(this.f2740a instanceof CustomPlatform)) {
                SSDKLog.b().d(this.f2740a.getName() + " failed to parse SortId, this won't cause any problem, don't worry", new Object[0]);
            }
        }
        String devinfo = ShareSDK.getDevinfo(str, "Enable");
        if (devinfo == null) {
            this.h = true;
            if (!(this.f2740a instanceof CustomPlatform)) {
                SSDKLog.b().d(this.f2740a.getName() + " failed to parse Enable, this will cause platform always be enable", new Object[0]);
            }
        } else {
            this.h = RequestConstant.TRUE.equals(devinfo.trim());
        }
        this.f2740a.initDevInfo(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(Platform.ShareParams shareParams) {
        try {
            if (shareParams == null) {
                d dVar = this.f2742c;
                if (dVar != null) {
                    dVar.onError(this.f2740a, 9, new NullPointerException());
                    return;
                }
                return;
            }
            try {
                if (!shareParams.getOpenCustomEven()) {
                    ShareSDK.logDemoEvent(3, this.f2740a);
                }
            } catch (Throwable unused) {
            }
            c(9, shareParams);
        } catch (Throwable th) {
            SSDKLog.b().e(th);
        }
    }

    public void c(String str) {
        c(8, str);
    }

    public int a() {
        return this.d;
    }

    public void a(PlatformActionListener platformActionListener) {
        this.f2742c.a(platformActionListener);
    }

    public void a(boolean z) {
        this.f = z;
    }

    private String a(int i) {
        return "ShareSDK_" + this.f2740a.getName() + HXBridgeUtil.UNDERLINE_STR + b(i);
    }

    public String a(int i, String str, String str2) {
        String strA = ShareSDK.a(i, str);
        if (!TextUtils.isEmpty(strA) && !"null".equals(strA)) {
            return strA;
        }
        Platform platform = this.f2740a;
        return platform.getDevinfo(platform.getName(), str2);
    }

    public void a(int i, Object obj) {
        this.f2742c.a(this.f2740a, i, obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(d dVar, int i) {
        if (dVar != null) {
            dVar.onError(this.f2740a, i, new ForbThrowable());
        }
    }

    public void a(final Platform.ShareParams shareParams) {
        if (shareParams == null) {
            d dVar = this.f2742c;
            if (dVar != null) {
                dVar.onError(this.f2740a, 9, new NullPointerException());
                return;
            }
            return;
        }
        new Thread(a(1)) { // from class: cn.sharesdk.framework.f.5
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                try {
                    f.this.f2740a.subscribeAuth(shareParams);
                    SSDKLog.b().d(OnekeyShare.SHARESDK_TAG, "subscribeAuth start on PlatformImpl");
                } catch (Throwable th) {
                    SSDKLog.b().d(OnekeyShare.SHARESDK_TAG, " subscribeAuth catch " + th);
                }
            }
        }.start();
    }

    public void a(final String[] strArr) {
        try {
            if (MobSDK.isGppVer() && !cn.sharesdk.framework.b.a.e.a().h("no_use_gpp") && !cn.sharesdk.framework.b.a.e.a().h("gpp_ver_sent")) {
                AgreementDialog agreementDialog = new AgreementDialog();
                agreementDialog.a(new AgreementDialog.OnDialogDismiss() { // from class: cn.sharesdk.framework.f.6
                    @Override // cn.sharesdk.framework.AgreementDialog.OnDialogDismiss
                    public void consent() {
                        cn.sharesdk.framework.b.a.e.a().a(true);
                        f.this.b(strArr);
                    }

                    @Override // cn.sharesdk.framework.AgreementDialog.OnDialogDismiss
                    public void refuse() {
                        if (f.this.f2742c != null) {
                            f.this.f2742c.onError(f.this.f2740a, 21, null);
                        }
                    }
                });
                agreementDialog.show(MobSDK.getContext(), null);
            } else {
                b(strArr);
            }
        } catch (Throwable th) {
            SSDKLog.b().w(th);
            b(strArr);
        }
    }

    public void a(String str, int i, int i2) {
        c(7, new Object[]{Integer.valueOf(i), Integer.valueOf(i2), str});
    }

    public void a(int i, int i2, String str) {
        c(2, new Object[]{Integer.valueOf(i), Integer.valueOf(i2), str});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(d dVar, int i) {
        if (dVar != null) {
            dVar.onError(this.f2740a, i, new Throwable("'appkey' is illegal"));
        }
    }

    public void a(String str, String str2, short s, HashMap<String, Object> map, HashMap<String, String> map2) {
        c(s | 655360, new Object[]{str, str2, map, map2});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(final String[] strArr) {
        new Thread(a(1)) { // from class: cn.sharesdk.framework.f.7
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                try {
                } catch (Throwable th) {
                    SSDKLog.b().d("authorize(final String[] permissions) " + th, new Object[0]);
                }
                if (MobSDK.isForb() || !a.a()) {
                    return;
                }
                try {
                    int iIsAuth = MobSDK.isAuth();
                    if (iIsAuth == 1 || iIsAuth == 2) {
                        f.this.j();
                        SSDKLog.b().w("用户使用的是无弹框隐私版本 authorize 001");
                        return;
                    }
                    return;
                } catch (Throwable th2) {
                    f.this.j();
                    SSDKLog.b().w("用户使用的是去二次弹框之前的版本 authorize 001 " + th2);
                    return;
                }
                SSDKLog.b().d("authorize(final String[] permissions) " + th, new Object[0]);
            }
        }.start();
        new Thread() { // from class: cn.sharesdk.framework.f.8
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                try {
                    if (MobSDK.isForb()) {
                        f fVar = f.this;
                        fVar.a(fVar.f2742c, 1);
                        return;
                    }
                    try {
                        try {
                            int iIsAuth = MobSDK.isAuth();
                            if (iIsAuth == 1 || iIsAuth == 2) {
                                if (a.a()) {
                                    f.this.f2740a.doAuthorize(strArr);
                                } else {
                                    f fVar2 = f.this;
                                    fVar2.b(fVar2.f2742c, 1);
                                }
                            } else if (f.this.f2742c != null) {
                                f.this.f2742c.onError(f.this.f2740a, 1, new PolicyThrowable());
                            }
                        } catch (Throwable th) {
                            if (a.a()) {
                                f.this.f2740a.doAuthorize(strArr);
                            } else {
                                f fVar3 = f.this;
                                fVar3.b(fVar3.f2742c, 1);
                            }
                            SSDKLog.b().w("用户使用的是非隐私版本 authorize 002 " + th);
                        }
                    } catch (Throwable unused) {
                        ProvicyCanContinue.a().a(new ProvicyCanContinue.OnBusinessListener() { // from class: cn.sharesdk.framework.f.8.1
                            @Override // cn.sharesdk.framework.ProvicyCanContinue.OnBusinessListener
                            public void onContinue() {
                                if (a.a()) {
                                    f.this.f2740a.doAuthorize(strArr);
                                } else {
                                    f fVar4 = f.this;
                                    fVar4.b(fVar4.f2742c, 1);
                                }
                                SSDKLog.b().w("用户使用的是带弹框隐私版本 authorize 002");
                            }

                            @Override // cn.sharesdk.framework.ProvicyCanContinue.OnBusinessListener
                            public void onError(Throwable th2) {
                                if (f.this.f2742c != null) {
                                    f.this.f2742c.onError(f.this.f2740a, 1, new PolicyThrowable());
                                }
                            }

                            @Override // cn.sharesdk.framework.ProvicyCanContinue.OnBusinessListener
                            public void onStop() {
                                if (f.this.f2742c != null) {
                                    f.this.f2742c.onError(f.this.f2740a, 1, new PolicyThrowable());
                                }
                            }
                        });
                    }
                } catch (Throwable th2) {
                    SSDKLog.b().d("new Thread Platform.ACTION_AUTHORIZING " + th2, new Object[0]);
                }
            }
        }.start();
    }

    public String a(String str, boolean z) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!this.g) {
            SSDKLog.b().i("getShortLintk use time: " + (System.currentTimeMillis() - jCurrentTimeMillis), new Object[0]);
            return str;
        }
        if (TextUtils.isEmpty(str)) {
            SSDKLog.b().i("getShortLintk use time: " + (System.currentTimeMillis() - jCurrentTimeMillis), new Object[0]);
            return str;
        }
        String strA = ShareSDK.a(str, z, this.f2740a.getPlatformId(), k());
        SSDKLog.b().i("getShortLintk use time: " + (System.currentTimeMillis() - jCurrentTimeMillis), new Object[0]);
        return strA;
    }

    public void b(final Platform.ShareParams shareParams) {
        try {
            if (MobSDK.isGppVer() && !cn.sharesdk.framework.b.a.e.a().h("no_use_gpp")) {
                if (!cn.sharesdk.framework.b.a.e.a().h("gpp_ver_sent")) {
                    AgreementDialog agreementDialog = new AgreementDialog();
                    agreementDialog.a(new AgreementDialog.OnDialogDismiss() { // from class: cn.sharesdk.framework.f.9
                        @Override // cn.sharesdk.framework.AgreementDialog.OnDialogDismiss
                        public void consent() {
                            cn.sharesdk.framework.b.a.e.a().a(true);
                            f.this.c(shareParams);
                        }

                        @Override // cn.sharesdk.framework.AgreementDialog.OnDialogDismiss
                        public void refuse() {
                            if (f.this.f2742c != null) {
                                f.this.f2742c.onError(f.this.f2740a, 21, new Throwable("The user rejected the request to read the applist"));
                            }
                        }
                    });
                    agreementDialog.show(MobSDK.getContext(), null);
                    return;
                }
                c(shareParams);
                return;
            }
            c(shareParams);
        } catch (Throwable unused) {
            c(shareParams);
        }
    }

    public String a(Bitmap bitmap) {
        return ShareSDK.a(bitmap);
    }

    public void b(String str) {
        c(6, str);
    }
}
