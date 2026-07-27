package com.netease.nimlib.qchat.model;

import android.text.TextUtils;
import com.netease.nimlib.sdk.qchat.model.QChatMessageQuickCommentDetail;
import com.netease.nimlib.sdk.qchat.model.QChatQuickCommentDetail;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class r implements QChatMessageQuickCommentDetail {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Long f16590a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Long f16591b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Long f16592c;
    private int d;
    private long e;
    private List<QChatQuickCommentDetail> f;

    public static r a(com.netease.nimlib.push.packet.b.c cVar) {
        if (cVar == null) {
            return null;
        }
        r rVar = new r();
        rVar.f16590a = Long.valueOf(cVar.e(1));
        rVar.f16591b = Long.valueOf(cVar.e(2));
        rVar.f16592c = Long.valueOf(cVar.e(3));
        rVar.d = cVar.d(4);
        rVar.e = cVar.e(5);
        String strC = cVar.c(6);
        if (!TextUtils.isEmpty(strC)) {
            try {
                JSONArray jSONArray = new JSONArray(strC);
                int length = jSONArray.length();
                ArrayList arrayList = new ArrayList(length);
                for (int i = 0; i < length; i++) {
                    arrayList.add(u.a((JSONObject) jSONArray.get(i)));
                }
                rVar.f = arrayList;
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        return rVar;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatMessageQuickCommentDetail
    public Long getChannelId() {
        return this.f16591b;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatMessageQuickCommentDetail
    public List<QChatQuickCommentDetail> getDetails() {
        return this.f;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatMessageQuickCommentDetail
    public long getLastUpdateTime() {
        return this.e;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatMessageQuickCommentDetail
    public Long getMsgIdServer() {
        return this.f16592c;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatMessageQuickCommentDetail
    public Long getServerId() {
        return this.f16590a;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatMessageQuickCommentDetail
    public int getTotalCount() {
        return this.d;
    }
}
