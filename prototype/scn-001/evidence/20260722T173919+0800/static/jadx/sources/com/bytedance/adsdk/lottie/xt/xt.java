package com.bytedance.adsdk.lottie.xt;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import com.bytedance.adsdk.lottie.g;
import com.bytedance.adsdk.lottie.r;
import com.bytedance.adsdk.lottie.up.up;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class xt {
    private static final Object j = new Object();
    private final String cw;
    private r r;
    private final Map<String, g> up;
    private final Context xt;

    public xt(Drawable.Callback callback, String str, r rVar, Map<String, g> map) {
        if (TextUtils.isEmpty(str) || str.charAt(str.length() - 1) == '/') {
            this.cw = str;
        } else {
            this.cw = str + '/';
        }
        this.up = map;
        j(rVar);
        if (callback instanceof View) {
            this.xt = ((View) callback).getContext().getApplicationContext();
        } else {
            this.xt = null;
        }
    }

    private Bitmap xt(String str, Bitmap bitmap) {
        synchronized (j) {
        }
        return bitmap;
    }

    public void j(r rVar) {
        this.r = rVar;
    }

    public Bitmap j(String str, Bitmap bitmap) {
        if (bitmap != null) {
            return this.up.get(str).ws();
        }
        g gVar = this.up.get(str);
        Bitmap bitmapWs = gVar.ws();
        gVar.j(null);
        return bitmapWs;
    }

    public Bitmap j(String str) {
        g gVar = this.up.get(str);
        if (gVar == null) {
            return null;
        }
        Bitmap bitmapWs = gVar.ws();
        if (bitmapWs != null) {
            return bitmapWs;
        }
        r rVar = this.r;
        if (rVar != null) {
            return rVar.j(gVar);
        }
        Context context = this.xt;
        if (context == null) {
            return null;
        }
        String strVl = gVar.vl();
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inScaled = true;
        options.inDensity = 160;
        if (strVl.startsWith("data:") && strVl.indexOf("base64,") > 0) {
            try {
                byte[] bArrDecode = Base64.decode(strVl.substring(strVl.indexOf(44) + 1), 0);
                return xt(str, BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length, options));
            } catch (IllegalArgumentException e) {
                up.j("data URL did not have correct base64 format.", e);
                return null;
            }
        }
        try {
            if (!TextUtils.isEmpty(this.cw)) {
                try {
                    Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(context.getAssets().open(this.cw + strVl), null, options);
                    if (bitmapDecodeStream == null) {
                        up.xt("Decoded image `" + str + "` is null.");
                        return null;
                    }
                    return xt(str, com.bytedance.adsdk.lottie.up.g.j(bitmapDecodeStream, gVar.j(), gVar.xt()));
                } catch (IllegalArgumentException e2) {
                    up.j("Unable to decode image `" + str + "`.", e2);
                    return null;
                }
            }
            throw new IllegalStateException("You must set an images folder before loading an image. Set it with LottieComposition#setImagesFolder or LottieDrawable#setImagesFolder");
        } catch (IOException e3) {
            up.j("Unable to open asset.", e3);
            return null;
        }
    }

    public boolean j(Context context) {
        return (context == null && this.xt == null) || this.xt.equals(context);
    }
}
