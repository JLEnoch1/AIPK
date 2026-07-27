package io.sentry;

import androidx.core.app.NotificationCompat;
import defpackage.jx;
import defpackage.kl2;
import defpackage.lh3;
import defpackage.mf1;
import defpackage.pl2;
import defpackage.pr1;
import defpackage.xq1;
import java.io.IOException;
import java.util.Locale;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
@ApiStatus.Internal
public enum SentryItemType implements pr1 {
    Session(com.umeng.analytics.pro.f.aC),
    Event(NotificationCompat.CATEGORY_EVENT),
    UserFeedback("user_report"),
    Attachment("attachment"),
    Transaction("transaction"),
    Profile("profile"),
    ClientReport("client_report"),
    ReplayEvent("replay_event"),
    ReplayRecording("replay_recording"),
    ReplayVideo("replay_video"),
    CheckIn("check_in"),
    Statsd("statsd"),
    Feedback("feedback"),
    Unknown("__unknown__");

    private final String itemType;

    public static final class a implements xq1<SentryItemType> {
        @Override // defpackage.xq1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public SentryItemType a(kl2 kl2Var, mf1 mf1Var) throws Exception {
            return SentryItemType.valueOfLabel(kl2Var.nextString().toLowerCase(Locale.ROOT));
        }
    }

    SentryItemType(String str) {
        this.itemType = str;
    }

    public static SentryItemType resolve(Object obj) {
        return obj instanceof g1 ? Event : obj instanceof lh3 ? Transaction : obj instanceof Session ? Session : obj instanceof jx ? ClientReport : Attachment;
    }

    public static SentryItemType valueOfLabel(String str) {
        for (SentryItemType sentryItemType : values()) {
            if (sentryItemType.itemType.equals(str)) {
                return sentryItemType;
            }
        }
        return Unknown;
    }

    public String getItemType() {
        return this.itemType;
    }

    @Override // defpackage.pr1
    public void serialize(pl2 pl2Var, mf1 mf1Var) throws IOException {
        pl2Var.h(this.itemType);
    }
}
