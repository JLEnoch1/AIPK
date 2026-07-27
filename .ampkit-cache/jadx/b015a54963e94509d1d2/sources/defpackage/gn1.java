package defpackage;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.core.content.FileProvider;
import androidx.webkit.internal.AssetHelper;
import com.umeng.analytics.pro.ei;
import java.io.File;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public class gn1 {
    private static Intent a(@NonNull Context context, @NonNull String str, @NonNull String str2) {
        Uri uriFromFile;
        Intent intent = new Intent();
        intent.addFlags(268435456);
        intent.setAction("android.intent.action.VIEW");
        if (o()) {
            uriFromFile = FileProvider.getUriForFile(context, context.getApplicationInfo().packageName + ".zcy.app.fileprovider", new File(str));
        } else {
            uriFromFile = Uri.fromFile(new File(str));
        }
        intent.setDataAndType(uriFromFile, str2);
        intent.addFlags(1);
        return intent;
    }

    private static Intent b(@NonNull Context context, @NonNull String str) {
        return a(context, str, "*/*");
    }

    private static Intent c(@NonNull Context context, @NonNull String str) {
        return a(context, str, "application/vnd.android.package-archive");
    }

    private static Intent d(@NonNull Context context, @NonNull String str) {
        Intent intentA = a(context, str, "audio/*");
        intentA.putExtra("oneshot", 0);
        intentA.putExtra("configchange", 0);
        return intentA;
    }

    private static Intent e(@NonNull Context context, @NonNull String str) {
        return a(context, str, "application/x-chm");
    }

    private static Intent f(@NonNull Context context, @NonNull String str) {
        return a(context, str, "application/vnd.ms-excel");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static Intent g(@NonNull Context context, @NonNull String str) {
        if (!new File(str).exists()) {
            return null;
        }
        String lowerCase = ow0.c(str).toLowerCase(Locale.getDefault());
        lowerCase.hashCode();
        byte b2 = -1;
        switch (lowerCase.hashCode()) {
            case 52316:
                if (lowerCase.equals("3gp")) {
                    b2 = 0;
                }
                break;
            case 96796:
                if (lowerCase.equals("apk")) {
                    b2 = 1;
                }
                break;
            case 97669:
                if (lowerCase.equals("bmp")) {
                    b2 = 2;
                }
                break;
            case 98472:
                if (lowerCase.equals("chm")) {
                    b2 = 3;
                }
                break;
            case 99640:
                if (lowerCase.equals("doc")) {
                    b2 = 4;
                }
                break;
            case 102340:
                if (lowerCase.equals("gif")) {
                    b2 = 5;
                }
                break;
            case 105441:
                if (lowerCase.equals("jpg")) {
                    b2 = 6;
                }
                break;
            case 106458:
                if (lowerCase.equals("m4a")) {
                    b2 = 7;
                }
                break;
            case 108104:
                if (lowerCase.equals("mid")) {
                    b2 = 8;
                }
                break;
            case 108272:
                if (lowerCase.equals("mp3")) {
                    b2 = 9;
                }
                break;
            case 108273:
                if (lowerCase.equals("mp4")) {
                    b2 = 10;
                }
                break;
            case 109967:
                if (lowerCase.equals("ogg")) {
                    b2 = 11;
                }
                break;
            case 110834:
                if (lowerCase.equals("pdf")) {
                    b2 = 12;
                }
                break;
            case 111145:
                if (lowerCase.equals("png")) {
                    b2 = ei.k;
                }
                break;
            case 111220:
                if (lowerCase.equals("ppt")) {
                    b2 = ei.l;
                }
                break;
            case 112675:
                if (lowerCase.equals("rar")) {
                    b2 = ei.m;
                }
                break;
            case 115312:
                if (lowerCase.equals("txt")) {
                    b2 = 16;
                }
                break;
            case 117484:
                if (lowerCase.equals("wav")) {
                    b2 = 17;
                }
                break;
            case 118783:
                if (lowerCase.equals("xls")) {
                    b2 = 18;
                }
                break;
            case 118801:
                if (lowerCase.equals("xmf")) {
                    b2 = 19;
                }
                break;
            case 120609:
                if (lowerCase.equals("zip")) {
                    b2 = 20;
                }
                break;
            case 3268712:
                if (lowerCase.equals("jpeg")) {
                    b2 = 21;
                }
                break;
        }
        switch (b2) {
            case 0:
            case 10:
                return l(context, str);
            case 1:
                return c(context, str);
            case 2:
            case 5:
            case 6:
            case 13:
            case 21:
                return h(context, str);
            case 3:
                return e(context, str);
            case 4:
                return m(context, str);
            case 7:
            case 8:
            case 9:
            case 11:
            case 17:
            case 19:
                return d(context, str);
            case 12:
                return i(context, str);
            case 14:
                return j(context, str);
            case 15:
            case 20:
                return n(context, str);
            case 16:
                return k(context, str);
            case 18:
                return f(context, str);
            default:
                return b(context, str);
        }
    }

    private static Intent h(@NonNull Context context, @NonNull String str) {
        return a(context, str, "image/*");
    }

    private static Intent i(@NonNull Context context, @NonNull String str) {
        return a(context, str, "application/pdf");
    }

    private static Intent j(@NonNull Context context, @NonNull String str) {
        return a(context, str, "application/vnd.ms-powerpoint");
    }

    private static Intent k(@NonNull Context context, @NonNull String str) {
        return a(context, str, AssetHelper.DEFAULT_MIME_TYPE);
    }

    private static Intent l(@NonNull Context context, @NonNull String str) {
        Intent intentA = a(context, str, "video/*");
        intentA.putExtra("oneshot", 0);
        intentA.putExtra("configchange", 0);
        return intentA;
    }

    private static Intent m(@NonNull Context context, @NonNull String str) {
        return a(context, str, "application/msword");
    }

    private static Intent n(@NonNull Context context, @NonNull String str) {
        return a(context, str, "application/zip");
    }

    private static boolean o() {
        return Build.VERSION.SDK_INT >= 24;
    }
}
