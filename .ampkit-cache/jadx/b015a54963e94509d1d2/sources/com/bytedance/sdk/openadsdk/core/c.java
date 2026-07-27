package com.bytedance.sdk.openadsdk.core;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import java.util.HashSet;

/* JADX INFO: loaded from: classes3.dex */
public class c {
    private static final HashSet<String> ae;
    private static int cw;
    private static final boolean j;
    private static Handler m;
    private static int r;
    private static final HashSet<String> tl;
    private static int up;
    private static final boolean xt;

    static {
        j = com.bytedance.sdk.openadsdk.core.rn.ch.av();
        xt = j();
        cw = -1;
        r = -1;
        up = -1;
        m = null;
        HashSet<String> hashSet = new HashSet<>();
        hashSet.add("HUAWEI C8812");
        hashSet.add("HUAWEI C8812E");
        hashSet.add("HUAWEI C8825D");
        hashSet.add("HUAWEI U8825D");
        hashSet.add("HUAWEI C8950D");
        hashSet.add("HUAWEI U8950D");
        ae = hashSet;
        HashSet<String> hashSet2 = new HashSet<>();
        hashSet2.add("ZTE V955");
        hashSet2.add("ZTE N881E");
        hashSet2.add("ZTE N881F");
        hashSet2.add("ZTE N880G");
        hashSet2.add("ZTE N880F");
        hashSet2.add("ZTE V889F");
        tl = hashSet2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void cw(com.bytedance.sdk.component.jy.cw cwVar) {
        if (cwVar == null) {
            return;
        }
        cwVar.setWebChromeClient(null);
        cwVar.setWebViewClient(null);
        View view = cwVar.getView();
        ViewParent parent = view.getParent();
        if (parent != null && (parent instanceof ViewGroup)) {
            ((ViewGroup) parent).removeView(view);
        }
        cwVar.removeAllViews();
        try {
            cwVar.destroy();
        } catch (Throwable unused) {
        }
    }

    public static void j(final Context context, final com.bytedance.sdk.component.jy.cw cwVar) {
        com.bytedance.sdk.openadsdk.l.ae.j(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.c.1
            @Override // java.lang.Runnable
            public void run() {
                c.xt(context, cwVar);
            }
        });
    }

    private static boolean j() {
        return j;
    }

    public static void xt(Context context, com.bytedance.sdk.component.jy.cw cwVar) {
        if (context == null || cwVar == null || !(context instanceof Activity)) {
            return;
        }
        Activity activity = (Activity) context;
        if (activity.isFinishing()) {
            try {
                cwVar.loadUrl("about:blank");
                if (up > 0) {
                    View rootView = cwVar.getView().getRootView();
                    if (rootView instanceof ViewGroup) {
                        View childAt = ((ViewGroup) rootView).getChildAt(0);
                        childAt.setDrawingCacheEnabled(true);
                        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(childAt.getDrawingCache());
                        childAt.setDrawingCacheEnabled(false);
                        ImageView imageView = new ImageView(activity);
                        imageView.setImageBitmap(bitmapCreateBitmap);
                        imageView.setVisibility(0);
                        ((ViewGroup) rootView).addView(imageView, new ViewGroup.LayoutParams(-1, -1));
                    }
                }
            } catch (Exception unused) {
            }
        }
    }

    public static void j(final com.bytedance.sdk.component.jy.cw cwVar) {
        com.bytedance.sdk.openadsdk.l.ae.j(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.c.2
            @Override // java.lang.Runnable
            public void run() {
                c.cw(cwVar);
            }
        });
    }
}
