package com.netease.nimlib.avsignalling.g;

import com.netease.nimlib.sdk.avsignalling.SignallingServiceObserver;
import com.netease.nimlib.sdk.avsignalling.event.ChannelCommonEvent;
import com.netease.nimlib.sdk.avsignalling.event.InviteAckEvent;
import com.netease.nimlib.sdk.avsignalling.event.MemberUpdateEvent;
import com.netease.nimlib.sdk.avsignalling.event.SyncChannelListEvent;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f14295a = SignallingServiceObserver.class.getSimpleName();

    public static void a(ChannelCommonEvent channelCommonEvent) {
        com.netease.nimlib.i.b.a(f14295a + "/observeOnlineNotification", channelCommonEvent);
    }

    public static void b(ArrayList<SyncChannelListEvent> arrayList) {
        com.netease.nimlib.i.b.a(f14295a + "/observeSyncChannelListNotification", arrayList);
    }

    public static void a(ArrayList<ChannelCommonEvent> arrayList) {
        com.netease.nimlib.i.b.a(f14295a + "/observeOfflineNotification", arrayList);
    }

    public static void a(InviteAckEvent inviteAckEvent) {
        com.netease.nimlib.i.b.a(f14295a + "/observeOtherClientInviteAckNotification", inviteAckEvent);
    }

    public static void a(MemberUpdateEvent memberUpdateEvent) {
        com.netease.nimlib.i.b.a(f14295a + "/observeMemberUpdateNotification", memberUpdateEvent);
    }
}
