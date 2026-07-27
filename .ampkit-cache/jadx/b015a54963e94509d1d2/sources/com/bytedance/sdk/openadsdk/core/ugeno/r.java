package com.bytedance.sdk.openadsdk.core.ugeno;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ImageDecoder;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.widget.ImageView;
import com.bytedance.adsdk.ugeno.cw.ws;
import com.bytedance.adsdk.ugeno.j;
import com.bytedance.sdk.component.adexpress.widget.GifView;
import com.bytedance.sdk.component.m.av;
import com.bytedance.sdk.component.m.qv;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.ats.ATSMethod;
import com.bytedance.sdk.openadsdk.core.rn.i;
import com.bytedance.sdk.openadsdk.core.tj.pz;
import com.bytedance.sdk.openadsdk.core.v;
import java.io.File;
import java.io.FileOutputStream;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class r implements com.bytedance.adsdk.ugeno.j {

    public interface j {
        void j(Drawable drawable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Drawable cw(byte[] bArr) {
        FileOutputStream fileOutputStream;
        try {
            boolean zCw = com.bytedance.sdk.openadsdk.core.multipro.xt.cw();
            File fileXt = com.bytedance.sdk.component.utils.m.xt(v.getContext(), zCw, zCw ? "UGEN_GIF_AD_CACHE/" : "/UGEN_GIF_CACHE/", "TT_UGEN_GIF_FILE");
            fileOutputStream = new FileOutputStream(fileXt);
            try {
                fileOutputStream.write(bArr, 0, bArr.length);
                if (Build.VERSION.SDK_INT >= 28) {
                    Drawable drawableDecodeDrawable = ImageDecoder.decodeDrawable(ImageDecoder.createSource(fileXt));
                    try {
                        fileOutputStream.close();
                    } catch (Throwable unused) {
                    }
                    return drawableDecodeDrawable;
                }
                BitmapDrawable bitmapDrawable = new BitmapDrawable(v.getContext().getResources(), BitmapFactory.decodeByteArray(bArr, 0, bArr.length));
                try {
                    fileOutputStream.close();
                } catch (Throwable unused2) {
                }
                return bitmapDrawable;
            } catch (Throwable th) {
                th = th;
                try {
                    vl.cw("ImageLoaderProvider", "GifView  getSourceByFile fail : ", th);
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (Throwable unused3) {
                        }
                    }
                    return null;
                } catch (Throwable th2) {
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (Throwable unused4) {
                        }
                    }
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            th = th3;
            fileOutputStream = null;
        }
    }

    public void xt(ws wsVar, String str, final j.InterfaceC0198j interfaceC0198j) {
        com.bytedance.sdk.component.m.oq oqVarCw = com.bytedance.sdk.openadsdk.g.xt.j(str).cw(1);
        j(wsVar, oqVarCw, str);
        oqVarCw.j(new av() { // from class: com.bytedance.sdk.openadsdk.core.ugeno.r.3
            @Override // com.bytedance.sdk.component.m.av
            @ATSMethod(1)
            public void j(qv qvVar) {
                if (qvVar == null) {
                    interfaceC0198j.j(null);
                    return;
                }
                j.InterfaceC0198j interfaceC0198j2 = interfaceC0198j;
                if (interfaceC0198j2 == null) {
                    interfaceC0198j2.j(null);
                    return;
                }
                if (qvVar.cw() instanceof Bitmap) {
                    interfaceC0198j.j((Bitmap) qvVar.cw());
                } else if (qvVar.cw() instanceof byte[]) {
                    try {
                        interfaceC0198j.j(BitmapFactory.decodeByteArray((byte[]) qvVar.cw(), 0, ((byte[]) qvVar.cw()).length));
                    } catch (Throwable unused) {
                    }
                }
            }

            @Override // com.bytedance.sdk.component.m.av
            @ATSMethod(2)
            public void j(int i, String str2, Throwable th) {
                j.InterfaceC0198j interfaceC0198j2 = interfaceC0198j;
                if (interfaceC0198j2 != null) {
                    interfaceC0198j2.j(null);
                }
            }
        });
    }

    @Override // com.bytedance.adsdk.ugeno.j
    public void j(ws wsVar, String str, ImageView imageView, j.InterfaceC0198j interfaceC0198j) {
        if (imageView instanceof GifView) {
            final GifView gifView = (GifView) imageView;
            gifView.setAdjustViewBounds(true);
            gifView.setBackgroundColor(0);
            com.bytedance.sdk.openadsdk.g.xt.j(str).cw(3).j(Bitmap.Config.RGB_565).j(new av() { // from class: com.bytedance.sdk.openadsdk.core.ugeno.r.1
                @Override // com.bytedance.sdk.component.m.av
                @ATSMethod(2)
                public void j(int i, String str2, Throwable th) {
                }

                @Override // com.bytedance.sdk.component.m.av
                @ATSMethod(1)
                public void j(qv qvVar) {
                    try {
                        Object objCw = qvVar.cw();
                        if (!(objCw instanceof byte[])) {
                            if (objCw instanceof Bitmap) {
                                gifView.setImageBitmap((Bitmap) objCw);
                            }
                        } else if (!qvVar.tl()) {
                            gifView.setImageDrawable(i.j((byte[]) objCw, 0));
                        } else {
                            gifView.j((byte[]) objCw, false);
                            gifView.setRepeatConfig(true);
                            gifView.xt();
                        }
                    } catch (Throwable th) {
                        j(1002, "", th);
                    }
                }
            });
            return;
        }
        com.bytedance.sdk.component.m.oq oqVarJ = com.bytedance.sdk.openadsdk.g.xt.j(str);
        j(wsVar, oqVarJ, str);
        oqVarJ.j(imageView);
    }

    public boolean xt(byte[] bArr) {
        return TextUtils.equals("png", com.bytedance.sdk.component.utils.g.j(Arrays.copyOfRange(bArr, 0, com.bytedance.sdk.component.utils.g.j()))) && com.bytedance.sdk.component.adexpress.r.m.j(bArr);
    }

    @Override // com.bytedance.adsdk.ugeno.j
    public void j(ws wsVar, String str, final ImageView imageView, int i, int i2, j.InterfaceC0198j interfaceC0198j) {
        com.bytedance.sdk.component.m.oq oqVarCw = com.bytedance.sdk.openadsdk.g.xt.j(str).cw(3);
        j(wsVar, oqVarCw, str);
        oqVarCw.j(new av() { // from class: com.bytedance.sdk.openadsdk.core.ugeno.r.2
            @Override // com.bytedance.sdk.component.m.av
            @ATSMethod(2)
            public void j(int i3, String str2, Throwable th) {
            }

            @Override // com.bytedance.sdk.component.m.av
            @ATSMethod(1)
            public void j(final qv qvVar) {
                if (imageView.isAttachedToWindow()) {
                    r.this.j(qvVar, imageView);
                } else {
                    imageView.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.ugeno.r.2.1
                        @Override // java.lang.Runnable
                        public void run() {
                            AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                            r.this.j(qvVar, imageView);
                        }
                    });
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(qv qvVar, ImageView imageView) {
        Object objCw = qvVar.cw();
        if (objCw instanceof byte[]) {
            if (!qvVar.tl()) {
                byte[] bArr = (byte[]) objCw;
                if (!xt(bArr)) {
                    if (j(bArr)) {
                        com.bytedance.sdk.component.adexpress.r.m.j(imageView, bArr, imageView.getWidth(), imageView.getHeight());
                        return;
                    }
                    int iJ = pz.j(imageView.getWidth(), imageView.getHeight());
                    Bitmap bitmapJ = new com.bytedance.sdk.component.m.cw.xt.j(imageView.getWidth(), imageView.getHeight(), imageView.getScaleType(), Bitmap.Config.RGB_565, imageView.getWidth() / iJ, imageView.getHeight() / iJ).j(bArr);
                    if (bitmapJ != null) {
                        imageView.setImageBitmap(bitmapJ);
                        return;
                    }
                    return;
                }
            }
            if (Build.VERSION.SDK_INT <= 30) {
                j((byte[]) objCw, imageView);
                return;
            } else {
                com.bytedance.sdk.component.adexpress.r.m.j(imageView, (byte[]) objCw, imageView.getWidth(), imageView.getHeight());
                return;
            }
        }
        if (objCw instanceof Bitmap) {
            imageView.setImageBitmap((Bitmap) objCw);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.j
    public void j(ws wsVar, String str, j.InterfaceC0198j interfaceC0198j) {
        xt(wsVar, str, interfaceC0198j);
    }

    private void j(ws wsVar, com.bytedance.sdk.component.m.oq oqVar, String str) {
        Map<String, Object> mapXt;
        if (wsVar == null || (mapXt = wsVar.xt()) == null) {
            return;
        }
        Object obj = mapXt.get("image_info");
        if (obj instanceof Map) {
            oqVar.xt((String) ((Map) obj).get(str));
        }
        String str2 = (String) mapXt.get("cache_dir");
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        oqVar.cw(str2);
    }

    private void j(byte[] bArr, final ImageView imageView) {
        try {
            vl.r("ImageLoaderProvider", "load animation image");
            j(bArr, new j() { // from class: com.bytedance.sdk.openadsdk.core.ugeno.r.4
                @Override // com.bytedance.sdk.openadsdk.core.ugeno.r.j
                public void j(final Drawable drawable) {
                    com.bytedance.sdk.openadsdk.l.ae.j(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.ugeno.r.4.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (Build.VERSION.SDK_INT >= 28) {
                                Drawable drawable2 = drawable;
                                if (drawable2 instanceof AnimatedImageDrawable) {
                                    ((AnimatedImageDrawable) drawable2).start();
                                }
                            }
                            imageView.setImageDrawable(drawable);
                        }
                    });
                }
            });
        } catch (Exception e) {
            vl.j(e);
        }
    }

    private void j(final byte[] bArr, final j jVar) {
        com.bytedance.sdk.component.oq.ae.xt(new com.bytedance.sdk.component.oq.g("csj_animation_drawable") { // from class: com.bytedance.sdk.openadsdk.core.ugeno.r.5
            @Override // java.lang.Runnable
            public void run() {
                Drawable drawableCw = r.this.cw(bArr);
                j jVar2 = jVar;
                if (jVar2 != null) {
                    jVar2.j(drawableCw);
                }
            }
        });
    }

    public boolean j(byte[] bArr) {
        return com.bytedance.sdk.component.adexpress.r.m.j(bArr, 0);
    }
}
