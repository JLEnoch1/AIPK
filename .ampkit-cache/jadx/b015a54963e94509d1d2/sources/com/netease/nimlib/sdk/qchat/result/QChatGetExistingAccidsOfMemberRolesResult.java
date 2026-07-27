package com.netease.nimlib.sdk.qchat.result;

import androidx.annotation.NonNull;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class QChatGetExistingAccidsOfMemberRolesResult implements Serializable {

    @NonNull
    private final List<String> accidList;

    public QChatGetExistingAccidsOfMemberRolesResult(List<String> list) {
        ArrayList arrayList = new ArrayList();
        this.accidList = arrayList;
        if (list != null) {
            arrayList.addAll(list);
        }
    }

    @NonNull
    public List<String> getAccidList() {
        return this.accidList;
    }

    public String toString() {
        return "QChatGetExistingAccidsOfMemberRolesResult{accidList=" + this.accidList + '}';
    }
}
