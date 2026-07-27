package com.netease.nimlib.team;

import android.text.TextUtils;
import android.util.Pair;
import com.netease.nimlib.i.l;
import com.netease.nimlib.sdk.msg.model.IMMessage;
import com.netease.nimlib.sdk.msg.model.TeamMessageReceipt;
import com.netease.nimlib.session.MsgDBHelper;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes4.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Set<String> f16809a = Collections.synchronizedSet(new HashSet());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Set<String> f16810b = Collections.synchronizedSet(new HashSet());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Map<String, Pair<Integer, Integer>> f16811c = new ConcurrentHashMap();
    private Map<String, List<l>> d = new ConcurrentHashMap();

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final g f16812a = new g();
    }

    public void a() {
        this.f16809a.clear();
        this.f16810b.clear();
        this.f16811c.clear();
        this.d.clear();
    }

    public void b(List<IMMessage> list) {
        if (list == null) {
            return;
        }
        c(new ArrayList(list));
    }

    public void c(List<com.netease.nimlib.v2.i.a.a> list) {
        if (list == null) {
            return;
        }
        Iterator<com.netease.nimlib.v2.i.a.a> it = list.iterator();
        while (it.hasNext()) {
            this.f16809a.remove(it.next().getMessageClientId());
        }
    }

    public List<com.netease.nimlib.v2.i.a.a> d(List<com.netease.nimlib.v2.i.a.a> list) {
        if (list == null) {
            return null;
        }
        Iterator<com.netease.nimlib.v2.i.a.a> it = list.iterator();
        while (it.hasNext()) {
            com.netease.nimlib.v2.i.a.a next = it.next();
            if (!next.needMsgAck()) {
                it.remove();
            } else if (this.f16810b.contains(next.getMessageClientId())) {
                it.remove();
            } else {
                this.f16810b.add(next.getMessageClientId());
            }
        }
        return list;
    }

    public void e(List<com.netease.nimlib.v2.i.a.a> list) {
        if (list == null) {
            return;
        }
        Iterator<com.netease.nimlib.v2.i.a.a> it = list.iterator();
        while (it.hasNext()) {
            this.f16810b.remove(it.next().getMessageClientId());
        }
    }

    public void f(List<TeamMessageReceipt> list) {
        if (list == null) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        for (TeamMessageReceipt teamMessageReceipt : list) {
            MsgDBHelper.updateTeamMsgAckCount(teamMessageReceipt.getMsgId(), teamMessageReceipt.getAckCount(), teamMessageReceipt.getUnAckCount());
            Pair<Integer, Integer> pair = this.f16811c.get(teamMessageReceipt.getMsgId());
            if (pair == null || (teamMessageReceipt.getAckCount() > ((Integer) pair.first).intValue() && teamMessageReceipt.getUnAckCount() < ((Integer) pair.second).intValue())) {
                this.f16811c.put(teamMessageReceipt.getMsgId(), new Pair<>(Integer.valueOf(teamMessageReceipt.getAckCount()), Integer.valueOf(teamMessageReceipt.getUnAckCount())));
            }
            if (!this.f16810b.contains(teamMessageReceipt.getMsgId())) {
                this.f16810b.add(teamMessageReceipt.getMsgId());
            }
            sb.append(teamMessageReceipt.getMsgId());
            sb.append(" ");
        }
        com.netease.nimlib.log.c.b.a.N("on team msg ack notify, receipts size=" + list.size() + ", msg id list=" + sb.toString());
    }

    public int b(String str) {
        if (str == null || !this.f16811c.containsKey(str)) {
            return -1;
        }
        return ((Integer) this.f16811c.get(str).first).intValue();
    }

    public int c(String str) {
        if (this.f16811c.containsKey(str)) {
            return ((Integer) this.f16811c.get(str).second).intValue();
        }
        return -1;
    }

    public void b() {
        com.netease.nimlib.log.c.b.a.N("remove all has refreshed message ids");
        this.f16810b.clear();
    }

    public static g c() {
        return a.f16812a;
    }

    public List<IMMessage> a(List<IMMessage> list) {
        if (list == null) {
            return null;
        }
        Iterator<IMMessage> it = list.iterator();
        while (it.hasNext()) {
            IMMessage next = it.next();
            if (!next.needMsgAck()) {
                it.remove();
            } else if (next.hasSendAck()) {
                it.remove();
            } else if (this.f16809a.contains(next.getMessageClientId())) {
                it.remove();
            } else {
                this.f16809a.add(next.getMessageClientId());
            }
        }
        return list;
    }

    public List<l> d(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return this.d.remove(str);
    }

    public Pair<Integer, Integer> a(String str) {
        return this.f16811c.get(str);
    }

    public void a(String str, l lVar) {
        if (TextUtils.isEmpty(str) || lVar == null) {
            return;
        }
        List<l> list = this.d.get(str);
        if (list != null) {
            list.add(lVar);
            return;
        }
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        copyOnWriteArrayList.add(lVar);
        this.d.put(str, copyOnWriteArrayList);
    }
}
