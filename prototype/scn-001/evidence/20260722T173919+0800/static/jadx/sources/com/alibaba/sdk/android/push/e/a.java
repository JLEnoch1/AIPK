package com.alibaba.sdk.android.push.e;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Log;
import anet.channel.AwcnConfig;
import anet.channel.util.AppLifecycle;
import anetwork.channel.http.NetworkSdkSetting;
import com.alibaba.sdk.android.ams.common.logger.AmsLogger;
import com.alibaba.sdk.android.ams.common.util.StringUtil;
import com.alibaba.sdk.android.error.ErrorCode;
import com.alibaba.sdk.android.push.CommonCallback;
import com.alibaba.sdk.android.push.PushControlService;
import com.alibaba.sdk.android.push.common.util.AppInfoUtil;
import com.aliyun.ams.emas.push.IReportPushArrive;
import com.bykv.vk.component.ttvideo.ILivePlayer;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.taobao.accs.ACCSClient;
import com.taobao.accs.AccsClientConfig;
import com.taobao.accs.AccsException;
import com.taobao.accs.AccsState;
import com.taobao.accs.ConnectionListener;
import com.taobao.accs.common.Constants;
import com.taobao.accs.utl.AdapterUtilityImpl;
import com.taobao.agoo.IRegister;
import com.taobao.agoo.TaobaoRegister;
import com.ut.device.UTDevice;
import io.flutter.plugins.connectivity.ConnectivityBroadcastReceiver;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class a {
    private static final AmsLogger e = AmsLogger.getLogger("MPS:AppRegister");
    private static a f = null;
    private static final IntentFilter g = new IntentFilter(ConnectivityBroadcastReceiver.CONNECTIVITY_ACTION);
    private static final IntentFilter h = new IntentFilter("android.intent.action.USER_PRESENT");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    volatile HandlerThreadC0053a<d> f3527a;
    private final b i = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    volatile boolean f3528b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    volatile boolean f3529c = false;
    volatile boolean d = true;

    /* JADX INFO: renamed from: com.alibaba.sdk.android.push.e.a$a, reason: collision with other inner class name */
    class HandlerThreadC0053a<Token> extends HandlerThread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Handler f3536a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Handler f3537b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        c<Token> f3538c;
        volatile int d;
        int e;
        private Token g;

        public HandlerThreadC0053a() {
            super("ConnectionWorker");
            this.d = 0;
            this.e = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Finally extract failed */
        public e a(Token token) {
            e eVar;
            Context contextA = com.alibaba.sdk.android.ams.common.a.a.a();
            long jCurrentTimeMillis = System.currentTimeMillis();
            try {
                try {
                    if (!com.alibaba.sdk.android.push.common.util.c.a(contextA.getApplicationContext())) {
                        this.e = 2;
                        e eVar2 = new e(com.alibaba.sdk.android.push.common.global.c.f3508a);
                        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                        try {
                            a.e.i("connState=" + this.e + ";estimatedTime=" + jCurrentTimeMillis2 + ";response{msg: " + eVar2.a().getMsg() + ", code: " + eVar2.a().getCode() + "}", null, 1);
                        } catch (Exception e) {
                            a.e.e("ut log error", e);
                        }
                        return eVar2;
                    }
                    if (this.e == 0) {
                        a.e.d("is debug：" + com.alibaba.sdk.android.push.common.global.b.d());
                        if (com.alibaba.sdk.android.push.common.global.b.d()) {
                            a.this.j();
                            a.this.i();
                        }
                        a(contextA);
                    }
                    if (com.alibaba.sdk.android.ams.common.a.a.f() && !com.alibaba.sdk.android.ams.common.a.a.b() && !com.alibaba.sdk.android.push.notification.e.a(contextA)) {
                        long jElapsedRealtime = SystemClock.elapsedRealtime();
                        while (!com.alibaba.sdk.android.push.notification.e.a(contextA) && SystemClock.elapsedRealtime() - jElapsedRealtime < ILivePlayer.RETRY_TIME_INTERVAL_DEFAULT) {
                            Thread.sleep(1000L);
                            a.e.d("wait for app come to foreground");
                        }
                        try {
                            if (!com.alibaba.sdk.android.push.notification.e.a(contextA)) {
                                AwcnConfig.setIpv6Enable(false);
                                a.e.d("APP is background, disable ipv6 test");
                            }
                        } catch (Throwable unused) {
                        }
                    }
                    int i = this.e;
                    if (i == 1) {
                        a.e.d("accs init.");
                        e eVarB = b(contextA);
                        long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis;
                        if (eVarB != null) {
                            try {
                                a.e.i("connState=" + this.e + ";estimatedTime=" + jCurrentTimeMillis3 + ";response{msg: " + eVarB.a().getMsg() + ", code: " + eVarB.a().getCode() + "}", null, 1);
                            } catch (Exception e2) {
                                a.e.e("ut log error", e2);
                            }
                        }
                        return eVarB;
                    }
                    if (i == 2) {
                        a.e.d("accs connected.setBindStop.");
                        eVar = null;
                    } else {
                        a.e.e("cant entry this block...");
                        eVar = new e(com.alibaba.sdk.android.push.common.global.c.l);
                    }
                    long jCurrentTimeMillis4 = System.currentTimeMillis() - jCurrentTimeMillis;
                    if (eVar != null) {
                        try {
                            a.e.i("connState=" + this.e + ";estimatedTime=" + jCurrentTimeMillis4 + ";response{msg: " + eVar.a().getMsg() + ", code: " + eVar.a().getCode() + "}", null, 1);
                        } catch (Exception e3) {
                            a.e.e("ut log error", e3);
                        }
                    }
                    return eVar;
                } catch (Throwable th) {
                    System.currentTimeMillis();
                    throw th;
                }
            } catch (com.alibaba.sdk.android.push.a.f e4) {
                a.e.d("Catch StopProcessException: " + e4.a() + " stack:" + Log.getStackTraceString(e4));
                e eVar3 = new e(e4.a());
                long jCurrentTimeMillis5 = System.currentTimeMillis() - jCurrentTimeMillis;
                try {
                    a.e.i("connState=" + this.e + ";estimatedTime=" + jCurrentTimeMillis5 + ";response{msg: " + eVar3.a().getMsg() + ", code: " + eVar3.a().getCode() + "}", null, 1);
                } catch (Exception e5) {
                    a.e.e("ut log error", e5);
                }
                return eVar3;
            } catch (Throwable th2) {
                a.e.d("Catch RuntimeException: " + th2.getMessage());
                e eVar4 = new e(com.alibaba.sdk.android.push.common.global.c.k.copy().msg(th2.getMessage()).detail(Log.getStackTraceString(th2)).build());
                long jCurrentTimeMillis6 = System.currentTimeMillis() - jCurrentTimeMillis;
                try {
                    a.e.i("connState=" + this.e + ";estimatedTime=" + jCurrentTimeMillis6 + ";response{msg: " + eVar4.a().getMsg() + ", code: " + eVar4.a().getCode() + "}", null, 1);
                } catch (Exception e6) {
                    a.e.e("ut log error", e6);
                }
                return eVar4;
            }
        }

        private void a(Context context) throws com.alibaba.sdk.android.push.a.f {
            a.e.d("load utdid: " + UTDevice.getUtdid(context));
            com.alibaba.sdk.android.ams.common.b.b bVarA = com.alibaba.sdk.android.ams.common.b.c.a();
            String strC = bVarA.c();
            a.e.d("vip init.");
            String strB = bVarA.b();
            if (!StringUtil.isEmpty(strB) && !StringUtil.isBlank(strC) && strC.equals(UTDevice.getUtdid(context))) {
                AmsLogger.getImportantLogger().i("Got deviceId from preference: " + strB);
                this.e = 1;
                return;
            }
            String strC2 = c();
            AmsLogger.getImportantLogger().i("Got deviceId from remote server: " + strC2);
            if (StringUtil.isEmpty(strC2)) {
                throw new com.alibaba.sdk.android.push.a.f(com.alibaba.sdk.android.push.common.global.c.g.copy().msg("获取设备ID失败").detail("getDeviceIdFromServer").build());
            }
            bVarA.a(strC2);
            bVarA.b(UTDevice.getUtdid(context));
            this.e = 1;
            AmsLogger.getImportantLogger().i("vip init success");
        }

        private e b(Context context) {
            String stateByKey;
            a.e.d("initAccsChannel...");
            NetworkSdkSetting.init(context.getApplicationContext());
            com.alibaba.sdk.android.ams.common.b.b bVarA = com.alibaba.sdk.android.ams.common.b.c.a();
            String strA = bVarA.a();
            String strD = bVarA.d();
            AmsLogger.getImportantLogger().i("register agoo appkey:" + strA);
            final com.alibaba.sdk.android.push.util.c cVar = new com.alibaba.sdk.android.push.util.c();
            final e[] eVarArr = {null};
            try {
                a.e.d("init aliyun accs. context:" + context.getPackageName() + " -- appkey:" + strA);
                ACCSClient.getAccsClient("AliyunPush").cleanLocalBindInfo();
                AppLifecycle.onForeground();
                TaobaoRegister.register(context.getApplicationContext(), "AliyunPush", strA, strD, "aliyun", new IRegister() { // from class: com.alibaba.sdk.android.push.e.a.a.2
                    @Override // com.taobao.agoo.IRegister, com.taobao.agoo.ICallback
                    public void onFailure(String str, String str2) {
                        AmsLogger.getImportantLogger().i("agoo errorcode:" + str + ";errorMsg:" + str2);
                        eVarArr[0] = new e(com.alibaba.sdk.android.push.common.global.c.a(str, str2).detail(com.taobao.agoo.a.a.c.JSON_CMD_REGISTER).build());
                        cVar.a();
                    }

                    @Override // com.taobao.agoo.IRegister
                    public void onSuccess(String str) {
                        AmsLogger.getImportantLogger().i("agoo init success.");
                        HandlerThreadC0053a.this.e = 2;
                        eVarArr[0] = new e(com.alibaba.sdk.android.push.common.global.c.f3508a);
                        cVar.a();
                    }
                });
            } catch (Throwable th) {
                a.e.e("accs config failed", th);
                eVarArr[0] = new e(com.alibaba.sdk.android.push.common.global.c.k.copy().msg(th.getMessage()).detail(Log.getStackTraceString(th)).build());
                cVar.a();
            }
            if (!com.alibaba.sdk.android.push.common.util.c.a(context.getApplicationContext())) {
                a.this.d = true;
                a.e.d("not main process");
                return new e(com.alibaba.sdk.android.push.common.global.c.n);
            }
            a.e.d("lock" + cVar.toString());
            cVar.a(MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEO_OUTPUT_FPS);
            if (eVarArr[0] == null) {
                try {
                    stateByKey = AccsState.getInstance().getStateByKey(AccsState.RECENT_ERRORS);
                } catch (Exception unused) {
                    stateByKey = "accs time out";
                }
                eVarArr[0] = new e(com.alibaba.sdk.android.push.common.global.c.o.copy().msg(stateByKey).detail("connected:" + a.this.c()).build());
            }
            AmsLogger.getImportantLogger().d("register agoo result " + eVarArr[0].a());
            return eVarArr[0];
        }

        private String c() {
            com.alibaba.sdk.android.ams.common.b.b bVarA = com.alibaba.sdk.android.ams.common.b.c.a();
            String strG = com.alibaba.sdk.android.ams.common.a.a.g();
            Context contextA = com.alibaba.sdk.android.ams.common.a.a.a();
            HttpURLConnection httpURLConnection = null;
            try {
                try {
                    HashMap map = new HashMap();
                    map.put(Constants.KEY_APP_KEY, bVarA.a());
                    map.put("deviceId", UTDevice.getUtdid(contextA));
                    map.put("version", "3.9.3");
                    map.put("utdid", UTDevice.getUtdid(contextA));
                    map.put("os", "2");
                    map.put("package", com.alibaba.sdk.android.ams.common.a.a.i());
                    try {
                        HttpURLConnection httpURLConnectionA = com.alibaba.sdk.android.ams.common.util.a.a(strG, com.alibaba.sdk.android.ams.common.util.c.a(map), "POST");
                        if (httpURLConnectionA == null) {
                            a.e.e("failed to loadConfigFromRemote!");
                            throw new com.alibaba.sdk.android.push.common.util.a.a(com.alibaba.sdk.android.push.common.global.c.p.copy().msg("getDeviceId创建请求连接失败").build());
                        }
                        String strA = i.a(com.alibaba.sdk.android.push.common.util.a.d.CONFIG.a(), httpURLConnectionA);
                        httpURLConnectionA.disconnect();
                        return strA;
                    } catch (IOException e) {
                        throw new com.alibaba.sdk.android.push.a.f(com.alibaba.sdk.android.push.common.global.c.p.copy().msg(e.getMessage()).detail(Log.getStackTraceString(e)).build());
                    }
                } catch (Throwable th) {
                    if (0 != 0) {
                        httpURLConnection.disconnect();
                    }
                    throw th;
                }
            } catch (com.alibaba.sdk.android.push.a.f e2) {
                throw e2;
            } catch (Throwable th2) {
                a.e.w("loadConfigFromRemote failed! error:", th2);
                throw new com.alibaba.sdk.android.push.a.f(com.alibaba.sdk.android.push.common.global.c.k.copy().msg(th2.getMessage()).detail(Log.getStackTraceString(th2)).build());
            }
        }

        public synchronized void a() {
            Handler handler;
            this.d = 0;
            if ((!a.this.d || this.e != 2) && (handler = this.f3536a) != null) {
                handler.sendMessage(handler.obtainMessage(1, this.g));
            }
        }

        public void a(c<Token> cVar) {
            this.f3538c = cVar;
        }

        public synchronized boolean a(e eVar) {
            if (this.e == 2 || this.d >= 5) {
                return false;
            }
            a.e.d("init retry:" + this.d);
            this.d = this.d + 1;
            Handler handler = this.f3536a;
            if (handler != null) {
                handler.sendMessageDelayed(handler.obtainMessage(2, this.g), ((int) Math.pow(3.0d, this.d)) * 5000);
            }
            return true;
        }

        public void b() {
            this.f3536a.removeMessages(1);
            this.f3536a.removeMessages(2);
        }

        @Override // android.os.HandlerThread
        @SuppressLint({"HandlerLeak"})
        protected void onLooperPrepared() {
            this.f3537b = new Handler(Looper.getMainLooper());
            this.f3536a = new Handler() { // from class: com.alibaba.sdk.android.push.e.a.a.1
                @Override // android.os.Handler
                public void handleMessage(Message message) {
                    final e eVarA;
                    int i = message.what;
                    if (i == 1 || i == 2) {
                        final Object obj = message.obj;
                        a.e.d("Looping handleMessage: " + message.what);
                        if (message.what == 1) {
                            removeMessages(2);
                        }
                        if (a.this.d || (eVarA = HandlerThreadC0053a.this.a(obj)) == null) {
                            return;
                        }
                        if (!HandlerThreadC0053a.this.a(eVarA) || HandlerThreadC0053a.this.d <= 1) {
                            HandlerThreadC0053a.this.f3537b.post(new Runnable() { // from class: com.alibaba.sdk.android.push.e.a.a.1.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    HandlerThreadC0053a.this.f3538c.a((Token) obj, eVarA);
                                }
                            });
                        }
                    }
                }
            };
            a.e.d("Looping Prepared.");
            a.this.f3528b = true;
            a();
        }
    }

    class b extends BroadcastReceiver {
        b() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent != null) {
                if (ConnectivityBroadcastReceiver.CONNECTIVITY_ACTION.equals(intent.getAction())) {
                    if (intent.getBooleanExtra("noConnectivity", false)) {
                        a.e.e("Network has lost");
                        return;
                    } else if (a.this.d || !a.this.f3528b) {
                        return;
                    }
                } else if (!"android.intent.action.USER_PRESENT".equals(intent.getAction()) || !com.alibaba.sdk.android.push.common.util.a.a(context) || a.this.d || !a.this.f3528b) {
                    return;
                }
                a.this.f3527a.a();
            }
        }
    }

    private a() {
    }

    public static a a() {
        if (f == null) {
            synchronized (a.class) {
                if (f == null) {
                    f = new a();
                }
            }
        }
        return f;
    }

    private void b(boolean z, long j) {
        Context contextA = com.alibaba.sdk.android.ams.common.a.a.a();
        final com.alibaba.sdk.android.ams.common.b.b bVarA = com.alibaba.sdk.android.ams.common.b.c.a();
        String strA = bVarA.a();
        AmsLogger.getImportantLogger().i("init agoo config appkey:" + strA);
        String strD = bVarA.d();
        if (com.alibaba.sdk.android.ams.common.a.a.f()) {
            try {
                AwcnConfig.setWifiInfoEnable(false);
            } catch (Throwable unused) {
            }
            try {
                AwcnConfig.setCarrierInfoEnable(false);
            } catch (Throwable unused2) {
            }
        }
        try {
            AwcnConfig.setAccsSessionCreateForbiddenInBg(false);
        } catch (Throwable unused3) {
        }
        try {
            TaobaoRegister.setEnv(contextA, 0);
            AccsClientConfig accsClientConfigBuild = new AccsClientConfig.Builder().setAppKey(strA).setAppSecret(strD).setTag("AliyunPush").setInappHost(com.alibaba.sdk.android.ams.common.a.a.d()).setChannelHost(com.alibaba.sdk.android.ams.common.a.a.e()).setAccsHeartbeatEnable(true).setConfigEnv(0).loopChannelStart(z).loopChannelInterval(j).build();
            TaobaoRegister.setAccsConfigTag(contextA, "AliyunPush");
            ACCSClient.init(contextA, accsClientConfigBuild);
            TaobaoRegister.setReportPushArrive(new IReportPushArrive() { // from class: com.alibaba.sdk.android.push.e.a.1
                @Override // com.aliyun.ams.emas.push.IReportPushArrive
                public void reportPushArrive(Context context, String str, int i) {
                    com.alibaba.sdk.android.push.c.a aVarA = com.alibaba.sdk.android.push.c.a.a(context);
                    if (aVarA != null) {
                        aVarA.a(bVarA.b(), str, i);
                    }
                }
            });
        } catch (AccsException e2) {
            e2.printStackTrace();
        }
    }

    private void h() {
        Context contextA = com.alibaba.sdk.android.ams.common.a.a.a();
        if (com.alibaba.sdk.android.push.common.util.c.a(contextA)) {
            try {
                contextA.registerReceiver(this.i, g);
                contextA.registerReceiver(this.i, h);
            } catch (Exception e2) {
                e.e("Fail to register broad", e2);
            }
        }
        if (AdapterUtilityImpl.isChannelProcess(contextA)) {
            com.alibaba.sdk.android.push.b.a.a(contextA);
            com.alibaba.sdk.android.push.b.a.a().b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() throws com.alibaba.sdk.android.push.a.f {
        String strE = com.alibaba.sdk.android.ams.common.b.c.a().e();
        if (StringUtil.isEmpty(strE) || strE.length() > 32) {
            throw new com.alibaba.sdk.android.push.a.f(com.alibaba.sdk.android.push.common.global.c.r);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j() throws com.alibaba.sdk.android.push.a.f {
        for (com.alibaba.sdk.android.push.common.global.a aVar : com.alibaba.sdk.android.push.common.global.a.values()) {
            if (!AppInfoUtil.isComponentExists(com.alibaba.sdk.android.ams.common.a.a.a(), aVar.a(), aVar.b())) {
                if (aVar.c()) {
                    throw new com.alibaba.sdk.android.push.a.f(com.alibaba.sdk.android.push.common.global.c.s.copy().msg(aVar.a() + "未配置").build());
                }
                e.w("未配置" + aVar.a() + "; 建议配置,可有效提高推送到达率");
            }
        }
    }

    public synchronized void a(final CommonCallback commonCallback) {
        if (this.f3529c) {
            AmsLogger.getImportantLogger().d("Already startReg, skip.");
            if (commonCallback != null) {
                ErrorCode errorCode = com.alibaba.sdk.android.push.common.global.c.w;
                commonCallback.onFailed(errorCode.getCode(), errorCode.getMsg());
            }
            return;
        }
        this.f3529c = true;
        h();
        this.d = false;
        if (this.f3527a != null) {
            try {
                this.f3527a.quitSafely();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        this.f3527a = new HandlerThreadC0053a<>();
        this.f3527a.a(new c<d>() { // from class: com.alibaba.sdk.android.push.e.a.2
            @Override // com.alibaba.sdk.android.push.e.c
            public void a(d dVar, e eVar) {
                if (eVar.a().getCode().equals(com.alibaba.sdk.android.push.common.global.c.f3508a.getCode())) {
                    synchronized (a.class) {
                        a.this.d = true;
                        a.this.f3528b = false;
                        a.this.f3527a.b();
                        a.this.f3527a.quit();
                    }
                }
                com.alibaba.sdk.android.push.e.b.a(commonCallback, eVar);
            }
        });
        this.f3527a.start();
        e.d("getLooper called.");
    }

    public void a(final PushControlService.ConnectionChangeListener connectionChangeListener) {
        try {
            ACCSClient.getAccsClient("AliyunPush").addConnectionListener(new ConnectionListener() { // from class: com.alibaba.sdk.android.push.e.a.3
                @Override // com.taobao.accs.ConnectionListener
                public void onConnect() {
                    connectionChangeListener.onConnect();
                }

                @Override // com.taobao.accs.ConnectionListener
                public void onDisconnect(int i, String str) {
                    ErrorCode errorCodeBuild = com.alibaba.sdk.android.push.common.global.c.a(i, str).build();
                    connectionChangeListener.onDisconnect(errorCodeBuild.getCode(), errorCodeBuild.getMsg());
                }
            });
        } catch (AccsException e2) {
            e2.printStackTrace();
        }
    }

    public void a(boolean z, long j) {
        b(z, j);
    }

    public void b() {
        b(false, 0L);
    }

    public boolean c() {
        try {
            return ACCSClient.getAccsClient("AliyunPush").isConnected();
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    public void d() {
        try {
            ACCSClient.getAccsClient("AliyunPush").reconnect();
        } catch (AccsException e2) {
            e2.printStackTrace();
        }
    }

    public void e() {
        TaobaoRegister.reset();
        this.f3529c = false;
    }

    public void f() {
        try {
            ACCSClient.getAccsClient("AliyunPush").disconnect();
        } catch (AccsException e2) {
            e2.printStackTrace();
        }
    }
}
