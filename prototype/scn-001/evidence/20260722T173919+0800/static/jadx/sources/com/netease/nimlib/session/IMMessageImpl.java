package com.netease.nimlib.session;

import android.text.TextUtils;
import com.netease.nimlib.sdk.msg.attachment.FileAttachment;
import com.netease.nimlib.sdk.msg.attachment.MsgAttachment;
import com.netease.nimlib.sdk.msg.constant.AttachStatusEnum;
import com.netease.nimlib.sdk.msg.constant.MsgDirectionEnum;
import com.netease.nimlib.sdk.msg.constant.MsgStatusEnum;
import com.netease.nimlib.sdk.msg.constant.MsgTypeEnum;
import com.netease.nimlib.sdk.msg.constant.SessionTypeEnum;
import com.netease.nimlib.sdk.msg.model.CustomMessageConfig;
import com.netease.nimlib.sdk.msg.model.IMMessage;
import com.netease.nimlib.sdk.msg.model.MemberPushOption;
import com.netease.nimlib.sdk.msg.model.MessageKey;
import com.netease.nimlib.sdk.msg.model.MessageRobotInfo;
import com.netease.nimlib.sdk.msg.model.MsgThreadOption;
import com.netease.nimlib.sdk.msg.model.NIMAntiSpamOption;
import com.netease.nimlib.sdk.msg.model.NIMMessage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class IMMessageImpl implements IMMessage, com.netease.nimlib.v2.i.a.a {
    public static final String KEY_FORCE_PUSH_CONTENT = "k_p2";
    public static final String KEY_FORCE_PUSH_LIST = "k_p3";
    public static final String KEY_IS_FORCE_PUSH = "k_p1";
    private static final String TAG = "IMMessage";
    private static final long serialVersionUID = -1949246189525361810L;
    private int ackCount;
    private AttachStatusEnum attachStatus;
    private String attachStr;
    private MsgAttachment attachment;
    private String callbackExtension;
    private boolean clientAntiSpam;
    private CustomMessageConfig config;
    private String configStr;
    private String content;
    private MsgDirectionEnum direct;
    private String env;
    private String fromAccount;
    private String fromNick;
    private boolean hasSendAck;
    private boolean isInBlackList;
    private Boolean lastMessageUpdateEnabled;
    private String localExtension;
    private MemberPushOption memberPushOption;
    private String memberPushOptionStr;
    private boolean msgAck;
    private int msgType;
    private NIMAntiSpamOption nimAntiSpamOption;
    private String nimAntiSpamOptionStr;
    private String pushContent;
    private String pushPayload;
    private long quickCommentUpdateTime;
    private String receiverId;
    private String remoteExtension;
    private MessageRobotInfo robotInfo;
    private long serverId;
    private String sessionId;
    private SessionTypeEnum sessionType;
    private MsgStatusEnum status;
    private int subtype;
    private MsgThreadOption threadOption;
    private long time;
    private ac timeConsumingStatistics;
    private int unAckCount;
    private String uuid;
    private String yidunAntiCheating;
    private String yidunAntiSpamExt;
    private String yidunAntiSpamRes;
    private long messageId = -1;
    private int fromClient = 1;
    private Boolean isChecked = null;
    private boolean sessionUpdate = true;
    private boolean isDeleted = false;
    private Serializable realMsgObj = null;

    public static String toStringSimple(IMMessage iMMessage) {
        if (iMMessage == null) {
            return "IMMessageImpl{null}";
        }
        return "IMMessageImpl{sessionId='" + iMMessage.getSessionId() + "', sessionType=" + iMMessage.getSessionType() + ", time=" + iMMessage.getTime() + ", uuid='" + iMMessage.getUuid() + "', serverId='" + iMMessage.getServerId() + "'}";
    }

    public IMMessageImpl deepClone() {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            new ObjectOutputStream(byteArrayOutputStream).writeObject(this);
            return (IMMessageImpl) new ObjectInputStream(new ByteArrayInputStream(byteArrayOutputStream.toByteArray())).readObject();
        } catch (Exception e) {
            com.netease.nimlib.log.c.b.a.d(TAG, "deep clone error, e=" + e.getMessage(), e);
            return null;
        }
    }

    @Override // com.netease.nimlib.sdk.msg.model.NIMMessage
    public AttachStatusEnum getAttachStatus() {
        AttachStatusEnum attachStatusEnum = this.attachStatus;
        return attachStatusEnum == null ? AttachStatusEnum.def : attachStatusEnum;
    }

    @Override // com.netease.nimlib.sdk.msg.model.NIMMessage
    public String getAttachStr() {
        return getAttachStr(false);
    }

    public String getAttachStrOnly() {
        return this.attachStr;
    }

    @Override // com.netease.nimlib.sdk.msg.model.NIMMessage
    public MsgAttachment getAttachment() {
        return this.attachment;
    }

    @Override // com.netease.nimlib.v2.i.a.a
    public String getAttachmentText() {
        return getAttachStr();
    }

    @Override // com.netease.nimlib.sdk.msg.model.NIMMessage, com.netease.nimlib.v2.i.a.a
    public String getCallbackExtension() {
        return this.callbackExtension;
    }

    public boolean getClientAntiSpam() {
        return this.clientAntiSpam;
    }

    @Override // com.netease.nimlib.sdk.msg.model.NIMMessage
    public CustomMessageConfig getConfig() {
        return this.config;
    }

    public String getConfigStr() {
        return this.configStr;
    }

    @Override // com.netease.nimlib.sdk.msg.model.NIMMessage
    public String getContent() {
        return this.content;
    }

    @Override // com.netease.nimlib.v2.i.a.a
    public SessionTypeEnum getConversationTypeV1() {
        return getSessionType();
    }

    @Override // com.netease.nimlib.v2.i.a.a
    public long getCreateTime() {
        return getTime();
    }

    @Override // com.netease.nimlib.sdk.msg.model.NIMMessage, com.netease.nimlib.v2.i.a.a
    public MsgDirectionEnum getDirect() {
        return this.direct;
    }

    @Override // com.netease.nimlib.sdk.msg.model.NIMMessage, com.netease.nimlib.v2.i.a.a
    public String getEnv() {
        return this.env;
    }

    @Override // com.netease.nimlib.sdk.msg.model.NIMMessage
    public String getFromAccount() {
        return this.fromAccount;
    }

    @Override // com.netease.nimlib.sdk.msg.model.NIMMessage
    public int getFromClientType() {
        return this.fromClient;
    }

    @Override // com.netease.nimlib.sdk.msg.model.NIMMessage
    public String getFromNick() {
        if (!TextUtils.isEmpty(this.fromAccount)) {
            return u.c().b(this.sessionId, this.sessionType, this.fromAccount);
        }
        com.netease.nimlib.log.c.b.a.d(TAG, " fromAccount is null");
        return " ";
    }

    public Boolean getLastMessageUpdateEnabled() {
        return this.lastMessageUpdateEnabled;
    }

    @Override // com.netease.nimlib.sdk.msg.model.NIMMessage
    public Map<String, Object> getLocalExtension() {
        return j.b(this.localExtension);
    }

    @Override // com.netease.nimlib.v2.i.a.a
    public String getLocalExtensionStr() {
        return this.localExtension;
    }

    @Override // com.netease.nimlib.sdk.msg.model.NIMMessage
    public MemberPushOption getMemberPushOption() {
        return this.memberPushOption;
    }

    public String getMemberPushOptionStr() {
        return this.memberPushOptionStr;
    }

    @Override // com.netease.nimlib.v2.i.a.a
    public String getMessageClientId() {
        return getUuid();
    }

    @Override // com.netease.nimlib.v2.i.a.a
    public long getMessageId() {
        return this.messageId;
    }

    @Override // com.netease.nimlib.sdk.msg.model.NIMMessage, com.netease.nimlib.v2.i.a.a
    public MessageKey getMessageKey() {
        return new MessageKey(this.sessionType, this.fromAccount, g.a(this, com.netease.nimlib.e.b()), this.time, this.serverId, this.uuid);
    }

    @Override // com.netease.nimlib.v2.i.a.a
    public MsgTypeEnum getMessageTypeV1() {
        return getMsgType();
    }

    public String getMsgFromNick() {
        return this.fromNick;
    }

    @Override // com.netease.nimlib.sdk.msg.model.NIMMessage
    public MsgTypeEnum getMsgType() {
        return j.a(this.msgType);
    }

    public int getMsgTypeInner() {
        return this.msgType;
    }

    @Override // com.netease.nimlib.sdk.msg.model.NIMMessage
    public NIMAntiSpamOption getNIMAntiSpamOption() {
        return this.nimAntiSpamOption;
    }

    public String getNimAntiSpamOptionStr() {
        return this.nimAntiSpamOptionStr;
    }

    @Override // com.netease.nimlib.sdk.msg.model.NIMMessage
    public String getPushContent() {
        return this.pushContent;
    }

    @Override // com.netease.nimlib.sdk.msg.model.NIMMessage
    public Map<String, Object> getPushPayload() {
        return j.b(this.pushPayload);
    }

    public String getPushPayloadStr() {
        return this.pushPayload;
    }

    @Override // com.netease.nimlib.sdk.msg.model.NIMMessage, com.netease.nimlib.v2.i.a.a
    public long getQuickCommentUpdateTime() {
        return this.quickCommentUpdateTime;
    }

    @Override // com.netease.nimlib.sdk.msg.model.IMMessage
    public Serializable getRealMsgObj() {
        Serializable serializable = this.realMsgObj;
        return serializable != null ? serializable : this;
    }

    @Override // com.netease.nimlib.v2.i.a.a
    public String getReceiverId() {
        return TextUtils.isEmpty(this.receiverId) ? g.a(this, com.netease.nimlib.e.b()) : this.receiverId;
    }

    @Override // com.netease.nimlib.sdk.msg.model.NIMMessage
    public Map<String, Object> getRemoteExtension() {
        return j.b(this.remoteExtension);
    }

    public String getRemoteExtensionStr() {
        return this.remoteExtension;
    }

    @Override // com.netease.nimlib.sdk.msg.model.IMMessage
    public MessageRobotInfo getRobotInfo() {
        return this.robotInfo;
    }

    @Override // com.netease.nimlib.v2.i.a.a
    public String getSenderId() {
        return getFromAccount();
    }

    @Override // com.netease.nimlib.sdk.msg.model.NIMMessage
    public long getServerId() {
        return this.serverId;
    }

    @Override // com.netease.nimlib.v2.i.a.a
    public String getServerIdString() {
        return String.valueOf(getServerId());
    }

    @Override // com.netease.nimlib.v2.i.a.a
    public long getServerIdV1() {
        return getServerId();
    }

    @Override // com.netease.nimlib.sdk.msg.model.IMMessage, com.netease.nimlib.v2.i.a.a
    public String getSessionId() {
        return this.sessionId;
    }

    @Override // com.netease.nimlib.sdk.msg.model.IMMessage
    public SessionTypeEnum getSessionType() {
        return this.sessionType;
    }

    @Override // com.netease.nimlib.sdk.msg.model.NIMMessage, com.netease.nimlib.v2.i.a.a
    public MsgStatusEnum getStatus() {
        return this.status;
    }

    @Override // com.netease.nimlib.sdk.msg.model.NIMMessage
    public int getSubtype() {
        return this.subtype;
    }

    @Override // com.netease.nimlib.sdk.msg.model.NIMMessage
    public int getTeamMsgAckCount() {
        int iB = com.netease.nimlib.team.g.c().b(this.uuid);
        return iB >= 0 ? iB : this.ackCount;
    }

    @Override // com.netease.nimlib.sdk.msg.model.NIMMessage
    public int getTeamMsgUnAckCount() {
        int iC = com.netease.nimlib.team.g.c().c(this.uuid);
        return iC >= 0 ? iC : this.unAckCount;
    }

    @Override // com.netease.nimlib.v2.i.a.a
    public String getText() {
        return getContent();
    }

    @Override // com.netease.nimlib.sdk.msg.model.NIMMessage
    public MsgThreadOption getThreadOption() {
        return this.threadOption;
    }

    @Override // com.netease.nimlib.sdk.msg.model.NIMMessage
    public long getTime() {
        return this.time;
    }

    @Override // com.netease.nimlib.v2.i.a.a
    public ac getTimeConsumingStatistics() {
        return this.timeConsumingStatistics;
    }

    @Override // com.netease.nimlib.sdk.msg.model.NIMMessage
    public String getUuid() {
        return this.uuid;
    }

    @Override // com.netease.nimlib.sdk.msg.model.NIMMessage
    public String getYidunAntiCheating() {
        return this.yidunAntiCheating;
    }

    @Override // com.netease.nimlib.sdk.msg.model.NIMMessage
    public String getYidunAntiSpamExt() {
        return this.yidunAntiSpamExt;
    }

    @Override // com.netease.nimlib.sdk.msg.model.NIMMessage
    public String getYidunAntiSpamRes() {
        return this.yidunAntiSpamRes;
    }

    public boolean hasPulledQuickComment() {
        return com.netease.nimlib.biz.l.G() < this.quickCommentUpdateTime;
    }

    @Override // com.netease.nimlib.sdk.msg.model.NIMMessage
    public boolean hasSendAck() {
        return this.hasSendAck;
    }

    @Override // com.netease.nimlib.sdk.msg.model.NIMMessage
    public Boolean isChecked() {
        return this.isChecked;
    }

    @Override // com.netease.nimlib.sdk.msg.model.NIMMessage
    public boolean isDeleted() {
        return this.isDeleted;
    }

    @Override // com.netease.nimlib.v2.i.a.a
    public boolean isEnableUnreadCount() {
        return getConfig() == null || getConfig().enableUnreadCount;
    }

    @Override // com.netease.nimlib.v2.i.a.a
    public boolean isForcePush() {
        try {
            if (getMemberPushOption() == null || !getMemberPushOption().isForcePush()) {
                return false;
            }
            if (getMemberPushOption().getForcePushList() != null && !getMemberPushOption().getForcePushList().isEmpty()) {
                if (!getMemberPushOption().getForcePushList().contains(com.netease.nimlib.e.b())) {
                    return false;
                }
            }
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean isForcePushEnabled() {
        return getMemberPushOption() != null && getMemberPushOption().isForcePush();
    }

    @Override // com.netease.nimlib.sdk.msg.model.NIMMessage, com.netease.nimlib.v2.i.a.a
    public boolean isInBlackList() {
        return this.isInBlackList;
    }

    @Override // com.netease.nimlib.v2.i.a.a
    public boolean isPushEnabled() {
        if (getConfig() == null || getConfig().enablePush) {
            return true;
        }
        com.netease.nimlib.log.b.k("MessageNotifier needPush getConfig().enablePush false");
        return false;
    }

    @Override // com.netease.nimlib.v2.i.a.a
    public boolean isPushNickEnable() {
        return getConfig() == null || getConfig().enablePushNick;
    }

    @Override // com.netease.nimlib.sdk.msg.model.NIMMessage
    public boolean isRemoteRead() {
        return getDirect() == MsgDirectionEnum.Out && getSessionType() == SessionTypeEnum.P2P && getStatus() == MsgStatusEnum.success && getTime() <= e.b().a(getSessionId());
    }

    @Override // com.netease.nimlib.sdk.msg.model.NIMMessage
    public boolean isSessionUpdate() {
        return this.sessionUpdate;
    }

    @Override // com.netease.nimlib.sdk.msg.model.NIMMessage
    public boolean isTheSame(NIMMessage nIMMessage) {
        if (!(nIMMessage instanceof IMMessageImpl)) {
            return false;
        }
        long messageId = ((IMMessageImpl) nIMMessage).getMessageId();
        long j = this.messageId;
        return (j <= 0 || messageId <= 0) ? TextUtils.equals(this.uuid, nIMMessage.getUuid()) : j == messageId;
    }

    @Override // com.netease.nimlib.sdk.msg.model.NIMMessage
    public boolean isThread() {
        MsgThreadOption msgThreadOption = this.threadOption;
        return msgThreadOption == null || TextUtils.isEmpty(msgThreadOption.getThreadMsgIdClient());
    }

    @Override // com.netease.nimlib.sdk.msg.model.NIMMessage, com.netease.nimlib.v2.i.a.a
    public boolean needMsgAck() {
        return this.msgAck;
    }

    @Override // com.netease.nimlib.sdk.msg.model.NIMMessage
    public void setAttachStatus(AttachStatusEnum attachStatusEnum) {
        this.attachStatus = attachStatusEnum;
    }

    public void setAttachStr(String str) {
        this.attachStr = str;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (this.sessionType == SessionTypeEnum.Ysf && this.msgType == MsgTypeEnum.custom.getValue()) {
            this.attachment = i.a().a(MsgTypeEnum.qiyuCustom.getValue(), str);
        } else {
            this.attachment = i.a().a(this.msgType, str);
        }
    }

    public void setAttachStrOnly(String str) {
        this.attachStr = str;
    }

    @Override // com.netease.nimlib.sdk.msg.model.NIMMessage
    public void setAttachment(MsgAttachment msgAttachment) {
        this.attachment = msgAttachment;
    }

    @Override // com.netease.nimlib.v2.i.a.a
    public void setCallbackExtension(String str) {
        this.callbackExtension = str;
    }

    @Override // com.netease.nimlib.sdk.msg.model.NIMMessage
    public void setChecked(Boolean bool) {
        this.isChecked = bool;
    }

    @Override // com.netease.nimlib.sdk.msg.model.NIMMessage
    public void setClientAntiSpam(boolean z) {
        this.clientAntiSpam = z;
    }

    @Override // com.netease.nimlib.sdk.msg.model.NIMMessage
    public void setConfig(CustomMessageConfig customMessageConfig) {
        this.config = customMessageConfig;
        this.configStr = j.a(customMessageConfig, getEnv(), (Boolean) null);
    }

    public void setConfigStr(String str) {
        this.configStr = str;
        if (this.config == null) {
            this.config = new CustomMessageConfig();
        }
        Map<String, Object> mapB = j.b(str);
        if (mapB == null || mapB.isEmpty()) {
            return;
        }
        if (mapB.containsKey(CustomMessageConfig.KEY_ENABLE_HISTORY)) {
            this.config.enableHistory = ((Boolean) mapB.get(CustomMessageConfig.KEY_ENABLE_HISTORY)).booleanValue();
        }
        if (mapB.containsKey(CustomMessageConfig.KEY_ENABLE_ROAMING)) {
            this.config.enableRoaming = ((Boolean) mapB.get(CustomMessageConfig.KEY_ENABLE_ROAMING)).booleanValue();
        }
        if (mapB.containsKey(CustomMessageConfig.KEY_ENABLE_SELF_SYNC)) {
            this.config.enableSelfSync = ((Boolean) mapB.get(CustomMessageConfig.KEY_ENABLE_SELF_SYNC)).booleanValue();
        }
        if (mapB.containsKey(CustomMessageConfig.KEY_ENABLE_PUSH)) {
            this.config.enablePush = ((Boolean) mapB.get(CustomMessageConfig.KEY_ENABLE_PUSH)).booleanValue();
        }
        if (mapB.containsKey(CustomMessageConfig.KEY_ENABLE_PERSIST)) {
            this.config.enablePersist = ((Boolean) mapB.get(CustomMessageConfig.KEY_ENABLE_PERSIST)).booleanValue();
        }
        if (mapB.containsKey(CustomMessageConfig.KEY_ENABLE_PUSH_NICK)) {
            this.config.enablePushNick = ((Boolean) mapB.get(CustomMessageConfig.KEY_ENABLE_PUSH_NICK)).booleanValue();
        }
        if (mapB.containsKey(CustomMessageConfig.KEY_ENABLE_UNREAD_COUNT)) {
            this.config.enableUnreadCount = ((Boolean) mapB.get(CustomMessageConfig.KEY_ENABLE_UNREAD_COUNT)).booleanValue();
        }
        if (mapB.containsKey(CustomMessageConfig.KEY_ENABLE_ROUTE)) {
            this.config.enableRoute = ((Boolean) mapB.get(CustomMessageConfig.KEY_ENABLE_ROUTE)).booleanValue();
        }
        if (mapB.containsKey(CustomMessageConfig.KEY_V2_ROUTE_ENV)) {
            Object obj = mapB.get(CustomMessageConfig.KEY_V2_ROUTE_ENV);
            if (obj instanceof String) {
                setEnv((String) obj);
            }
        }
        if (mapB.containsKey(CustomMessageConfig.KEY_V2_CONVERSATION_UPDATE_ENABLED)) {
            Object obj2 = mapB.get(CustomMessageConfig.KEY_V2_CONVERSATION_UPDATE_ENABLED);
            if (obj2 instanceof Boolean) {
                setLastMessageUpdateEnabled((Boolean) obj2);
            }
        }
    }

    @Override // com.netease.nimlib.sdk.msg.model.NIMMessage
    public void setContent(String str) {
        this.content = str;
    }

    public void setDeleted(boolean z) {
        this.isDeleted = z;
    }

    @Override // com.netease.nimlib.sdk.msg.model.NIMMessage
    public void setDirect(MsgDirectionEnum msgDirectionEnum) {
        this.direct = msgDirectionEnum;
    }

    @Override // com.netease.nimlib.sdk.msg.model.NIMMessage
    public void setEnv(String str) {
        this.env = str;
    }

    @Override // com.netease.nimlib.sdk.msg.model.NIMMessage
    public void setForceUploadFile(boolean z) {
        MsgAttachment msgAttachment = this.attachment;
        if (msgAttachment instanceof FileAttachment) {
            ((FileAttachment) msgAttachment).setForceUpload(z);
        }
    }

    @Override // com.netease.nimlib.sdk.msg.model.NIMMessage
    public void setFromAccount(String str) {
        this.fromAccount = str;
    }

    public void setFromClientType(int i) {
        this.fromClient = i;
    }

    void setHasSendAck() {
        setHasSendAck(true);
    }

    @Override // com.netease.nimlib.v2.i.a.a
    public void setInBlackList(boolean z) {
        this.isInBlackList = z;
    }

    public void setLastMessageUpdateEnabled(Boolean bool) {
        this.lastMessageUpdateEnabled = bool;
    }

    @Override // com.netease.nimlib.sdk.msg.model.NIMMessage
    public void setLocalExtension(Map<String, Object> map) {
        this.localExtension = j.a(map);
    }

    public void setLocalExtensionStr(String str) {
        this.localExtension = str;
    }

    @Override // com.netease.nimlib.sdk.msg.model.NIMMessage
    public void setMemberPushOption(MemberPushOption memberPushOption) {
        this.memberPushOption = memberPushOption;
        this.memberPushOptionStr = j.a(memberPushOption);
    }

    public void setMemberPushOptionStr(String str) {
        this.memberPushOptionStr = str;
        if (this.memberPushOption == null && !TextUtils.isEmpty(str)) {
            this.memberPushOption = new MemberPushOption();
        }
        Map<String, Object> mapB = j.b(str);
        if (mapB == null || mapB.isEmpty() || this.memberPushOption == null) {
            return;
        }
        if (mapB.containsKey(KEY_IS_FORCE_PUSH)) {
            this.memberPushOption.setForcePush(((Boolean) mapB.get(KEY_IS_FORCE_PUSH)).booleanValue());
        }
        if (mapB.containsKey(KEY_FORCE_PUSH_CONTENT)) {
            this.memberPushOption.setForcePushContent((String) mapB.get(KEY_FORCE_PUSH_CONTENT));
        }
        if (mapB.containsKey(KEY_FORCE_PUSH_LIST)) {
            this.memberPushOption.setForcePushList(j.a((String) mapB.get(KEY_FORCE_PUSH_LIST)));
        }
    }

    public void setMessageId(long j) {
        this.messageId = j;
    }

    @Override // com.netease.nimlib.sdk.msg.model.NIMMessage
    public void setMsgAck() {
        setMsgAck(true);
    }

    public void setMsgFromNick(String str) {
        this.fromNick = str;
    }

    public void setMsgType(int i) {
        this.msgType = i;
    }

    @Override // com.netease.nimlib.sdk.msg.model.NIMMessage
    public void setNIMAntiSpamOption(NIMAntiSpamOption nIMAntiSpamOption) {
        this.nimAntiSpamOption = nIMAntiSpamOption;
        this.nimAntiSpamOptionStr = j.a(nIMAntiSpamOption);
    }

    public void setNimAntiSpamOptionStr(String str) {
        this.nimAntiSpamOptionStr = str;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        NIMAntiSpamOption nIMAntiSpamOption = new NIMAntiSpamOption();
        Map<String, Object> mapB = j.b(str);
        if (mapB != null && !mapB.isEmpty()) {
            if (mapB.containsKey("k_ye")) {
                nIMAntiSpamOption.enable = ((Boolean) mapB.get("k_ye")).booleanValue();
            }
            if (mapB.containsKey("k_asc")) {
                nIMAntiSpamOption.content = (String) mapB.get("k_asc");
            }
            if (mapB.containsKey("k_as_id")) {
                nIMAntiSpamOption.antiSpamConfigId = (String) mapB.get("k_as_id");
            }
            if (mapB.containsKey("KEY_V2_ANTISPAM_CHEATING")) {
                setYidunAntiCheating((String) mapB.get("KEY_V2_ANTISPAM_CHEATING"));
            }
            if (mapB.containsKey("KEY_V2_ANTISPAM_EXTENSION")) {
                setYidunAntiSpamExt((String) mapB.get("KEY_V2_ANTISPAM_EXTENSION"));
            }
        }
        this.nimAntiSpamOption = nIMAntiSpamOption;
    }

    @Override // com.netease.nimlib.sdk.msg.model.NIMMessage
    public void setPushContent(String str) {
        this.pushContent = str;
    }

    @Override // com.netease.nimlib.sdk.msg.model.NIMMessage
    public void setPushPayload(Map<String, Object> map) {
        this.pushPayload = j.a(map);
    }

    public void setPushPayloadStr(String str) {
        this.pushPayload = str;
    }

    public void setQuickCommentUpdateTime(long j) {
        this.quickCommentUpdateTime = j;
    }

    public void setRealMsgObj(Serializable serializable) {
        this.realMsgObj = serializable;
    }

    public void setReceiverId(String str) {
        this.receiverId = str;
    }

    @Override // com.netease.nimlib.sdk.msg.model.NIMMessage
    public void setRemoteExtension(Map<String, Object> map) {
        this.remoteExtension = j.a(map);
    }

    public void setRemoteExtensionStr(String str) {
        this.remoteExtension = str;
    }

    @Override // com.netease.nimlib.sdk.msg.model.IMMessage
    public void setRobotInfo(MessageRobotInfo messageRobotInfo) {
        this.robotInfo = messageRobotInfo;
    }

    public void setRobotInfoStr(String str) {
        MessageRobotInfo messageRobotInfoA = m.a(str);
        if (messageRobotInfoA != null) {
            setRobotInfo(messageRobotInfoA);
        }
    }

    @Override // com.netease.nimlib.v2.i.a.a
    public void setServerId(long j) {
        this.serverId = j;
    }

    public void setSessionId(String str) {
        this.sessionId = str;
    }

    public void setSessionType(SessionTypeEnum sessionTypeEnum) {
        this.sessionType = sessionTypeEnum;
    }

    @Override // com.netease.nimlib.sdk.msg.model.NIMMessage
    public void setSessionUpdate(boolean z) {
        this.sessionUpdate = z;
    }

    @Override // com.netease.nimlib.sdk.msg.model.NIMMessage, com.netease.nimlib.v2.i.a.a
    public void setStatus(MsgStatusEnum msgStatusEnum) {
        this.status = msgStatusEnum;
    }

    @Override // com.netease.nimlib.sdk.msg.model.NIMMessage
    public void setSubtype(int i) {
        this.subtype = i;
    }

    public void setTeamMsgAckCount(int i) {
        this.ackCount = i;
    }

    public void setTeamMsgUnAckCount(int i) {
        this.unAckCount = i;
    }

    @Override // com.netease.nimlib.sdk.msg.model.NIMMessage
    public void setThreadOption(NIMMessage nIMMessage) {
        if (!(nIMMessage instanceof IMMessageImpl)) {
            this.threadOption = new MsgThreadOption();
            return;
        }
        IMMessageImpl iMMessageImpl = (IMMessageImpl) nIMMessage;
        MsgThreadOption msgThreadOption = this.threadOption;
        if (msgThreadOption == null) {
            msgThreadOption = new MsgThreadOption();
        }
        this.threadOption = msgThreadOption;
        msgThreadOption.setReplyMsgFromAccount(iMMessageImpl.getFromAccount());
        this.threadOption.setReplyMsgToAccount(g.a(iMMessageImpl, com.netease.nimlib.e.b()));
        this.threadOption.setReplyMsgTime(iMMessageImpl.getTime());
        this.threadOption.setReplyMsgIdServer(iMMessageImpl.getServerId());
        this.threadOption.setReplyMsgIdClient(iMMessageImpl.getUuid());
        if (iMMessageImpl.isThread()) {
            this.threadOption.setThreadMsgFromAccount(iMMessageImpl.getFromAccount());
            this.threadOption.setThreadMsgToAccount(g.a(iMMessageImpl, com.netease.nimlib.e.b()));
            this.threadOption.setThreadMsgTime(iMMessageImpl.getTime());
            this.threadOption.setThreadMsgIdServer(iMMessageImpl.getServerId());
            this.threadOption.setThreadMsgIdClient(iMMessageImpl.getUuid());
            return;
        }
        this.threadOption.setThreadMsgFromAccount(iMMessageImpl.getThreadOption().getThreadMsgFromAccount());
        this.threadOption.setThreadMsgToAccount(iMMessageImpl.getThreadOption().getThreadMsgToAccount());
        this.threadOption.setThreadMsgTime(iMMessageImpl.getThreadOption().getThreadMsgTime());
        this.threadOption.setThreadMsgIdServer(iMMessageImpl.getThreadOption().getThreadMsgIdServer());
        this.threadOption.setThreadMsgIdClient(iMMessageImpl.getThreadOption().getThreadMsgIdClient());
    }

    @Override // com.netease.nimlib.v2.i.a.a
    public void setTime(long j) {
        this.time = j;
    }

    @Override // com.netease.nimlib.v2.i.a.a
    public void setTimeConsumingStatistics(ac acVar) {
        this.timeConsumingStatistics = acVar;
    }

    public void setUuid(String str) {
        this.uuid = str;
    }

    @Override // com.netease.nimlib.sdk.msg.model.NIMMessage
    public void setYidunAntiCheating(String str) {
        this.yidunAntiCheating = str;
    }

    @Override // com.netease.nimlib.sdk.msg.model.NIMMessage
    public void setYidunAntiSpamExt(String str) {
        this.yidunAntiSpamExt = str;
    }

    @Override // com.netease.nimlib.v2.i.a.a
    public void setYidunAntiSpamRes(String str) {
        this.yidunAntiSpamRes = str;
    }

    public String getAttachStr(boolean z) {
        MsgAttachment msgAttachment;
        if (z && (msgAttachment = this.attachment) != null) {
            return msgAttachment.toJson(true);
        }
        String str = this.attachStr;
        if (str != null) {
            return str;
        }
        MsgAttachment msgAttachment2 = this.attachment;
        if (msgAttachment2 == null) {
            return null;
        }
        return msgAttachment2.toJson(false);
    }

    @Override // com.netease.nimlib.v2.i.a.a
    public String getPushContent(String str) {
        if (TextUtils.isEmpty(getPushContent())) {
            return "";
        }
        CustomMessageConfig config = getConfig();
        SessionTypeEnum sessionTypeEnum = this.sessionType;
        if ((sessionTypeEnum != SessionTypeEnum.Team && sessionTypeEnum != SessionTypeEnum.SUPER_TEAM && sessionTypeEnum != SessionTypeEnum.QChat) || (config != null && !config.enablePushNick)) {
            return getPushContent();
        }
        return str + ": " + getPushContent();
    }

    public void setHasSendAck(boolean z) {
        this.hasSendAck = z;
    }

    public void setMsgAck(boolean z) {
        this.msgAck = z;
    }

    public static String toStringSimple(com.netease.nimlib.v2.i.a.a aVar) {
        if (aVar == null) {
            return "CommonMessage{null}";
        }
        return "IMMessageImpl{sessionId='" + aVar.getSessionId() + "', sessionType=" + aVar.getConversationTypeV1() + ", time=" + aVar.getCreateTime() + ", uuid='" + aVar.getConversationTypeV1() + "', serverId='" + aVar.getServerIdString() + "'}";
    }

    public void setThreadOption(MsgThreadOption msgThreadOption) {
        this.threadOption = msgThreadOption;
    }
}
