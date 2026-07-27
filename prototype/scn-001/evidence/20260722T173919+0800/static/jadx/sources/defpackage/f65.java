package defpackage;

import android.content.Context;
import com.bytedance.sdk.component.utils.vl;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.ss.android.socialbase.downloader.downloader.cw;
import xyz.adscope.common.v2.dev.info.ResIdentify;

/* JADX INFO: loaded from: classes5.dex */
public class f65 {
    public static int a(String str) {
        try {
            return d(str, cw.nd().getPackageName());
        } catch (Exception e) {
            vl.j(e);
            return 0;
        }
    }

    public static int b(Context context, String str) {
        try {
            return context.getResources().getIdentifier(str, ResIdentify.RES_TYPE_STRING, context.getPackageName());
        } catch (Exception e) {
            vl.j(e);
            return 0;
        }
    }

    public static int c(String str) {
        try {
            return cw.nd().getResources().getIdentifier(str, ResIdentify.RES_TYPE_LAYOUT, cw.nd().getPackageName());
        } catch (Exception e) {
            vl.j(e);
            return 0;
        }
    }

    public static int d(String str, String str2) {
        try {
            return cw.nd().getResources().getIdentifier(str, "drawable", str2);
        } catch (Exception e) {
            vl.j(e);
            return 0;
        }
    }

    public static int e(String str) {
        try {
            return cw.nd().getResources().getIdentifier(str, RemoteMessageConst.Notification.COLOR, cw.nd().getPackageName());
        } catch (Exception e) {
            vl.j(e);
            return 0;
        }
    }

    public static int f(String str) {
        try {
            return cw.nd().getResources().getIdentifier(str, "style", cw.nd().getPackageName());
        } catch (Exception e) {
            vl.j(e);
            return 0;
        }
    }

    public static int g(String str) {
        try {
            return cw.nd().getResources().getIdentifier(str, "id", cw.nd().getPackageName());
        } catch (Exception e) {
            vl.j(e);
            return 0;
        }
    }

    public static int h(String str) {
        return b(cw.nd(), str);
    }

    public static int i(String str, String str2) {
        try {
            return cw.nd().getResources().getIdentifier(str, "attr", str2);
        } catch (Exception e) {
            vl.j(e);
            return 0;
        }
    }
}
