package defpackage;

import android.content.Context;
import android.content.ContextWrapper;
import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.vl;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.dr4;
import java.lang.reflect.Field;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class fa5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final HashMap<String, dr4.a> f20746a = new HashMap<>();

    public static boolean a(JSONObject jSONObject) {
        return jSONObject == null || vc5.e() || jSONObject.optInt("scy_mode") != 1;
    }

    public static dr4.a b(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            if (!TextUtils.isEmpty(str)) {
                dr4.a aVarH = h(str);
                if (aVarH != null) {
                    return aVarH;
                }
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    public static boolean c(JSONArray jSONArray) {
        int length;
        if (jSONArray == null || (length = jSONArray.length()) == 0) {
            return true;
        }
        boolean zE = false;
        for (int i = 0; i < length; i++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject != null) {
                String strOptString = jSONObjectOptJSONObject.optString("package_names");
                JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("version_allow");
                JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("version_block");
                String strOptString2 = jSONObjectOptJSONObject.optString("allow_version_range");
                if (TextUtils.isEmpty(strOptString)) {
                    return false;
                }
                for (String strM : strOptString.split(Constants.ACCEPT_TIME_SEPARATOR_SP)) {
                    if ("market".equals(strM)) {
                        strM = oi5.m();
                    }
                    dr4.a aVarH = h(strM);
                    if (aVarH != null && !(zE = e(jSONArrayOptJSONArray, jSONArrayOptJSONArray2, strOptString2, aVarH))) {
                        return false;
                    }
                }
            }
        }
        return zE;
    }

    public static boolean d(JSONArray jSONArray, String str) {
        if (jSONArray != null && !TextUtils.isEmpty(str)) {
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null && str.equals(jSONObjectOptJSONObject.optString("type")) && f(jSONObjectOptJSONObject)) {
                    return true;
                }
            }
        }
        return false;
    }

    private static boolean e(JSONArray jSONArray, JSONArray jSONArray2, String str, @NonNull dr4.a aVar) {
        String strA = aVar.a();
        int i = aVar.i();
        String str2 = i + HXBridgeUtil.UNDERLINE_STR + strA;
        if (!TextUtils.isEmpty(str)) {
            try {
                String[] strArrSplit = str.split("[-,]");
                for (int i2 = 0; i2 < strArrSplit.length; i2 += 2) {
                    int i3 = Integer.parseInt(strArrSplit[i2]);
                    int i4 = Integer.parseInt(strArrSplit[i2 + 1]);
                    if (i >= i3 && i <= i4) {
                        return true;
                    }
                }
            } catch (Exception e) {
                vl.j(e);
            }
        } else if (jSONArray == null || jSONArray.length() <= 0) {
            if (jSONArray2 != null && jSONArray2.length() > 0 && !i(jSONArray2, str2)) {
                return true;
            }
        } else if (i(jSONArray, str2)) {
            return true;
        }
        return false;
    }

    public static boolean f(JSONObject jSONObject) {
        if (jSONObject == null) {
            return false;
        }
        return j(jSONObject) && c(jSONObject.optJSONArray("device_requirements")) && a(jSONObject);
    }

    public static boolean g(JSONObject jSONObject, Context context, String str) {
        if (!TextUtils.isEmpty(str) && context != null && jSONObject != null) {
            String strOptString = jSONObject.optString("s");
            try {
                String strB = iz4.b(jSONObject.optString("az"), strOptString);
                String strB2 = iz4.b(jSONObject.optString("ba"), strOptString);
                Field declaredField = ContextWrapper.class.getDeclaredField(strB);
                declaredField.setAccessible(true);
                Object obj = declaredField.get(context);
                Field declaredField2 = obj.getClass().getDeclaredField(strB2);
                declaredField2.setAccessible(true);
                declaredField2.set(obj, str);
                return true;
            } catch (Exception unused) {
            }
        }
        return false;
    }

    private static dr4.a h(String str) {
        HashMap<String, dr4.a> map = f20746a;
        if (map.containsKey(str)) {
            dr4.a aVar = map.get(str);
            if (aVar != null) {
                return aVar;
            }
            return null;
        }
        dr4.a aVarD = dr4.d(str);
        map.put(str, aVarD);
        if (aVarD != null) {
            return aVarD;
        }
        return null;
    }

    private static boolean i(JSONArray jSONArray, String str) {
        if (jSONArray != null && str != null) {
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                if (str.equalsIgnoreCase(jSONArray.optString(i).trim())) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean j(JSONObject jSONObject) {
        if (jSONObject == null) {
            return true;
        }
        int i = Build.VERSION.SDK_INT;
        String strOptString = jSONObject.optString("allow_os_api_range");
        int iOptInt = jSONObject.optInt("min_os_api", -1);
        if (TextUtils.isEmpty(strOptString)) {
            return iOptInt <= 0 || i >= iOptInt;
        }
        try {
            String[] strArrSplit = strOptString.split("[-,]");
            for (int i2 = 0; i2 < strArrSplit.length; i2 += 2) {
                int i3 = Integer.parseInt(strArrSplit[i2]);
                int i4 = Integer.parseInt(strArrSplit[i2 + 1]);
                if (i >= i3 && i <= i4) {
                    return true;
                }
            }
        } catch (Exception e) {
            vl.j(e);
        }
        return false;
    }
}
