package com.netease.nimlib.sdk.msg.attachment;

import com.huawei.hms.push.constant.RemoteMessageConst;
import java.io.Serializable;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class NetCallAttachment implements MsgAttachment {
    private String channelId;
    private List<Duration> durations;
    private int status;
    private int type;

    public static class Duration implements Serializable {
        private String accid;
        private int duration;

        public static Duration fromJson(JSONObject jSONObject) {
            Duration duration = new Duration();
            duration.accid = jSONObject.optString("accid");
            duration.duration = jSONObject.optInt("duration");
            return duration;
        }

        public String getAccid() {
            return this.accid;
        }

        public int getDuration() {
            return this.duration;
        }

        public JSONObject toJson() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("accid", this.accid);
                jSONObject.put("duration", this.duration);
            } catch (JSONException e) {
                e.printStackTrace();
            }
            return jSONObject;
        }
    }

    public static final class NetCallAttachmentBuilder {
        private String channelId;
        private List<Duration> durations = new LinkedList();
        private int status;
        private int type;

        public NetCallAttachment build() {
            NetCallAttachment netCallAttachment = new NetCallAttachment();
            netCallAttachment.durations = this.durations;
            netCallAttachment.type = this.type;
            netCallAttachment.channelId = this.channelId;
            netCallAttachment.status = this.status;
            return netCallAttachment;
        }

        public NetCallAttachmentBuilder withChannelId(String str) {
            this.channelId = str;
            return this;
        }

        public NetCallAttachmentBuilder withDurations(List<Duration> list) {
            this.durations = list;
            return this;
        }

        public NetCallAttachmentBuilder withStatus(int i) {
            this.status = i;
            return this;
        }

        public NetCallAttachmentBuilder withType(int i) {
            this.type = i;
            return this;
        }
    }

    public static NetCallAttachment fromJson(String str) {
        NetCallAttachment netCallAttachment = new NetCallAttachment();
        try {
            JSONObject jSONObject = new JSONObject(str);
            int iOptInt = jSONObject.optInt("type");
            String strOptString = jSONObject.has(RemoteMessageConst.Notification.CHANNEL_ID) ? jSONObject.optString(RemoteMessageConst.Notification.CHANNEL_ID) : null;
            int iOptInt2 = jSONObject.optInt("status");
            LinkedList linkedList = new LinkedList();
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("durations");
            if (jSONArrayOptJSONArray != null) {
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                    if (jSONObjectOptJSONObject != null) {
                        linkedList.add(Duration.fromJson(jSONObjectOptJSONObject));
                    }
                }
            }
            netCallAttachment.type = iOptInt;
            netCallAttachment.channelId = strOptString;
            netCallAttachment.status = iOptInt2;
            netCallAttachment.durations = linkedList;
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return netCallAttachment;
    }

    public String getChannelId() {
        return this.channelId;
    }

    public List<Duration> getDurations() {
        return this.durations;
    }

    public int getStatus() {
        return this.status;
    }

    public int getType() {
        return this.type;
    }

    @Override // com.netease.nimlib.sdk.msg.attachment.MsgAttachment
    public String toJson(boolean z) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", this.type);
            jSONObject.put(RemoteMessageConst.Notification.CHANNEL_ID, this.channelId);
            jSONObject.put("status", this.status);
            JSONArray jSONArray = new JSONArray();
            List<Duration> list = this.durations;
            if (list != null) {
                Iterator<Duration> it = list.iterator();
                while (it.hasNext()) {
                    jSONArray.put(it.next().toJson());
                }
            }
            jSONObject.put("durations", jSONArray);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject.toString();
    }
}
