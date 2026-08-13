package com.google.android.gms.internal.mlkit_vision_barcode;

import defpackage.et5;
import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
abstract class zzbr extends p implements Serializable {
    private final transient Map zza;
    private transient int zzb;

    protected zzbr(Map map) {
        et5.c(map.isEmpty());
        this.zza = map;
    }

    /* JADX WARN: Failed to check method usage
    java.lang.NullPointerException: Cannot invoke "jadx.core.dex.nodes.MethodNode.getTopParentClass()" because "m" is null
    	at jadx.core.codegen.ClassGen.lambda$skipMethod$0(ClassGen.java:366)
    	at java.base/java.util.stream.ReferencePipeline$2$1.accept(ReferencePipeline.java:196)
    	at java.base/java.util.ArrayList$ArrayListSpliterator.forEachRemaining(ArrayList.java:1716)
    	at java.base/java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:570)
    	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:560)
    	at java.base/java.util.stream.ReduceOps$ReduceOp.evaluateSequential(ReduceOps.java:921)
    	at java.base/java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:265)
    	at java.base/java.util.stream.ReferencePipeline.collect(ReferencePipeline.java:723)
    	at jadx.core.codegen.ClassGen.skipMethod(ClassGen.java:367)
    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:329)
    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:303)
    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:186)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
    	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
    	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
    	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(ReferencePipeline.java:284)
    	at java.base/java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:571)
    	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:560)
    	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:153)
    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:176)
    	at java.base/java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:265)
    	at java.base/java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:632)
    	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:299)
    	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:288)
    	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:272)
    	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:159)
    	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:103)
    	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
    	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
    	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
    	at jadx.core.ProcessClass.process(ProcessClass.java:88)
    	at jadx.core.ProcessClass.generateCode(ProcessClass.java:126)
    	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:405)
    	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:393)
    	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:343)
     */
    static /* bridge */ /* synthetic */ int zzg(zzbr zzbrVar) {
        return zzbrVar.zzb;
    }

    static /* bridge */ /* synthetic */ void zzr(zzbr zzbrVar, Object obj) {
        Object objRemove;
        try {
            objRemove = zzbrVar.zza.remove(obj);
        } catch (ClassCastException | NullPointerException unused) {
            objRemove = null;
        }
        Collection collection = (Collection) objRemove;
        if (collection != null) {
            int size = collection.size();
            collection.clear();
            zzbrVar.zzb -= size;
        }
    }

    abstract Collection zza();

    Collection zzb() {
        throw null;
    }

    Collection zzc(Collection collection) {
        throw null;
    }

    Collection zzd(Object obj, Collection collection) {
        throw null;
    }

    @Override // defpackage.ny5
    public final int zzh() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.p
    final Collection zzi() {
        return new o(this);
    }

    public final Collection zzj(Object obj) {
        Collection collectionZza = (Collection) this.zza.get(obj);
        if (collectionZza == null) {
            collectionZza = zza();
        }
        return zzd(obj, collectionZza);
    }

    public final Collection zzk(@CheckForNull Object obj) {
        Collection collection = (Collection) this.zza.remove(obj);
        if (collection == null) {
            return zzb();
        }
        Collection collectionZza = zza();
        collectionZza.addAll(collection);
        this.zzb -= collection.size();
        collection.clear();
        return zzc(collectionZza);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.p
    final Iterator zzl() {
        return new b(this);
    }

    final List zzm(Object obj, List list, @CheckForNull k kVar) {
        return list instanceof RandomAccess ? new i(this, obj, list, kVar) : new m(this, obj, list, kVar);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.p
    final Map zzo() {
        return new e(this, this.zza);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.p
    final Set zzp() {
        return new h(this, this.zza);
    }

    @Override // defpackage.ny5
    public final void zzs() {
        Iterator it = this.zza.values().iterator();
        while (it.hasNext()) {
            ((Collection) it.next()).clear();
        }
        this.zza.clear();
        this.zzb = 0;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.p, defpackage.ny5
    public final boolean zzt(Object obj, Object obj2) {
        Collection collection = (Collection) this.zza.get(obj);
        if (collection != null) {
            if (!collection.add(obj2)) {
                return false;
            }
            this.zzb++;
            return true;
        }
        Collection collectionZza = zza();
        if (!collectionZza.add(obj2)) {
            throw new AssertionError("New Collection violated the Collection spec");
        }
        this.zzb++;
        this.zza.put(obj, collectionZza);
        return true;
    }
}
