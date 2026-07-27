package com.bytedance.sdk.component.utils;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.lang.reflect.Method;
import xyz.adscope.common.v2.dev.info.ResIdentify;

/* JADX INFO: loaded from: classes2.dex */
public final class kt {
    private static Resources cw = null;

    @SuppressLint({"StaticFieldLeak"})
    private static Context j = null;
    private static boolean m = false;
    private static String r = null;
    private static boolean up = false;
    private static String xt;

    public static int ae(Context context, String str) {
        return j(context, str, ResIdentify.RES_TYPE_LAYOUT);
    }

    private static String cw(Context context) {
        if (r == null) {
            r = context.getPackageName();
        }
        return r;
    }

    public static int g(Context context, String str) {
        return j(context, str, "dimen");
    }

    private static int j(Context context, String str, String str2) {
        int identifier = j(context).getIdentifier(str, str2, cw(context));
        if (identifier != 0) {
            return identifier;
        }
        if (up) {
            return context.getResources().getIdentifier(str, str2, cw(context));
        }
        xt(context);
        return j(context).getIdentifier(str, str2, cw(context));
    }

    public static int m(Context context, String str) {
        return j(context, str, "id");
    }

    public static int oq(Context context, String str) {
        return j(context).getColor(qv(context, str));
    }

    public static int qv(Context context, String str) {
        return j(context, str, RemoteMessageConst.Notification.COLOR);
    }

    public static Bitmap r(Context context, String str) {
        return BitmapFactory.decodeResource(j(context), up(context, str));
    }

    public static int tl(Context context, String str) {
        return j(context, str, "style");
    }

    public static int up(Context context, String str) {
        try {
            return j(context, str, "drawable");
        } catch (Exception unused) {
            return 0;
        }
    }

    public static int vl(Context context, String str) {
        return j(context, str, "anim");
    }

    public static int xt(Context context, String str) {
        return j(context, str, ResIdentify.RES_TYPE_STRING);
    }

    public static synchronized void xt(Context context) {
        try {
            if (TextUtils.isEmpty(xt)) {
                return;
            }
            Resources resources = context.getResources();
            cw = new Resources(xt(resources.getAssets(), xt + "/apk/base-1.apk"), resources.getDisplayMetrics(), resources.getConfiguration());
            r = context.getPackageName();
            up = true;
        } catch (Throwable th) {
            vl.cw("ResourceHelp", "makePluginResources failed", th);
        }
    }

    public static Drawable cw(Context context, String str) {
        try {
            return j(context).getDrawable(up(context, str));
        } catch (Exception e) {
            vl.j(e);
            return null;
        }
    }

    public static String j(Context context, String str) {
        return j(context).getString(xt(context, str));
    }

    public static void j(Context context, String str, ImageView imageView) {
        Drawable drawable = j(context).getDrawable(up(context, str));
        if (imageView != null) {
            imageView.setImageDrawable(drawable);
        }
    }

    public static void j(Context context, String str, View view) {
        Drawable drawable = j(context).getDrawable(up(context, str));
        if (view != null) {
            view.setBackground(drawable);
        }
    }

    private static AssetManager xt(AssetManager assetManager, String str) {
        AssetManager assetManager2;
        try {
            if (assetManager.getClass().getName().equals("android.content.res.BaiduAssetManager")) {
                assetManager2 = (AssetManager) Class.forName("android.content.res.BaiduAssetManager").getConstructor(new Class[0]).newInstance(new Object[0]);
            } else {
                assetManager2 = (AssetManager) AssetManager.class.newInstance();
            }
            j(assetManager2, str);
            assetManager = assetManager2;
        } catch (Exception unused) {
            j(assetManager, str);
        }
        try {
            p.j(assetManager, "ensureStringBlocks", new Object[0]);
        } catch (Exception unused2) {
        }
        return assetManager;
    }

    public static Resources j(Context context) {
        Resources resources = cw;
        if (resources == null) {
            resources = null;
        }
        Context context2 = j;
        if (context2 != null) {
            resources = context2.getResources();
        }
        return resources == null ? context.getResources() : resources;
    }

    public static boolean j(AssetManager assetManager, String str) {
        Method methodJ = p.j((Class<?>) AssetManager.class, "addAssetPath", (Class<?>[]) new Class[]{String.class});
        if (methodJ == null) {
            methodJ = p.j((Class<?>) AssetManager.class, "addAssetPath", (Class<?>[]) new Class[]{String.class});
        }
        if (methodJ != null) {
            int i = 3;
            while (true) {
                int i2 = i - 1;
                if (i < 0) {
                    break;
                }
                if (((Integer) methodJ.invoke(assetManager, str)).intValue() != 0) {
                    return true;
                }
                i = i2;
            }
        }
        return false;
    }
}
