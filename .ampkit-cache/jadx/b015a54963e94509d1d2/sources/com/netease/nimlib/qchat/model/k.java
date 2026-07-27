package com.netease.nimlib.qchat.model;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.netease.nimlib.sdk.qchat.model.QChatInvitedUserInfo;
import com.netease.nimlib.sdk.qchat.model.inviteapplyrecord.QChatApplyRecordData;
import com.netease.nimlib.sdk.qchat.model.inviteapplyrecord.QChatBeInvitedRecordData;
import com.netease.nimlib.sdk.qchat.model.inviteapplyrecord.QChatGenerateInviteCodeRecordData;
import com.netease.nimlib.sdk.qchat.model.inviteapplyrecord.QChatInviteApplyRecordData;
import com.netease.nimlib.sdk.qchat.model.inviteapplyrecord.QChatInviteRecordData;
import com.netease.nimlib.sdk.qchat.model.inviteapplyrecord.QChatJoinByInviteCodeRecordData;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class k implements QChatApplyRecordData, QChatBeInvitedRecordData, QChatGenerateInviteCodeRecordData, QChatInviteRecordData, QChatJoinByInviteCodeRecordData {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f16574a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f16575b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f16576c;
    private String d;
    private Integer e;
    private List<QChatInvitedUserInfo> f;

    public static QChatInviteApplyRecordData a(l lVar) {
        String strA = lVar.a();
        if (TextUtils.isEmpty(strA)) {
            return null;
        }
        k kVar = new k();
        try {
            JSONObject jSONObject = new JSONObject(strA);
            if (jSONObject.has("applyMsg")) {
                kVar.f16574a = jSONObject.optString("applyMsg");
            }
            if (jSONObject.has("inviteMsg")) {
                kVar.f16574a = jSONObject.optString("inviteMsg");
            }
            if (jSONObject.has("updateMsg")) {
                kVar.f16575b = jSONObject.optString("updateMsg");
            }
            if (jSONObject.has("updateAccid")) {
                kVar.f16576c = jSONObject.optString("updateAccid");
            }
            if (jSONObject.has("inviteCode")) {
                kVar.d = jSONObject.optString("inviteCode");
            }
            if (jSONObject.has("inviteUserCount")) {
                kVar.e = Integer.valueOf(jSONObject.optInt("inviteUserCount"));
            }
            if (jSONObject.has("inviteUsers")) {
                kVar.f = a(jSONObject.optJSONArray("inviteUsers"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return kVar;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.inviteapplyrecord.QChatApplyRecordData
    public String getApplyPostscript() {
        return this.f16574a;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.inviteapplyrecord.QChatGenerateInviteCodeRecordData, com.netease.nimlib.sdk.qchat.model.inviteapplyrecord.QChatJoinByInviteCodeRecordData
    public String getInviteCode() {
        return this.d;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.inviteapplyrecord.QChatBeInvitedRecordData, com.netease.nimlib.sdk.qchat.model.inviteapplyrecord.QChatGenerateInviteCodeRecordData, com.netease.nimlib.sdk.qchat.model.inviteapplyrecord.QChatInviteRecordData, com.netease.nimlib.sdk.qchat.model.inviteapplyrecord.QChatJoinByInviteCodeRecordData
    public String getInvitePostscript() {
        return this.f16574a;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.inviteapplyrecord.QChatGenerateInviteCodeRecordData
    public Integer getInvitedUserCount() {
        return this.e;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.inviteapplyrecord.QChatInviteRecordData
    public List<QChatInvitedUserInfo> getInvitedUsers() {
        return this.f;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.inviteapplyrecord.QChatApplyRecordData
    public String getUpdateAccid() {
        return this.f16576c;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.inviteapplyrecord.QChatApplyRecordData, com.netease.nimlib.sdk.qchat.model.inviteapplyrecord.QChatBeInvitedRecordData, com.netease.nimlib.sdk.qchat.model.inviteapplyrecord.QChatJoinByInviteCodeRecordData
    public String getUpdatePostscript() {
        return this.f16575b;
    }

    @Nullable
    public static List<QChatInvitedUserInfo> a(JSONArray jSONArray) {
        if (jSONArray == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            try {
                arrayList.add(n.a((JSONObject) jSONArray.get(i)));
            } catch (Exception e) {
                com.netease.nimlib.log.b.c("parseInvitedUsersOfQChatInviteApplyRecordData error. ", e);
            }
        }
        return arrayList;
    }
}
