package defpackage;

import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.id3.ApicFrame;
import com.google.android.exoplayer2.metadata.id3.CommentFrame;
import com.google.android.exoplayer2.metadata.id3.Id3Frame;
import com.google.android.exoplayer2.metadata.id3.InternalFrame;
import com.google.android.exoplayer2.metadata.id3.TextInformationFrame;
import com.google.android.exoplayer2.metadata.mp4.MdtaMetadataEntry;
import com.google.android.exoplayer2.v0;
import com.google.common.collect.ImmutableList;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.luck.picture.lib.compress.Checker;

/* JADX INFO: loaded from: classes3.dex */
final class ha2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @VisibleForTesting
    static final String[] f21796a = {"Blues", "Classic Rock", "Country", "Dance", "Disco", "Funk", "Grunge", "Hip-Hop", "Jazz", "Metal", "New Age", "Oldies", "Other", "Pop", "R&B", "Rap", "Reggae", "Rock", "Techno", "Industrial", "Alternative", "Ska", "Death Metal", "Pranks", "Soundtrack", "Euro-Techno", "Ambient", "Trip-Hop", "Vocal", "Jazz+Funk", "Fusion", "Trance", "Classical", "Instrumental", "Acid", "House", "Game", "Sound Clip", "Gospel", "Noise", "AlternRock", "Bass", "Soul", "Punk", "Space", "Meditative", "Instrumental Pop", "Instrumental Rock", "Ethnic", "Gothic", "Darkwave", "Techno-Industrial", "Electronic", "Pop-Folk", "Eurodance", "Dream", "Southern Rock", "Comedy", "Cult", "Gangsta", "Top 40", "Christian Rap", "Pop/Funk", "Jungle", "Native American", "Cabaret", "New Wave", "Psychadelic", "Rave", "Showtunes", "Trailer", "Lo-Fi", "Tribal", "Acid Punk", "Acid Jazz", "Polka", "Retro", "Musical", "Rock & Roll", "Hard Rock", "Folk", "Folk-Rock", "National Folk", "Swing", "Fast Fusion", "Bebob", "Latin", "Revival", "Celtic", "Bluegrass", "Avantgarde", "Gothic Rock", "Progressive Rock", "Psychedelic Rock", "Symphonic Rock", "Slow Rock", "Big Band", "Chorus", "Easy Listening", "Acoustic", "Humour", "Speech", "Chanson", "Opera", "Chamber Music", "Sonata", "Symphony", "Booty Bass", "Primus", "Porn Groove", "Satire", "Slow Jam", "Club", "Tango", "Samba", "Folklore", "Ballad", "Power Ballad", "Rhythmic Soul", "Freestyle", "Duet", "Punk Rock", "Drum Solo", "A capella", "Euro-House", "Dance Hall", "Goa", "Drum & Bass", "Club-House", "Hardcore", "Terror", "Indie", "BritPop", "Afro-Punk", "Polsk Punk", "Beat", "Christian Gangsta Rap", "Heavy Metal", "Black Metal", "Crossover", "Contemporary Christian", "Christian Rock", "Merengue", "Salsa", "Thrash Metal", "Anime", "Jpop", "Synthpop", "Abstract", "Art Rock", "Baroque", "Bhangra", "Big beat", "Breakbeat", "Chillout", "Downtempo", "Dub", "EBM", "Eclectic", "Electro", "Electroclash", "Emo", "Experimental", "Garage", "Global", "IDM", "Illbient", "Industro-Goth", "Jam Band", "Krautrock", "Leftfield", "Lounge", "Math Rock", "New Romantic", "Nu-Breakz", "Post-Punk", "Post-Rock", "Psytrance", "Shoegaze", "Space Rock", "Trop Rock", "World Music", "Neoclassical", "Audiobook", "Audio theatre", "Neue Deutsche Welle", "Podcast", "Indie-Rock", "G-Funk", "Dubstep", "Garage Rock", "Psybient"};

    @Nullable
    private static CommentFrame a(int i, cq2 cq2Var) {
        int iO = cq2Var.o();
        if (cq2Var.o() == 1684108385) {
            cq2Var.T(8);
            String strA = cq2Var.A(iO - 16);
            return new CommentFrame("und", strA, strA);
        }
        yy1.i("MetadataUtil", "Failed to parse comment attribute: " + pg.a(i));
        return null;
    }

    @Nullable
    private static ApicFrame b(cq2 cq2Var) {
        int iO = cq2Var.o();
        if (cq2Var.o() != 1684108385) {
            yy1.i("MetadataUtil", "Failed to parse cover art attribute");
            return null;
        }
        int iB = pg.b(cq2Var.o());
        String str = iB == 13 ? Checker.MIME_TYPE_JPEG : iB == 14 ? "image/png" : null;
        if (str == null) {
            yy1.i("MetadataUtil", "Unrecognized cover art flags: " + iB);
            return null;
        }
        cq2Var.T(4);
        int i = iO - 16;
        byte[] bArr = new byte[i];
        cq2Var.j(bArr, 0, i);
        return new ApicFrame(str, null, 3, bArr);
    }

    @Nullable
    public static Metadata.Entry c(cq2 cq2Var) {
        int iF = cq2Var.f() + cq2Var.o();
        int iO = cq2Var.o();
        int i = (iO >> 24) & 255;
        try {
            if (i == 169 || i == 253) {
                int i2 = 16777215 & iO;
                if (i2 == 6516084) {
                    return a(iO, cq2Var);
                }
                if (i2 == 7233901 || i2 == 7631467) {
                    return h(iO, "TIT2", cq2Var);
                }
                if (i2 == 6516589 || i2 == 7828084) {
                    return h(iO, "TCOM", cq2Var);
                }
                if (i2 == 6578553) {
                    return h(iO, "TDRC", cq2Var);
                }
                if (i2 == 4280916) {
                    return h(iO, "TPE1", cq2Var);
                }
                if (i2 == 7630703) {
                    return h(iO, "TSSE", cq2Var);
                }
                if (i2 == 6384738) {
                    return h(iO, "TALB", cq2Var);
                }
                if (i2 == 7108978) {
                    return h(iO, "USLT", cq2Var);
                }
                if (i2 == 6776174) {
                    return h(iO, "TCON", cq2Var);
                }
                if (i2 == 6779504) {
                    return h(iO, "TIT1", cq2Var);
                }
            } else {
                if (iO == 1735291493) {
                    return g(cq2Var);
                }
                if (iO == 1684632427) {
                    return d(iO, "TPOS", cq2Var);
                }
                if (iO == 1953655662) {
                    return d(iO, "TRCK", cq2Var);
                }
                if (iO == 1953329263) {
                    return i(iO, "TBPM", cq2Var, true, false);
                }
                if (iO == 1668311404) {
                    return i(iO, "TCMP", cq2Var, true, true);
                }
                if (iO == 1668249202) {
                    return b(cq2Var);
                }
                if (iO == 1631670868) {
                    return h(iO, "TPE2", cq2Var);
                }
                if (iO == 1936682605) {
                    return h(iO, "TSOT", cq2Var);
                }
                if (iO == 1936679276) {
                    return h(iO, "TSO2", cq2Var);
                }
                if (iO == 1936679282) {
                    return h(iO, "TSOA", cq2Var);
                }
                if (iO == 1936679265) {
                    return h(iO, "TSOP", cq2Var);
                }
                if (iO == 1936679791) {
                    return h(iO, "TSOC", cq2Var);
                }
                if (iO == 1920233063) {
                    return i(iO, "ITUNESADVISORY", cq2Var, false, false);
                }
                if (iO == 1885823344) {
                    return i(iO, "ITUNESGAPLESS", cq2Var, false, true);
                }
                if (iO == 1936683886) {
                    return h(iO, "TVSHOWSORT", cq2Var);
                }
                if (iO == 1953919848) {
                    return h(iO, "TVSHOW", cq2Var);
                }
                if (iO == 757935405) {
                    return e(cq2Var, iF);
                }
            }
            yy1.b("MetadataUtil", "Skipped unknown metadata entry: " + pg.a(iO));
            cq2Var.S(iF);
            return null;
        } finally {
            cq2Var.S(iF);
        }
    }

    @Nullable
    private static TextInformationFrame d(int i, String str, cq2 cq2Var) {
        int iO = cq2Var.o();
        if (cq2Var.o() == 1684108385 && iO >= 22) {
            cq2Var.T(10);
            int iL = cq2Var.L();
            if (iL > 0) {
                String str2 = "" + iL;
                int iL2 = cq2Var.L();
                if (iL2 > 0) {
                    str2 = str2 + HXBridgeUtil.SPLIT_MARK + iL2;
                }
                return new TextInformationFrame(str, null, ImmutableList.of(str2));
            }
        }
        yy1.i("MetadataUtil", "Failed to parse index/count attribute: " + pg.a(i));
        return null;
    }

    @Nullable
    private static Id3Frame e(cq2 cq2Var, int i) {
        String strA = null;
        String strA2 = null;
        int i2 = -1;
        int i3 = -1;
        while (cq2Var.f() < i) {
            int iF = cq2Var.f();
            int iO = cq2Var.o();
            int iO2 = cq2Var.o();
            cq2Var.T(4);
            if (iO2 == 1835360622) {
                strA = cq2Var.A(iO - 12);
            } else if (iO2 == 1851878757) {
                strA2 = cq2Var.A(iO - 12);
            } else {
                if (iO2 == 1684108385) {
                    i2 = iF;
                    i3 = iO;
                }
                cq2Var.T(iO - 12);
            }
        }
        if (strA == null || strA2 == null || i2 == -1) {
            return null;
        }
        cq2Var.S(i2);
        cq2Var.T(16);
        return new InternalFrame(strA, strA2, cq2Var.A(i3 - 16));
    }

    @Nullable
    public static MdtaMetadataEntry f(cq2 cq2Var, int i, String str) {
        while (true) {
            int iF = cq2Var.f();
            if (iF >= i) {
                return null;
            }
            int iO = cq2Var.o();
            if (cq2Var.o() == 1684108385) {
                int iO2 = cq2Var.o();
                int iO3 = cq2Var.o();
                int i2 = iO - 16;
                byte[] bArr = new byte[i2];
                cq2Var.j(bArr, 0, i2);
                return new MdtaMetadataEntry(str, bArr, iO3, iO2);
            }
            cq2Var.S(iF + iO);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0011  */
    @androidx.annotation.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static com.google.android.exoplayer2.metadata.id3.TextInformationFrame g(defpackage.cq2 r3) {
        /*
            int r3 = j(r3)
            r0 = 0
            if (r3 <= 0) goto L11
            java.lang.String[] r1 = defpackage.ha2.f21796a
            int r2 = r1.length
            if (r3 > r2) goto L11
            int r3 = r3 + (-1)
            r3 = r1[r3]
            goto L12
        L11:
            r3 = r0
        L12:
            if (r3 == 0) goto L20
            com.google.android.exoplayer2.metadata.id3.TextInformationFrame r1 = new com.google.android.exoplayer2.metadata.id3.TextInformationFrame
            java.lang.String r2 = "TCON"
            com.google.common.collect.ImmutableList r3 = com.google.common.collect.ImmutableList.of(r3)
            r1.<init>(r2, r0, r3)
            return r1
        L20:
            java.lang.String r3 = "MetadataUtil"
            java.lang.String r1 = "Failed to parse standard genre code"
            defpackage.yy1.i(r3, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ha2.g(cq2):com.google.android.exoplayer2.metadata.id3.TextInformationFrame");
    }

    @Nullable
    private static TextInformationFrame h(int i, String str, cq2 cq2Var) {
        int iO = cq2Var.o();
        if (cq2Var.o() == 1684108385) {
            cq2Var.T(8);
            return new TextInformationFrame(str, null, ImmutableList.of(cq2Var.A(iO - 16)));
        }
        yy1.i("MetadataUtil", "Failed to parse text attribute: " + pg.a(i));
        return null;
    }

    @Nullable
    private static Id3Frame i(int i, String str, cq2 cq2Var, boolean z, boolean z2) {
        int iJ = j(cq2Var);
        if (z2) {
            iJ = Math.min(1, iJ);
        }
        if (iJ >= 0) {
            return z ? new TextInformationFrame(str, null, ImmutableList.of(Integer.toString(iJ))) : new CommentFrame("und", str, Integer.toString(iJ));
        }
        yy1.i("MetadataUtil", "Failed to parse uint8 attribute: " + pg.a(i));
        return null;
    }

    private static int j(cq2 cq2Var) {
        cq2Var.T(4);
        if (cq2Var.o() == 1684108385) {
            cq2Var.T(8);
            return cq2Var.F();
        }
        yy1.i("MetadataUtil", "Failed to parse uint8 attribute value");
        return -1;
    }

    public static void k(int i, o41 o41Var, v0.b bVar) {
        if (i == 1 && o41Var.a()) {
            bVar.P(o41Var.f24725a).Q(o41Var.f24726b);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void l(int r5, @androidx.annotation.Nullable com.google.android.exoplayer2.metadata.Metadata r6, @androidx.annotation.Nullable com.google.android.exoplayer2.metadata.Metadata r7, com.google.android.exoplayer2.v0.b r8, com.google.android.exoplayer2.metadata.Metadata... r9) {
        /*
            com.google.android.exoplayer2.metadata.Metadata r0 = new com.google.android.exoplayer2.metadata.Metadata
            r1 = 0
            com.google.android.exoplayer2.metadata.Metadata$Entry[] r2 = new com.google.android.exoplayer2.metadata.Metadata.Entry[r1]
            r0.<init>(r2)
            r2 = 1
            if (r5 != r2) goto Le
            if (r6 == 0) goto L3c
            goto L3d
        Le:
            r6 = 2
            if (r5 != r6) goto L3c
            if (r7 == 0) goto L3c
            r5 = 0
        L14:
            int r6 = r7.e()
            if (r5 >= r6) goto L3c
            com.google.android.exoplayer2.metadata.Metadata$Entry r6 = r7.d(r5)
            boolean r3 = r6 instanceof com.google.android.exoplayer2.metadata.mp4.MdtaMetadataEntry
            if (r3 == 0) goto L39
            com.google.android.exoplayer2.metadata.mp4.MdtaMetadataEntry r6 = (com.google.android.exoplayer2.metadata.mp4.MdtaMetadataEntry) r6
            java.lang.String r3 = r6.f9603a
            java.lang.String r4 = "com.android.capture.fps"
            boolean r3 = r4.equals(r3)
            if (r3 == 0) goto L39
            com.google.android.exoplayer2.metadata.Metadata r5 = new com.google.android.exoplayer2.metadata.Metadata
            com.google.android.exoplayer2.metadata.Metadata$Entry[] r7 = new com.google.android.exoplayer2.metadata.Metadata.Entry[r2]
            r7[r1] = r6
            r5.<init>(r7)
            r6 = r5
            goto L3d
        L39:
            int r5 = r5 + 1
            goto L14
        L3c:
            r6 = r0
        L3d:
            int r5 = r9.length
        L3e:
            if (r1 >= r5) goto L49
            r7 = r9[r1]
            com.google.android.exoplayer2.metadata.Metadata r6 = r6.b(r7)
            int r1 = r1 + 1
            goto L3e
        L49:
            int r5 = r6.e()
            if (r5 <= 0) goto L52
            r8.Z(r6)
        L52:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ha2.l(int, com.google.android.exoplayer2.metadata.Metadata, com.google.android.exoplayer2.metadata.Metadata, com.google.android.exoplayer2.v0$b, com.google.android.exoplayer2.metadata.Metadata[]):void");
    }
}
