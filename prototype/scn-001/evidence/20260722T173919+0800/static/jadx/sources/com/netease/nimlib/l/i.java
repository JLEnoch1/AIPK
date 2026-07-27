package com.netease.nimlib.l;

import com.netease.nimlib.sdk.msg.model.SessionAckInfo;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f15368a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<SessionAckInfo> f15369b;

    public i(int i) {
        this.f15368a = i;
    }

    public int a() {
        return this.f15368a;
    }

    public List<SessionAckInfo> b() {
        return this.f15369b;
    }

    public void a(List<SessionAckInfo> list) {
        this.f15369b = list;
    }
}
