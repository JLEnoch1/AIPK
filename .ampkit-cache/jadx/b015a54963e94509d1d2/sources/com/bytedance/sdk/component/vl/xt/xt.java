package com.bytedance.sdk.component.vl.xt;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Looper;
import android.os.Message;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.bykv.vk.component.ttvideo.SeekCompletionListener;
import com.bykv.vk.component.ttvideo.TTVideoEngine;
import com.bykv.vk.component.ttvideo.VideoEngineSimpleCallback;
import com.bykv.vk.component.ttvideo.log.VideoEventEngineUploader;
import com.bykv.vk.component.ttvideo.player.TTPlayerClient;
import com.bykv.vk.component.ttvideo.playerwrapper.MediaPlayerWrapper;
import com.bykv.vk.component.ttvideo.utils.Error;
import com.bykv.vk.openvk.component.video.api.cw;
import com.bykv.vk.openvk.component.video.api.cw.r;
import com.bykv.vk.openvk.component.video.api.j;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.component.utils.vl;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public class xt implements com.bykv.vk.openvk.component.video.api.j, l.j {
    public static volatile boolean j = false;
    private SurfaceHolder f;
    private boolean h;
    private int kt;
    private int mi;
    private long oq;
    private SurfaceTexture tj;
    private volatile l x;
    private TTVideoEngine xt;
    private boolean cw = false;
    private boolean r = false;
    private boolean up = false;
    private boolean m = false;
    private boolean ae = false;
    private boolean tl = false;
    private boolean g = false;
    private long qv = 0;
    private long vl = 0;
    private long jy = 0;
    private int ws = 0;
    private int az = 0;
    private boolean av = false;
    private AtomicBoolean i = new AtomicBoolean(false);
    private AtomicBoolean w = new AtomicBoolean(false);
    private final List<WeakReference<j.InterfaceC0183j>> v = Collections.synchronizedList(new ArrayList());
    private volatile boolean ch = false;
    private volatile int s = 200;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f8101a = 0;
    private Runnable l = new Runnable() { // from class: com.bytedance.sdk.component.vl.xt.xt.1
        @Override // java.lang.Runnable
        public void run() {
            long jMi = xt.this.mi();
            if (xt.this.w() > 0) {
                if (xt.this.f8101a != jMi) {
                    if (cw.r()) {
                        com.bykv.vk.openvk.component.video.api.m.cw.j("CSJ_VIDEO_TTVideo", "run: lastCur = ", Long.valueOf(xt.this.f8101a), "  curPosition=", Long.valueOf(jMi));
                    }
                    xt xtVar = xt.this;
                    xtVar.j(jMi, xtVar.w());
                }
                xt.this.f8101a = jMi;
            }
            if (xt.this.m) {
                xt xtVar2 = xt.this;
                xtVar2.j(xtVar2.w(), xt.this.w());
            } else if (xt.this.x != null) {
                xt.this.x.postDelayed(this, xt.this.s);
            }
        }
    };
    private final ArrayList<Runnable> p = new ArrayList<>();

    public xt(Context context, String str) {
        j(context, "vd_".concat(String.valueOf(str)), (Looper) null);
    }

    private void ch() {
        this.xt.setVideoEngineSimpleCallback(new VideoEngineSimpleCallback() { // from class: com.bytedance.sdk.component.vl.xt.xt.2
            @Override // com.bykv.vk.component.ttvideo.VideoEngineSimpleCallback, com.bykv.vk.component.ttvideo.VideoEngineCallback
            public void onBufferEnd(int i) {
                if (xt.this.ws == i) {
                    xt.this.vl += System.currentTimeMillis() - xt.this.jy;
                }
                com.bykv.vk.openvk.component.video.api.m.cw.j("CSJ_VIDEO_TTVideo", "onBufferEnd: code =", Integer.valueOf(i));
                for (WeakReference weakReference : xt.this.v) {
                    if (weakReference != null && weakReference.get() != null) {
                        ((j.InterfaceC0183j) weakReference.get()).j((com.bykv.vk.openvk.component.video.api.j) xt.this, i);
                    }
                }
            }

            @Override // com.bykv.vk.component.ttvideo.VideoEngineSimpleCallback, com.bykv.vk.component.ttvideo.VideoEngineCallback
            public void onBufferStart(int i, int i2, int i3) {
                xt.this.ws = i;
                xt.this.az++;
                xt.this.jy = System.currentTimeMillis();
                com.bykv.vk.openvk.component.video.api.m.cw.j("CSJ_VIDEO_TTVideo", "onBufferStart: reason =", Integer.valueOf(i), "  afterFirstFrame =", Integer.valueOf(i2), "  action=", Integer.valueOf(i3));
                for (WeakReference weakReference : xt.this.v) {
                    if (weakReference != null && weakReference.get() != null) {
                        ((j.InterfaceC0183j) weakReference.get()).j(xt.this, i, i2, i3);
                    }
                }
            }

            @Override // com.bykv.vk.component.ttvideo.VideoEngineSimpleCallback, com.bykv.vk.component.ttvideo.VideoEngineCallback
            public void onBufferingUpdate(TTVideoEngine tTVideoEngine, int i) {
                com.bykv.vk.openvk.component.video.api.m.cw.j("CSJ_VIDEO_TTVideo", "onBufferingUpdate: percent =", Integer.valueOf(i));
                for (WeakReference weakReference : xt.this.v) {
                    if (weakReference != null && weakReference.get() != null) {
                        ((j.InterfaceC0183j) weakReference.get()).xt(xt.this, i);
                    }
                }
            }

            @Override // com.bykv.vk.component.ttvideo.VideoEngineSimpleCallback, com.bykv.vk.component.ttvideo.VideoEngineCallback
            public void onCompletion(TTVideoEngine tTVideoEngine) {
                com.bykv.vk.openvk.component.video.api.m.cw.j("CSJ_VIDEO_TTVideo", "onCompletion: ");
                xt.this.m = true;
                if (xt.this.x != null) {
                    xt.this.x.removeCallbacks(xt.this.l);
                }
                for (WeakReference weakReference : xt.this.v) {
                    if (weakReference != null && weakReference.get() != null) {
                        ((j.InterfaceC0183j) weakReference.get()).j(xt.this);
                    }
                }
            }

            @Override // com.bykv.vk.component.ttvideo.VideoEngineSimpleCallback, com.bykv.vk.component.ttvideo.VideoEngineCallback
            public void onError(Error error) {
                com.bykv.vk.openvk.component.video.api.m.cw.j("CSJ_VIDEO_TTVideo", "onError: ");
                com.bykv.vk.openvk.component.video.api.cw.xt xtVar = new com.bykv.vk.openvk.component.video.api.cw.xt(error.getCode(), error.getInternalCode());
                for (WeakReference weakReference : xt.this.v) {
                    if (weakReference != null && weakReference.get() != null) {
                        ((j.InterfaceC0183j) weakReference.get()).j(xt.this, xtVar);
                    }
                }
            }

            @Override // com.bykv.vk.component.ttvideo.VideoEngineSimpleCallback, com.bykv.vk.component.ttvideo.VideoEngineCallback
            public void onLoadStateChanged(TTVideoEngine tTVideoEngine, int i) {
                com.bykv.vk.openvk.component.video.api.m.cw.j("CSJ_VIDEO_TTVideo", "onLoadStateChanged: loadState =", Integer.valueOf(i));
            }

            @Override // com.bykv.vk.component.ttvideo.VideoEngineSimpleCallback, com.bykv.vk.component.ttvideo.VideoEngineCallback
            public void onMDLHitCache(String str, long j2) {
                com.bykv.vk.openvk.component.video.api.m.cw.j("CSJ_VIDEO_TTVideo", "onMDLHitCache: MDLPlayTaskKey =", str, " hitCacheSize = ", Long.valueOf(j2));
            }

            @Override // com.bykv.vk.component.ttvideo.VideoEngineSimpleCallback, com.bykv.vk.component.ttvideo.VideoEngineCallback
            public void onPlaybackStateChanged(TTVideoEngine tTVideoEngine, int i) {
                com.bykv.vk.openvk.component.video.api.m.cw.j("CSJ_VIDEO_TTVideo", "onPlaybackStateChanged: playbackState =", Integer.valueOf(i));
            }

            @Override // com.bykv.vk.component.ttvideo.VideoEngineSimpleCallback, com.bykv.vk.component.ttvideo.VideoEngineCallback
            public void onPrepare(TTVideoEngine tTVideoEngine) {
                com.bykv.vk.openvk.component.video.api.m.cw.j("CSJ_VIDEO_TTVideo", "onPrepare: ");
            }

            @Override // com.bykv.vk.component.ttvideo.VideoEngineSimpleCallback, com.bykv.vk.component.ttvideo.VideoEngineCallback
            public void onPrepared(TTVideoEngine tTVideoEngine) {
                com.bykv.vk.openvk.component.video.api.m.cw.j("CSJ_VIDEO_TTVideo", "onPrepared: ");
                xt.this.ae = true;
                for (WeakReference weakReference : xt.this.v) {
                    if (weakReference != null && weakReference.get() != null) {
                        ((j.InterfaceC0183j) weakReference.get()).xt(xt.this);
                    }
                }
            }

            @Override // com.bykv.vk.component.ttvideo.VideoEngineSimpleCallback, com.bykv.vk.component.ttvideo.VideoEngineCallback
            public void onRenderSeekComplete(int i) {
                com.bykv.vk.openvk.component.video.api.m.cw.j("CSJ_VIDEO_TTVideo", "onRenderSeekComplete: isSeekInCached = ", Integer.valueOf(i));
            }

            @Override // com.bykv.vk.component.ttvideo.VideoEngineSimpleCallback, com.bykv.vk.component.ttvideo.VideoEngineCallback
            public void onRenderStart(TTVideoEngine tTVideoEngine) {
                com.bykv.vk.openvk.component.video.api.m.cw.j("CSJ_VIDEO_TTVideo", "onRenderStart: ");
                xt.this.qv = System.currentTimeMillis() - xt.this.oq;
                for (WeakReference weakReference : xt.this.v) {
                    if (weakReference != null && weakReference.get() != null) {
                        j.InterfaceC0183j interfaceC0183j = (j.InterfaceC0183j) weakReference.get();
                        xt xtVar = xt.this;
                        interfaceC0183j.j(xtVar, xtVar.qv);
                    }
                }
                xt.this.av = true;
            }

            @Override // com.bykv.vk.component.ttvideo.VideoEngineSimpleCallback, com.bykv.vk.component.ttvideo.VideoEngineCallback
            public void onRetry(int i) {
                com.bykv.vk.openvk.component.video.api.m.cw.j("CSJ_VIDEO_TTVideo", "onRetry: playType = ", Integer.valueOf(i));
            }

            @Override // com.bykv.vk.component.ttvideo.VideoEngineSimpleCallback, com.bykv.vk.component.ttvideo.VideoEngineCallback
            public void onUseMDLCacheEnd() {
                com.bykv.vk.openvk.component.video.api.m.cw.j("CSJ_VIDEO_TTVideo", "onUseMDLCacheEnd: ");
            }

            @Override // com.bykv.vk.component.ttvideo.VideoEngineSimpleCallback, com.bykv.vk.component.ttvideo.VideoEngineCallback
            public void onVideoSizeChanged(TTVideoEngine tTVideoEngine, int i, int i2) {
                com.bykv.vk.openvk.component.video.api.m.cw.j("CSJ_VIDEO_TTVideo", "onVideoSizeChanged: width = ", Integer.valueOf(i), " height = ", Integer.valueOf(i2));
                xt.this.mi = i;
                xt.this.kt = i2;
                for (WeakReference weakReference : xt.this.v) {
                    if (weakReference != null && weakReference.get() != null) {
                        ((j.InterfaceC0183j) weakReference.get()).j((com.bykv.vk.openvk.component.video.api.j) xt.this, i, i2);
                    }
                }
            }
        });
    }

    private void f() {
        if (this.h) {
            return;
        }
        this.h = true;
        Iterator it = new ArrayList(this.p).iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        this.p.clear();
        this.h = false;
    }

    public static boolean kt() {
        return j;
    }

    private void s() {
        this.cw = false;
        this.r = false;
        this.m = false;
        this.ae = false;
        this.tl = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void tj() {
        this.tl = true;
        this.r = true;
        if (this.x != null) {
            this.x.sendEmptyMessage(100);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v() {
        ArrayList<Runnable> arrayList = this.p;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        f();
    }

    private void x() {
        ArrayList<Runnable> arrayList = this.p;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        this.p.clear();
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public int i() {
        return this.az;
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public void j(float f) {
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public void j(int i) {
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public long mi() {
        try {
            return this.xt.getCurrentPlaybackTime();
        } catch (Throwable th) {
            com.bykv.vk.openvk.component.video.api.m.cw.xt(th.getMessage());
            return 0L;
        }
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public long w() {
        return this.xt.getDuration();
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public SurfaceHolder ae() {
        return this.f;
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public long av() {
        if (this.az == 0) {
            return 0L;
        }
        if (this.vl == 0 && this.jy != 0) {
            this.vl = System.currentTimeMillis() - this.jy;
        }
        return this.vl;
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public boolean az() {
        return this.up;
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public boolean g() {
        return this.m;
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public boolean jy() {
        return this.xt.getPlaybackState() == 1;
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public boolean m() {
        return this.av;
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public boolean oq() {
        return this.tl;
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public int qv() {
        com.bykv.vk.openvk.component.video.api.m.cw.j("CSJ_VIDEO_TTVideo", "getVideoWidth: ");
        return this.mi;
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public SurfaceTexture tl() {
        return this.tj;
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public void up() {
        x();
        l lVar = this.x;
        if (lVar != null) {
            lVar.removeCallbacksAndMessages(null);
            lVar.sendEmptyMessage(103);
            if (lVar.getLooper() != null) {
                lVar.post(new Runnable() { // from class: com.bytedance.sdk.component.vl.xt.xt.9
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            if (!xt.this.ch) {
                                com.bytedance.sdk.component.oq.xt.j.j().j(xt.this.x);
                            }
                            xt.this.x = null;
                        } catch (Throwable th) {
                            com.bykv.vk.openvk.component.video.api.m.cw.cw("CSJ_VIDEO_TTVideo", "release error:" + th.getMessage());
                        }
                    }
                });
            }
        }
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public int vl() {
        com.bykv.vk.openvk.component.video.api.m.cw.j("CSJ_VIDEO_TTVideo", "getVideoHeight: ");
        return this.kt;
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public boolean ws() {
        return this.xt.getPlaybackState() == 2;
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public void r() {
        com.bykv.vk.openvk.component.video.api.m.cw.j("CSJ_VIDEO_TTVideo", "stop: ");
        if (this.x != null) {
            this.x.sendEmptyMessage(105);
        }
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public void cw() {
        com.bykv.vk.openvk.component.video.api.m.cw.j("CSJ_VIDEO_TTVideo", "pause: ");
        l lVar = this.x;
        if (lVar != null) {
            lVar.removeMessages(100);
            lVar.sendEmptyMessage(101);
        }
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public void xt() {
        com.bykv.vk.openvk.component.video.api.m.cw.j("CSJ_VIDEO_TTVideo", "play: ");
        l lVar = this.x;
        if (lVar != null) {
            lVar.postDelayed(this.l, this.s);
            lVar.post(new Runnable() { // from class: com.bytedance.sdk.component.vl.xt.xt.7
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (xt.this.xt != null) {
                            xt.this.xt.play();
                            for (WeakReference weakReference : xt.this.v) {
                                if (weakReference != null && weakReference.get() != null) {
                                    weakReference.get();
                                }
                            }
                        }
                    } catch (Throwable th) {
                        com.bykv.vk.openvk.component.video.api.m.cw.j("CSJ_VIDEO_TTVideo", "play: catch exception:" + th.getMessage());
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(long j2, long j3) {
        for (WeakReference<j.InterfaceC0183j> weakReference : this.v) {
            if (weakReference != null && weakReference.get() != null) {
                weakReference.get().j(this, j2, j3);
            }
        }
    }

    private void xt(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        if (!this.up) {
            runnable.run();
        } else {
            j(runnable);
        }
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public void cw(boolean z) {
        this.xt.setLooping(z);
    }

    private void j(Context context, String str, Looper looper) {
        this.xt = j.j(context);
        if (looper != null) {
            this.x = new l(looper, this);
            this.ch = true;
        } else if (this.x == null) {
            this.x = com.bytedance.sdk.component.oq.xt.j.j().j(this, "csj_".concat(String.valueOf(str)));
        }
        ch();
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public void xt(boolean z) {
        this.g = z;
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public void xt(int i) {
        this.s = i;
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public void j(final SurfaceHolder surfaceHolder) {
        com.bykv.vk.openvk.component.video.api.m.cw.j("CSJ_VIDEO_TTVideo", "setDisplay:  SurfaceView");
        xt(true);
        this.f = surfaceHolder;
        xt(new Runnable() { // from class: com.bytedance.sdk.component.vl.xt.xt.3
            @Override // java.lang.Runnable
            public void run() {
                if (xt.this.x != null) {
                    xt.this.x.obtainMessage(110, surfaceHolder).sendToTarget();
                }
            }
        });
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public void j(final SurfaceTexture surfaceTexture) {
        xt(true);
        this.tj = surfaceTexture;
        xt(new Runnable() { // from class: com.bytedance.sdk.component.vl.xt.xt.4
            @Override // java.lang.Runnable
            public void run() {
                if (xt.this.x != null) {
                    xt.this.x.obtainMessage(111, surfaceTexture).sendToTarget();
                }
            }
        });
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public void j(r rVar) {
        this.xt.setDirectUrlUseDataLoader(rVar.av(), rVar.i(), (String) null, rVar.up());
        this.cw = true;
        this.az = 0;
        com.bykv.vk.openvk.component.video.api.m.cw.j("CSJ_VIDEO_TTVideo", "TTVideoPlayer setDirectUrlUseDataLoader:  url =", rVar.av(), " isH265=", Boolean.valueOf(rVar.ws()), " presize=", Integer.valueOf(rVar.m()), " path=", rVar.up(), " fileName =", rVar.i());
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public void j() {
        TTVideoEngine tTVideoEngine = this.xt;
        boolean zIsMute = tTVideoEngine != null ? tTVideoEngine.isMute() : false;
        this.az = 0;
        this.vl = 0L;
        this.jy = 0L;
        this.m = false;
        j(true, 0L, zIsMute);
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public void j(boolean z, long j2, boolean z2) {
        com.bykv.vk.openvk.component.video.api.m.cw.j("CSJ_VIDEO_TTVideo", "start: firstSeek:" + j2 + " first:" + z + " quiet:" + z2);
        if (this.x != null) {
            this.x.postDelayed(this.l, this.s);
        }
        this.oq = System.currentTimeMillis();
        this.xt.setStartTime((int) j2);
        this.xt.setIsMute(z2);
        if (this.w.get() && this.cw) {
            tj();
        } else {
            com.bykv.vk.openvk.component.video.api.m.cw.j("CSJ_VIDEO_TTVideo", "seekTo: ", "Can not exec play, please exec setDataSource && setSurface before seek");
            j(new Runnable() { // from class: com.bytedance.sdk.component.vl.xt.xt.5
                @Override // java.lang.Runnable
                public void run() {
                    xt.this.tj();
                }
            });
        }
        com.bykv.vk.openvk.component.video.api.m.cw.j("CSJ_VIDEO_TTVideo", "start:end");
        this.i.set(true);
        if (!this.w.get() || this.x == null) {
            return;
        }
        this.x.post(new Runnable() { // from class: com.bytedance.sdk.component.vl.xt.xt.6
            @Override // java.lang.Runnable
            public void run() {
                xt.this.v();
            }
        });
    }

    private synchronized void j(Runnable runnable) {
        this.p.add(runnable);
    }

    @Override // com.bytedance.sdk.component.utils.l.j
    public void j(Message message) {
        int i = message.what;
        try {
            if (i == 105) {
                TTVideoEngine tTVideoEngine = this.xt;
                if (tTVideoEngine != null) {
                    tTVideoEngine.stop();
                    return;
                }
                return;
            }
            if (i == 110) {
                TTVideoEngine tTVideoEngine2 = this.xt;
                if (tTVideoEngine2 != null) {
                    tTVideoEngine2.setSurfaceHolder((SurfaceHolder) message.obj);
                    this.w.set(true);
                    if (this.i.get()) {
                        v();
                        return;
                    }
                    return;
                }
                return;
            }
            if (i != 111) {
                switch (i) {
                    case 100:
                        TTVideoEngine tTVideoEngine3 = this.xt;
                        if (tTVideoEngine3 != null) {
                            tTVideoEngine3.play();
                        }
                        break;
                    case 101:
                        if (this.xt != null && this.x != null) {
                            this.xt.pause();
                            for (WeakReference<j.InterfaceC0183j> weakReference : this.v) {
                                if (weakReference != null && weakReference.get() != null) {
                                    weakReference.get();
                                }
                            }
                            this.x.removeCallbacks(this.l);
                        }
                        break;
                    case 102:
                        s();
                        break;
                    case 103:
                        TTVideoEngine tTVideoEngine4 = this.xt;
                        if (tTVideoEngine4 != null) {
                            tTVideoEngine4.release();
                        }
                        this.up = true;
                        for (WeakReference<j.InterfaceC0183j> weakReference2 : this.v) {
                            if (weakReference2 != null && weakReference2.get() != null) {
                                weakReference2.get().cw(this);
                            }
                        }
                        break;
                }
                return;
            }
            if (this.xt != null) {
                SurfaceTexture surfaceTexture = (SurfaceTexture) message.obj;
                com.bykv.vk.openvk.component.video.api.m.cw.j("CSJ_VIDEO_TTVideo", "setSurface: TextureView ");
                this.xt.setSurface(new Surface(surfaceTexture));
                this.w.set(true);
                if (this.i.get()) {
                    v();
                }
            }
        } catch (Exception e) {
            vl.j(e);
        }
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public void j(long j2) {
        com.bykv.vk.openvk.component.video.api.m.cw.j("CSJ_VIDEO_TTVideo", "seekTo: ");
        if (this.r) {
            this.xt.seekTo((int) j2, new SeekCompletionListener() { // from class: com.bytedance.sdk.component.vl.xt.xt.8
                @Override // com.bykv.vk.component.ttvideo.SeekCompletionListener
                public void onCompletion(boolean z) {
                    for (WeakReference weakReference : xt.this.v) {
                        if (weakReference != null && weakReference.get() != null) {
                            ((j.InterfaceC0183j) weakReference.get()).j(xt.this, z);
                        }
                    }
                    com.bykv.vk.openvk.component.video.api.m.cw.j("CSJ_VIDEO_TTVideo", "seekTo: ", " isSuccess =", Boolean.valueOf(z));
                }
            });
        } else {
            com.bykv.vk.openvk.component.video.api.m.cw.j("CSJ_VIDEO_TTVideo", "seekTo: ", "Can not exec seek, please exec setDataSource before seek");
        }
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public void j(j.InterfaceC0183j interfaceC0183j) {
        if (interfaceC0183j == null) {
            return;
        }
        for (WeakReference<j.InterfaceC0183j> weakReference : this.v) {
            if (weakReference != null && weakReference.get() == interfaceC0183j) {
                return;
            }
        }
        this.v.add(new WeakReference<>(interfaceC0183j));
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public void j(boolean z) {
        com.bykv.vk.openvk.component.video.api.m.cw.j("CSJ_VIDEO_TTVideo", "setIsMute: ");
        this.xt.setIsMute(z);
    }

    public static void j(Context context, String str, int i, String[] strArr, long[] jArr, boolean z, VideoEventEngineUploader videoEventEngineUploader) {
        boolean z2;
        try {
            TTPlayerClient.create(new MediaPlayerWrapper(), cw.getContext()).release();
            j.j(context, str, i, strArr, jArr, videoEventEngineUploader);
            j.j(z);
            z2 = true;
        } catch (Throwable unused) {
            z2 = false;
        }
        j = z2;
    }
}
