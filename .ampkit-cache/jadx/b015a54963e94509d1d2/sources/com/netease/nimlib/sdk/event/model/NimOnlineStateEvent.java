package com.netease.nimlib.sdk.event.model;

import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class NimOnlineStateEvent {
    public static final int EVENT_TYPE = NimEventType.ONLINE_STATE.getValue();
    private static final String KEY_NIM_CONFIG = "online";
    public static final int MODIFY_EVENT_CONFIG = 10001;

    public enum OnlineStateEventValue {
        Login(1),
        Logout(2),
        DisConnect(3);

        private int value;

        OnlineStateEventValue(int i) {
            this.value = i;
        }

        public static OnlineStateEventValue getOnlineStateEventValue(int i) {
            if (i == 0) {
                return Login;
            }
            if (i == 1) {
                return Logout;
            }
            if (i != 2) {
                return null;
            }
            return DisConnect;
        }

        public int getValue() {
            return this.value;
        }
    }

    public static List<Integer> getOnlineClients(Event event) {
        ArrayList arrayList = null;
        try {
            JSONArray jSONArray = new JSONObject(event.getNimConfig()).getJSONArray("online");
            if (jSONArray == null) {
                return null;
            }
            ArrayList arrayList2 = new ArrayList();
            for (int i = 0; i < jSONArray.length(); i++) {
                try {
                    arrayList2.add(Integer.valueOf(jSONArray.getInt(i)));
                } catch (JSONException e) {
                    e = e;
                    arrayList = arrayList2;
                }
            }
            return arrayList2;
        } catch (JSONException e2) {
            e = e2;
        }
        e.printStackTrace();
        return arrayList;
    }

    public static OnlineStateEventValue getOnlineStateEventValue(Event event) {
        if (isOnlineStateEvent(event)) {
            return OnlineStateEventValue.getOnlineStateEventValue(event.getEventValue());
        }
        return null;
    }

    public static boolean isOnlineStateEvent(Event event) {
        return event != null && event.getEventType() == EVENT_TYPE;
    }
}
