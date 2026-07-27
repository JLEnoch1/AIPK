package com.bytedance.adsdk.lottie.model.layer;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.bykv.vk.openvk.component.video.api.j;
import com.bytedance.adsdk.lottie.LottieAnimationView;
import com.bytedance.adsdk.lottie.kt;
import com.xiaomi.mipush.sdk.Constants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class xt extends ae {
    private final Runnable az;
    private float g;
    private LottieAnimationView jy;
    private com.bykv.vk.openvk.component.video.j.r.r oq;
    private volatile boolean qv;
    private float tl;
    private TextureView vl;
    private final Handler ws;

    /* JADX WARN: Removed duplicated region for block: B:17:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public xt(com.bytedance.adsdk.lottie.tl tlVar, tl tlVar2, final Context context) {
        JSONObject jSONObject;
        super(tlVar, tlVar2);
        this.tl = -1.0f;
        this.g = -1.0f;
        this.ws = new Handler(Looper.getMainLooper());
        this.az = new Runnable() { // from class: com.bytedance.adsdk.lottie.model.layer.xt.4
            @Override // java.lang.Runnable
            public void run() {
                if (xt.this.jy != null) {
                    xt.this.jy.invalidate();
                }
                xt.this.ws.postDelayed(xt.this.az, 40L);
            }
        };
        if (((ae) this).ae == null || tlVar == null || context == null) {
            return;
        }
        LottieAnimationView lottieAnimationViewXt = tlVar.xt();
        this.jy = lottieAnimationViewXt;
        if (lottieAnimationViewXt == null) {
            return;
        }
        float fJ = com.bytedance.adsdk.lottie.up.g.j();
        this.tl = (int) (((ae) this).ae.j() * fJ);
        this.g = (int) (((ae) this).ae.xt() * fJ);
        kt ktVarCh = tlVar.ch();
        if (ktVarCh != null) {
            String strJ = ktVarCh.j(((ae) this).ae.vl());
            if (TextUtils.isEmpty(strJ)) {
                jSONObject = null;
            } else {
                try {
                    jSONObject = new JSONObject(strJ);
                } catch (JSONException e) {
                    com.bytedance.sdk.component.utils.vl.j(e);
                    jSONObject = null;
                }
            }
        }
        if (jSONObject != null) {
            final String strOptString = jSONObject.optString("file_hash");
            final String strOptString2 = jSONObject.optString("video_url");
            jSONObject.optString("video_duration");
            jSONObject.optString("resolution");
            if (TextUtils.isEmpty(strOptString2)) {
                return;
            }
            TextureView textureView = new TextureView(context);
            this.vl = textureView;
            textureView.setSurfaceTextureListener(new TextureView.SurfaceTextureListener() { // from class: com.bytedance.adsdk.lottie.model.layer.xt.1
                @Override // android.view.TextureView.SurfaceTextureListener
                public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
                    xt.this.j(strOptString2, strOptString, context, surfaceTexture);
                    xt.this.i();
                }

                @Override // android.view.TextureView.SurfaceTextureListener
                public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
                    xt.this.ws();
                    surfaceTexture.release();
                    xt.this.av();
                    return true;
                }

                @Override // android.view.TextureView.SurfaceTextureListener
                public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
                }

                @Override // android.view.TextureView.SurfaceTextureListener
                public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
                }
            });
            this.jy.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.bytedance.adsdk.lottie.model.layer.xt.2
                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewAttachedToWindow(View view) {
                    if (xt.this.jy == view) {
                        if (xt.this.xt()) {
                            xt.this.jy.removeOnAttachStateChangeListener(this);
                        } else {
                            xt.this.j(new Runnable() { // from class: com.bytedance.adsdk.lottie.model.layer.xt.2.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    xt.this.az();
                                }
                            });
                        }
                    }
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewDetachedFromWindow(View view) {
                    if (xt.this.jy == view) {
                        xt.this.j(new Runnable() { // from class: com.bytedance.adsdk.lottie.model.layer.xt.2.2
                            @Override // java.lang.Runnable
                            public void run() {
                                ViewParent parent = xt.this.vl.getParent();
                                if (parent instanceof ViewGroup) {
                                    ((ViewGroup) parent).removeView(xt.this.vl);
                                }
                            }
                        });
                    }
                }
            });
            az();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void av() {
        this.ws.removeCallbacksAndMessages(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void az() {
        ViewParent parent = this.vl.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this.vl);
        }
        ViewParent parent2 = this.jy.getParent();
        if (parent2 instanceof ViewGroup) {
            this.vl.setTranslationX(2.1474836E9f);
            ((ViewGroup) parent2).addView(this.vl);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        av();
        if (this.jy != null) {
            this.ws.postDelayed(this.az, 40L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ws() {
        if (this.oq != null) {
            if (this.qv) {
                this.oq.r();
            }
            this.oq.up();
            this.oq = null;
        }
    }

    @Override // com.bytedance.adsdk.lottie.model.layer.ae, com.bytedance.adsdk.lottie.model.layer.cw
    public void xt(Canvas canvas, Matrix matrix, int i) {
        if (this.tl <= 0.0f || this.vl == null) {
            return;
        }
        canvas.save();
        canvas.concat(matrix);
        j(i);
        float fTl = tl();
        j(this.vl, (int) this.tl, (int) this.g);
        this.vl.setAlpha(fTl);
        this.vl.draw(canvas);
        canvas.restore();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(String str, String str2, Context context, SurfaceTexture surfaceTexture) {
        ws();
        com.bykv.vk.openvk.component.video.j.r.r rVar = new com.bykv.vk.openvk.component.video.j.r.r("uttie");
        this.oq = rVar;
        rVar.j(surfaceTexture);
        this.oq.j(new j.InterfaceC0183j() { // from class: com.bytedance.adsdk.lottie.model.layer.xt.3
            @Override // com.bykv.vk.openvk.component.video.api.j.InterfaceC0183j
            public void cw(com.bykv.vk.openvk.component.video.api.j jVar) {
            }

            @Override // com.bykv.vk.openvk.component.video.api.j.InterfaceC0183j
            public void j(com.bykv.vk.openvk.component.video.api.j jVar) {
            }

            @Override // com.bykv.vk.openvk.component.video.api.j.InterfaceC0183j
            public void j(com.bykv.vk.openvk.component.video.api.j jVar, int i) {
            }

            @Override // com.bykv.vk.openvk.component.video.api.j.InterfaceC0183j
            public void j(com.bykv.vk.openvk.component.video.api.j jVar, int i, int i2) {
            }

            @Override // com.bykv.vk.openvk.component.video.api.j.InterfaceC0183j
            public void j(com.bykv.vk.openvk.component.video.api.j jVar, int i, int i2, int i3) {
            }

            @Override // com.bykv.vk.openvk.component.video.api.j.InterfaceC0183j
            public void j(com.bykv.vk.openvk.component.video.api.j jVar, long j) {
            }

            @Override // com.bykv.vk.openvk.component.video.api.j.InterfaceC0183j
            public void j(com.bykv.vk.openvk.component.video.api.j jVar, long j, long j2) {
            }

            @Override // com.bykv.vk.openvk.component.video.api.j.InterfaceC0183j
            public void j(com.bykv.vk.openvk.component.video.api.j jVar, com.bykv.vk.openvk.component.video.api.cw.xt xtVar) {
                com.bytedance.sdk.component.utils.vl.r("uttie-video", xtVar.j() + Constants.COLON_SEPARATOR + xtVar.xt() + Constants.COLON_SEPARATOR + xtVar.cw());
            }

            @Override // com.bykv.vk.openvk.component.video.api.j.InterfaceC0183j
            public void j(com.bykv.vk.openvk.component.video.api.j jVar, JSONObject jSONObject, String str3) {
            }

            @Override // com.bykv.vk.openvk.component.video.api.j.InterfaceC0183j
            public void j(com.bykv.vk.openvk.component.video.api.j jVar, boolean z) {
            }

            @Override // com.bykv.vk.openvk.component.video.api.j.InterfaceC0183j
            public void xt(com.bykv.vk.openvk.component.video.api.j jVar) {
                xt.this.qv = true;
                jVar.cw(true);
            }

            @Override // com.bykv.vk.openvk.component.video.api.j.InterfaceC0183j
            public void xt(com.bykv.vk.openvk.component.video.api.j jVar, int i) {
            }
        });
        com.bykv.vk.openvk.component.video.api.cw.cw cwVar = new com.bykv.vk.openvk.component.video.api.cw.cw();
        cwVar.cw(str);
        cwVar.up(str2);
        this.oq.j(new com.bykv.vk.openvk.component.video.api.cw.r(com.bytedance.adsdk.lottie.up.xt.xt(context), cwVar, null, 0, 0));
        this.oq.j(true);
        this.oq.j(true, 0L, true);
    }

    private static void j(View view, int i, int i2) {
        view.layout(0, 0, i, i2);
        view.measure(View.MeasureSpec.makeMeasureSpec(i, 1073741824), View.MeasureSpec.makeMeasureSpec(i2, 1073741824));
        view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
    }
}
