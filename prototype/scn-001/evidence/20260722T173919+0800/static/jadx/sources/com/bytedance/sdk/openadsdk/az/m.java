package com.bytedance.sdk.openadsdk.az;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import androidx.core.app.NotificationCompat;
import anet.channel.strategy.dispatch.DispatchConstants;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class m {
    private Context j;
    private WeakReference<tl> xt;
    private Map<String, j> cw = new HashMap();
    private SensorEventListener r = new SensorEventListener() { // from class: com.bytedance.sdk.openadsdk.az.m.1
        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int i) {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent sensorEvent) {
            tl tlVarR;
            if (sensorEvent.sensor.getType() != 1 || (tlVarR = m.this.r()) == null) {
                return;
            }
            float[] fArr = sensorEvent.values;
            float f = fArr[0];
            float f2 = fArr[1];
            float f3 = fArr[2];
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("x", f);
                jSONObject.put("y", f2);
                jSONObject.put("z", f3);
                tlVarR.j("accelerometer_callback", jSONObject);
            } catch (Throwable unused) {
            }
        }
    };
    private SensorEventListener up = new SensorEventListener() { // from class: com.bytedance.sdk.openadsdk.az.m.12
        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int i) {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent sensorEvent) {
            tl tlVarR;
            if (sensorEvent.sensor.getType() != 4 || (tlVarR = m.this.r()) == null) {
                return;
            }
            float degrees = (float) Math.toDegrees(sensorEvent.values[0]);
            float degrees2 = (float) Math.toDegrees(sensorEvent.values[1]);
            float degrees3 = (float) Math.toDegrees(sensorEvent.values[2]);
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("x", degrees);
                jSONObject.put("y", degrees2);
                jSONObject.put("z", degrees3);
                tlVarR.j("gyro_callback", jSONObject);
            } catch (Throwable unused) {
            }
        }
    };
    private SensorEventListener m = new SensorEventListener() { // from class: com.bytedance.sdk.openadsdk.az.m.23
        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int i) {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent sensorEvent) {
            tl tlVarR;
            if (sensorEvent.sensor.getType() != 10 || (tlVarR = m.this.r()) == null) {
                return;
            }
            float[] fArr = sensorEvent.values;
            float f = fArr[0];
            float f2 = fArr[1];
            float f3 = fArr[2];
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("x", f);
                jSONObject.put("y", f2);
                jSONObject.put("z", f3);
                tlVarR.j("accelerometer_grativityless_callback", jSONObject);
            } catch (Throwable unused) {
            }
        }
    };
    private SensorEventListener ae = new SensorEventListener() { // from class: com.bytedance.sdk.openadsdk.az.m.34
        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int i) {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent sensorEvent) {
            if (sensorEvent.sensor.getType() == 1) {
                float[] fArr = sensorEvent.values;
                float[] fArr2 = oq.xt;
                System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
            } else if (sensorEvent.sensor.getType() == 2) {
                float[] fArr3 = sensorEvent.values;
                float[] fArr4 = oq.cw;
                System.arraycopy(fArr3, 0, fArr4, 0, fArr4.length);
            }
            float[] fArr5 = oq.r;
            SensorManager.getRotationMatrix(fArr5, null, oq.xt, oq.cw);
            float[] fArr6 = oq.up;
            SensorManager.getOrientation(fArr5, fArr6);
            tl tlVarR = m.this.r();
            if (tlVarR == null) {
                return;
            }
            float f = fArr6[0];
            float f2 = fArr6[1];
            float f3 = fArr6[2];
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("alpha", f);
                jSONObject.put("beta", f2);
                jSONObject.put("gamma", f3);
                tlVarR.j("rotation_vector_callback", jSONObject);
            } catch (Throwable unused) {
            }
        }
    };

    interface j {
        JSONObject j(JSONObject jSONObject) throws Throwable;
    }

    public m(tl tlVar) {
        this.j = tlVar.getContext();
        this.xt = new WeakReference<>(tlVar);
        cw();
    }

    private void cw() {
        this.cw.put("adInfo", new j() { // from class: com.bytedance.sdk.openadsdk.az.m.45
            @Override // com.bytedance.sdk.openadsdk.az.m.j
            public JSONObject j(JSONObject jSONObject) throws Throwable {
                tl tlVarR = m.this.r();
                if (tlVarR == null) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                JSONObject jSONObjectMi = tlVarR.mi();
                if (jSONObjectMi != null) {
                    jSONObjectMi.put("code", 1);
                    return jSONObjectMi;
                }
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("code", -1);
                return jSONObject3;
            }
        });
        this.cw.put("appInfo", new j() { // from class: com.bytedance.sdk.openadsdk.az.m.56
            @Override // com.bytedance.sdk.openadsdk.az.m.j
            public JSONObject j(JSONObject jSONObject) throws Throwable {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("code", 1);
                jSONObject2.put("appName", "playable_sdk");
                jSONObject2.put("playableSdkEdition", "6.5.1");
                JSONArray jSONArray = new JSONArray();
                Iterator<String> it = m.this.j().iterator();
                while (it.hasNext()) {
                    jSONArray.put(it.next());
                }
                jSONObject2.put("supportList", jSONArray);
                tl tlVarR = m.this.r();
                if (tlVarR != null) {
                    jSONObject2.put("deviceId", tlVarR.m());
                    jSONObject2.put(DispatchConstants.NET_TYPE, tlVarR.av());
                    jSONObject2.put("innerAppName", tlVarR.cw());
                    jSONObject2.put("appName", tlVarR.r());
                    jSONObject2.put("appVersion", tlVarR.up());
                    Map<String, String> mapJ = tlVarR.j();
                    for (String str : mapJ.keySet()) {
                        jSONObject2.put(str, mapJ.get(str));
                    }
                }
                return jSONObject2;
            }
        });
        this.cw.put("playableSDKInfo", new j() { // from class: com.bytedance.sdk.openadsdk.az.m.61
            @Override // com.bytedance.sdk.openadsdk.az.m.j
            public JSONObject j(JSONObject jSONObject) throws Throwable {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("code", 1);
                jSONObject2.put("appName", "playable_sdk");
                jSONObject2.put("playableSdkEdition", "6.5.1");
                jSONObject2.put("os", "android");
                return jSONObject2;
            }
        });
        this.cw.put("subscribe_app_ad", new j() { // from class: com.bytedance.sdk.openadsdk.az.m.62
            @Override // com.bytedance.sdk.openadsdk.az.m.j
            public JSONObject j(JSONObject jSONObject) throws Throwable {
                com.bytedance.sdk.openadsdk.az.j jVarUp = m.this.up();
                JSONObject jSONObject2 = new JSONObject();
                if (jVarUp == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.cw.put("download_app_ad", new j() { // from class: com.bytedance.sdk.openadsdk.az.m.63
            @Override // com.bytedance.sdk.openadsdk.az.m.j
            public JSONObject j(JSONObject jSONObject) throws Throwable {
                com.bytedance.sdk.openadsdk.az.j jVarUp = m.this.up();
                JSONObject jSONObject2 = new JSONObject();
                if (jVarUp == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.cw.put("isViewable", new j() { // from class: com.bytedance.sdk.openadsdk.az.m.2
            @Override // com.bytedance.sdk.openadsdk.az.m.j
            public JSONObject j(JSONObject jSONObject) throws Throwable {
                tl tlVarR = m.this.r();
                if (tlVarR == null) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("code", 1);
                jSONObject3.put("viewStatus", tlVarR.tl());
                return jSONObject3;
            }
        });
        this.cw.put("getVolume", new j() { // from class: com.bytedance.sdk.openadsdk.az.m.3
            @Override // com.bytedance.sdk.openadsdk.az.m.j
            public JSONObject j(JSONObject jSONObject) throws Throwable {
                tl tlVarR = m.this.r();
                if (tlVarR == null) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("code", 1);
                jSONObject3.put("endcard_mute", tlVarR.ae());
                return jSONObject3;
            }
        });
        this.cw.put("getScreenSize", new j() { // from class: com.bytedance.sdk.openadsdk.az.m.4
            @Override // com.bytedance.sdk.openadsdk.az.m.j
            public JSONObject j(JSONObject jSONObject) throws Throwable {
                tl tlVarR = m.this.r();
                if (tlVarR == null) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                JSONObject jSONObjectW = tlVarR.w();
                jSONObjectW.put("code", 1);
                return jSONObjectW;
            }
        });
        this.cw.put("start_accelerometer_observer", new j() { // from class: com.bytedance.sdk.openadsdk.az.m.5
            @Override // com.bytedance.sdk.openadsdk.az.m.j
            public JSONObject j(JSONObject jSONObject) throws Throwable {
                JSONObject jSONObject2 = new JSONObject();
                int iOptInt = 2;
                if (jSONObject != null) {
                    try {
                        iOptInt = jSONObject.optInt("interval_android", 2);
                    } catch (Throwable th) {
                        ae.j("PlayableJsBridge", "invoke start_accelerometer_observer error", th);
                        jSONObject2.put("code", -1);
                        jSONObject2.put("codeMsg", th.toString());
                        return jSONObject2;
                    }
                }
                oq.j(m.this.j, m.this.r, iOptInt);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.cw.put("close_accelerometer_observer", new j() { // from class: com.bytedance.sdk.openadsdk.az.m.6
            @Override // com.bytedance.sdk.openadsdk.az.m.j
            public JSONObject j(JSONObject jSONObject) throws Throwable {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    oq.j(m.this.j, m.this.r);
                    jSONObject2.put("code", 1);
                    return jSONObject2;
                } catch (Throwable th) {
                    ae.j("PlayableJsBridge", "invoke close_accelerometer_observer error", th);
                    jSONObject2.put("code", -1);
                    jSONObject2.put("codeMsg", th.toString());
                    return jSONObject2;
                }
            }
        });
        this.cw.put("start_gyro_observer", new j() { // from class: com.bytedance.sdk.openadsdk.az.m.7
            @Override // com.bytedance.sdk.openadsdk.az.m.j
            public JSONObject j(JSONObject jSONObject) throws Throwable {
                JSONObject jSONObject2 = new JSONObject();
                int iOptInt = 2;
                if (jSONObject != null) {
                    try {
                        iOptInt = jSONObject.optInt("interval_android", 2);
                    } catch (Throwable th) {
                        ae.j("PlayableJsBridge", "invoke start_gyro_observer error", th);
                        jSONObject2.put("code", -1);
                        jSONObject2.put("codeMsg", th.toString());
                        return jSONObject2;
                    }
                }
                oq.xt(m.this.j, m.this.up, iOptInt);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.cw.put("close_gyro_observer", new j() { // from class: com.bytedance.sdk.openadsdk.az.m.8
            @Override // com.bytedance.sdk.openadsdk.az.m.j
            public JSONObject j(JSONObject jSONObject) throws Throwable {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    oq.j(m.this.j, m.this.up);
                    jSONObject2.put("code", 1);
                    return jSONObject2;
                } catch (Throwable th) {
                    ae.j("PlayableJsBridge", "invoke close_gyro_observer error", th);
                    jSONObject2.put("code", -1);
                    jSONObject2.put("codeMsg", th.toString());
                    return jSONObject2;
                }
            }
        });
        this.cw.put("start_accelerometer_grativityless_observer", new j() { // from class: com.bytedance.sdk.openadsdk.az.m.9
            @Override // com.bytedance.sdk.openadsdk.az.m.j
            public JSONObject j(JSONObject jSONObject) throws Throwable {
                JSONObject jSONObject2 = new JSONObject();
                int iOptInt = 2;
                if (jSONObject != null) {
                    try {
                        iOptInt = jSONObject.optInt("interval_android", 2);
                    } catch (Throwable th) {
                        ae.j("PlayableJsBridge", "invoke start_accelerometer_grativityless_observer error", th);
                        jSONObject2.put("code", -1);
                        jSONObject2.put("codeMsg", th.toString());
                        return jSONObject2;
                    }
                }
                oq.cw(m.this.j, m.this.m, iOptInt);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.cw.put("close_accelerometer_grativityless_observer", new j() { // from class: com.bytedance.sdk.openadsdk.az.m.10
            @Override // com.bytedance.sdk.openadsdk.az.m.j
            public JSONObject j(JSONObject jSONObject) throws Throwable {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    oq.j(m.this.j, m.this.m);
                    jSONObject2.put("code", 1);
                    return jSONObject2;
                } catch (Throwable th) {
                    ae.j("PlayableJsBridge", "invoke close_accelerometer_grativityless_observer error", th);
                    jSONObject2.put("code", -1);
                    jSONObject2.put("codeMsg", th.toString());
                    return jSONObject2;
                }
            }
        });
        this.cw.put("start_rotation_vector_observer", new j() { // from class: com.bytedance.sdk.openadsdk.az.m.11
            @Override // com.bytedance.sdk.openadsdk.az.m.j
            public JSONObject j(JSONObject jSONObject) throws Throwable {
                JSONObject jSONObject2 = new JSONObject();
                int iOptInt = 2;
                if (jSONObject != null) {
                    try {
                        iOptInt = jSONObject.optInt("interval_android", 2);
                    } catch (Throwable th) {
                        ae.j("PlayableJsBridge", "invoke start_rotation_vector_observer error", th);
                        jSONObject2.put("code", -1);
                        jSONObject2.put("codeMsg", th.toString());
                        return jSONObject2;
                    }
                }
                oq.r(m.this.j, m.this.ae, iOptInt);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.cw.put("close_rotation_vector_observer", new j() { // from class: com.bytedance.sdk.openadsdk.az.m.13
            @Override // com.bytedance.sdk.openadsdk.az.m.j
            public JSONObject j(JSONObject jSONObject) throws Throwable {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    oq.j(m.this.j, m.this.ae);
                    jSONObject2.put("code", 1);
                    return jSONObject2;
                } catch (Throwable th) {
                    ae.j("PlayableJsBridge", "invoke close_rotation_vector_observer error", th);
                    jSONObject2.put("code", -1);
                    jSONObject2.put("codeMsg", th.toString());
                    return jSONObject2;
                }
            }
        });
        this.cw.put("device_shake", new j() { // from class: com.bytedance.sdk.openadsdk.az.m.14
            @Override // com.bytedance.sdk.openadsdk.az.m.j
            public JSONObject j(JSONObject jSONObject) throws Throwable {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    oq.j(m.this.j, 300L);
                    jSONObject2.put("code", 1);
                    return jSONObject2;
                } catch (Throwable th) {
                    ae.j("PlayableJsBridge", "invoke device_shake error", th);
                    jSONObject2.put("code", -1);
                    jSONObject2.put("codeMsg", th.toString());
                    return jSONObject2;
                }
            }
        });
        this.cw.put("device_shake_short", new j() { // from class: com.bytedance.sdk.openadsdk.az.m.15
            @Override // com.bytedance.sdk.openadsdk.az.m.j
            public JSONObject j(JSONObject jSONObject) throws Throwable {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    oq.j(m.this.j, 150L);
                    jSONObject2.put("code", 1);
                    return jSONObject2;
                } catch (Throwable th) {
                    ae.j("PlayableJsBridge", "invoke device_shake error", th);
                    jSONObject2.put("code", -1);
                    jSONObject2.put("codeMsg", th.toString());
                    return jSONObject2;
                }
            }
        });
        this.cw.put("playable_style", new j() { // from class: com.bytedance.sdk.openadsdk.az.m.16
            @Override // com.bytedance.sdk.openadsdk.az.m.j
            public JSONObject j(JSONObject jSONObject) throws Throwable {
                tl tlVarR = m.this.r();
                JSONObject jSONObject2 = new JSONObject();
                if (tlVarR == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                JSONObject jSONObjectXt = tlVarR.xt();
                jSONObjectXt.put("code", 1);
                return jSONObjectXt;
            }
        });
        this.cw.put("sendReward", new j() { // from class: com.bytedance.sdk.openadsdk.az.m.17
            @Override // com.bytedance.sdk.openadsdk.az.m.j
            public JSONObject j(JSONObject jSONObject) throws Throwable {
                tl tlVarR = m.this.r();
                JSONObject jSONObject2 = new JSONObject();
                if (tlVarR == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                tlVarR.tj();
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.cw.put("webview_time_track", new j() { // from class: com.bytedance.sdk.openadsdk.az.m.18
            @Override // com.bytedance.sdk.openadsdk.az.m.j
            public JSONObject j(JSONObject jSONObject) throws Throwable {
                return new JSONObject();
            }
        });
        this.cw.put("playable_event", new j() { // from class: com.bytedance.sdk.openadsdk.az.m.19
            @Override // com.bytedance.sdk.openadsdk.az.m.j
            public JSONObject j(JSONObject jSONObject) throws Throwable {
                tl tlVarR = m.this.r();
                JSONObject jSONObject2 = new JSONObject();
                if (tlVarR == null || jSONObject == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                tlVarR.xt(jSONObject.optString(NotificationCompat.CATEGORY_EVENT, null), jSONObject.optJSONObject("params"));
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.cw.put("reportAd", new j() { // from class: com.bytedance.sdk.openadsdk.az.m.20
            @Override // com.bytedance.sdk.openadsdk.az.m.j
            public JSONObject j(JSONObject jSONObject) throws Throwable {
                tl tlVarR = m.this.r();
                JSONObject jSONObject2 = new JSONObject();
                if (tlVarR == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.cw.put("close", new j() { // from class: com.bytedance.sdk.openadsdk.az.m.21
            @Override // com.bytedance.sdk.openadsdk.az.m.j
            public JSONObject j(JSONObject jSONObject) throws Throwable {
                tl tlVarR = m.this.r();
                JSONObject jSONObject2 = new JSONObject();
                if (tlVarR == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.cw.put("openAdLandPageLinks", new j() { // from class: com.bytedance.sdk.openadsdk.az.m.22
            @Override // com.bytedance.sdk.openadsdk.az.m.j
            public JSONObject j(JSONObject jSONObject) throws Throwable {
                tl tlVarR = m.this.r();
                JSONObject jSONObject2 = new JSONObject();
                if (tlVarR == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.cw.put("get_viewport", new j() { // from class: com.bytedance.sdk.openadsdk.az.m.24
            @Override // com.bytedance.sdk.openadsdk.az.m.j
            public JSONObject j(JSONObject jSONObject) throws Throwable {
                tl tlVarR = m.this.r();
                JSONObject jSONObject2 = new JSONObject();
                if (tlVarR == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                JSONObject jSONObjectKt = tlVarR.kt();
                jSONObjectKt.put("code", 1);
                return jSONObjectKt;
            }
        });
        this.cw.put("jssdk_load_finish", new j() { // from class: com.bytedance.sdk.openadsdk.az.m.25
            @Override // com.bytedance.sdk.openadsdk.az.m.j
            public JSONObject j(JSONObject jSONObject) throws Throwable {
                tl tlVarR = m.this.r();
                JSONObject jSONObject2 = new JSONObject();
                if (tlVarR == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                tlVarR.p();
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.cw.put("playable_material_render_result", new j() { // from class: com.bytedance.sdk.openadsdk.az.m.26
            @Override // com.bytedance.sdk.openadsdk.az.m.j
            public JSONObject j(JSONObject jSONObject) throws Throwable {
                tl tlVarR = m.this.r();
                JSONObject jSONObject2 = new JSONObject();
                if (tlVarR == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                tlVarR.qv(jSONObject);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.cw.put("detect_change_playable_click", new j() { // from class: com.bytedance.sdk.openadsdk.az.m.27
            @Override // com.bytedance.sdk.openadsdk.az.m.j
            public JSONObject j(JSONObject jSONObject) throws Throwable {
                tl tlVarR = m.this.r();
                JSONObject jSONObject2 = new JSONObject();
                if (tlVarR == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                JSONObject jSONObjectG = tlVarR.g();
                jSONObjectG.put("code", 1);
                return jSONObjectG;
            }
        });
        this.cw.put("check_camera_permission", new j() { // from class: com.bytedance.sdk.openadsdk.az.m.28
            @Override // com.bytedance.sdk.openadsdk.az.m.j
            public JSONObject j(JSONObject jSONObject) throws Throwable {
                tl tlVarR = m.this.r();
                JSONObject jSONObject2 = new JSONObject();
                if (tlVarR == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                JSONObject jSONObjectVl = tlVarR.vl();
                jSONObjectVl.put("code", 1);
                return jSONObjectVl;
            }
        });
        this.cw.put("check_external_storage", new j() { // from class: com.bytedance.sdk.openadsdk.az.m.29
            @Override // com.bytedance.sdk.openadsdk.az.m.j
            public JSONObject j(JSONObject jSONObject) throws Throwable {
                tl tlVarR = m.this.r();
                JSONObject jSONObject2 = new JSONObject();
                if (tlVarR == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                JSONObject jSONObjectJy = tlVarR.jy();
                if (jSONObjectJy.isNull("result")) {
                    jSONObjectJy.put("code", -1);
                } else {
                    jSONObjectJy.put("code", 1);
                }
                return jSONObjectJy;
            }
        });
        this.cw.put("playable_open_camera", new j() { // from class: com.bytedance.sdk.openadsdk.az.m.30
            @Override // com.bytedance.sdk.openadsdk.az.m.j
            public JSONObject j(JSONObject jSONObject) throws Throwable {
                tl tlVarR = m.this.r();
                JSONObject jSONObject2 = new JSONObject();
                if (tlVarR == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                tlVarR.j(jSONObject);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.cw.put("playable_pick_photo", new j() { // from class: com.bytedance.sdk.openadsdk.az.m.31
            @Override // com.bytedance.sdk.openadsdk.az.m.j
            public JSONObject j(JSONObject jSONObject) throws Throwable {
                tl tlVarR = m.this.r();
                JSONObject jSONObject2 = new JSONObject();
                if (tlVarR == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                tlVarR.xt(jSONObject);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.cw.put("playable_download_media_in_photos", new j() { // from class: com.bytedance.sdk.openadsdk.az.m.32
            @Override // com.bytedance.sdk.openadsdk.az.m.j
            public JSONObject j(JSONObject jSONObject) throws Throwable {
                tl tlVarR = m.this.r();
                JSONObject jSONObject2 = new JSONObject();
                if (tlVarR == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                tlVarR.cw(jSONObject);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.cw.put("playable_preventTouchEvent", new j() { // from class: com.bytedance.sdk.openadsdk.az.m.33
            @Override // com.bytedance.sdk.openadsdk.az.m.j
            public JSONObject j(JSONObject jSONObject) throws Throwable {
                tl tlVarR = m.this.r();
                JSONObject jSONObject2 = new JSONObject();
                if (tlVarR == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                tlVarR.r(jSONObject);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.cw.put("playable_settings_info", new j() { // from class: com.bytedance.sdk.openadsdk.az.m.35
            @Override // com.bytedance.sdk.openadsdk.az.m.j
            public JSONObject j(JSONObject jSONObject) throws Throwable {
                tl tlVarR = m.this.r();
                JSONObject jSONObject2 = new JSONObject();
                if (tlVarR == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                JSONObject jSONObjectWs = tlVarR.ws();
                jSONObjectWs.put("code", 1);
                return jSONObjectWs;
            }
        });
        this.cw.put("playable_load_main_scene", new j() { // from class: com.bytedance.sdk.openadsdk.az.m.36
            @Override // com.bytedance.sdk.openadsdk.az.m.j
            public JSONObject j(JSONObject jSONObject) throws Throwable {
                tl tlVarR = m.this.r();
                JSONObject jSONObject2 = new JSONObject();
                if (tlVarR == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                tlVarR.f();
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.cw.put("playable_enter_section", new j() { // from class: com.bytedance.sdk.openadsdk.az.m.37
            @Override // com.bytedance.sdk.openadsdk.az.m.j
            public JSONObject j(JSONObject jSONObject) throws Throwable {
                tl tlVarR = m.this.r();
                JSONObject jSONObject2 = new JSONObject();
                if (tlVarR == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                tlVarR.m(jSONObject);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.cw.put("playable_end", new j() { // from class: com.bytedance.sdk.openadsdk.az.m.38
            @Override // com.bytedance.sdk.openadsdk.az.m.j
            public JSONObject j(JSONObject jSONObject) throws Throwable {
                tl tlVarR = m.this.r();
                JSONObject jSONObject2 = new JSONObject();
                if (tlVarR == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                tlVarR.v();
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.cw.put("playable_finish_play_playable", new j() { // from class: com.bytedance.sdk.openadsdk.az.m.39
            @Override // com.bytedance.sdk.openadsdk.az.m.j
            public JSONObject j(JSONObject jSONObject) throws Throwable {
                tl tlVarR = m.this.r();
                JSONObject jSONObject2 = new JSONObject();
                if (tlVarR == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                tlVarR.x();
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.cw.put("playable_transfrom_module_show", new j() { // from class: com.bytedance.sdk.openadsdk.az.m.40
            @Override // com.bytedance.sdk.openadsdk.az.m.j
            public JSONObject j(JSONObject jSONObject) throws Throwable {
                tl tlVarR = m.this.r();
                JSONObject jSONObject2 = new JSONObject();
                if (tlVarR == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                tlVarR.ch();
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.cw.put("playable_transfrom_module_change_color", new j() { // from class: com.bytedance.sdk.openadsdk.az.m.41
            @Override // com.bytedance.sdk.openadsdk.az.m.j
            public JSONObject j(JSONObject jSONObject) throws Throwable {
                tl tlVarR = m.this.r();
                JSONObject jSONObject2 = new JSONObject();
                if (tlVarR == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                tlVarR.s();
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.cw.put("playable_set_scroll_rect", new j() { // from class: com.bytedance.sdk.openadsdk.az.m.42
            @Override // com.bytedance.sdk.openadsdk.az.m.j
            public JSONObject j(JSONObject jSONObject) throws Throwable {
                tl tlVarR = m.this.r();
                JSONObject jSONObject2 = new JSONObject();
                if (tlVarR == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.cw.put("playable_click_area", new j() { // from class: com.bytedance.sdk.openadsdk.az.m.43
            @Override // com.bytedance.sdk.openadsdk.az.m.j
            public JSONObject j(JSONObject jSONObject) throws Throwable {
                tl tlVarR = m.this.r();
                JSONObject jSONObject2 = new JSONObject();
                if (tlVarR == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                tlVarR.ae(jSONObject);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.cw.put("playable_real_play_start", new j() { // from class: com.bytedance.sdk.openadsdk.az.m.44
            @Override // com.bytedance.sdk.openadsdk.az.m.j
            public JSONObject j(JSONObject jSONObject) throws Throwable {
                tl tlVarR = m.this.r();
                JSONObject jSONObject2 = new JSONObject();
                if (tlVarR == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.cw.put("playable_material_first_frame_show", new j() { // from class: com.bytedance.sdk.openadsdk.az.m.46
            @Override // com.bytedance.sdk.openadsdk.az.m.j
            public JSONObject j(JSONObject jSONObject) throws Throwable {
                tl tlVarR = m.this.r();
                JSONObject jSONObject2 = new JSONObject();
                if (tlVarR == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                tlVarR.a();
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.cw.put("playable_stuck_check_pong", new j() { // from class: com.bytedance.sdk.openadsdk.az.m.47
            @Override // com.bytedance.sdk.openadsdk.az.m.j
            public JSONObject j(JSONObject jSONObject) throws Throwable {
                tl tlVarR = m.this.r();
                JSONObject jSONObject2 = new JSONObject();
                if (tlVarR == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                tlVarR.l();
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.cw.put("playable_material_adnormal_mask", new j() { // from class: com.bytedance.sdk.openadsdk.az.m.48
            @Override // com.bytedance.sdk.openadsdk.az.m.j
            public JSONObject j(JSONObject jSONObject) throws Throwable {
                tl tlVarR = m.this.r();
                JSONObject jSONObject2 = new JSONObject();
                if (tlVarR == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                tlVarR.tl(jSONObject);
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.cw.put("playable_long_press_panel", new j() { // from class: com.bytedance.sdk.openadsdk.az.m.49
            @Override // com.bytedance.sdk.openadsdk.az.m.j
            public JSONObject j(JSONObject jSONObject) throws Throwable {
                tl tlVarR = m.this.r();
                JSONObject jSONObject2 = new JSONObject();
                if (tlVarR == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.cw.put("playable_alpha_player_play", new j() { // from class: com.bytedance.sdk.openadsdk.az.m.50
            @Override // com.bytedance.sdk.openadsdk.az.m.j
            public JSONObject j(JSONObject jSONObject) throws Throwable {
                tl tlVarR = m.this.r();
                JSONObject jSONObject2 = new JSONObject();
                if (tlVarR == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.cw.put("playable_transfrom_module_highlight", new j() { // from class: com.bytedance.sdk.openadsdk.az.m.51
            @Override // com.bytedance.sdk.openadsdk.az.m.j
            public JSONObject j(JSONObject jSONObject) throws Throwable {
                tl tlVarR = m.this.r();
                JSONObject jSONObject2 = new JSONObject();
                if (tlVarR == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.cw.put("playable_send_click_event", new j() { // from class: com.bytedance.sdk.openadsdk.az.m.52
            @Override // com.bytedance.sdk.openadsdk.az.m.j
            public JSONObject j(JSONObject jSONObject) throws Throwable {
                tl tlVarR = m.this.r();
                JSONObject jSONObject2 = new JSONObject();
                if (tlVarR == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.cw.put("playable_query_media_permission_declare", new j() { // from class: com.bytedance.sdk.openadsdk.az.m.53
            @Override // com.bytedance.sdk.openadsdk.az.m.j
            public JSONObject j(JSONObject jSONObject) throws Throwable {
                tl tlVarR = m.this.r();
                JSONObject jSONObject2 = new JSONObject();
                if (tlVarR == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                JSONObject jSONObjectG = tlVarR.g(jSONObject);
                jSONObjectG.put("code", 1);
                return jSONObjectG;
            }
        });
        this.cw.put("playable_query_media_permission_enable", new j() { // from class: com.bytedance.sdk.openadsdk.az.m.54
            @Override // com.bytedance.sdk.openadsdk.az.m.j
            public JSONObject j(JSONObject jSONObject) throws Throwable {
                tl tlVarR = m.this.r();
                JSONObject jSONObject2 = new JSONObject();
                if (tlVarR == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                JSONObject jSONObjectOq = tlVarR.oq(jSONObject);
                jSONObjectOq.put("code", 1);
                return jSONObjectOq;
            }
        });
        this.cw.put("playable_apply_media_permission", new j() { // from class: com.bytedance.sdk.openadsdk.az.m.55
            @Override // com.bytedance.sdk.openadsdk.az.m.j
            public JSONObject j(JSONObject jSONObject) throws Throwable {
                com.bytedance.sdk.openadsdk.az.j jVarUp = m.this.up();
                JSONObject jSONObject2 = new JSONObject();
                if (jVarUp == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.cw.put("playable_start_kws", new j() { // from class: com.bytedance.sdk.openadsdk.az.m.57
            @Override // com.bytedance.sdk.openadsdk.az.m.j
            public JSONObject j(JSONObject jSONObject) throws Throwable {
                com.bytedance.sdk.openadsdk.az.j jVarUp = m.this.up();
                JSONObject jSONObject2 = new JSONObject();
                if (jVarUp == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.cw.put("playable_close_kws", new j() { // from class: com.bytedance.sdk.openadsdk.az.m.58
            @Override // com.bytedance.sdk.openadsdk.az.m.j
            public JSONObject j(JSONObject jSONObject) throws Throwable {
                com.bytedance.sdk.openadsdk.az.j jVarUp = m.this.up();
                JSONObject jSONObject2 = new JSONObject();
                if (jVarUp == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.cw.put("playable_video_preload_task_add", new j() { // from class: com.bytedance.sdk.openadsdk.az.m.59
            @Override // com.bytedance.sdk.openadsdk.az.m.j
            public JSONObject j(JSONObject jSONObject) throws Throwable {
                com.bytedance.sdk.openadsdk.az.j jVarUp = m.this.up();
                JSONObject jSONObject2 = new JSONObject();
                if (jVarUp == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
        this.cw.put("playable_video_preload_task_cancel", new j() { // from class: com.bytedance.sdk.openadsdk.az.m.60
            @Override // com.bytedance.sdk.openadsdk.az.m.j
            public JSONObject j(JSONObject jSONObject) throws Throwable {
                com.bytedance.sdk.openadsdk.az.j jVarUp = m.this.up();
                JSONObject jSONObject2 = new JSONObject();
                if (jVarUp == null) {
                    jSONObject2.put("code", -1);
                    return jSONObject2;
                }
                jSONObject2.put("code", 1);
                return jSONObject2;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public tl r() {
        WeakReference<tl> weakReference = this.xt;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.bytedance.sdk.openadsdk.az.j up() {
        tl tlVarR = r();
        if (tlVarR == null) {
            return null;
        }
        return tlVarR.i();
    }

    public Set<String> j() {
        return this.cw.keySet();
    }

    public void xt() {
        oq.j(this.j, this.r);
        oq.j(this.j, this.up);
        oq.j(this.j, this.m);
        oq.j(this.j, this.ae);
    }

    public JSONObject j(String str, JSONObject jSONObject) {
        try {
            j jVar = this.cw.get(str);
            if (jVar == null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("code", -1);
                return jSONObject2;
            }
            return jVar.j(jSONObject);
        } catch (Throwable th) {
            ae.j("PlayableJsBridge", "invoke error", th);
            return null;
        }
    }
}
