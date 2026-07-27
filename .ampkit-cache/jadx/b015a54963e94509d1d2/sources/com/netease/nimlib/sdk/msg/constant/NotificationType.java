package com.netease.nimlib.sdk.msg.constant;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.sdk.openadsdk.TTAdConstant;

/* JADX INFO: loaded from: classes4.dex */
public enum NotificationType {
    undefined(-1),
    InviteMember(0),
    KickMember(1),
    LeaveTeam(2),
    UpdateTeam(3),
    DismissTeam(4),
    PassTeamApply(5),
    TransferOwner(6),
    AddTeamManager(7),
    RemoveTeamManager(8),
    AcceptInvite(9),
    MuteTeamMember(10),
    NetCallMiss(101),
    NetCallBill(102),
    NetCallReject(103),
    DataTunnelFin(201),
    DataTunnelMiss(202),
    ChatRoomMemberIn(301),
    ChatRoomMemberExit(302),
    ChatRoomMemberBlackAdd(303),
    ChatRoomMemberBlackRemove(304),
    ChatRoomMemberMuteAdd(305),
    ChatRoomMemberMuteRemove(MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_EFFECT_PREDELAY),
    ChatRoomManagerAdd(307),
    ChatRoomManagerRemove(308),
    ChatRoomCommonAdd(MediaPlayer.MEDIA_PLAYER_OPTION_START_PLAY_BUFFER_THRES),
    ChatRoomCommonRemove(310),
    ChatRoomClose(311),
    ChatRoomInfoUpdated(312),
    ChatRoomMemberKicked(313),
    ChatRoomMemberTempMuteAdd(MediaPlayer.MEDIA_PLAYER_OPTION_WAIT_TIME_AFTER_FIRST_FRAME),
    ChatRoomMemberTempMuteRemove(MediaPlayer.MEDIA_PLAYER_OPTION_STREAM_FORMAT),
    ChatRoomMyRoomRoleUpdated(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_TCP_FAST_OPEN),
    ChatRoomQueueChange(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_CHECK_PACKET_CORRUPT),
    ChatRoomRoomMuted(MediaPlayer.MEDIA_PLAYER_OPTION_TFO_FALL_BACK_TIME),
    ChatRoomRoomDeMuted(MediaPlayer.MEDIA_PLAYER_OPTION_LAST_AUDIO_RENDER_TIME),
    ChatRoomQueueBatchChange(MediaPlayer.MEDIA_PLAYER_OPTION_LAST_VIDEO_RENDER_TIME),
    ChatRoomRecall(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_RENDER_STALL),
    ChatRoomQueueBatchAdd(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_FLV_ABR),
    ChatRoomTagsUpdate(MediaPlayer.MEDIA_PLAYER_OPTION_PLAY_TYPE),
    SUPER_TEAM_INVITE(401),
    SUPER_TEAM_KICK(402),
    SUPER_TEAM_LEAVE(403),
    SUPER_TEAM_UPDATE_T_INFO(404),
    SUPER_TEAM_DISMISS(405),
    SUPER_TEAM_CHANGE_OWNER(406),
    SUPER_TEAM_ADD_MANAGER(407),
    SUPER_TEAM_REMOVE_MANAGER(TTAdConstant.INTERACTION_TYPE_CODE),
    SUPER_TEAM_MUTE_TLIST(TTAdConstant.IMAGE_LIST_CODE),
    SUPER_TEAM_APPLY_PASS(TTAdConstant.IMAGE_LIST_SIZE_CODE),
    SUPER_TEAM_INVITE_ACCEPT(TTAdConstant.IMAGE_CODE);

    private int value;

    NotificationType(int i) {
        this.value = i;
    }

    public static NotificationType typeOfValue(int i) {
        for (NotificationType notificationType : values()) {
            if (notificationType.getValue() == i) {
                return notificationType;
            }
        }
        return undefined;
    }

    public int getValue() {
        return this.value;
    }
}
