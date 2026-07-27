package com.netease.nimlib.j.a;

import com.netease.nimlib.sdk.migration.model.IHistoryRecord;
import com.netease.nimlib.session.j;
import java.io.Serializable;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class a implements IHistoryRecord, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f15261a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f15262b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f15263c;
    private final Map<String, Object> d;
    private final int e;
    private final int f;

    public a(String str, String str2, String str3, String str4, int i, int i2) {
        this.f15261a = str;
        this.f15262b = str2;
        this.f15263c = str3;
        this.d = j.b(str4);
        this.e = i;
        this.f = i2;
    }

    @Override // com.netease.nimlib.sdk.migration.model.IHistoryRecord
    public Map<String, Object> getAttach() {
        return this.d;
    }

    @Override // com.netease.nimlib.sdk.migration.model.IHistoryRecord
    public int getClientType() {
        return this.f;
    }

    @Override // com.netease.nimlib.sdk.migration.model.IHistoryRecord
    public String getSecretKey() {
        return this.f15262b;
    }

    @Override // com.netease.nimlib.sdk.migration.model.IHistoryRecord
    public String getTag() {
        return this.f15263c;
    }

    @Override // com.netease.nimlib.sdk.migration.model.IHistoryRecord
    public String getUrl() {
        return this.f15261a;
    }
}
