package defpackage;

import com.icinfo.hxcertcore.optionCertByApi.ICertOperateObserve;
import java.io.Serializable;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class sr implements ICertOperateObserve, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ tr f26294a;

    public /* synthetic */ sr(tr trVar) {
        this.f26294a = trVar;
    }

    @Override // com.icinfo.hxcertcore.optionCertByApi.ICertOperateObserve
    public final void operateResult(Map map) {
        this.f26294a.f(map);
    }
}
