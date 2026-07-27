package com.google.android.exoplayer2.source.rtsp;

import android.net.Uri;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.source.rtsp.a;
import com.google.android.exoplayer2.source.rtsp.d0;
import com.umeng.analytics.pro.bt;
import com.umeng.analytics.pro.ei;
import defpackage.mf;
import defpackage.p54;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
final class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Pattern f9897a = Pattern.compile("([a-z])=\\s?(.+)");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Pattern f9898b = Pattern.compile("([\\x21\\x23-\\x27\\x2a\\x2b\\x2d\\x2e\\x30-\\x39\\x41-\\x5a\\x5e-\\x7e]+)(?::(.*))?");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Pattern f9899c = Pattern.compile("(\\S+)\\s(\\S+)\\s(\\S+)\\s(\\S+)");

    private static void a(d0.b bVar, a.b bVar2) throws ParserException {
        try {
            bVar.n(bVar2.j());
        } catch (IllegalArgumentException | IllegalStateException e) {
            throw ParserException.createForMalformedManifest(null, e);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x01d2, code lost:
    
        continue;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0104  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static d0 b(String str) throws ParserException {
        byte b2;
        d0.b bVar = new d0.b();
        a.b bVarC = null;
        for (String str2 : v.r(str)) {
            if (!"".equals(str2)) {
                Matcher matcher = f9897a.matcher(str2);
                if (!matcher.matches()) {
                    String strValueOf = String.valueOf(str2);
                    throw ParserException.createForMalformedManifest(strValueOf.length() != 0 ? "Malformed SDP line: ".concat(strValueOf) : new String("Malformed SDP line: "), null);
                }
                String str3 = (String) mf.e(matcher.group(1));
                String str4 = (String) mf.e(matcher.group(2));
                switch (str3.hashCode()) {
                    case 97:
                        b2 = str3.equals(bt.at) ? (byte) 11 : (byte) -1;
                        break;
                    case 98:
                        if (str3.equals("b")) {
                            b2 = 8;
                            break;
                        }
                        break;
                    case 99:
                        if (str3.equals(bt.aD)) {
                            b2 = 7;
                            break;
                        }
                        break;
                    case 101:
                        if (str3.equals("e")) {
                            b2 = 5;
                            break;
                        }
                        break;
                    case 105:
                        if (str3.equals(bt.aA)) {
                            b2 = 3;
                            break;
                        }
                        break;
                    case 107:
                        if (str3.equals("k")) {
                            b2 = 10;
                            break;
                        }
                        break;
                    case 109:
                        if (str3.equals("m")) {
                            b2 = 12;
                            break;
                        }
                        break;
                    case 111:
                        if (str3.equals("o")) {
                            b2 = 1;
                            break;
                        }
                        break;
                    case 112:
                        if (str3.equals("p")) {
                            b2 = 6;
                            break;
                        }
                        break;
                    case 114:
                        if (str3.equals("r")) {
                            b2 = ei.k;
                            break;
                        }
                        break;
                    case 115:
                        if (str3.equals("s")) {
                            b2 = 2;
                            break;
                        }
                        break;
                    case 116:
                        if (str3.equals("t")) {
                            b2 = 9;
                            break;
                        }
                        break;
                    case 117:
                        if (str3.equals(bt.aF)) {
                            b2 = 4;
                            break;
                        }
                        break;
                    case 118:
                        if (str3.equals("v")) {
                            b2 = 0;
                            break;
                        }
                        break;
                    case 122:
                        if (str3.equals("z")) {
                            b2 = ei.l;
                            break;
                        }
                        break;
                }
                switch (b2) {
                    case 0:
                        if (!"0".equals(str4)) {
                            throw ParserException.createForMalformedManifest(String.format("SDP version %s is not supported.", str4), null);
                        }
                        break;
                        break;
                    case 1:
                        bVar.t(str4);
                        break;
                    case 2:
                        bVar.w(str4);
                        break;
                    case 3:
                        if (bVarC == null) {
                            bVar.v(str4);
                        } else {
                            bVarC.n(str4);
                        }
                        break;
                    case 4:
                        bVar.y(Uri.parse(str4));
                        break;
                    case 5:
                        bVar.r(str4);
                        break;
                    case 6:
                        bVar.u(str4);
                        break;
                    case 7:
                        if (bVarC == null) {
                            bVar.q(str4);
                        } else {
                            bVarC.l(str4);
                        }
                        break;
                    case 8:
                        String[] strArrW0 = p54.W0(str4, ":\\s?");
                        mf.a(strArrW0.length == 2);
                        int i = Integer.parseInt(strArrW0[1]);
                        if (bVarC == null) {
                            bVar.p(i * 1000);
                        } else {
                            bVarC.k(i * 1000);
                        }
                        break;
                    case 9:
                        bVar.x(str4);
                        break;
                    case 10:
                        if (bVarC == null) {
                            bVar.s(str4);
                        } else {
                            bVarC.m(str4);
                        }
                        break;
                    case 11:
                        Matcher matcher2 = f9898b.matcher(str4);
                        if (!matcher2.matches()) {
                            String strValueOf2 = String.valueOf(str2);
                            throw ParserException.createForMalformedManifest(strValueOf2.length() != 0 ? "Malformed Attribute line: ".concat(strValueOf2) : new String("Malformed Attribute line: "), null);
                        }
                        String str5 = (String) mf.e(matcher2.group(1));
                        String strE = com.google.common.base.j.e(matcher2.group(2));
                        if (bVarC == null) {
                            bVar.m(str5, strE);
                        } else {
                            bVarC.i(str5, strE);
                        }
                        break;
                        break;
                    case 12:
                        if (bVarC != null) {
                            a(bVar, bVarC);
                        }
                        bVarC = c(str4);
                        break;
                }
            }
        }
        if (bVarC != null) {
            a(bVar, bVarC);
        }
        try {
            return bVar.o();
        } catch (IllegalArgumentException | IllegalStateException e) {
            throw ParserException.createForMalformedManifest(null, e);
        }
    }

    private static a.b c(String str) throws ParserException {
        Matcher matcher = f9899c.matcher(str);
        if (!matcher.matches()) {
            String strValueOf = String.valueOf(str);
            throw ParserException.createForMalformedManifest(strValueOf.length() != 0 ? "Malformed SDP media description line: ".concat(strValueOf) : new String("Malformed SDP media description line: "), null);
        }
        try {
            return new a.b((String) mf.e(matcher.group(1)), Integer.parseInt((String) mf.e(matcher.group(2))), (String) mf.e(matcher.group(3)), Integer.parseInt((String) mf.e(matcher.group(4))));
        } catch (NumberFormatException e) {
            String strValueOf2 = String.valueOf(str);
            throw ParserException.createForMalformedManifest(strValueOf2.length() != 0 ? "Malformed SDP media description line: ".concat(strValueOf2) : new String("Malformed SDP media description line: "), e);
        }
    }
}
