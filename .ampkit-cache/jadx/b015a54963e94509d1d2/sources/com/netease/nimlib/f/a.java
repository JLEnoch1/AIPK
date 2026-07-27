package com.netease.nimlib.f;

import com.netease.nimlib.push.packet.b.c;
import com.netease.nimlib.sdk.event.model.Event;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class a extends Event {
    public a(Event event) {
        super(event.getEventType(), event.getEventValue(), event.getExpiry());
        super.setConfig(event.getConfig());
        super.setSyncSelfEnable(event.isSyncSelfEnable());
        super.setBroadcastOnlineOnly(event.isBroadcastOnlineOnly());
    }

    public void a(c cVar) {
        if (cVar.g(1)) {
            this.eventType = cVar.d(1);
        }
        if (cVar.g(2)) {
            this.eventValue = cVar.d(2);
        }
        if (cVar.g(3)) {
            this.eventId = cVar.c(3);
        }
        if (cVar.g(4)) {
            this.config = cVar.c(4);
        }
        if (cVar.g(5)) {
            this.expiry = cVar.e(5);
        }
        if (cVar.g(10)) {
            this.publishTime = cVar.e(10);
        }
        if (cVar.g(103)) {
            this.publisherAccount = cVar.c(103);
        }
        if (cVar.g(12)) {
            this.publisherClientType = cVar.d(12);
        }
        if (cVar.g(13)) {
            this.nimConfig = cVar.c(13);
        }
        if (cVar.g(14)) {
            this.multiClientConfig = cVar.c(14);
            a();
        }
    }

    public a(c cVar) {
        a(cVar);
    }

    private void a() {
        if (this.multiClientConfig == null) {
            return;
        }
        this.multiClientConfigMap = new HashMap();
        try {
            JSONObject jSONObject = new JSONObject(this.multiClientConfig);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                String string = jSONObject.getString(next);
                if (string != null) {
                    this.multiClientConfigMap.put(Integer.valueOf(next), string);
                }
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    public void a(String str) {
        this.eventId = str;
    }
}
