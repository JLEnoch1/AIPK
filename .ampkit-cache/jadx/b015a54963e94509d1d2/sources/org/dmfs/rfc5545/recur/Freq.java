package org.dmfs.rfc5545.recur;

import defpackage.sl1;

/* JADX INFO: loaded from: classes4.dex */
public enum Freq {
    YEARLY { // from class: org.dmfs.rfc5545.recur.Freq.1
        @Override // org.dmfs.rfc5545.recur.Freq
        long next(org.dmfs.rfc5545.calendarmetrics.a aVar, long j, int i) {
            return sl1.m(j, sl1.p(j) + i);
        }

        @Override // org.dmfs.rfc5545.recur.Freq
        long next(org.dmfs.rfc5545.calendarmetrics.a aVar, long j, int i, long j2) {
            int iP = sl1.p(j2);
            int iP2 = sl1.p(j);
            return iP <= iP2 ? j : sl1.m(j, iP2 + (((((iP - iP2) - 1) / i) + 1) * i));
        }
    },
    MONTHLY { // from class: org.dmfs.rfc5545.recur.Freq.2
        @Override // org.dmfs.rfc5545.recur.Freq
        long next(org.dmfs.rfc5545.calendarmetrics.a aVar, long j, int i) {
            return i == 1 ? aVar.l(j) : aVar.m(j, i);
        }
    },
    WEEKLY { // from class: org.dmfs.rfc5545.recur.Freq.3
        @Override // org.dmfs.rfc5545.recur.Freq
        long next(org.dmfs.rfc5545.calendarmetrics.a aVar, long j, int i) {
            return aVar.k(j, i * 7);
        }
    },
    DAILY { // from class: org.dmfs.rfc5545.recur.Freq.4
        @Override // org.dmfs.rfc5545.recur.Freq
        long next(org.dmfs.rfc5545.calendarmetrics.a aVar, long j, int i) {
            return i == 1 ? aVar.j(j) : aVar.k(j, i);
        }
    },
    HOURLY { // from class: org.dmfs.rfc5545.recur.Freq.5
        @Override // org.dmfs.rfc5545.recur.Freq
        long next(org.dmfs.rfc5545.calendarmetrics.a aVar, long j, int i) {
            int iB = sl1.b(j) + i;
            if (iB > 23) {
                j = Freq.DAILY.next(aVar, j, iB / 24);
                iB %= 24;
            }
            return sl1.h(j, iB);
        }
    },
    MINUTELY { // from class: org.dmfs.rfc5545.recur.Freq.6
        @Override // org.dmfs.rfc5545.recur.Freq
        long next(org.dmfs.rfc5545.calendarmetrics.a aVar, long j, int i) {
            int iD = sl1.d(j) + i;
            if (iD > 59) {
                j = Freq.HOURLY.next(aVar, j, iD / 60);
                iD %= 60;
            }
            return sl1.i(j, iD);
        }
    },
    SECONDLY { // from class: org.dmfs.rfc5545.recur.Freq.7
        @Override // org.dmfs.rfc5545.recur.Freq
        long next(org.dmfs.rfc5545.calendarmetrics.a aVar, long j, int i) {
            int iF = sl1.f(j) + i;
            if (iF > 59) {
                j = Freq.MINUTELY.next(aVar, j, iF / 60);
                iF %= 60;
            }
            return sl1.l(j, iF);
        }
    };

    abstract long next(org.dmfs.rfc5545.calendarmetrics.a aVar, long j, int i);

    long next(org.dmfs.rfc5545.calendarmetrics.a aVar, long j, int i, long j2) {
        long j3 = j;
        while (j < j2) {
            long j4 = j;
            j = next(aVar, j, i);
            j3 = j4;
        }
        return j3;
    }
}
