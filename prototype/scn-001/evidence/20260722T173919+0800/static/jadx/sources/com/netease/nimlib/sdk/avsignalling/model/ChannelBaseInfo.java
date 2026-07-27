package com.netease.nimlib.sdk.avsignalling.model;

import com.netease.nimlib.sdk.avsignalling.constant.ChannelStatus;
import com.netease.nimlib.sdk.avsignalling.constant.ChannelType;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public class ChannelBaseInfo implements Serializable {
    protected String channelExt;
    protected String channelId;
    protected String channelName;
    protected ChannelStatus channelStatus;
    protected long createTimestamp;
    protected String creatorAccountId;
    protected long expireTimestamp;
    protected String nertcJoinRoomResponse;
    protected String nertcToken;
    protected Long nertcTokenTtl;
    protected ChannelType type;

    protected ChannelBaseInfo() {
    }

    public String getChannelExt() {
        return this.channelExt;
    }

    public String getChannelId() {
        return this.channelId;
    }

    public String getChannelName() {
        return this.channelName;
    }

    public ChannelStatus getChannelStatus() {
        return this.channelStatus;
    }

    public long getCreateTimestamp() {
        return this.createTimestamp;
    }

    public String getCreatorAccountId() {
        return this.creatorAccountId;
    }

    public long getExpireTimestamp() {
        return this.expireTimestamp;
    }

    public String getNertcJoinRoomResponse() {
        return this.nertcJoinRoomResponse;
    }

    public String getNertcToken() {
        return this.nertcToken;
    }

    public Long getNertcTokenTtl() {
        return this.nertcTokenTtl;
    }

    public ChannelType getType() {
        return this.type;
    }
}
