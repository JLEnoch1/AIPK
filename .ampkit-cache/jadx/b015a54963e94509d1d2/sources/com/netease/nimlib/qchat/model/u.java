package com.netease.nimlib.qchat.model;

import com.netease.nimlib.sdk.qchat.model.QChatQuickCommentDetail;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class u implements QChatQuickCommentDetail {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f16599a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f16600b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f16601c;
    private long d;
    private List<String> e;

    public static QChatQuickCommentDetail a(JSONObject jSONObject) {
        u uVar = new u();
        uVar.f16599a = jSONObject.optInt("type");
        uVar.f16600b = jSONObject.optInt("count");
        uVar.f16601c = jSONObject.optBoolean("self");
        uVar.d = jSONObject.optLong("createTime");
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("topN");
        if (jSONArrayOptJSONArray != null) {
            int length = jSONArrayOptJSONArray.length();
            ArrayList arrayList = new ArrayList(length);
            for (int i = 0; i < length; i++) {
                String strOptString = jSONArrayOptJSONArray.optString(i);
                if (strOptString != null) {
                    arrayList.add(strOptString);
                }
            }
            uVar.e = arrayList;
        }
        return uVar;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatQuickCommentDetail
    public int getCount() {
        return this.f16600b;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatQuickCommentDetail
    public long getCreateTime() {
        return this.d;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatQuickCommentDetail
    public List<String> getSeveralAccids() {
        return this.e;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatQuickCommentDetail
    public int getType() {
        return this.f16599a;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatQuickCommentDetail
    public boolean hasSelf() {
        return this.f16601c;
    }
}
