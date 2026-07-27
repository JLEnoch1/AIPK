package com.google.android.gms.location;

import java.util.Comparator;

/* JADX INFO: loaded from: classes3.dex */
final class i implements Comparator<ActivityTransition> {
    i() {
    }

    @Override // java.util.Comparator
    public final /* synthetic */ int compare(ActivityTransition activityTransition, ActivityTransition activityTransition2) {
        ActivityTransition activityTransition3 = activityTransition;
        ActivityTransition activityTransition4 = activityTransition2;
        int iQ = activityTransition3.q();
        int iQ2 = activityTransition4.q();
        if (iQ != iQ2) {
            return iQ < iQ2 ? -1 : 1;
        }
        int iW = activityTransition3.w();
        int iW2 = activityTransition4.w();
        if (iW == iW2) {
            return 0;
        }
        return iW < iW2 ? -1 : 1;
    }
}
