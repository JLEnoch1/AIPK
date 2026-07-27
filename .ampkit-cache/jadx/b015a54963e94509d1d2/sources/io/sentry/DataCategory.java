package io.sentry;

import com.taobao.accs.common.Constants;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
@ApiStatus.Internal
public enum DataCategory {
    All("__all__"),
    Default("default"),
    Error("error"),
    Session(com.umeng.analytics.pro.f.aC),
    Attachment("attachment"),
    Monitor(Constants.KEY_MONIROT),
    Profile("profile"),
    MetricBucket("metric_bucket"),
    Transaction("transaction"),
    Replay("replay"),
    Span("span"),
    Security("security"),
    UserReport("user_report"),
    Unknown("unknown");

    private final String category;

    DataCategory(String str) {
        this.category = str;
    }

    public String getCategory() {
        return this.category;
    }
}
