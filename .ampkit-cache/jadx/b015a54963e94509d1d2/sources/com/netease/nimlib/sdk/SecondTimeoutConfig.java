package com.netease.nimlib.sdk;

import androidx.annotation.Nullable;
import java.io.Serializable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class SecondTimeoutConfig implements Serializable {
    public static final String KEY_SEND_MESSAGE_SECOND_TIMEOUT = "KEY_SEND_MESSAGE_SECOND_TIMEOUT";
    public long sendMessageSecondTimeout = 0;

    public static SecondTimeoutConfig fromJson(@Nullable JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        long jOptLong = jSONObject.optLong(KEY_SEND_MESSAGE_SECOND_TIMEOUT, 0L);
        SecondTimeoutConfig secondTimeoutConfig = new SecondTimeoutConfig();
        secondTimeoutConfig.sendMessageSecondTimeout = jOptLong;
        return secondTimeoutConfig;
    }

    public JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt(KEY_SEND_MESSAGE_SECOND_TIMEOUT, Long.valueOf(this.sendMessageSecondTimeout));
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject;
    }
}
