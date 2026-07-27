package com.netease.nimlib.v2.a.b;

import androidx.annotation.NonNull;
import com.netease.nimlib.sdk.v2.auth.enums.V2NIMLoginClientChange;
import com.netease.nimlib.sdk.v2.auth.model.V2NIMLoginClient;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class c implements com.netease.nimlib.v2.a.a.a, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final V2NIMLoginClientChange f16849a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d f16850b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<d> f16851c;

    public c(V2NIMLoginClientChange v2NIMLoginClientChange, d dVar, List<d> list) {
        this.f16849a = v2NIMLoginClientChange;
        this.f16850b = dVar;
        this.f16851c = list;
    }

    @Override // com.netease.nimlib.v2.a.a.a
    public V2NIMLoginClientChange a() {
        return this.f16849a;
    }

    @Override // com.netease.nimlib.v2.a.a.a
    public List<V2NIMLoginClient> b() {
        return new ArrayList(this.f16851c);
    }

    @NonNull
    public String toString() {
        return "V2NIMLoginClientChangedEventImpl(clientChanged=" + this.f16849a + ", selfClient=" + this.f16850b + ", otherClients=" + this.f16851c + ")";
    }
}
