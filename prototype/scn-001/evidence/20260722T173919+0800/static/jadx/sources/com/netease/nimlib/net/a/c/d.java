package com.netease.nimlib.net.a.c;

import android.text.TextUtils;
import android.util.DisplayMetrics;
import androidx.annotation.Nullable;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.netease.nimlib.net.a.a.g;
import com.netease.nimlib.sdk.ServerAddresses;
import com.netease.nimlib.sdk.misc.model.LogDesensitizationConfig;
import com.netease.nimlib.sdk.misc.model.NosConfig;
import java.net.URLDecoder;

/* JADX INFO: loaded from: classes4.dex */
public class d {

    /* JADX INFO: renamed from: com.netease.nimlib.net.a.c.d$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f15747a;

        static {
            int[] iArr = new int[e.values().length];
            f15747a = iArr;
            try {
                iArr[e.Internal.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f15747a[e.Crop.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f15747a[e.External.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public static String a(com.netease.nimlib.net.a.b.c.d dVar, boolean z) {
        String strA;
        LogDesensitizationConfig logDesensitizationConfig = com.netease.nimlib.c.f().logDesensitizationConfig;
        String strE = dVar.e();
        if (!TextUtils.isEmpty(strE)) {
            String strA2 = g.a(dVar.a(), !strE.contains("?"));
            if (!TextUtils.isEmpty(strA2)) {
                strE = strE + strA2;
            }
            com.netease.nimlib.log.c.b.a.d("NosUtil", "make url with short url: " + com.netease.nimlib.log.b.a.a(strE, logDesensitizationConfig));
            return strE;
        }
        String strDecode = URLDecoder.decode(dVar.d());
        String strDecode2 = URLDecoder.decode(dVar.c());
        NosConfig nosConfigK = com.netease.nimlib.e.k();
        ServerAddresses serverAddressesI = com.netease.nimlib.c.i();
        if ((serverAddressesI == null || serverAddressesI.nosCdnEnable) && nosConfigK != null && nosConfigK.isValid()) {
            strA = nosConfigK.getCdnDomain() + HXBridgeUtil.SPLIT_MARK + strDecode;
        } else {
            String strK = com.netease.nimlib.d.g.k();
            if (c.a(strK)) {
                strA = c.a(strK, strDecode2, strDecode);
            } else {
                strA = com.netease.nimlib.d.g.l() + HXBridgeUtil.SPLIT_MARK + strDecode2 + HXBridgeUtil.SPLIT_MARK + strDecode;
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append(z ? "https://" : "http://");
        sb.append(strA);
        String string = sb.toString();
        com.netease.nimlib.log.c.b.a.d("NosUtil", "replaced raw url is: " + com.netease.nimlib.log.b.a.a(string, logDesensitizationConfig));
        if (dVar.a() <= 0) {
            return string;
        }
        String strA3 = g.a(dVar.a(), !string.contains("?"));
        if (TextUtils.isEmpty(strA3)) {
            return string;
        }
        return string + strA3;
    }

    public static String b(String str, e eVar, int i, int i2) {
        return b(str, b(eVar, i, i2));
    }

    private static boolean c(String str) {
        NosConfig nosConfigK = com.netease.nimlib.e.k();
        return ((nosConfigK != null && nosConfigK.isValid() && TextUtils.isEmpty(str)) || com.netease.nimlib.c.i() == null || com.netease.nimlib.c.i().nosAccess != null) ? false : true;
    }

    public static String b(String str) {
        return b(str, a());
    }

    public static String b(String str, String str2) {
        if (str == null) {
            return null;
        }
        return str + (str.contains("?") ? "&" : "?") + str2;
    }

    private static boolean c(e eVar, int i, int i2) {
        if (i < 0 || i2 < 0) {
            return false;
        }
        int i3 = AnonymousClass1.f15747a[eVar.ordinal()];
        return i3 != 1 ? (i3 == 2 || i3 == 3) && i > 0 && i2 > 0 : i > 0 || i2 > 0;
    }

    private static String b(e eVar, int i, int i2) {
        if (c(eVar, i, i2)) {
            return "imageView&thumbnail=" + i + a(eVar) + i2;
        }
        throw new IllegalArgumentException("width=" + i + ", height=" + i2);
    }

    private static final String b() {
        if (com.netease.nimlib.c.f().animatedImageThumbnailEnabled) {
            return "&tostatic=0";
        }
        return null;
    }

    public static String a(String str) {
        return a(str, (String) null);
    }

    public static String a(@Nullable String str, String str2) {
        if (str == null) {
            str = "";
        }
        return c(str2) ? str : c.a(str, str2);
    }

    public static String a(String str, int i, int i2) {
        e eVar = e.Internal;
        if (i2 > 0 && i > 0) {
            if ((i > i2 ? i / i2 : i2 / i) > 4) {
                eVar = e.External;
            }
        }
        int iMin = com.netease.nimlib.c.f().thumbnailSize;
        if (iMin <= 0) {
            DisplayMetrics displayMetrics = com.netease.nimlib.c.b().getApplicationContext().getResources().getDisplayMetrics();
            iMin = Math.min(displayMetrics.widthPixels, displayMetrics.heightPixels) / 2;
        }
        return b(str, a(eVar, iMin, iMin));
    }

    public static String a(String str, e eVar, int i, int i2) {
        return b(str, a(eVar, i, i2));
    }

    public static String a(String str, int i) {
        return b(str, a(i));
    }

    private static String a(e eVar, int i, int i2) {
        if (c(eVar, i, i2)) {
            StringBuilder sb = new StringBuilder();
            sb.append("thumbnail=");
            sb.append(i);
            sb.append(a(eVar));
            sb.append(i2);
            sb.append("&imageView");
            String strB = b();
            if (!TextUtils.isEmpty(strB)) {
                sb.append(strB);
            }
            return sb.toString();
        }
        throw new IllegalArgumentException("width=" + i + ", height=" + i2);
    }

    private static String a() {
        return a(0);
    }

    private static String a(int i) {
        return "vframe&offset=" + i;
    }

    private static String a(e eVar) {
        int i = AnonymousClass1.f15747a[eVar.ordinal()];
        if (i == 1) {
            return "x";
        }
        if (i == 2) {
            return "y";
        }
        if (i == 3) {
            return "z";
        }
        throw new IllegalArgumentException("thumb: " + eVar);
    }
}
