package defpackage;

import android.app.ActivityManager;
import android.content.Context;
import androidx.annotation.RequiresApi;
import com.litepal_n.crud.LitePalSupport;
import com.umeng.analytics.pro.f;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class v54 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f26991a = new a(null);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(ce0 ce0Var) {
            this();
        }

        @RequiresApi(21)
        public final void a(Context context) {
            pn1.f(context, f.X);
            Object systemService = context.getApplicationContext().getSystemService("activity");
            pn1.d(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
            List<ActivityManager.AppTask> appTasks = ((ActivityManager) systemService).getAppTasks();
            int size = appTasks.size();
            for (int i = 0; i < size; i++) {
                appTasks.get(i).finishAndRemoveTask();
            }
            System.exit(0);
            throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
        }

        public final String b(String str) {
            pn1.f(str, "text");
            try {
                return c(str);
            } catch (Exception e) {
                e.printStackTrace();
                return str;
            }
        }

        public final String c(String str) throws NoSuchAlgorithmException {
            pn1.f(str, "text");
            MessageDigest messageDigest = MessageDigest.getInstance(LitePalSupport.MD5);
            byte[] bytes = str.getBytes(hw.f22010b);
            pn1.e(bytes, "this as java.lang.String).getBytes(charset)");
            byte[] bArrDigest = messageDigest.digest(bytes);
            StringBuilder sb = new StringBuilder();
            pn1.e(bArrDigest, "digests");
            for (byte b2 : bArrDigest) {
                String hexString = Integer.toHexString(b2 & 255);
                if (hexString.length() < 2) {
                    sb.append(0);
                }
                sb.append(hexString);
            }
            String string = sb.toString();
            pn1.e(string, "stringBuilder.toString()");
            return string;
        }
    }
}
