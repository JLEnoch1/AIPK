package com.google.android.gms.location;

import java.util.Comparator;

/* JADX INFO: loaded from: classes3.dex */
final class j implements Comparator<DetectedActivity> {
    j() {
    }

    @Override // java.util.Comparator
    public final /* synthetic */ int compare(DetectedActivity detectedActivity, DetectedActivity detectedActivity2) {
        DetectedActivity detectedActivity3 = detectedActivity;
        DetectedActivity detectedActivity4 = detectedActivity2;
        int iCompareTo = Integer.valueOf(detectedActivity4.q()).compareTo(Integer.valueOf(detectedActivity3.q()));
        return iCompareTo == 0 ? Integer.valueOf(detectedActivity3.getType()).compareTo(Integer.valueOf(detectedActivity4.getType())) : iCompareTo;
    }
}
