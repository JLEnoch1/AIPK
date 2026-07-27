package com.netease.nimlib.biz.f;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.netease.nimlib.sdk.InvocationFuture;
import com.netease.nimlib.sdk.generic.CustomizedAPIService;
import com.netease.nimlib.sdk.generic.param.GenericTypeAPICallParam;
import com.netease.nimlib.sdk.generic.result.GenericTypeAPICallResult;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes4.dex */
public class b extends com.netease.nimlib.i.k implements CustomizedAPIService {
    @Override // com.netease.nimlib.sdk.generic.CustomizedAPIService
    public InvocationFuture<GenericTypeAPICallResult> invokeAPI(GenericTypeAPICallParam genericTypeAPICallParam) {
        if (genericTypeAPICallParam == null || !genericTypeAPICallParam.isValid()) {
            b().a(414).o();
            return null;
        }
        if ("remoteCall_BatchAckSessions".equals(genericTypeAPICallParam.getName())) {
            return a(genericTypeAPICallParam);
        }
        b().a(2).o();
        return null;
    }

    protected com.netease.nimlib.biz.d.a a(com.netease.nimlib.biz.e.a aVar) {
        return com.netease.nimlib.biz.i.a().c(aVar);
    }

    protected void a(@NonNull com.netease.nimlib.biz.e.a aVar, @Nullable Serializable serializable) {
        a(aVar, serializable, aVar.r());
    }

    protected void a(@NonNull com.netease.nimlib.biz.e.a aVar, @Nullable Serializable serializable, int i) {
        com.netease.nimlib.biz.d.a aVarA = a(aVar);
        if (aVarA == null || aVarA.j() == null || !(aVarA.j() instanceof com.netease.nimlib.i.l)) {
            return;
        }
        ((com.netease.nimlib.i.l) aVarA.j()).a(i).a(serializable).o();
    }

    private InvocationFuture<GenericTypeAPICallResult> a(GenericTypeAPICallParam genericTypeAPICallParam) {
        JSONArray jSONArray;
        String param = genericTypeAPICallParam.getParam();
        try {
            jSONArray = new JSONArray(param);
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("CustomizedAPIService", "param error,json = " + param, th);
            b().a(414).o();
        }
        if (jSONArray.length() == 0) {
            b().a(414).o();
            return null;
        }
        ArrayList arrayList = new ArrayList(jSONArray.length());
        for (int i = 0; i < jSONArray.length(); i++) {
            com.netease.nimlib.g.a.a aVarA = com.netease.nimlib.g.a.a.a(jSONArray.getJSONObject(i));
            if (aVarA == null) {
                b().a(414).o();
                return null;
            }
            arrayList.add(aVarA);
        }
        com.netease.nimlib.biz.d.c.a aVar = new com.netease.nimlib.biz.d.c.a(genericTypeAPICallParam.getSn(), genericTypeAPICallParam.getData(), arrayList);
        aVar.a(b());
        com.netease.nimlib.biz.i.a().a(new com.netease.nimlib.biz.g.c(aVar) { // from class: com.netease.nimlib.biz.f.b.1
            @Override // com.netease.nimlib.biz.g.c, com.netease.nimlib.biz.g.d
            public void a(com.netease.nimlib.biz.e.a aVar2) {
                super.a(aVar2);
                if (!aVar2.n()) {
                    b.this.a(aVar2, (Serializable) null);
                } else {
                    b.this.a((com.netease.nimlib.biz.d.c.a) b(), (com.netease.nimlib.biz.e.c.a) aVar2);
                }
            }
        });
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.netease.nimlib.biz.d.c.a aVar, com.netease.nimlib.biz.e.c.a aVar2) {
        List<com.netease.nimlib.g.a.a> listA = aVar2.a();
        JSONArray jSONArray = new JSONArray();
        if (com.netease.nimlib.o.f.d((Collection) listA)) {
            Iterator<com.netease.nimlib.g.a.a> it = listA.iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next().b());
            }
        }
        a(aVar2, new GenericTypeAPICallResult(aVar.d(), aVar.e(), "remoteCall_BatchAckSessions", jSONArray.toString()));
    }
}
