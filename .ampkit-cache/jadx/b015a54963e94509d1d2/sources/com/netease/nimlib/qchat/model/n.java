package com.netease.nimlib.qchat.model;

import com.netease.nimlib.sdk.qchat.enums.QChatInviteApplyRecordStatus;
import com.netease.nimlib.sdk.qchat.model.QChatInvitedUserInfo;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class n implements QChatInvitedUserInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f16582a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private QChatInviteApplyRecordStatus f16583b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f16584c;
    private Long d;

    public static QChatInvitedUserInfo a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        n nVar = new n();
        try {
            if (jSONObject.has("accid")) {
                nVar.f16582a = jSONObject.optString("accid");
            }
            if (jSONObject.has("status")) {
                nVar.f16583b = QChatInviteApplyRecordStatus.typeOfValue(jSONObject.optInt("status"));
            }
            if (jSONObject.has("updateMsg")) {
                nVar.f16584c = jSONObject.optString("updateMsg");
            }
            if (jSONObject.has("updateTime")) {
                nVar.d = Long.valueOf(jSONObject.optLong("updateTime"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return nVar;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatInvitedUserInfo
    public String getAccid() {
        return this.f16582a;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatInvitedUserInfo
    public QChatInviteApplyRecordStatus getStatus() {
        return this.f16583b;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatInvitedUserInfo
    public String getUpdatePostscript() {
        return this.f16584c;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatInvitedUserInfo
    public Long getUpdateTime() {
        return this.d;
    }
}
