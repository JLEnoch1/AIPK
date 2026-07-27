package com.netease.nimlib.v2.i.b.a;

import com.netease.nimlib.sdk.v2.message.attachment.V2NIMMessageNotificationAttachment;
import com.netease.nimlib.sdk.v2.message.enums.V2NIMMessageNotificationType;
import com.netease.nimlib.sdk.v2.team.model.V2NIMUpdatedTeamInfo;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class g implements V2NIMMessageNotificationAttachment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final V2NIMMessageNotificationType f17292a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f17293b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<String> f17294c;
    private final boolean d;
    private final V2NIMUpdatedTeamInfo e;

    public g(V2NIMMessageNotificationType v2NIMMessageNotificationType, String str, List<String> list, boolean z, V2NIMUpdatedTeamInfo v2NIMUpdatedTeamInfo) {
        this.f17292a = v2NIMMessageNotificationType;
        this.f17293b = str;
        this.f17294c = list;
        this.d = z;
        this.e = v2NIMUpdatedTeamInfo;
    }

    @Override // com.netease.nimlib.sdk.v2.message.attachment.V2NIMMessageAttachment
    public String getRaw() {
        return com.netease.nimlib.v2.i.a.b.a(this);
    }

    @Override // com.netease.nimlib.sdk.v2.message.attachment.V2NIMMessageNotificationAttachment
    public String getServerExtension() {
        return this.f17293b;
    }

    @Override // com.netease.nimlib.sdk.v2.message.attachment.V2NIMMessageNotificationAttachment
    public List<String> getTargetIds() {
        return this.f17294c;
    }

    @Override // com.netease.nimlib.sdk.v2.message.attachment.V2NIMMessageNotificationAttachment
    public V2NIMMessageNotificationType getType() {
        return this.f17292a;
    }

    @Override // com.netease.nimlib.sdk.v2.message.attachment.V2NIMMessageNotificationAttachment
    public V2NIMUpdatedTeamInfo getUpdatedTeamInfo() {
        return this.e;
    }

    @Override // com.netease.nimlib.sdk.v2.message.attachment.V2NIMMessageNotificationAttachment
    public boolean isChatBanned() {
        return this.d;
    }
}
