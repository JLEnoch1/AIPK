package com.netease.nimlib.v2.k;

import com.netease.nimlib.sdk.v2.setting.V2NIMSettingListener;
import com.netease.nimlib.sdk.v2.setting.enums.V2NIMP2PMessageMuteMode;
import com.netease.nimlib.sdk.v2.setting.enums.V2NIMTeamMessageMuteMode;
import com.netease.nimlib.sdk.v2.team.enums.V2NIMTeamType;
import com.netease.nimlib.v2.k.c;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: classes4.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final CopyOnWriteArraySet<V2NIMSettingListener> f17373a = new CopyOnWriteArraySet<>();

    public static boolean a(V2NIMSettingListener v2NIMSettingListener) {
        return f17373a.add(v2NIMSettingListener);
    }

    public static boolean b(V2NIMSettingListener v2NIMSettingListener) {
        return f17373a.remove(v2NIMSettingListener);
    }

    public static void a(final String str, final V2NIMTeamType v2NIMTeamType, final V2NIMTeamMessageMuteMode v2NIMTeamMessageMuteMode) {
        com.netease.nimlib.log.c.b.a.d("V2NIMSettingNotificationCenter", "onTeamMessageMuteModeChanged");
        com.netease.nimlib.i.b.a(new Runnable() { // from class: fv4
            @Override // java.lang.Runnable
            public final void run() {
                c.b(str, v2NIMTeamType, v2NIMTeamMessageMuteMode);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void b(String str, V2NIMTeamType v2NIMTeamType, V2NIMTeamMessageMuteMode v2NIMTeamMessageMuteMode) {
        Iterator<V2NIMSettingListener> it = f17373a.iterator();
        while (it.hasNext()) {
            it.next().onTeamMessageMuteModeChanged(str, v2NIMTeamType, v2NIMTeamMessageMuteMode);
        }
    }

    public static void a(final String str, final V2NIMP2PMessageMuteMode v2NIMP2PMessageMuteMode) {
        com.netease.nimlib.log.c.b.a.d("V2NIMSettingNotificationCenter", "onP2PMessageMuteModeChanged");
        com.netease.nimlib.i.b.a(new Runnable() { // from class: kv4
            @Override // java.lang.Runnable
            public final void run() {
                c.b(str, v2NIMP2PMessageMuteMode);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void b(String str, V2NIMP2PMessageMuteMode v2NIMP2PMessageMuteMode) {
        Iterator<V2NIMSettingListener> it = f17373a.iterator();
        while (it.hasNext()) {
            it.next().onP2PMessageMuteModeChanged(str, v2NIMP2PMessageMuteMode);
        }
    }
}
