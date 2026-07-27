package com.bytedance.embedapplog;

import android.content.Context;
import android.text.TextUtils;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
class gq extends l {
    private final rn m;
    private final Context up;

    gq(Context context, rn rnVar) {
        super(false, false);
        this.up = context;
        this.m = rnVar;
    }

    @Override // com.bytedance.embedapplog.l
    protected boolean j(JSONObject jSONObject) throws JSONException {
        jSONObject.put("sdk_version", MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEO_DEVICE_WAIT_START_TIME);
        jSONObject.put("sdk_version_name", "3.9.1.baseChina-rc.42");
        jSONObject.put("channel", this.m.oq());
        wq.j(jSONObject, "aid", this.m.g());
        wq.j(jSONObject, "release_build", this.m.s());
        wq.j(jSONObject, "app_region", this.m.jy());
        wq.j(jSONObject, "app_language", this.m.vl());
        wq.j(jSONObject, "user_agent", this.m.a());
        wq.j(jSONObject, "ab_sdk_version", this.m.az());
        wq.j(jSONObject, "ab_version", this.m.mi());
        wq.j(jSONObject, "aliyun_uuid", this.m.j());
        String strQv = this.m.qv();
        if (TextUtils.isEmpty(strQv)) {
            strQv = qa.j(this.up, this.m);
        }
        if (!TextUtils.isEmpty(strQv)) {
            wq.j(jSONObject, "google_aid", strQv);
        }
        String strCh = this.m.ch();
        if (!TextUtils.isEmpty(strCh)) {
            try {
                jSONObject.put("app_track", new JSONObject(strCh));
            } catch (Throwable th) {
                uc.xt(th);
            }
        }
        String strWs = this.m.ws();
        if (strWs != null && strWs.length() > 0) {
            jSONObject.put("custom", new JSONObject(strWs));
        }
        wq.j(jSONObject, "user_unique_id", this.m.av());
        return true;
    }
}
