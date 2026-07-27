package defpackage;

import defpackage.xt1;
import io.sentry.DataCategory;
import io.sentry.clientreport.DiscardReason;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
@ApiStatus.Internal
final class sg implements ze1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final xt1<Map<kx, AtomicLong>> f26185a = new xt1<>(new xt1.a() { // from class: rg
        @Override // xt1.a
        public final Object a() {
            return sg.d();
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Map d() {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        for (DiscardReason discardReason : DiscardReason.values()) {
            for (DataCategory dataCategory : DataCategory.values()) {
                concurrentHashMap.put(new kx(discardReason.getReason(), dataCategory.getCategory()), new AtomicLong(0L));
            }
        }
        return Collections.unmodifiableMap(concurrentHashMap);
    }

    @Override // defpackage.ze1
    public void a(kx kxVar, Long l) {
        AtomicLong atomicLong = this.f26185a.a().get(kxVar);
        if (atomicLong != null) {
            atomicLong.addAndGet(l.longValue());
        }
    }

    @Override // defpackage.ze1
    public List<li0> b() {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<kx, AtomicLong> entry : this.f26185a.a().entrySet()) {
            Long lValueOf = Long.valueOf(entry.getValue().getAndSet(0L));
            if (lValueOf.longValue() > 0) {
                arrayList.add(new li0(entry.getKey().b(), entry.getKey().a(), lValueOf));
            }
        }
        return arrayList;
    }
}
