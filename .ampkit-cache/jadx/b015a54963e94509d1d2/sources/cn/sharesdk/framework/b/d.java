package cn.sharesdk.framework.b;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import cn.sharesdk.framework.ShareSDK;
import cn.sharesdk.framework.b.b.e;
import cn.sharesdk.framework.utils.SSDKLog;
import cn.sharesdk.framework.utils.f;
import com.mob.MobSDK;
import com.mob.commons.SHARESDK;
import com.mob.commons.authorize.DeviceAuthorizer;
import com.mob.tools.utils.DeviceHelper;
import com.mob.tools.utils.FileLocker;
import java.io.File;
import java.util.Calendar;

/* JADX INFO: loaded from: classes.dex */
public class d extends f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static d f2718b;
    private Handler e;
    private boolean f;
    private long g;
    private File h;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private DeviceHelper f2719c = DeviceHelper.getInstance(MobSDK.getContext());
    private a d = a.a();
    private FileLocker i = new FileLocker();

    private d() {
        File file = new File(MobSDK.getContext().getFilesDir(), ".statistics");
        this.h = file;
        if (file.exists()) {
            return;
        }
        try {
            this.h.createNewFile();
        } catch (Exception e) {
            SSDKLog.b().d(e);
        }
    }

    private void d(cn.sharesdk.framework.b.b.c cVar) {
        try {
            this.d.a(cVar);
            cVar.h();
        } catch (Throwable th) {
            SSDKLog.b().d(th);
            SSDKLog.b().d(cVar.toString(), new Object[0]);
        }
    }

    public void b(cn.sharesdk.framework.b.b.c cVar) {
        try {
            if (MobSDK.isMob()) {
                if (this.f) {
                    c(cVar);
                    if (cVar.g()) {
                        Message message = new Message();
                        message.what = 3;
                        message.obj = cVar;
                        try {
                            this.f2888a.sendMessage(message);
                        } catch (Throwable th) {
                            SSDKLog.b().d(th);
                        }
                    } else {
                        SSDKLog.b().d("Drop event: " + cVar.toString(), new Object[0]);
                    }
                }
            }
        } catch (Throwable th2) {
            SSDKLog.b().d("logStart " + th2, new Object[0]);
        }
    }

    @Override // cn.sharesdk.framework.utils.f
    protected void c(Message message) {
        if (this.f) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.g;
            e eVar = new e();
            eVar.f2708a = jCurrentTimeMillis;
            a(eVar);
            this.f = false;
            try {
                this.e.sendEmptyMessage(1);
            } catch (Throwable th) {
                SSDKLog.b().d(th);
            }
            f2718b = null;
            this.f2888a.getLooper().quit();
        }
    }

    public static synchronized d a() {
        if (f2718b == null) {
            f2718b = new d();
        }
        return f2718b;
    }

    public void a(Handler handler) {
        this.e = handler;
    }

    @Override // cn.sharesdk.framework.utils.f
    protected void a(Message message) {
        if (this.f) {
            return;
        }
        this.f = true;
        try {
            this.i.setLockFile(this.h.getAbsolutePath());
            if (this.i.lock(false)) {
                new Thread(new Runnable() { // from class: cn.sharesdk.framework.b.d.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            d.this.d.a(DeviceAuthorizer.authorize(new SHARESDK()));
                        } catch (Exception e) {
                            SSDKLog.b().d(e);
                        }
                    }
                }).start();
                this.d.b();
                this.d.c();
                ShareSDK.setEnableAuthTag(true);
                b();
                this.f2888a.sendEmptyMessageDelayed(4, 3600000L);
            }
        } catch (Throwable th) {
            SSDKLog.b().d(th);
        }
    }

    private void c(cn.sharesdk.framework.b.b.c cVar) {
        cVar.f = this.f2719c.getDeviceKey();
        cVar.g = this.f2719c.getPackageName();
        cVar.h = this.f2719c.getAppVersion();
        cVar.i = String.valueOf(ShareSDK.SDK_VERSION_CODE);
        cVar.j = this.f2719c.getPlatformCode();
        cVar.k = this.f2719c.getDetailNetworkTypeForStatic();
        if (TextUtils.isEmpty(MobSDK.getAppkey())) {
            SSDKLog.b().w("ShareSDKCore", "Your appKey of ShareSDK is null , this will cause its data won't be count!");
        } else if (!"cn.sharesdk.demo".equals(cVar.g) && ("api20".equals(MobSDK.getAppkey()) || "androidv1101".equals(MobSDK.getAppkey()))) {
            SSDKLog.b().w("ShareSDKCore", "Your app is using the appkey of ShareSDK Demo, this will cause its data won't be count!");
        }
        cVar.l = this.f2719c.getDeviceData();
    }

    @Override // cn.sharesdk.framework.utils.f
    protected void b(Message message) {
        int i = message.what;
        if (i == 2) {
            try {
                this.d.d();
                return;
            } catch (Throwable th) {
                SSDKLog.b().d(th);
                return;
            }
        }
        if (i == 3) {
            Object obj = message.obj;
            if (obj != null) {
                d((cn.sharesdk.framework.b.b.c) obj);
                this.f2888a.removeMessages(2);
                this.f2888a.sendEmptyMessageDelayed(2, 2000L);
                return;
            }
            return;
        }
        if (i != 4) {
            return;
        }
        long jLongValue = cn.sharesdk.framework.b.a.e.a().j().longValue();
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(jLongValue);
        int i2 = calendar.get(1);
        int i3 = calendar.get(2);
        int i4 = calendar.get(5);
        calendar.setTimeInMillis(System.currentTimeMillis());
        int i5 = calendar.get(1);
        int i6 = calendar.get(2);
        int i7 = calendar.get(5);
        if (i2 != i5 || i3 != i6 || i4 != i7) {
            this.d.c();
        }
        this.f2888a.sendEmptyMessageDelayed(4, 3600000L);
    }

    public void a(final cn.sharesdk.framework.b.b.c cVar) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            new Thread() { // from class: cn.sharesdk.framework.b.d.2
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    d.this.b(cVar);
                }
            }.start();
        } else {
            b(cVar);
        }
    }

    private void b() {
        new Thread(new Runnable() { // from class: cn.sharesdk.framework.b.d.3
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
}
