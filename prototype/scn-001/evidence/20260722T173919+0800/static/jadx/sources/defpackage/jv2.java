package defpackage;

import android.content.Context;
import android.text.TextUtils;
import com.bykv.vk.component.ttvideo.player.MediaFormat;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.luck.picture.lib.R;
import com.luck.picture.lib.compress.Checker;
import java.io.File;

/* JADX INFO: loaded from: classes4.dex */
public final class jv2 {
    public static String a(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return Checker.MIME_TYPE_JPEG;
            }
            String name = new File(str).getName();
            int iLastIndexOf = name.lastIndexOf(".");
            return "image/" + (iLastIndexOf == -1 ? "jpeg" : name.substring(iLastIndexOf + 1));
        } catch (Exception e) {
            e.printStackTrace();
            return Checker.MIME_TYPE_JPEG;
        }
    }

    public static String b(String str) {
        try {
            int iLastIndexOf = str.lastIndexOf(HXBridgeUtil.SPLIT_MARK) + 1;
            if (iLastIndexOf <= 0) {
                return ".png";
            }
            return "." + str.substring(iLastIndexOf);
        } catch (Exception e) {
            e.printStackTrace();
            return ".png";
        }
    }

    public static int c(String str) {
        if (TextUtils.isEmpty(str)) {
            return 1;
        }
        if (str.startsWith("video")) {
            return 2;
        }
        return str.startsWith(MediaFormat.KEY_AUDIO) ? 3 : 1;
    }

    public static String d(int i) {
        return i != 2 ? i != 3 ? Checker.MIME_TYPE_JPEG : "audio/mpeg" : "video/mp4";
    }

    public static boolean e(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith("content://");
    }

    public static boolean f(String str) {
        return str != null && (str.equals("image/gif") || str.equals("image/GIF"));
    }

    public static boolean g(String str) {
        return str != null && str.startsWith(MediaFormat.KEY_AUDIO);
    }

    public static boolean h(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith("http") || str.startsWith("https") || str.startsWith("/http") || str.startsWith("/https");
    }

    public static boolean i(String str) {
        return str != null && str.startsWith("image");
    }

    public static boolean j(String str) {
        return str != null && str.startsWith("video");
    }

    public static boolean k(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith(Checker.MIME_TYPE_JPG);
    }

    public static boolean l(String str, String str2) {
        return c(str) == c(str2);
    }

    public static boolean m(String str) {
        return (!TextUtils.isEmpty(str) && str.endsWith(".PNG")) || str.endsWith(".png") || str.endsWith(".jpeg") || str.endsWith(".gif") || str.endsWith(".GIF") || str.endsWith(".jpg") || str.endsWith(".webp") || str.endsWith(".WEBP") || str.endsWith(".JPEG") || str.endsWith(".bmp");
    }

    public static int n() {
        return 0;
    }

    @Deprecated
    public static int o() {
        return 3;
    }

    public static String p() {
        return "image/bmp";
    }

    public static int q() {
        return 1;
    }

    public static String r() {
        return Checker.MIME_TYPE_JPEG;
    }

    public static int s() {
        return 2;
    }

    public static String t() {
        return "image/webp";
    }

    public static String u(Context context, String str) {
        Context applicationContext = context.getApplicationContext();
        return j(str) ? applicationContext.getString(R.string.picture_video_error) : g(str) ? applicationContext.getString(R.string.picture_audio_error) : applicationContext.getString(R.string.picture_error);
    }
}
