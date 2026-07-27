package com.netease.nimlib.session;

import android.text.TextUtils;
import com.netease.nimlib.sdk.msg.model.MessageReceipt;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes4.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Map<String, Long> f16688a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map<String, f> f16689b = new ConcurrentHashMap();

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final e f16690a = new e();
    }

    public void a() {
        this.f16689b.clear();
        List<f> listQueryAllMessageReceipt = MsgDBHelper.queryAllMessageReceipt();
        a(listQueryAllMessageReceipt);
        this.f16688a.clear();
        List<MessageReceipt> listQueryAllSendReceiptRecord = MsgDBHelper.queryAllSendReceiptRecord();
        b(listQueryAllSendReceiptRecord);
        com.netease.nimlib.log.c.b.a.c("MessageReceiptCache", "MessageReceiptCache init, received cache size=" + listQueryAllMessageReceipt.size() + " sent cache size=" + listQueryAllSendReceiptRecord.size());
    }

    public void b(MessageReceipt messageReceipt) {
        if (a(messageReceipt)) {
            this.f16688a.put(messageReceipt.getSessionId(), Long.valueOf(messageReceipt.getTime()));
        }
    }

    private void b(List<MessageReceipt> list) {
        Iterator<MessageReceipt> it = list.iterator();
        while (it.hasNext()) {
            b(it.next());
        }
    }

    public static e b() {
        return a.f16690a;
    }

    public void a(List<f> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (f fVar : list) {
            this.f16689b.put(fVar.f16691a, fVar);
        }
    }

    public long a(String str) {
        if (!TextUtils.isEmpty(str) && this.f16689b.containsKey(str)) {
            return this.f16689b.get(str).f16692b;
        }
        return 0L;
    }

    public boolean a(MessageReceipt messageReceipt) {
        return !this.f16688a.containsKey(messageReceipt.getSessionId()) || messageReceipt.getTime() > this.f16688a.get(messageReceipt.getSessionId()).longValue();
    }
}
