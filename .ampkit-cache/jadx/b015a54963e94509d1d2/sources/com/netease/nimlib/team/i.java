package com.netease.nimlib.team;

import com.netease.nimlib.sdk.msg.model.TeamMessageReceipt;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private b f16814a = new b();

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final i f16815a = new i();
    }

    private class b extends com.netease.nimlib.c.a.a<TeamMessageReceipt> {
        @Override // com.netease.nimlib.c.a.a
        public void a(List<TeamMessageReceipt> list) {
            if (list == null) {
                return;
            }
            HashMap map = new HashMap(list.size());
            for (TeamMessageReceipt teamMessageReceipt : list) {
                TeamMessageReceipt teamMessageReceipt2 = (TeamMessageReceipt) map.get(teamMessageReceipt.getMsgId());
                if (teamMessageReceipt2 == null) {
                    map.put(teamMessageReceipt.getMsgId(), teamMessageReceipt);
                } else if (teamMessageReceipt.getAckCount() > teamMessageReceipt2.getAckCount()) {
                    map.put(teamMessageReceipt.getMsgId(), teamMessageReceipt);
                }
            }
            list.clear();
            list.addAll(map.values());
            g.c().f(list);
            com.netease.nimlib.i.c.f(list);
        }

        private b() {
            super(300, "NIM_TEAM_MSG_RECEIPT_NOTIFIER", Integer.MAX_VALUE);
        }
    }

    public static i b() {
        return a.f16815a;
    }

    public void a(List<TeamMessageReceipt> list) {
        this.f16814a.b(list);
    }

    public void a() {
        this.f16814a.a();
    }
}
