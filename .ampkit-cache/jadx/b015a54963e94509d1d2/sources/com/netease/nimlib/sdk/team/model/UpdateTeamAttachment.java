package com.netease.nimlib.sdk.team.model;

import com.netease.nimlib.o.l;
import com.netease.nimlib.sdk.msg.attachment.NotificationAttachmentWithExtension;
import com.netease.nimlib.sdk.team.constant.TeamAllMuteModeEnum;
import com.netease.nimlib.sdk.team.constant.TeamBeInviteModeEnum;
import com.netease.nimlib.sdk.team.constant.TeamExtensionUpdateModeEnum;
import com.netease.nimlib.sdk.team.constant.TeamFieldEnum;
import com.netease.nimlib.sdk.team.constant.TeamInviteModeEnum;
import com.netease.nimlib.sdk.team.constant.TeamUpdateModeEnum;
import com.netease.nimlib.sdk.team.constant.VerifyTypeEnum;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class UpdateTeamAttachment extends NotificationAttachmentWithExtension {
    public static final String TAG_TINFO = "tinfo";
    private HashMap<TeamFieldEnum, Object> updatedFields = new HashMap<>(1);

    public TeamFieldEnum getField() {
        if (this.updatedFields.size() > 0) {
            return this.updatedFields.entrySet().iterator().next().getKey();
        }
        return null;
    }

    public Map<TeamFieldEnum, Object> getUpdatedFields() {
        return this.updatedFields;
    }

    public Object getValue() {
        if (this.updatedFields.size() > 0) {
            return this.updatedFields.entrySet().iterator().next().getValue();
        }
        return null;
    }

    @Override // com.netease.nimlib.sdk.msg.attachment.NotificationAttachmentWithExtension, com.netease.nimlib.sdk.msg.attachment.NotificationAttachment
    public final void parse(JSONObject jSONObject) {
        super.parse(jSONObject);
        JSONObject jSONObjectG = l.g(jSONObject, TAG_TINFO);
        if (jSONObjectG == null) {
            return;
        }
        for (TeamFieldEnum teamFieldEnum : TeamFieldEnum.values()) {
            String strValueOf = String.valueOf(teamFieldEnum.getValue());
            if (jSONObjectG.has(strValueOf)) {
                this.updatedFields.put(teamFieldEnum, teamFieldEnum.getFieldType() == String.class ? l.e(jSONObjectG, strValueOf) : teamFieldEnum.getFieldType() == VerifyTypeEnum.class ? VerifyTypeEnum.typeOfValue(l.a(jSONObjectG, strValueOf)) : teamFieldEnum.getFieldType() == TeamBeInviteModeEnum.class ? TeamBeInviteModeEnum.typeOfValue(l.a(jSONObjectG, strValueOf)) : teamFieldEnum.getFieldType() == TeamInviteModeEnum.class ? TeamInviteModeEnum.typeOfValue(l.a(jSONObjectG, strValueOf)) : teamFieldEnum.getFieldType() == TeamUpdateModeEnum.class ? TeamUpdateModeEnum.typeOfValue(l.a(jSONObjectG, strValueOf)) : teamFieldEnum.getFieldType() == TeamExtensionUpdateModeEnum.class ? TeamExtensionUpdateModeEnum.typeOfValue(l.a(jSONObjectG, strValueOf)) : teamFieldEnum.getFieldType() == Integer.class ? Integer.valueOf(l.a(jSONObjectG, strValueOf)) : teamFieldEnum.getFieldType() == TeamAllMuteModeEnum.class ? TeamAllMuteModeEnum.typeOfValue(l.a(jSONObjectG, strValueOf)) : null);
            }
        }
    }
}
