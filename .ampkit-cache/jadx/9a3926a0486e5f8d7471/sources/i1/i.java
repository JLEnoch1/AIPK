package i1;

import c1.t;
import com.google.android.exoplayer2.s0;
import com.google.android.exoplayer2.util.y;
import n1.a;

/* JADX INFO: loaded from: classes.dex */
abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final String[] f11161a = {"Blues", "Classic Rock", "Country", "Dance", "Disco", "Funk", "Grunge", "Hip-Hop", "Jazz", "Metal", "New Age", "Oldies", "Other", "Pop", "R&B", "Rap", "Reggae", "Rock", "Techno", "Industrial", "Alternative", "Ska", "Death Metal", "Pranks", "Soundtrack", "Euro-Techno", "Ambient", "Trip-Hop", "Vocal", "Jazz+Funk", "Fusion", "Trance", "Classical", "Instrumental", "Acid", "House", "Game", "Sound Clip", "Gospel", "Noise", "AlternRock", "Bass", "Soul", "Punk", "Space", "Meditative", "Instrumental Pop", "Instrumental Rock", "Ethnic", "Gothic", "Darkwave", "Techno-Industrial", "Electronic", "Pop-Folk", "Eurodance", "Dream", "Southern Rock", "Comedy", "Cult", "Gangsta", "Top 40", "Christian Rap", "Pop/Funk", "Jungle", "Native American", "Cabaret", "New Wave", "Psychadelic", "Rave", "Showtunes", "Trailer", "Lo-Fi", "Tribal", "Acid Punk", "Acid Jazz", "Polka", "Retro", "Musical", "Rock & Roll", "Hard Rock", "Folk", "Folk-Rock", "National Folk", "Swing", "Fast Fusion", "Bebob", "Latin", "Revival", "Celtic", "Bluegrass", "Avantgarde", "Gothic Rock", "Progressive Rock", "Psychedelic Rock", "Symphonic Rock", "Slow Rock", "Big Band", "Chorus", "Easy Listening", "Acoustic", "Humour", "Speech", "Chanson", "Opera", "Chamber Music", "Sonata", "Symphony", "Booty Bass", "Primus", "Porn Groove", "Satire", "Slow Jam", "Club", "Tango", "Samba", "Folklore", "Ballad", "Power Ballad", "Rhythmic Soul", "Freestyle", "Duet", "Punk Rock", "Drum Solo", "A capella", "Euro-House", "Dance Hall", "Goa", "Drum & Bass", "Club-House", "Hardcore", "Terror", "Indie", "BritPop", "Afro-Punk", "Polsk Punk", "Beat", "Christian Gangsta Rap", "Heavy Metal", "Black Metal", "Crossover", "Contemporary Christian", "Christian Rock", "Merengue", "Salsa", "Thrash Metal", "Anime", "Jpop", "Synthpop", "Abstract", "Art Rock", "Baroque", "Bhangra", "Big beat", "Breakbeat", "Chillout", "Downtempo", "Dub", "EBM", "Eclectic", "Electro", "Electroclash", "Emo", "Experimental", "Garage", "Global", "IDM", "Illbient", "Industro-Goth", "Jam Band", "Krautrock", "Leftfield", "Lounge", "Math Rock", "New Romantic", "Nu-Breakz", "Post-Punk", "Post-Rock", "Psytrance", "Shoegaze", "Space Rock", "Trop Rock", "World Music", "Neoclassical", "Audiobook", "Audio theatre", "Neue Deutsche Welle", "Podcast", "Indie-Rock", "G-Funk", "Dubstep", "Garage Rock", "Psybient"};

    private static s1.e a(int i6, y yVar) {
        int iK = yVar.k();
        if (yVar.k() == 1684108385) {
            yVar.N(8);
            String strV = yVar.v(iK - 16);
            return new s1.e("und", strV, strV);
        }
        String strValueOf = String.valueOf(a.a(i6));
        com.google.android.exoplayer2.util.n.h("MetadataUtil", strValueOf.length() != 0 ? "Failed to parse comment attribute: ".concat(strValueOf) : new String("Failed to parse comment attribute: "));
        return null;
    }

    private static s1.a b(y yVar) {
        String string;
        int iK = yVar.k();
        if (yVar.k() == 1684108385) {
            int iB = a.b(yVar.k());
            String str = iB == 13 ? "image/jpeg" : iB == 14 ? "image/png" : null;
            if (str != null) {
                yVar.N(4);
                int i6 = iK - 16;
                byte[] bArr = new byte[i6];
                yVar.i(bArr, 0, i6);
                return new s1.a(str, null, 3, bArr);
            }
            StringBuilder sb = new StringBuilder(41);
            sb.append("Unrecognized cover art flags: ");
            sb.append(iB);
            string = sb.toString();
        } else {
            string = "Failed to parse cover art attribute";
        }
        com.google.android.exoplayer2.util.n.h("MetadataUtil", string);
        return null;
    }

    public static a.b c(y yVar) {
        int iD = yVar.d() + yVar.k();
        int iK = yVar.k();
        int i6 = (iK >> 24) & 255;
        try {
            if (i6 == 169 || i6 == 253) {
                int i7 = 16777215 & iK;
                if (i7 == 6516084) {
                    return a(iK, yVar);
                }
                if (i7 == 7233901 || i7 == 7631467) {
                    return h(iK, "TIT2", yVar);
                }
                if (i7 == 6516589 || i7 == 7828084) {
                    return h(iK, "TCOM", yVar);
                }
                if (i7 == 6578553) {
                    return h(iK, "TDRC", yVar);
                }
                if (i7 == 4280916) {
                    return h(iK, "TPE1", yVar);
                }
                if (i7 == 7630703) {
                    return h(iK, "TSSE", yVar);
                }
                if (i7 == 6384738) {
                    return h(iK, "TALB", yVar);
                }
                if (i7 == 7108978) {
                    return h(iK, "USLT", yVar);
                }
                if (i7 == 6776174) {
                    return h(iK, "TCON", yVar);
                }
                if (i7 == 6779504) {
                    return h(iK, "TIT1", yVar);
                }
            } else {
                if (iK == 1735291493) {
                    return g(yVar);
                }
                if (iK == 1684632427) {
                    return d(iK, "TPOS", yVar);
                }
                if (iK == 1953655662) {
                    return d(iK, "TRCK", yVar);
                }
                if (iK == 1953329263) {
                    return i(iK, "TBPM", yVar, true, false);
                }
                if (iK == 1668311404) {
                    return i(iK, "TCMP", yVar, true, true);
                }
                if (iK == 1668249202) {
                    return b(yVar);
                }
                if (iK == 1631670868) {
                    return h(iK, "TPE2", yVar);
                }
                if (iK == 1936682605) {
                    return h(iK, "TSOT", yVar);
                }
                if (iK == 1936679276) {
                    return h(iK, "TSO2", yVar);
                }
                if (iK == 1936679282) {
                    return h(iK, "TSOA", yVar);
                }
                if (iK == 1936679265) {
                    return h(iK, "TSOP", yVar);
                }
                if (iK == 1936679791) {
                    return h(iK, "TSOC", yVar);
                }
                if (iK == 1920233063) {
                    return i(iK, "ITUNESADVISORY", yVar, false, false);
                }
                if (iK == 1885823344) {
                    return i(iK, "ITUNESGAPLESS", yVar, false, true);
                }
                if (iK == 1936683886) {
                    return h(iK, "TVSHOWSORT", yVar);
                }
                if (iK == 1953919848) {
                    return h(iK, "TVSHOW", yVar);
                }
                if (iK == 757935405) {
                    return e(yVar, iD);
                }
            }
            String strValueOf = String.valueOf(a.a(iK));
            com.google.android.exoplayer2.util.n.b("MetadataUtil", strValueOf.length() != 0 ? "Skipped unknown metadata entry: ".concat(strValueOf) : new String("Skipped unknown metadata entry: "));
            yVar.M(iD);
            return null;
        } finally {
            yVar.M(iD);
        }
    }

    private static s1.m d(int i6, String str, y yVar) {
        int iK = yVar.k();
        if (yVar.k() == 1684108385 && iK >= 22) {
            yVar.N(10);
            int iG = yVar.G();
            if (iG > 0) {
                StringBuilder sb = new StringBuilder(11);
                sb.append(iG);
                String string = sb.toString();
                int iG2 = yVar.G();
                if (iG2 > 0) {
                    String strValueOf = String.valueOf(string);
                    StringBuilder sb2 = new StringBuilder(strValueOf.length() + 12);
                    sb2.append(strValueOf);
                    sb2.append("/");
                    sb2.append(iG2);
                    string = sb2.toString();
                }
                return new s1.m(str, null, string);
            }
        }
        String strValueOf2 = String.valueOf(a.a(i6));
        com.google.android.exoplayer2.util.n.h("MetadataUtil", strValueOf2.length() != 0 ? "Failed to parse index/count attribute: ".concat(strValueOf2) : new String("Failed to parse index/count attribute: "));
        return null;
    }

    private static s1.i e(y yVar, int i6) {
        String strV = null;
        String strV2 = null;
        int i7 = -1;
        int i8 = -1;
        while (yVar.d() < i6) {
            int iD = yVar.d();
            int iK = yVar.k();
            int iK2 = yVar.k();
            yVar.N(4);
            if (iK2 == 1835360622) {
                strV = yVar.v(iK - 12);
            } else if (iK2 == 1851878757) {
                strV2 = yVar.v(iK - 12);
            } else {
                if (iK2 == 1684108385) {
                    i7 = iD;
                    i8 = iK;
                }
                yVar.N(iK - 12);
            }
        }
        if (strV == null || strV2 == null || i7 == -1) {
            return null;
        }
        yVar.M(i7);
        yVar.N(16);
        return new s1.j(strV, strV2, yVar.v(i8 - 16));
    }

    public static h f(y yVar, int i6, String str) {
        while (true) {
            int iD = yVar.d();
            if (iD >= i6) {
                return null;
            }
            int iK = yVar.k();
            if (yVar.k() == 1684108385) {
                int iK2 = yVar.k();
                int iK3 = yVar.k();
                int i7 = iK - 16;
                byte[] bArr = new byte[i7];
                yVar.i(bArr, 0, i7);
                return new h(str, bArr, iK3, iK2);
            }
            yVar.M(iD + iK);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0011  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static s1.m g(y yVar) {
        String str;
        int iJ = j(yVar);
        if (iJ > 0) {
            String[] strArr = f11161a;
            str = iJ <= strArr.length ? strArr[iJ - 1] : null;
        }
        if (str != null) {
            return new s1.m("TCON", null, str);
        }
        com.google.android.exoplayer2.util.n.h("MetadataUtil", "Failed to parse standard genre code");
        return null;
    }

    private static s1.m h(int i6, String str, y yVar) {
        int iK = yVar.k();
        if (yVar.k() == 1684108385) {
            yVar.N(8);
            return new s1.m(str, null, yVar.v(iK - 16));
        }
        String strValueOf = String.valueOf(a.a(i6));
        com.google.android.exoplayer2.util.n.h("MetadataUtil", strValueOf.length() != 0 ? "Failed to parse text attribute: ".concat(strValueOf) : new String("Failed to parse text attribute: "));
        return null;
    }

    private static s1.i i(int i6, String str, y yVar, boolean z5, boolean z6) {
        int iJ = j(yVar);
        if (z6) {
            iJ = Math.min(1, iJ);
        }
        if (iJ >= 0) {
            return z5 ? new s1.m(str, null, Integer.toString(iJ)) : new s1.e("und", str, Integer.toString(iJ));
        }
        String strValueOf = String.valueOf(a.a(i6));
        com.google.android.exoplayer2.util.n.h("MetadataUtil", strValueOf.length() != 0 ? "Failed to parse uint8 attribute: ".concat(strValueOf) : new String("Failed to parse uint8 attribute: "));
        return null;
    }

    private static int j(y yVar) {
        yVar.N(4);
        if (yVar.k() == 1684108385) {
            yVar.N(8);
            return yVar.A();
        }
        com.google.android.exoplayer2.util.n.h("MetadataUtil", "Failed to parse uint8 attribute value");
        return -1;
    }

    public static void k(int i6, n1.a aVar, n1.a aVar2, t tVar, s0.b bVar) {
        if (i6 == 1) {
            if (tVar.a()) {
                bVar.M(tVar.f3368a).N(tVar.f3369b);
            }
            if (aVar != null) {
                bVar.X(aVar);
                return;
            }
            return;
        }
        if (i6 != 2 || aVar2 == null) {
            return;
        }
        for (int i7 = 0; i7 < aVar2.h(); i7++) {
            a.b bVarG = aVar2.g(i7);
            if (bVarG instanceof h) {
                h hVar = (h) bVarG;
                if ("com.android.capture.fps".equals(hVar.f11157a)) {
                    bVar.X(new n1.a(hVar));
                }
            }
        }
    }
}
