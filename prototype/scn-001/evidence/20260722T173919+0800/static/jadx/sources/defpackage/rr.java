package defpackage;

import com.icinfo.hxcertcore.optionCertByApi.IEventOperateObserve;
import java.io.Serializable;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class rr implements IEventOperateObserve, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ tr f25999a;

    public /* synthetic */ rr(tr trVar) {
        this.f25999a = trVar;
    }

    @Override // com.icinfo.hxcertcore.optionCertByApi.IEventOperateObserve
    public final void operateResult(Map map) {
        this.f25999a.e(map);
    }
}
