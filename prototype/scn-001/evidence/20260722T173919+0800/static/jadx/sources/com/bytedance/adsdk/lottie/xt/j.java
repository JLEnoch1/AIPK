package com.bytedance.adsdk.lottie.xt;

import android.content.res.AssetManager;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.bytedance.adsdk.lottie.cw;
import com.bytedance.adsdk.lottie.model.ae;
import com.bytedance.adsdk.lottie.up.up;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class j {
    private final AssetManager r;
    private cw up;
    private final ae<String> j = new ae<>();
    private final Map<ae<String>, Typeface> xt = new HashMap();
    private final Map<String, Typeface> cw = new HashMap();
    private String m = ".ttf";

    public j(Drawable.Callback callback, cw cwVar) {
        this.up = cwVar;
        if (callback instanceof View) {
            this.r = ((View) callback).getContext().getAssets();
        } else {
            up.xt("LottieDrawable must be inside of a view for images to work.");
            this.r = null;
        }
    }

    private Typeface xt(com.bytedance.adsdk.lottie.model.cw cwVar) {
        Typeface typefaceCreateFromAsset;
        String strJ = cwVar.j();
        Typeface typeface = this.cw.get(strJ);
        if (typeface != null) {
            return typeface;
        }
        String strCw = cwVar.cw();
        String strXt = cwVar.xt();
        cw cwVar2 = this.up;
        if (cwVar2 != null) {
            typefaceCreateFromAsset = cwVar2.j(strJ, strCw, strXt);
            if (typefaceCreateFromAsset == null) {
                typefaceCreateFromAsset = this.up.j(strJ);
            }
        } else {
            typefaceCreateFromAsset = null;
        }
        cw cwVar3 = this.up;
        if (cwVar3 != null && typefaceCreateFromAsset == null) {
            String strXt2 = cwVar3.xt(strJ, strCw, strXt);
            if (strXt2 == null) {
                strXt2 = this.up.xt(strJ);
            }
            if (strXt2 != null) {
                try {
                    typefaceCreateFromAsset = Typeface.createFromAsset(this.r, strXt2);
                } catch (Throwable unused) {
                    typefaceCreateFromAsset = Typeface.DEFAULT;
                }
            }
        }
        if (cwVar.r() != null) {
            return cwVar.r();
        }
        if (typefaceCreateFromAsset == null) {
            try {
                typefaceCreateFromAsset = Typeface.createFromAsset(this.r, "fonts/" + strJ + this.m);
            } catch (Throwable unused2) {
                typefaceCreateFromAsset = Typeface.DEFAULT;
            }
        }
        this.cw.put(strJ, typefaceCreateFromAsset);
        return typefaceCreateFromAsset;
    }

    public void j(cw cwVar) {
        this.up = cwVar;
    }

    public void j(String str) {
        this.m = str;
    }

    public Typeface j(com.bytedance.adsdk.lottie.model.cw cwVar) {
        this.j.j(cwVar.j(), cwVar.cw());
        Typeface typeface = this.xt.get(this.j);
        if (typeface != null) {
            return typeface;
        }
        Typeface typefaceJ = j(xt(cwVar), cwVar.cw());
        this.xt.put(this.j, typefaceJ);
        return typefaceJ;
    }

    private Typeface j(Typeface typeface, String str) {
        boolean zContains = str.contains("Italic");
        boolean zContains2 = str.contains("Bold");
        int i = (zContains && zContains2) ? 3 : zContains ? 2 : zContains2 ? 1 : 0;
        return typeface.getStyle() == i ? typeface : Typeface.create(typeface, i);
    }
}
