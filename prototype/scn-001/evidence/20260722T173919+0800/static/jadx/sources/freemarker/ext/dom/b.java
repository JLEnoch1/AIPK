package freemarker.ext.dom;

import defpackage.nu3;
import org.w3c.dom.CharacterData;
import org.w3c.dom.Comment;

/* JADX INFO: loaded from: classes5.dex */
class b extends h implements nu3 {
    public b(CharacterData characterData) {
        super(characterData);
    }

    @Override // defpackage.nu3
    public String getAsString() {
        return ((CharacterData) this.f21287a).getData();
    }

    @Override // defpackage.hu3
    public String getNodeName() {
        return this.f21287a instanceof Comment ? "@comment" : "@text";
    }

    @Override // defpackage.ut3
    public boolean isEmpty() {
        return true;
    }
}
