package com.netease.nimlib.sdk.msg.model;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.netease.nimlib.o.w;
import com.netease.nimlib.sdk.msg.MessageBuilder;
import com.netease.nimlib.sdk.msg.constant.MsgTypeEnum;
import com.netease.nimlib.sdk.msg.constant.SessionTypeEnum;
import com.netease.nimlib.session.IMMessageImpl;
import com.netease.nimlib.session.MsgDBHelper;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class GetMessagesDynamicallyParam implements Serializable {
    public static final int MAX_LIMIT = 100;
    private String anchorClientId;
    private long anchorServerId;

    @Nullable
    private GetMessageDirectionEnum direction;
    private long fromTime;
    private int limit;
    private List<MsgTypeEnum> messageTypes;

    @NonNull
    private final String sessionId;

    @NonNull
    private final SessionTypeEnum sessionType;
    private boolean strictMode;
    private long toTime;

    public GetMessagesDynamicallyParam(@NonNull String str, @NonNull SessionTypeEnum sessionTypeEnum) {
        this(str, sessionTypeEnum, 0L, 0L, 0L, null, 0, GetMessageDirectionEnum.FORWARD, null, false);
    }

    public GetMessagesDynamicallyParam createStandardizedParam() {
        return createStandardizedParam(true);
    }

    @NonNull
    public IMMessage getAnchor() {
        IMMessageImpl iMMessageImplQueryMessageByUuid;
        String anchorClientId = getAnchorClientId();
        if (w.b((CharSequence) anchorClientId) && (iMMessageImplQueryMessageByUuid = MsgDBHelper.queryMessageByUuid(anchorClientId)) != null) {
            return iMMessageImplQueryMessageByUuid;
        }
        IMMessageImpl iMMessageImpl = (IMMessageImpl) MessageBuilder.createEmptyMessage(getSessionId(), getSessionType(), getDirection() == GetMessageDirectionEnum.BACKWARD ? getFromTime() : getToTime());
        iMMessageImpl.setUuid(getAnchorClientId());
        iMMessageImpl.setServerId(getAnchorServerId());
        return iMMessageImpl;
    }

    public String getAnchorClientId() {
        return this.anchorClientId;
    }

    public long getAnchorServerId() {
        return this.anchorServerId;
    }

    public GetMessageDirectionEnum getDirection() {
        return this.direction;
    }

    public long getFromTime() {
        return this.fromTime;
    }

    public int getLimit() {
        return this.limit;
    }

    public List<MsgTypeEnum> getMessageTypes() {
        return this.messageTypes;
    }

    @NonNull
    public String getSessionId() {
        return this.sessionId;
    }

    @NonNull
    public SessionTypeEnum getSessionType() {
        return this.sessionType;
    }

    public long getToTime() {
        return this.toTime;
    }

    public boolean isStrictMode() {
        return this.strictMode;
    }

    public boolean isValid() {
        SessionTypeEnum sessionTypeEnum;
        int i;
        if (w.b((CharSequence) this.sessionId) && ((sessionTypeEnum = this.sessionType) == SessionTypeEnum.P2P || sessionTypeEnum == SessionTypeEnum.Team || sessionTypeEnum == SessionTypeEnum.SUPER_TEAM)) {
            long j = this.fromTime;
            if (j >= 0) {
                long j2 = this.toTime;
                if (j2 >= 0 && ((j2 == 0 || j2 >= j) && (i = this.limit) >= 0 && i <= 100 && (this.anchorServerId == 0 || w.b((CharSequence) this.anchorClientId)))) {
                    return true;
                }
            }
        }
        return false;
    }

    public void setAnchorClientId(String str) {
        this.anchorClientId = str;
    }

    public void setAnchorServerId(long j) {
        this.anchorServerId = j;
    }

    public void setDirection(GetMessageDirectionEnum getMessageDirectionEnum) {
        this.direction = getMessageDirectionEnum;
    }

    public void setFromTime(long j) {
        this.fromTime = j;
    }

    public void setLimit(int i) {
        this.limit = i;
    }

    public void setMessageTypes(List<MsgTypeEnum> list) {
        this.messageTypes = list;
    }

    public void setStrictMode(boolean z) {
        this.strictMode = z;
    }

    public void setToTime(long j) {
        this.toTime = j;
    }

    public String toString() {
        return "GetMessagesDynamicallyParam{sessionId='" + this.sessionId + "', sessionType=" + this.sessionType + ", fromTime=" + this.fromTime + ", toTime=" + this.toTime + ", excludeServerId=" + this.anchorServerId + ", excludeClientId='" + this.anchorClientId + "', limit=" + this.limit + ", direction=" + this.direction + ", messageTypes=" + this.messageTypes + ", strictMode=" + this.strictMode + '}';
    }

    public GetMessagesDynamicallyParam(@NonNull String str, @NonNull SessionTypeEnum sessionTypeEnum, long j, long j2, long j3, String str2, int i, @Nullable GetMessageDirectionEnum getMessageDirectionEnum) {
        this(str, sessionTypeEnum, j, j2, j3, str2, i, getMessageDirectionEnum, null, false);
    }

    public GetMessagesDynamicallyParam createStandardizedParam(boolean z) {
        int iMin;
        String str = this.sessionId;
        SessionTypeEnum sessionTypeEnum = this.sessionType;
        if (sessionTypeEnum == null) {
            sessionTypeEnum = SessionTypeEnum.None;
        }
        SessionTypeEnum sessionTypeEnum2 = sessionTypeEnum;
        long j = this.fromTime;
        long j2 = this.toTime;
        long j3 = this.anchorServerId;
        String str2 = this.anchorClientId;
        int i = this.limit;
        if (z) {
            if (i <= 0) {
                i = 100;
            }
            iMin = Math.min(i, 100);
        } else {
            iMin = i;
        }
        GetMessageDirectionEnum getMessageDirectionEnum = this.direction;
        if (getMessageDirectionEnum == null) {
            getMessageDirectionEnum = GetMessageDirectionEnum.FORWARD;
        }
        GetMessageDirectionEnum getMessageDirectionEnum2 = getMessageDirectionEnum;
        List arrayList = this.messageTypes;
        if (arrayList == null) {
            arrayList = new ArrayList(0);
        }
        return new GetMessagesDynamicallyParam(str, sessionTypeEnum2, j, j2, j3, str2, iMin, getMessageDirectionEnum2, arrayList, this.strictMode);
    }

    public GetMessagesDynamicallyParam(@NonNull String str, @NonNull SessionTypeEnum sessionTypeEnum, long j, long j2, long j3, String str2, int i, @Nullable GetMessageDirectionEnum getMessageDirectionEnum, @Nullable List<MsgTypeEnum> list, boolean z) {
        this.sessionId = str;
        this.sessionType = sessionTypeEnum;
        this.fromTime = j;
        this.toTime = j2;
        this.anchorServerId = j3;
        this.anchorClientId = str2;
        this.limit = i;
        this.direction = getMessageDirectionEnum;
        this.messageTypes = list;
        this.strictMode = z;
    }
}
