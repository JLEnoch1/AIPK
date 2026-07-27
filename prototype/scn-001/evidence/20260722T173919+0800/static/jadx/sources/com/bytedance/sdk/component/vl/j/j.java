package com.bytedance.sdk.component.vl.j;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.bykv.vk.component.ttvideo.ILiveListener;
import com.bykv.vk.component.ttvideo.ILivePlayer;
import com.bykv.vk.component.ttvideo.ILiveSettingBundle;
import com.bykv.vk.component.ttvideo.INetworkClient;
import com.bykv.vk.component.ttvideo.LiveConfigKey;
import com.bykv.vk.component.ttvideo.VideoLiveManager;
import com.bykv.vk.component.ttvideo.log.LiveError;
import com.bykv.vk.openvk.component.video.api.cw;
import com.bykv.vk.openvk.component.video.api.cw.r;
import com.bykv.vk.openvk.component.video.api.cw.xt;
import com.bykv.vk.openvk.component.video.api.j;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.component.xt.j.av;
import com.bytedance.sdk.component.xt.j.vl;
import com.bytedance.sdk.component.xt.j.ws;
import com.taobao.accs.common.Constants;
import com.umeng.analytics.pro.cj;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class j implements com.bykv.vk.openvk.component.video.api.j, l.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private SurfaceTexture f8100a;
    private volatile boolean ae;
    private final Context cw;
    private long i;
    private ILivePlayer j;
    private l m;
    private volatile r p;
    private int r;
    private JSONObject rn;
    private SurfaceHolder s;
    private boolean uf;
    private int up;
    private long v;
    private boolean wq;
    private final List<WeakReference<j.InterfaceC0183j>> xt = Collections.synchronizedList(new ArrayList());
    private AtomicBoolean tl = new AtomicBoolean(false);
    private AtomicBoolean g = new AtomicBoolean(false);
    private volatile boolean oq = false;
    private volatile boolean qv = false;
    private volatile boolean vl = false;
    private volatile boolean jy = false;
    private volatile boolean ws = false;
    private volatile boolean az = false;
    private volatile boolean av = true;
    private long w = 0;
    private long mi = 0;
    private final int kt = 0;
    private int tj = 0;
    private long f = 0;
    private long x = 0;
    private volatile boolean ch = false;
    private volatile int l = 200;
    private long h = 0;
    private final ArrayList<Runnable> la = new ArrayList<>();
    private final Runnable gq = new Runnable() { // from class: com.bytedance.sdk.component.vl.j.j.1
        @Override // java.lang.Runnable
        public void run() {
            long jMi = j.this.mi();
            j.this.x += (long) j.this.l;
            if (j.this.w() > 0 && j.this.h != jMi) {
                if (cw.r()) {
                    com.bykv.vk.openvk.component.video.api.m.cw.j("TTLiveVideoPlayer", "run: lastCur = " + j.this.h + "  currentPosition=" + jMi);
                }
                j jVar = j.this;
                jVar.j(jMi, jVar.w());
            }
            j.this.h = jMi;
            if (j.this.mi() >= j.this.v) {
                j.this.jy = true;
                j.this.up();
                for (WeakReference weakReference : j.this.xt) {
                    if (weakReference != null && weakReference.get() != null) {
                        ((j.InterfaceC0183j) weakReference.get()).j(j.this);
                    }
                }
            }
            if (j.this.jy) {
                j jVar2 = j.this;
                jVar2.j(jVar2.w(), j.this.w());
            } else if (j.this.m != null) {
                j.this.m.postDelayed(this, j.this.l);
            }
        }
    };
    private final ILiveListener ed = new ILiveListener() { // from class: com.bytedance.sdk.component.vl.j.j.7
        private boolean xt = false;

        @Override // com.bykv.vk.component.ttvideo.ILiveListener
        public void onAbrSwitch(String str) {
        }

        @Override // com.bykv.vk.component.ttvideo.ILiveListener
        public void onAudioRenderStall(int i) {
        }

        @Override // com.bykv.vk.component.ttvideo.ILiveListener
        public void onCacheFileCompletion() {
        }

        @Override // com.bykv.vk.component.ttvideo.ILiveListener
        public void onCompletion() {
            if (j.this.m == null) {
                return;
            }
            j.this.m.removeCallbacks(j.this.gq);
            for (WeakReference weakReference : j.this.xt) {
                if (weakReference != null && weakReference.get() != null) {
                    ((j.InterfaceC0183j) weakReference.get()).j(j.this, -1, -1, -1);
                }
            }
        }

        @Override // com.bykv.vk.component.ttvideo.ILiveListener
        public void onError(LiveError liveError) {
            if (liveError != null) {
                if (this.xt) {
                    return;
                }
                this.xt = true;
                xt xtVar = new xt(liveError.code, 0, liveError.getInfoJSON());
                for (WeakReference weakReference : j.this.xt) {
                    if (weakReference != null && weakReference.get() != null) {
                        ((j.InterfaceC0183j) weakReference.get()).j(j.this, xtVar);
                    }
                }
            }
            j.this.av = true;
        }

        @Override // com.bykv.vk.component.ttvideo.ILiveListener
        public void onFirstFrame(boolean z) {
            if (j.this.m == null) {
                return;
            }
            j.this.ch = true;
            j.this.m.removeCallbacks(j.this.gq);
            if (j.this.v > 0) {
                j.this.m.postDelayed(j.this.gq, j.this.l);
            }
            j.this.av = false;
            if (!z) {
                com.bykv.vk.openvk.component.video.api.m.cw.xt("TTLiveVideoPlayer", "onFirstFrame-> not first frame , isFirstFrame=".concat(String.valueOf(z)));
                for (WeakReference weakReference : j.this.xt) {
                    if (weakReference != null && weakReference.get() != null) {
                        ((j.InterfaceC0183j) weakReference.get()).j((com.bykv.vk.openvk.component.video.api.j) j.this, -1);
                    }
                }
                return;
            }
            j.this.w = System.currentTimeMillis() - j.this.i;
            for (WeakReference weakReference2 : j.this.xt) {
                if (weakReference2 != null && weakReference2.get() != null) {
                    j.InterfaceC0183j interfaceC0183j = (j.InterfaceC0183j) weakReference2.get();
                    j jVar = j.this;
                    interfaceC0183j.j(jVar, jVar.w);
                }
            }
        }

        @Override // com.bykv.vk.component.ttvideo.ILiveListener
        public void onMonitorLog(JSONObject jSONObject, String str) {
            for (WeakReference weakReference : j.this.xt) {
                if (weakReference != null && weakReference.get() != null) {
                    ((j.InterfaceC0183j) weakReference.get()).j(j.this, jSONObject, str);
                }
            }
        }

        @Override // com.bykv.vk.component.ttvideo.ILiveListener
        public void onPrepared() {
            com.bykv.vk.openvk.component.video.api.m.cw.j("TTLiveVideoPlayer", "onPrepared.....");
            j.this.ws = true;
            for (WeakReference weakReference : j.this.xt) {
                if (weakReference != null && weakReference.get() != null) {
                    ((j.InterfaceC0183j) weakReference.get()).xt(j.this);
                }
            }
        }

        @Override // com.bykv.vk.component.ttvideo.ILiveListener
        public void onReportALog(int i, String str) {
        }

        @Override // com.bykv.vk.component.ttvideo.ILiveListener
        public void onResolutionDegrade(String str) {
        }

        @Override // com.bykv.vk.component.ttvideo.ILiveListener
        public void onSeiUpdate(String str) {
        }

        @Override // com.bykv.vk.component.ttvideo.ILiveListener
        public void onStallEnd() {
            if (j.this.m == null) {
                return;
            }
            if (j.this.v > 0) {
                j.this.m.postDelayed(j.this.gq, j.this.l);
            }
            j.this.mi += System.currentTimeMillis() - j.this.f;
            for (WeakReference weakReference : j.this.xt) {
                if (weakReference != null && weakReference.get() != null) {
                    ((j.InterfaceC0183j) weakReference.get()).j((com.bykv.vk.openvk.component.video.api.j) j.this, -1);
                }
            }
        }

        @Override // com.bykv.vk.component.ttvideo.ILiveListener
        public void onStallStart() {
            if (j.this.m == null) {
                return;
            }
            j.i(j.this);
            j.this.f = System.currentTimeMillis();
            j.this.m.removeCallbacks(j.this.gq);
            for (WeakReference weakReference : j.this.xt) {
                if (weakReference != null && weakReference.get() != null) {
                    ((j.InterfaceC0183j) weakReference.get()).j(j.this, -1, -1, -1);
                }
            }
        }

        @Override // com.bykv.vk.component.ttvideo.ILiveListener
        public void onVideoRenderStall(int i) {
        }

        @Override // com.bykv.vk.component.ttvideo.ILiveListener
        public void onVideoSizeChanged(int i, int i2) {
            j.this.r = i;
            j.this.up = i2;
            for (WeakReference weakReference : j.this.xt) {
                if (weakReference != null && weakReference.get() != null) {
                    ((j.InterfaceC0183j) weakReference.get()).j((com.bykv.vk.openvk.component.video.api.j) j.this, i, i2);
                }
            }
        }
    };

    /* JADX INFO: renamed from: com.bytedance.sdk.component.vl.j.j$j, reason: collision with other inner class name */
    public static class C0297j implements INetworkClient {
        private final vl j;

        public C0297j() {
            vl.j jVarXt = cw.cw().xt();
            TimeUnit timeUnit = TimeUnit.SECONDS;
            this.j = jVarXt.j(10L, timeUnit).xt(10L, timeUnit).cw(10L, timeUnit).j();
        }

        @Override // com.bykv.vk.component.ttvideo.INetworkClient
        public INetworkClient.Result doPost(String str, String str2) {
            return null;
        }

        @Override // com.bykv.vk.component.ttvideo.INetworkClient
        public INetworkClient.Result doRequest(String str, String str2) {
            String str3;
            String strXt;
            String str4 = null;
            String string = null;
            JSONObject jSONObject = null;
            try {
                try {
                    av avVarJ = this.j.j(new ws.j().j(str).xt(Constants.KEY_HOST, str2).xt()).j();
                    if (avVarJ.r()) {
                        strXt = avVarJ.m().xt();
                        try {
                            string = avVarJ.ae().toString();
                            jSONObject = new JSONObject(strXt);
                        } catch (JSONException e) {
                            e = e;
                            String str5 = string;
                            str4 = strXt;
                            str3 = str5;
                            return INetworkClient.Result.newBuilder().setBody(str4).setHeader(str3).setException(e).build();
                        }
                    } else {
                        strXt = null;
                    }
                    return INetworkClient.Result.newBuilder().setResponse(jSONObject).setBody(strXt).build();
                } catch (JSONException e2) {
                    e = e2;
                    str3 = null;
                }
            } catch (IOException e3) {
                return INetworkClient.Result.newBuilder().setException(e3).build();
            } catch (Exception e4) {
                return INetworkClient.Result.newBuilder().setException(e4).build();
            }
        }
    }

    public j(Context context, boolean z, long j, JSONObject jSONObject, Looper looper) {
        this.m = null;
        this.ae = false;
        this.v = 0L;
        this.cw = context;
        this.rn = jSONObject;
        this.v = j > 0 ? j * 1000 : -1L;
        if (looper != null) {
            this.m = new l(looper, this);
            this.ae = true;
        } else if (this.m == null) {
            this.m = com.bytedance.sdk.component.oq.xt.j.j().j(this, "tt-live-video-player");
        }
        r(z);
    }

    private void f() {
        l lVar = this.m;
        if (lVar == null || lVar.getLooper() == null) {
            return;
        }
        this.m.post(new Runnable() { // from class: com.bytedance.sdk.component.vl.j.j.6
            @Override // java.lang.Runnable
            public void run() {
                if (j.this.m == null || j.this.m.getLooper() == null) {
                    return;
                }
                try {
                    j.this.f8100a = null;
                    j.this.s = null;
                    if (j.this.ae) {
                        j.this.m.removeCallbacksAndMessages(null);
                    } else {
                        com.bytedance.sdk.component.oq.xt.j.j().j(j.this.m);
                    }
                    j.this.m = null;
                } catch (Throwable unused) {
                }
            }
        });
    }

    static /* synthetic */ int i(j jVar) {
        int i = jVar.tj;
        jVar.tj = i + 1;
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void kt() {
        ArrayList<Runnable> arrayList = this.la;
        if (arrayList != null && !arrayList.isEmpty()) {
            tj();
        }
    }

    private synchronized void tj() {
        if (this.wq) {
            return;
        }
        this.wq = true;
        Iterator it = new ArrayList(this.la).iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        this.la.clear();
        this.wq = false;
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public void j(float f) {
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public void j(int i) {
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public void j(long j) {
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public SurfaceHolder ae() {
        return this.s;
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public long av() {
        return this.mi;
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public boolean az() {
        return this.qv;
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public boolean g() {
        com.bykv.vk.openvk.component.video.api.m.cw.xt("TTLiveVideoPlayer", "TTLiveVideoPlayer...isCompleted......isComplete....=" + this.jy);
        return this.jy;
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public int i() {
        return this.tj;
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public boolean jy() {
        ILivePlayer iLivePlayer = this.j;
        if (iLivePlayer == null) {
            return false;
        }
        try {
            return iLivePlayer.isPlaying();
        } catch (Throwable th) {
            com.bykv.vk.openvk.component.video.api.m.cw.j("TTLiveVideoPlayer", "isPlaying: catch exception:", th);
            return false;
        }
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public long mi() {
        return this.x;
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public boolean oq() {
        return this.az;
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public int qv() {
        return this.r;
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public SurfaceTexture tl() {
        return this.f8100a;
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public int vl() {
        return this.up;
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public long w() {
        return this.v;
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public boolean ws() {
        return this.av;
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public boolean m() {
        return this.ch;
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public void up() {
        l lVar = this.m;
        if (lVar != null) {
            lVar.removeCallbacks(this.gq);
            lVar.sendEmptyMessage(103);
            f();
        }
        com.bykv.vk.openvk.component.video.api.m.cw.xt("TTLiveVideoPlayer", "TTLiveVideoPlayer...release......release....");
    }

    private void r(final boolean z) {
        l lVar = this.m;
        if (lVar != null) {
            lVar.post(new Runnable() { // from class: com.bytedance.sdk.component.vl.j.j.2
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        ILiveSettingBundle iLiveSettingBundle = new ILiveSettingBundle() { // from class: com.bytedance.sdk.component.vl.j.j.2.1
                            /* JADX WARN: Removed duplicated region for block: B:13:0x002c  */
                            /* JADX WARN: Removed duplicated region for block: B:14:0x002f  */
                            @Override // com.bykv.vk.component.ttvideo.ILiveSettingBundle
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public <T> T getSettingsValueForKey(java.lang.String r2, T r3) {
                                /*
                                    r1 = this;
                                    r2.hashCode()
                                    java.lang.String r0 = "live_enable_close_play_retry"
                                    boolean r0 = r2.equals(r0)
                                    if (r0 != 0) goto L14
                                    java.lang.String r0 = "live_sdk_cancel_sdk_dns_fail_retry"
                                    boolean r2 = r2.equals(r0)
                                    if (r2 != 0) goto L23
                                    goto L30
                                L14:
                                    java.lang.Class r2 = r3.getClass()
                                    java.lang.Class<java.lang.Integer> r0 = java.lang.Integer.class
                                    if (r2 != r0) goto L23
                                    java.lang.String r2 = "1"
                                    java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
                                    goto L24
                                L23:
                                    r2 = r3
                                L24:
                                    java.lang.Class r3 = r3.getClass()
                                    java.lang.Class<java.lang.Boolean> r0 = java.lang.Boolean.class
                                    if (r3 != r0) goto L2f
                                    java.lang.Boolean r3 = java.lang.Boolean.TRUE
                                    goto L30
                                L2f:
                                    r3 = r2
                                L30:
                                    return r3
                                */
                                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.vl.j.j.AnonymousClass2.AnonymousClass1.getSettingsValueForKey(java.lang.String, java.lang.Object):java.lang.Object");
                            }
                        };
                        j jVar = j.this;
                        jVar.j = VideoLiveManager.newBuilder(jVar.cw).setProjectKey("pangle_ad_live").setNetworkClient(new C0297j()).setForceHttpDns(false).setForceTTNetHttpDns(false).setSettingsBundle(iLiveSettingBundle).setPlayerType(1).setListener(j.this.ed).build();
                        j.this.j.setIntOption(69, z ? 1 : 0);
                        j.this.j.setStringOption(72, com.bytedance.sdk.openadsdk.api.plugin.xt.j(j.this.cw, null).getAbsolutePath() + "/pangle_live/");
                    } catch (Exception e) {
                        com.bykv.vk.openvk.component.video.api.m.cw.cw("TTLiveVideoPlayer", e.getMessage());
                    }
                }
            });
        }
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public void cw() {
        com.bykv.vk.openvk.component.video.api.m.cw.xt("TTLiveVideoPlayer", "TTLiveVideoPlayer...pause......pause....currentPosition=" + mi());
        l lVar = this.m;
        if (lVar != null) {
            lVar.removeCallbacks(this.gq);
            lVar.sendEmptyMessage(101);
        }
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public void xt() {
        l lVar = this.m;
        if (lVar != null) {
            lVar.post(new Runnable() { // from class: com.bytedance.sdk.component.vl.j.j.5
                @Override // java.lang.Runnable
                public void run() {
                    if (j.this.j == null || j.this.jy()) {
                        return;
                    }
                    try {
                        j.this.j.play();
                        j jVar = j.this;
                        jVar.j(jVar.uf);
                        for (WeakReference weakReference : j.this.xt) {
                            if (weakReference != null && weakReference.get() != null) {
                                weakReference.get();
                            }
                        }
                    } catch (Throwable th) {
                        com.bykv.vk.openvk.component.video.api.m.cw.j("TTLiveVideoPlayer", "play: catch exception", th);
                    }
                    j.this.av = false;
                }
            });
        }
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public void r() {
        com.bykv.vk.openvk.component.video.api.m.cw.xt("TTLiveVideoPlayer", "TTLiveVideoPlayer...stop......stop....currentPosition=" + mi());
        l lVar = this.m;
        if (lVar != null) {
            lVar.removeCallbacks(this.gq);
            lVar.sendEmptyMessage(105);
        }
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public void xt(boolean z) {
        this.vl = z;
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public void cw(boolean z) {
        com.bykv.vk.openvk.component.video.api.m.cw.j("TTLiveVideoPlayer", "setLoop: live is invalid ");
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public void xt(int i) {
        this.l = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(long j, long j2) {
        for (WeakReference<j.InterfaceC0183j> weakReference : this.xt) {
            if (weakReference != null && weakReference.get() != null) {
                weakReference.get().j(this, j, j2);
            }
        }
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public void j(r rVar) {
        if (rVar == null) {
            return;
        }
        this.p = rVar;
        com.bykv.vk.openvk.component.video.api.m.cw.j("TTLiveVideoPlayer", "setDataSource: model = " + rVar.av());
        l lVar = this.m;
        if (lVar != null) {
            lVar.sendEmptyMessage(107);
        }
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public void j() {
        this.tj = 0;
        this.mi = 0L;
        this.f = 0L;
        j(true, 0L, false);
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public void j(boolean z, final long j, final boolean z2) {
        l lVar;
        if (this.g.get() && this.oq && this.j != null) {
            this.x = j;
            this.i = System.currentTimeMillis();
            j(z2);
            l lVar2 = this.m;
            if (lVar2 != null) {
                lVar2.sendEmptyMessage(100);
            }
            com.bytedance.sdk.component.utils.vl.xt("TTLiveVideoPlayer", "TTLiveVideoPlayer...play......");
        } else {
            j(new Runnable() { // from class: com.bytedance.sdk.component.vl.j.j.3
                @Override // java.lang.Runnable
                public void run() {
                    j.this.x = j;
                    j.this.i = System.currentTimeMillis();
                    j.this.j(z2);
                    if (j.this.m != null) {
                        j.this.m.sendEmptyMessage(100);
                    }
                }
            });
        }
        this.tl.set(true);
        if (!this.g.get() || (lVar = this.m) == null) {
            return;
        }
        lVar.post(new Runnable() { // from class: com.bytedance.sdk.component.vl.j.j.4
            @Override // java.lang.Runnable
            public void run() {
                j.this.kt();
            }
        });
    }

    private synchronized void j(Runnable runnable) {
        this.la.add(runnable);
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public void j(boolean z) {
        this.uf = z;
        if (this.j != null) {
            com.bykv.vk.openvk.component.video.api.m.cw.xt("TTLiveVideoPlayer", "TTLiveVideoPlayer...setQuietPlay......isMute=".concat(String.valueOf(z)));
            try {
                this.j.setMute(Boolean.valueOf(z));
            } catch (Throwable th) {
                com.bykv.vk.openvk.component.video.api.m.cw.j("TTLiveVideoPlayer", "setMute: catch exception:", th);
            }
        }
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public void j(SurfaceHolder surfaceHolder) {
        this.s = surfaceHolder;
        com.bykv.vk.openvk.component.video.api.m.cw.xt("TTLiveVideoPlayer", "TTLiveVideoPlayer...SurfaceHolder......".concat(String.valueOf(surfaceHolder)));
        l lVar = this.m;
        if (lVar != null) {
            lVar.obtainMessage(110, surfaceHolder).sendToTarget();
        }
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public void j(SurfaceTexture surfaceTexture) {
        this.f8100a = surfaceTexture;
        l lVar = this.m;
        if (lVar != null) {
            lVar.obtainMessage(111, surfaceTexture).sendToTarget();
        }
        com.bykv.vk.openvk.component.video.api.m.cw.xt("TTLiveVideoPlayer", "setSurface...surface=");
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public void j(j.InterfaceC0183j interfaceC0183j) {
        if (interfaceC0183j == null) {
            return;
        }
        for (WeakReference<j.InterfaceC0183j> weakReference : this.xt) {
            if (weakReference != null && weakReference.get() == interfaceC0183j) {
                return;
            }
        }
        this.xt.add(new WeakReference<>(interfaceC0183j));
    }

    @Override // com.bytedance.sdk.component.utils.l.j
    public void j(Message message) {
        try {
            switch (message.what) {
                case 100:
                    xt();
                    this.az = true;
                    return;
                case 101:
                    ILivePlayer iLivePlayer = this.j;
                    if (iLivePlayer != null) {
                        try {
                            iLivePlayer.stop();
                            for (WeakReference<j.InterfaceC0183j> weakReference : this.xt) {
                                if (weakReference != null && weakReference.get() != null) {
                                    weakReference.get();
                                }
                                break;
                            }
                        } catch (Throwable th) {
                            com.bykv.vk.openvk.component.video.api.m.cw.j("TTLiveVideoPlayer", "pause: catch exception:", th);
                        }
                        this.av = true;
                        return;
                    }
                    return;
                case 102:
                    ILivePlayer iLivePlayer2 = this.j;
                    if (iLivePlayer2 != null) {
                        try {
                            iLivePlayer2.reset();
                            break;
                        } catch (Throwable th2) {
                            com.bykv.vk.openvk.component.video.api.m.cw.j("TTLiveVideoPlayer", "reset: catch exception:", th2);
                        }
                        this.av = true;
                        return;
                    }
                    return;
                case 103:
                    ILivePlayer iLivePlayer3 = this.j;
                    if (iLivePlayer3 != null) {
                        try {
                            iLivePlayer3.release();
                            break;
                        } catch (Throwable th3) {
                            com.bykv.vk.openvk.component.video.api.m.cw.j("TTLiveVideoPlayer", "release: catch exception:", th3);
                        }
                        this.qv = true;
                        this.av = true;
                        return;
                    }
                    return;
                case 104:
                case 106:
                case 108:
                case 109:
                default:
                    return;
                case 105:
                    ILivePlayer iLivePlayer4 = this.j;
                    if (iLivePlayer4 != null) {
                        try {
                            iLivePlayer4.stop();
                            break;
                        } catch (Throwable th4) {
                            com.bykv.vk.openvk.component.video.api.m.cw.j("TTLiveVideoPlayer", "stop: catch exception:", th4);
                        }
                        this.av = true;
                        return;
                    }
                    return;
                case 107:
                    if (this.j == null || this.p == null) {
                        return;
                    }
                    String strAv = this.p.av();
                    j(strAv);
                    this.j.setStreamInfo(strAv);
                    this.oq = true;
                    com.bykv.vk.openvk.component.video.api.m.cw.j("TTLiveVideoPlayer", "set Datasource:" + this.oq);
                    this.tj = 0;
                    return;
                case 110:
                    ILivePlayer iLivePlayer5 = this.j;
                    if (iLivePlayer5 != null) {
                        SurfaceHolder surfaceHolder = (SurfaceHolder) message.obj;
                        iLivePlayer5.setSurfaceHolder(surfaceHolder);
                        this.j.setSurface(surfaceHolder.getSurface());
                        this.g.set(true);
                        if (this.tl.get()) {
                            kt();
                            return;
                        }
                        return;
                    }
                    return;
                case 111:
                    ILivePlayer iLivePlayer6 = this.j;
                    if (iLivePlayer6 != null) {
                        iLivePlayer6.setSurface(new Surface(this.f8100a));
                        this.g.set(true);
                        if (this.tl.get()) {
                            kt();
                            return;
                        }
                        return;
                    }
                    return;
            }
        } catch (Exception e) {
            e.getMessage();
        }
        e.getMessage();
    }

    private void j(String str) {
        String str2 = LiveConfigKey.LOW;
        try {
            JSONObject jSONObject = this.rn;
            if (jSONObject == null) {
                return;
            }
            com.bykv.vk.openvk.component.video.api.m.cw.j("TTLiveVideoPlayer", "live ".concat(String.valueOf(jSONObject)));
            int iOptInt = jSONObject.optInt(cj.q);
            String strOptString = jSONObject.optString("appids");
            if (iOptInt == 1 && !TextUtils.isEmpty(strOptString)) {
                JSONObject jSONObject2 = new JSONObject(str);
                JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("common");
                JSONObject jSONObjectOptJSONObject2 = jSONObject2.optJSONObject("data");
                if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject2 != null) {
                    String strOptString2 = jSONObjectOptJSONObject.optString("app_id");
                    com.bykv.vk.openvk.component.video.api.m.cw.j("TTLiveVideoPlayer", "api ".concat(String.valueOf(strOptString2)));
                    if (strOptString.contains(strOptString2)) {
                        if (jSONObjectOptJSONObject2.optJSONObject(LiveConfigKey.UHD) != null) {
                            str2 = LiveConfigKey.UHD;
                        } else if (jSONObjectOptJSONObject2.optJSONObject(LiveConfigKey.HIGH) != null) {
                            str2 = LiveConfigKey.HIGH;
                        } else if (jSONObjectOptJSONObject2.optJSONObject(LiveConfigKey.STANDARD) != null) {
                            str2 = LiveConfigKey.STANDARD;
                        } else if (jSONObjectOptJSONObject2.optJSONObject(LiveConfigKey.LOW) == null) {
                            str2 = null;
                        }
                        if (TextUtils.isEmpty(str2)) {
                            return;
                        }
                        com.bykv.vk.openvk.component.video.api.m.cw.j("TTLiveVideoPlayer", "update reso:".concat(String.valueOf(str2)));
                        this.j.setStringOption(43, str2);
                    }
                }
            }
        } catch (Exception e) {
            com.bykv.vk.openvk.component.video.api.m.cw.j("TTLiveVideoPlayer", "updateStream: catch exception:", e.getMessage());
        }
    }
}
