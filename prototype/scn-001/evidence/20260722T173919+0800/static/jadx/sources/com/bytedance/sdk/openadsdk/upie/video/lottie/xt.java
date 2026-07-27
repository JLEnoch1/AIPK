package com.bytedance.sdk.openadsdk.upie.video.lottie;

import android.graphics.SurfaceTexture;
import android.text.TextUtils;
import android.view.SurfaceHolder;
import com.bykv.vk.openvk.component.video.api.cw.r;
import com.bykv.vk.openvk.component.video.api.j;
import com.bytedance.adsdk.lottie.LottieAnimationView;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.upie.xt;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class xt implements com.bykv.vk.openvk.component.video.api.j {
    private final int cw;
    private final com.bykv.vk.openvk.component.video.api.j g;
    private long m;
    private final com.bykv.vk.openvk.component.video.api.renderview.xt qv;
    private boolean r;
    private LottieAnimationView vl;
    private final int xt;
    private final String j = "UpieVideoPlayer";
    private int up = 0;
    private volatile boolean ae = false;
    private volatile boolean tl = false;
    private final Map<j.InterfaceC0183j, j.InterfaceC0183j> oq = new ConcurrentHashMap();

    public xt(com.bykv.vk.openvk.component.video.api.j jVar, com.bytedance.sdk.openadsdk.upie.j jVar2, com.bykv.vk.openvk.component.video.api.renderview.xt xtVar) {
        this.g = jVar;
        this.xt = jVar2.r();
        this.cw = jVar2.up();
        this.qv = xtVar;
        if (xtVar instanceof UpieVideoView) {
            this.vl = ((UpieVideoView) xtVar).getLottieAnimationView();
        }
        j(jVar2.j());
    }

    static /* synthetic */ int j(xt xtVar) {
        int i = xtVar.up;
        xtVar.up = i + 1;
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kt() {
        com.bytedance.sdk.openadsdk.upie.j.xt.xt(new Runnable() { // from class: com.bytedance.sdk.openadsdk.upie.video.lottie.xt.4
            @Override // java.lang.Runnable
            public void run() {
                if (xt.this.tl && xt.this.ae) {
                    xt.this.g.xt();
                    if (xt.this.vl != null) {
                        xt.this.vl.j();
                        if (xt.this.m > 0) {
                            xt xtVar = xt.this;
                            xtVar.xt(xtVar.m);
                        }
                    }
                }
            }
        });
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public long av() {
        return this.g.av();
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public boolean az() {
        boolean z = !this.r && this.g.az();
        vl.j("UpieVideoPlayer", "--==--isReleased: " + z + ",      errorInvoked: " + this.r);
        return z;
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public int i() {
        return this.g.i();
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public boolean jy() {
        boolean z = !this.r && this.g.jy();
        vl.j("UpieVideoPlayer", "--==--isPlaying: " + z + ",      errorInvoked: " + this.r);
        return z;
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public long mi() {
        return this.g.mi();
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public long w() {
        return this.g.w();
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public boolean ws() {
        boolean z = !this.r && this.g.ws();
        vl.j("UpieVideoPlayer", "--==--isPaused: " + z + ",      errorInvoked: " + this.r);
        return z;
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public SurfaceHolder ae() {
        return this.g.ae();
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public boolean g() {
        boolean z = !this.r && this.g.g();
        vl.j("UpieVideoPlayer", "--==--isCompleted: " + z + ",      errorInvoked: " + this.r);
        return z;
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public boolean m() {
        return this.g.m();
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public boolean oq() {
        boolean z = !this.r && this.g.oq();
        vl.j("UpieVideoPlayer", "--==--isStarted: " + z + ",      errorInvoked: " + this.r);
        return z;
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public int qv() {
        return this.xt;
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public void r() {
        vl.j("UpieVideoPlayer", "--==--stop");
        this.g.r();
        LottieAnimationView lottieAnimationView = this.vl;
        if (lottieAnimationView != null) {
            lottieAnimationView.ae();
        }
        com.bykv.vk.openvk.component.video.api.renderview.xt xtVar = this.qv;
        if (xtVar instanceof UpieVideoView) {
            ((UpieVideoView) xtVar).xt();
        }
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public SurfaceTexture tl() {
        return this.g.tl();
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public void up() {
        vl.j("UpieVideoPlayer", "--==--release");
        this.g.up();
        LottieAnimationView lottieAnimationView = this.vl;
        if (lottieAnimationView != null) {
            lottieAnimationView.m();
        }
        com.bykv.vk.openvk.component.video.api.renderview.xt xtVar = this.qv;
        if (xtVar instanceof UpieVideoView) {
            ((UpieVideoView) xtVar).xt();
        }
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public int vl() {
        return this.cw;
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public void cw() {
        vl.j("UpieVideoPlayer", "--==--pause");
        this.g.cw();
        LottieAnimationView lottieAnimationView = this.vl;
        if (lottieAnimationView != null) {
            lottieAnimationView.ae();
        }
        com.bykv.vk.openvk.component.video.api.renderview.xt xtVar = this.qv;
        if (xtVar instanceof UpieVideoView) {
            ((UpieVideoView) xtVar).xt();
        }
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public void xt() {
        vl.j("UpieVideoPlayer", "--==--play");
        this.g.xt();
        LottieAnimationView lottieAnimationView = this.vl;
        if (lottieAnimationView != null) {
            lottieAnimationView.xt();
        }
        com.bykv.vk.openvk.component.video.api.renderview.xt xtVar = this.qv;
        if (xtVar instanceof UpieVideoView) {
            ((UpieVideoView) xtVar).j();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(final String str) {
        if (TextUtils.isEmpty(str)) {
            j(new com.bykv.vk.openvk.component.video.api.cw.xt(60008, 10000, "lottieJsonUrl为空"));
        } else {
            com.bytedance.sdk.openadsdk.upie.j.xt.cw(new Runnable() { // from class: com.bytedance.sdk.openadsdk.upie.video.lottie.xt.1
                @Override // java.lang.Runnable
                public void run() {
                    String strJ = com.bytedance.sdk.openadsdk.upie.xt.j().j(str);
                    if (TextUtils.isEmpty(strJ)) {
                        com.bytedance.sdk.openadsdk.upie.xt.j().j(str, new xt.j<String>() { // from class: com.bytedance.sdk.openadsdk.upie.video.lottie.xt.1.1
                            @Override // com.bytedance.sdk.openadsdk.upie.xt.j
                            public void j(String str2) {
                                vl.j("UpieVideoPlayer", "--==-- lottie load jsonStr ok");
                                AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                                xt.this.j(str2, str);
                            }

                            @Override // com.bytedance.sdk.openadsdk.upie.xt.j
                            public void j(int i, String str2) {
                                vl.j("UpieVideoPlayer", "--==-- lottie jsonStr load fail: " + i + ", " + str2);
                                if (i == 10006) {
                                    xt.this.j(new com.bykv.vk.openvk.component.video.api.cw.xt(60008, i, str2));
                                    return;
                                }
                                xt.j(xt.this);
                                if (xt.this.up <= 3) {
                                    AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                                    xt.this.j(str);
                                } else {
                                    xt.this.j(new com.bykv.vk.openvk.component.video.api.cw.xt(60008, i, str2));
                                }
                            }
                        });
                    } else {
                        vl.j("UpieVideoPlayer", "--==-- lottie use cache ok");
                        xt.this.j(strJ, str);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void xt(long j) {
        LottieAnimationView lottieAnimationView = this.vl;
        if (lottieAnimationView != null) {
            long duration = lottieAnimationView.getDuration();
            if (duration <= 0) {
                duration = w();
            }
            if (duration > 0) {
                this.vl.setProgress((j % duration) / duration);
            }
        }
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public void cw(boolean z) {
        this.g.cw(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(final com.bykv.vk.openvk.component.video.api.cw.xt xtVar) {
        com.bytedance.sdk.openadsdk.upie.j.xt.xt(new Runnable() { // from class: com.bytedance.sdk.openadsdk.upie.video.lottie.xt.2
            @Override // java.lang.Runnable
            public void run() {
                if (xt.this.r) {
                    return;
                }
                xt.this.r = true;
                vl.j("UpieVideoPlayer", "--==--play err, code: " + xtVar.j() + ", extra: " + xtVar.xt() + ", msg: " + xtVar.cw());
                Iterator it = xt.this.oq.entrySet().iterator();
                while (it.hasNext()) {
                    ((j.InterfaceC0183j) ((Map.Entry) it.next()).getKey()).j(xt.this, xtVar);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(final String str, final String str2) {
        com.bytedance.sdk.openadsdk.upie.j.xt.j(new Runnable() { // from class: com.bytedance.sdk.openadsdk.upie.video.lottie.xt.3
            @Override // java.lang.Runnable
            public void run() {
                xt.this.ae = true;
                if (xt.this.vl != null) {
                    xt.this.vl.j(str, str2);
                }
                xt.this.kt();
            }
        });
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public void j(r rVar) {
        vl.j("UpieVideoPlayer", "--==--setDataSource: ".concat(String.valueOf(rVar)));
        this.g.j(rVar);
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public void xt(boolean z) {
        this.g.xt(z);
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public void j(boolean z) {
        vl.j("UpieVideoPlayer", "--==--isMute: ".concat(String.valueOf(z)));
        this.g.j(z);
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public void xt(int i) {
        this.g.xt(i);
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public void j(int i) {
        vl.j("UpieVideoPlayer", "--==--setSeekMode: ".concat(String.valueOf(i)));
        this.g.j(i);
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public void j(boolean z, long j, boolean z2) {
        vl.j("UpieVideoPlayer", "--==--start: " + z + ", " + j + ", " + z2);
        this.g.j(z, j, z2);
        this.m = j;
        com.bykv.vk.openvk.component.video.api.renderview.xt xtVar = this.qv;
        if (xtVar instanceof UpieVideoView) {
            ((UpieVideoView) xtVar).j();
        }
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public void j() {
        vl.j("UpieVideoPlayer", "--==--restart");
        this.g.j();
        LottieAnimationView lottieAnimationView = this.vl;
        if (lottieAnimationView != null) {
            lottieAnimationView.m();
            this.vl.setProgress(0.0f);
            this.vl.j();
        }
        com.bykv.vk.openvk.component.video.api.renderview.xt xtVar = this.qv;
        if (xtVar instanceof UpieVideoView) {
            ((UpieVideoView) xtVar).j();
        }
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public void j(long j) {
        vl.j("UpieVideoPlayer", "--==--seekTo: ".concat(String.valueOf(j)));
        this.g.j(j);
        xt(j);
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public void j(SurfaceHolder surfaceHolder) {
        this.g.j(surfaceHolder);
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public void j(SurfaceTexture surfaceTexture) {
        this.g.j(surfaceTexture);
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public void j(final j.InterfaceC0183j interfaceC0183j) {
        if (interfaceC0183j == null) {
            return;
        }
        j.InterfaceC0183j interfaceC0183j2 = new j.InterfaceC0183j() { // from class: com.bytedance.sdk.openadsdk.upie.video.lottie.xt.5
            @Override // com.bykv.vk.openvk.component.video.api.j.InterfaceC0183j
            public void cw(com.bykv.vk.openvk.component.video.api.j jVar) {
                interfaceC0183j.cw(xt.this);
            }

            @Override // com.bykv.vk.openvk.component.video.api.j.InterfaceC0183j
            public void j(com.bykv.vk.openvk.component.video.api.j jVar) {
                interfaceC0183j.j(xt.this);
            }

            @Override // com.bykv.vk.openvk.component.video.api.j.InterfaceC0183j
            public void xt(com.bykv.vk.openvk.component.video.api.j jVar) {
                com.bytedance.sdk.openadsdk.upie.j.xt.j(new Runnable() { // from class: com.bytedance.sdk.openadsdk.upie.video.lottie.xt.5.2
                    @Override // java.lang.Runnable
                    public void run() {
                        xt.this.tl = true;
                        if (!xt.this.ae) {
                            xt.this.g.cw();
                        }
                        AnonymousClass5 anonymousClass5 = AnonymousClass5.this;
                        interfaceC0183j.xt(xt.this);
                        xt.this.kt();
                    }
                });
            }

            @Override // com.bykv.vk.openvk.component.video.api.j.InterfaceC0183j
            public void j(com.bykv.vk.openvk.component.video.api.j jVar, final long j) {
                com.bytedance.sdk.openadsdk.upie.j.xt.j(new Runnable() { // from class: com.bytedance.sdk.openadsdk.upie.video.lottie.xt.5.1
                    @Override // java.lang.Runnable
                    public void run() {
                        AnonymousClass5 anonymousClass5 = AnonymousClass5.this;
                        interfaceC0183j.j(xt.this, j);
                    }
                });
            }

            @Override // com.bykv.vk.openvk.component.video.api.j.InterfaceC0183j
            public void xt(com.bykv.vk.openvk.component.video.api.j jVar, int i) {
                interfaceC0183j.xt(xt.this, i);
            }

            @Override // com.bykv.vk.openvk.component.video.api.j.InterfaceC0183j
            public void j(com.bykv.vk.openvk.component.video.api.j jVar, com.bykv.vk.openvk.component.video.api.cw.xt xtVar) {
                xt.this.j(xtVar);
            }

            @Override // com.bykv.vk.openvk.component.video.api.j.InterfaceC0183j
            public void j(com.bykv.vk.openvk.component.video.api.j jVar, boolean z) {
                interfaceC0183j.j(xt.this, z);
            }

            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // com.bykv.vk.openvk.component.video.api.j.InterfaceC0183j
            public void j(com.bykv.vk.openvk.component.video.api.j jVar, int i, int i2) {
                j.InterfaceC0183j interfaceC0183j3 = interfaceC0183j;
                xt xtVar = xt.this;
                interfaceC0183j3.j((com.bykv.vk.openvk.component.video.api.j) xtVar, xtVar.xt, xt.this.cw);
            }

            @Override // com.bykv.vk.openvk.component.video.api.j.InterfaceC0183j
            public void j(com.bykv.vk.openvk.component.video.api.j jVar, int i, int i2, int i3) {
                interfaceC0183j.j(xt.this, i, i2, i3);
            }

            @Override // com.bykv.vk.openvk.component.video.api.j.InterfaceC0183j
            public void j(com.bykv.vk.openvk.component.video.api.j jVar, int i) {
                interfaceC0183j.j((com.bykv.vk.openvk.component.video.api.j) xt.this, i);
            }

            @Override // com.bykv.vk.openvk.component.video.api.j.InterfaceC0183j
            public void j(com.bykv.vk.openvk.component.video.api.j jVar, long j, long j2) {
                interfaceC0183j.j(xt.this, j, j2);
            }

            @Override // com.bykv.vk.openvk.component.video.api.j.InterfaceC0183j
            public void j(com.bykv.vk.openvk.component.video.api.j jVar, JSONObject jSONObject, String str) {
                interfaceC0183j.j(xt.this, jSONObject, str);
            }
        };
        this.oq.put(interfaceC0183j, interfaceC0183j2);
        this.g.j(interfaceC0183j2);
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public void j(float f) {
        this.g.j(f);
        LottieAnimationView lottieAnimationView = this.vl;
        if (lottieAnimationView != null) {
            lottieAnimationView.setSpeed(f);
        }
    }
}
