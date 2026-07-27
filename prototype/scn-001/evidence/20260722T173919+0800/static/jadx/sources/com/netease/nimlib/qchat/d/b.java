package com.netease.nimlib.qchat.d;

import android.util.Pair;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Set<Pair<Byte, Byte>> f16236a;

    static {
        HashSet hashSet = new HashSet();
        f16236a = hashSet;
        hashSet.add(new Pair((byte) 3, (byte) 16));
        f16236a.add(new Pair<>((byte) 6, (byte) 1));
        f16236a.add(new Pair<>((byte) 6, (byte) 18));
        f16236a.add(new Pair<>((byte) 6, (byte) 3));
        f16236a.add(new Pair<>((byte) 6, (byte) 4));
        f16236a.add(new Pair<>((byte) 6, (byte) 22));
    }

    public static boolean a(com.netease.nimlib.push.packet.a aVar) {
        return f16236a.contains(new Pair(Byte.valueOf(aVar.j()), Byte.valueOf(aVar.k())));
    }
}
