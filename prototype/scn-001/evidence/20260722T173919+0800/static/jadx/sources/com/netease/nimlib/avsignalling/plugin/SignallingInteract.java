package com.netease.nimlib.avsignalling.plugin;

import com.netease.nimlib.log.c.b.a;
import com.netease.nimlib.o.b;
import com.netease.nimlib.plugin.interact.ISignallingInteract;
import com.netease.nimlib.sdk.avsignalling.SignallingServiceObserver;
import com.netease.nimlib.sdk.avsignalling.event.ChannelCommonEvent;
import com.netease.nimlib.sdk.avsignalling.event.SyncChannelListEvent;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public class SignallingInteract implements ISignallingInteract {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f14320a = SignallingServiceObserver.class.getSimpleName() + "/observeSyncChannelListNotification";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f14321b = SignallingServiceObserver.class.getSimpleName() + "/observeOfflineNotification";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static HashMap<String, Object> f14322c = new HashMap<>();
    private static boolean d = false;
    private static boolean e = false;

    public static void b(ArrayList<ChannelCommonEvent> arrayList) {
        ArrayList arrayList2;
        if (e || (arrayList2 = (ArrayList) b.a(arrayList)) == null) {
            return;
        }
        f14322c.put(f14321b, arrayList2);
    }

    @Override // com.netease.nimlib.plugin.interact.ISignallingInteract
    public Object a(String str) {
        String str2 = f14320a;
        if (str2.equals(str) && !d) {
            d = true;
            Object objRemove = f14322c.remove(str2);
            a.d("SignallingInteract", "observeSyncChannelListNotification and event = " + objRemove);
            return objRemove;
        }
        String str3 = f14321b;
        if (!str3.equals(str) || e) {
            return null;
        }
        e = true;
        Object objRemove2 = f14322c.remove(str3);
        a.d("SignallingInteract", "observeOfflineNotification and event = " + objRemove2);
        return objRemove2;
    }

    public static void a(ArrayList<SyncChannelListEvent> arrayList) {
        ArrayList arrayList2;
        if (d || (arrayList2 = (ArrayList) b.a(arrayList)) == null) {
            return;
        }
        f14322c.put(f14320a, arrayList2);
    }

    public static void a() {
        f14322c.clear();
        d = false;
        e = false;
    }
}
