package com.netease.nimlib.chatroom;

import android.util.Pair;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Set<Pair<Byte, Byte>> f15016a;

    static {
        HashSet hashSet = new HashSet();
        f15016a = hashSet;
        hashSet.add(new Pair((byte) 3, (byte) 16));
        f15016a.add(new Pair<>((byte) 6, (byte) 1));
        f15016a.add(new Pair<>((byte) 6, (byte) 18));
        f15016a.add(new Pair<>((byte) 6, (byte) 3));
        f15016a.add(new Pair<>((byte) 6, (byte) 4));
        f15016a.add(new Pair<>((byte) 6, (byte) 22));
    }

    public static boolean a(com.netease.nimlib.push.packet.a aVar) {
        return f15016a.contains(new Pair(Byte.valueOf(aVar.j()), Byte.valueOf(aVar.k())));
    }
}
