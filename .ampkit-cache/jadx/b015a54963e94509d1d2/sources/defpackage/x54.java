package defpackage;

import android.app.ActivityManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.BatteryManager;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.core.app.NotificationManagerCompat;
import com.google.gson.JsonIOException;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import java.text.NumberFormat;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class x54 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static x54 f27648b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f27649a = "SP_KEY_ANDROID_LOG_SDK";

    public static x54 b() {
        if (f27648b == null) {
            synchronized (x54.class) {
                if (f27648b == null) {
                    f27648b = new x54();
                }
            }
        }
        return f27648b;
    }

    public int a(Context context) {
        return ((BatteryManager) context.getSystemService("batterymanager")).getIntProperty(4);
    }

    public int c(@NonNull Context context, @NonNull String str, int i) {
        return context.getSharedPreferences(this.f27649a, 0).getInt(str, i);
    }

    public long d(@NonNull Context context, @NonNull String str, long j) {
        return context.getSharedPreferences(this.f27649a, 0).getLong(str, j);
    }

    public int e(Context context) {
        ((ActivityManager) context.getSystemService("activity")).getMemoryInfo(new ActivityManager.MemoryInfo());
        NumberFormat numberFormat = NumberFormat.getInstance();
        numberFormat.setGroupingUsed(false);
        return (int) Math.round(Double.parseDouble(numberFormat.format((r0.availMem / r0.totalMem) * 100.0f)));
    }

    public String f(Context context) {
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo("com.google.android.webview", 0);
            return packageInfo.versionName + HXBridgeUtil.UNDERLINE_STR + packageInfo.versionCode;
        } catch (PackageManager.NameNotFoundException unused) {
            return "unknown";
        }
    }

    public void g(@NonNull Context context, @NonNull String str, int i) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        SharedPreferences.Editor editorEdit = context.getSharedPreferences(this.f27649a, 0).edit();
        editorEdit.putInt(str, i);
        editorEdit.commit();
    }

    public void h(@NonNull Context context, @NonNull String str, long j) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        SharedPreferences.Editor editorEdit = context.getSharedPreferences(this.f27649a, 0).edit();
        editorEdit.putLong(str, j);
        editorEdit.commit();
    }

    public void i(Context context, JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        if (context == null || jSONObject == null) {
            return;
        }
        try {
            if (jSONObject.has("tech")) {
                String strOptString = jSONObject.optString("tech");
                if (!TextUtils.isEmpty(strOptString) && !TextUtils.equals(strOptString, "{}")) {
                    try {
                        JSONObject jSONObject3 = new JSONObject(strOptString);
                        jSONObject2.put("buildTime", jSONObject3.optLong("buildTime"));
                        jSONObject2.put("totalTime", jSONObject3.optLong("totalTime"));
                        jSONObject2.put("avgFrame", jSONObject3.optInt("avgFrame"));
                        jSONObject2.put("frameDropRate", jSONObject3.optDouble("frameDropRate", 0.0d));
                    } catch (JsonIOException unused) {
                    }
                }
            }
            jSONObject2.put("notifyAuth", NotificationManagerCompat.from(context).areNotificationsEnabled() ? 1 : 0);
            jSONObject2.put("memory", e(context));
            jSONObject2.put("charge", a(context));
            jSONObject.put("tech", jSONObject2.toString());
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }
}
