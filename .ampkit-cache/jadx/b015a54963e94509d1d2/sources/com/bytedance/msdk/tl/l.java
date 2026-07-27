package com.bytedance.msdk.tl;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.baidu.mapapi.SDKInitializer;
import com.bykv.vk.component.ttvideo.ILivePlayer;
import com.bytedance.sdk.component.ae.r;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.taobao.agoo.a.a.b;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class l {
    private static final Map<String, l> j = new HashMap();
    private com.bytedance.sdk.component.r.j.xt xt;

    private l(String str, Context context) {
        context = context == null ? com.bytedance.msdk.core.xt.getContext() : context;
        if (context != null) {
            this.xt = new r.j().j(str).j(context).j(1).j(com.bytedance.msdk.core.j.qv().jy()).j();
        }
    }

    public static JSONObject ae(String str) {
        try {
            String strXt = j("evt_upload_info", com.bytedance.msdk.core.xt.getContext()).xt(str);
            if (TextUtils.isEmpty(strXt)) {
                return null;
            }
            j("evt_upload_info", com.bytedance.msdk.core.xt.getContext()).m(str);
            return new JSONObject(strXt);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static l j(String str, Context context) {
        if (TextUtils.isEmpty(str)) {
            str = "tt_ad_mediation_sdk_sp";
        }
        Map<String, l> map = j;
        l lVar = map.get(str);
        if (lVar != null) {
            return lVar;
        }
        l lVar2 = new l(str, context);
        map.put(str, lVar2);
        return lVar2;
    }

    public int cw(@NonNull String str) {
        return xt(str, -1);
    }

    public void m(@NonNull String str) {
        try {
            this.xt.j(str);
        } catch (Throwable unused) {
        }
    }

    public long r(@NonNull String str) {
        return xt(str, -1L);
    }

    public boolean up(@NonNull String str) {
        return xt(str, false);
    }

    public String xt(@NonNull String str) {
        try {
            return xt(str, "");
        } catch (Throwable unused) {
            return null;
        }
    }

    public static JSONArray r() {
        try {
            String strXt = j("gm_v3_temp", com.bytedance.msdk.core.xt.getContext()).xt("gm_key_v3_bug");
            if (TextUtils.isEmpty(strXt)) {
                return null;
            }
            JSONArray jSONArray = new JSONArray(strXt);
            j("gm_v3_temp", com.bytedance.msdk.core.xt.getContext()).m("gm_key_v3_bug");
            return jSONArray;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static JSONObject up() {
        try {
            String strXt = j("evt_upload_info", com.bytedance.msdk.core.xt.getContext()).xt("init_time");
            if (TextUtils.isEmpty(strXt)) {
                return null;
            }
            j("evt_upload_info", com.bytedance.msdk.core.xt.getContext()).m("init_time");
            return new JSONObject(strXt);
        } catch (Throwable unused) {
            return null;
        }
    }

    public void cw() {
        try {
            this.xt.j();
        } catch (Throwable unused) {
        }
    }

    public String xt(@NonNull String str, @NonNull String str2) {
        try {
            return this.xt.xt(str, str2);
        } catch (Throwable unused) {
            return str2;
        }
    }

    public static void cw(String str, long j2) {
        JSONObject jSONObject;
        try {
            String strXt = j("evt_upload_info", com.bytedance.msdk.core.xt.getContext()).xt("init_time");
            if (TextUtils.isEmpty(strXt)) {
                jSONObject = new JSONObject();
            } else {
                jSONObject = new JSONObject(strXt);
            }
            jSONObject.put(str, j2);
            j("evt_upload_info", com.bytedance.msdk.core.xt.getContext()).j("init_time", jSONObject.toString());
        } catch (Throwable unused) {
        }
    }

    public int xt(@NonNull String str, int i) {
        try {
            return this.xt.xt(str, i);
        } catch (Throwable unused) {
            return i;
        }
    }

    public long xt(@NonNull String str, long j2) {
        try {
            return this.xt.xt(str, j2);
        } catch (Throwable unused) {
            return j2;
        }
    }

    public void j(String str) {
        j("any_door_id", str);
    }

    public float xt(@NonNull String str, float f) {
        try {
            return this.xt.xt(str, f);
        } catch (Throwable unused) {
            return f;
        }
    }

    public String j() {
        return xt("any_door_id", "");
    }

    public boolean xt(@NonNull String str, boolean z) {
        try {
            return this.xt.xt(str, z);
        } catch (Throwable unused) {
            return z;
        }
    }

    public void j(@NonNull String str, @NonNull String str2) {
        try {
            this.xt.j(str, str2);
        } catch (Throwable unused) {
        }
    }

    public Map<String, ?> xt() {
        try {
            return this.xt.getAll();
        } catch (Throwable unused) {
            return new HashMap();
        }
    }

    public void j(@NonNull String str, int i) {
        try {
            this.xt.j(str, i);
        } catch (Throwable unused) {
        }
    }

    public static void xt(Map<String, Object> map) {
        try {
            Context context = com.bytedance.msdk.core.xt.getContext();
            SharedPreferences sharedPreferencesXt = com.bytedance.sdk.openadsdk.api.plugin.xt.xt((Context) com.bytedance.msdk.j.up.j.j(context), "cb_test", 0);
            String string = sharedPreferencesXt.getString(MediationConstant.ADN_KS, "");
            String string2 = sharedPreferencesXt.getString(MediationConstant.ADN_GDT, "");
            if (TextUtils.isEmpty(string) && TextUtils.isEmpty(string2)) {
                sharedPreferencesXt = com.bytedance.sdk.openadsdk.api.plugin.xt.xt(context, "cb_test", 0);
                string = sharedPreferencesXt.getString(MediationConstant.ADN_KS, "");
                string2 = sharedPreferencesXt.getString(MediationConstant.ADN_GDT, "");
            }
            if (TextUtils.isEmpty(string) && TextUtils.isEmpty(string2)) {
                return;
            }
            JSONObject jSONObject = new JSONObject();
            if (!TextUtils.isEmpty(string)) {
                jSONObject.put(MediationConstant.ADN_KS, string);
            }
            if (!TextUtils.isEmpty(string2)) {
                jSONObject.put(MediationConstant.ADN_GDT, string2);
            }
            map.put("cb_stacktrace", jSONObject);
            sharedPreferencesXt.edit().clear().apply();
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.vl.j(th);
        }
    }

    public void j(@NonNull String str, long j2) {
        try {
            this.xt.j(str, j2);
        } catch (Throwable unused) {
        }
    }

    public void j(@NonNull String str, float f) {
        try {
            this.xt.j(str, f);
        } catch (Throwable unused) {
        }
    }

    public void j(@NonNull String str, boolean z) {
        try {
            this.xt.j(str, z);
        } catch (Throwable unused) {
        }
    }

    public static void j(JSONObject jSONObject) {
        JSONArray jSONArray;
        try {
            String strXt = j("gm_v3_temp", com.bytedance.msdk.core.xt.getContext()).xt("gm_key_v3_bug");
            if (!TextUtils.isEmpty(strXt)) {
                jSONArray = new JSONArray(strXt);
            } else {
                jSONArray = new JSONArray();
            }
            if (jSONArray.length() >= 100) {
                jSONArray.put(99, jSONObject);
            } else {
                jSONArray.put(jSONObject);
            }
            j("gm_v3_temp", com.bytedance.msdk.core.xt.getContext()).j("gm_key_v3_bug", jSONArray.toString());
        } catch (Throwable unused) {
        }
    }

    public static void j(boolean z, int i, String str, long j2, String str2) {
        JSONObject jSONObject;
        try {
            String strXt = j("evt_upload_info", com.bytedance.msdk.core.xt.getContext()).xt("v3");
            if (TextUtils.isEmpty(strXt)) {
                jSONObject = new JSONObject();
            } else {
                jSONObject = new JSONObject(strXt);
            }
            int i2 = 1;
            if (z) {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(b.JSON_SUCCESS);
                if (jSONObjectOptJSONObject == null) {
                    jSONObjectOptJSONObject = new JSONObject();
                    jSONObject.put(b.JSON_SUCCESS, jSONObjectOptJSONObject);
                }
                int iOptInt = jSONObjectOptJSONObject.optInt("times", -1);
                int i3 = iOptInt == -1 ? 1 : iOptInt + 1;
                jSONObjectOptJSONObject.put("times", i3);
                int iOptInt2 = jSONObjectOptJSONObject.optInt("upload_size", -1);
                jSONObjectOptJSONObject.put("upload_size", iOptInt2 == -1 ? i : iOptInt2 + i);
                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(MediationConstant.KEY_REASON);
                if (jSONObjectOptJSONObject2 == null) {
                    jSONObjectOptJSONObject2 = new JSONObject();
                    jSONObjectOptJSONObject.put(MediationConstant.KEY_REASON, jSONObjectOptJSONObject2);
                }
                int iOptInt3 = jSONObjectOptJSONObject2.optInt(str, -1);
                if (iOptInt3 != -1) {
                    i2 = 1 + iOptInt3;
                }
                jSONObjectOptJSONObject2.put(str, i2);
                if (j2 <= ILivePlayer.RETRY_TIME_INTERVAL_DEFAULT) {
                    long jOptInt = jSONObjectOptJSONObject.optInt("avg_req_duration", -1);
                    jSONObjectOptJSONObject.put("avg_req_duration", jOptInt == -1 ? j2 : ((jOptInt * ((long) (i3 - 1))) + j2) / ((long) i3));
                }
            } else {
                JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("fail");
                if (jSONObjectOptJSONObject3 == null) {
                    jSONObjectOptJSONObject3 = new JSONObject();
                    jSONObject.put("fail", jSONObjectOptJSONObject3);
                }
                int iOptInt4 = jSONObjectOptJSONObject3.optInt("times", -1);
                jSONObjectOptJSONObject3.put("times", iOptInt4 == -1 ? 1 : iOptInt4 + 1);
                JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject3.optJSONObject(SDKInitializer.SDK_BROADTCAST_INTENT_EXTRA_INFO_KEY_ERROR_CODE);
                if (jSONObjectOptJSONObject4 == null) {
                    jSONObjectOptJSONObject4 = new JSONObject();
                    jSONObjectOptJSONObject3.put(SDKInitializer.SDK_BROADTCAST_INTENT_EXTRA_INFO_KEY_ERROR_CODE, jSONObjectOptJSONObject4);
                }
                int iOptInt5 = jSONObjectOptJSONObject4.optInt(str2, -1);
                if (iOptInt5 != -1) {
                    i2 = 1 + iOptInt5;
                }
                jSONObjectOptJSONObject4.put(str2, i2);
            }
            j("evt_upload_info", com.bytedance.msdk.core.xt.getContext()).j("v3", jSONObject.toString());
        } catch (Throwable unused) {
        }
    }

    public static void j(String str, boolean z, long j2, String str2) {
        JSONObject jSONObject;
        try {
            String strXt = j("evt_upload_info", com.bytedance.msdk.core.xt.getContext()).xt(str);
            if (TextUtils.isEmpty(strXt)) {
                jSONObject = new JSONObject();
            } else {
                jSONObject = new JSONObject(strXt);
            }
            int i = 1;
            if (z) {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(b.JSON_SUCCESS);
                if (jSONObjectOptJSONObject == null) {
                    jSONObjectOptJSONObject = new JSONObject();
                    jSONObject.put(b.JSON_SUCCESS, jSONObjectOptJSONObject);
                }
                int iOptInt = jSONObjectOptJSONObject.optInt("times", -1);
                if (iOptInt != -1) {
                    i = 1 + iOptInt;
                }
                jSONObjectOptJSONObject.put("times", i);
                if (j2 <= ILivePlayer.RETRY_TIME_INTERVAL_DEFAULT) {
                    long jOptInt = jSONObjectOptJSONObject.optInt("avg_req_duration", -1);
                    if (jOptInt != -1) {
                        j2 = ((jOptInt * ((long) (i - 1))) + j2) / ((long) i);
                    }
                    jSONObjectOptJSONObject.put("avg_req_duration", j2);
                }
            } else {
                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("fail");
                if (jSONObjectOptJSONObject2 == null) {
                    jSONObjectOptJSONObject2 = new JSONObject();
                    jSONObject.put("fail", jSONObjectOptJSONObject2);
                }
                int iOptInt2 = jSONObjectOptJSONObject2.optInt("times", -1);
                jSONObjectOptJSONObject2.put("times", iOptInt2 == -1 ? 1 : iOptInt2 + 1);
                JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject(SDKInitializer.SDK_BROADTCAST_INTENT_EXTRA_INFO_KEY_ERROR_CODE);
                if (jSONObjectOptJSONObject3 == null) {
                    jSONObjectOptJSONObject3 = new JSONObject();
                    jSONObjectOptJSONObject2.put(SDKInitializer.SDK_BROADTCAST_INTENT_EXTRA_INFO_KEY_ERROR_CODE, jSONObjectOptJSONObject3);
                }
                int iOptInt3 = jSONObjectOptJSONObject3.optInt(str2, -1);
                if (iOptInt3 != -1) {
                    i = 1 + iOptInt3;
                }
                jSONObjectOptJSONObject3.put(str2, i);
            }
            j("evt_upload_info", com.bytedance.msdk.core.xt.getContext()).j(str, jSONObject.toString());
        } catch (Throwable unused) {
        }
    }

    public static void j(int i, int i2) {
        try {
            int iXt = j("evt_upload_info", com.bytedance.msdk.core.xt.getContext()).xt("low_m_cnt", 0);
            int iXt2 = j("evt_upload_info", com.bytedance.msdk.core.xt.getContext()).xt("clean_invalid_cnt", 0) + i;
            int iXt3 = j("evt_upload_info", com.bytedance.msdk.core.xt.getContext()).xt("force_clean_cnt", 0) + i2;
            j("evt_upload_info", com.bytedance.msdk.core.xt.getContext()).j("low_m_cnt", iXt + 1);
            j("evt_upload_info", com.bytedance.msdk.core.xt.getContext()).j("clean_invalid_cnt", iXt2);
            j("evt_upload_info", com.bytedance.msdk.core.xt.getContext()).j("force_clean_cnt", iXt3);
        } catch (Throwable unused) {
        }
    }

    public static void j(Map<String, Object> map) {
        try {
            int iXt = j("evt_upload_info", com.bytedance.msdk.core.xt.getContext()).xt("low_m_cnt", 0);
            int iXt2 = j("evt_upload_info", com.bytedance.msdk.core.xt.getContext()).xt("clean_invalid_cnt", 0);
            int iXt3 = j("evt_upload_info", com.bytedance.msdk.core.xt.getContext()).xt("force_clean_cnt", 0);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("low_m_cnt", iXt);
            jSONObject.put("invalid_cnt", iXt2);
            jSONObject.put("force_cnt", iXt3);
            map.put("low_m_clean", jSONObject);
            j("evt_upload_info", com.bytedance.msdk.core.xt.getContext()).j("low_m_cnt", 0);
            j("evt_upload_info", com.bytedance.msdk.core.xt.getContext()).j("clean_invalid_cnt", 0);
            j("evt_upload_info", com.bytedance.msdk.core.xt.getContext()).j("force_clean_cnt", 0);
        } catch (Throwable unused) {
        }
    }
}
