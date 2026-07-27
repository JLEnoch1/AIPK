package defpackage;

import anet.channel.entity.EventType;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.id3.CommentFrame;
import com.google.android.exoplayer2.metadata.id3.InternalFrame;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public final class o41 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Pattern f24724c = Pattern.compile("^ [0-9a-fA-F]{8} ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8})");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f24725a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f24726b = -1;

    private boolean b(String str) {
        Matcher matcher = f24724c.matcher(str);
        if (!matcher.find()) {
            return false;
        }
        try {
            int i = Integer.parseInt((String) p54.j(matcher.group(1)), 16);
            int i2 = Integer.parseInt((String) p54.j(matcher.group(2)), 16);
            if (i <= 0 && i2 <= 0) {
                return false;
            }
            this.f24725a = i;
            this.f24726b = i2;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    public boolean a() {
        return (this.f24725a == -1 || this.f24726b == -1) ? false : true;
    }

    public boolean c(Metadata metadata) {
        for (int i = 0; i < metadata.e(); i++) {
            Metadata.Entry entryD = metadata.d(i);
            if (entryD instanceof CommentFrame) {
                CommentFrame commentFrame = (CommentFrame) entryD;
                if ("iTunSMPB".equals(commentFrame.f9589c) && b(commentFrame.d)) {
                    return true;
                }
            } else if (entryD instanceof InternalFrame) {
                InternalFrame internalFrame = (InternalFrame) entryD;
                if ("com.apple.iTunes".equals(internalFrame.f9593b) && "iTunSMPB".equals(internalFrame.f9594c) && b(internalFrame.d)) {
                    return true;
                }
            } else {
                continue;
            }
        }
        return false;
    }

    public boolean d(int i) {
        int i2 = i >> 12;
        int i3 = i & EventType.ALL;
        if (i2 <= 0 && i3 <= 0) {
            return false;
        }
        this.f24725a = i2;
        this.f24726b = i3;
        return true;
    }
}
