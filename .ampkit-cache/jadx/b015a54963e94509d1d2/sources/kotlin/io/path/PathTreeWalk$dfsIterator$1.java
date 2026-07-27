package kotlin.io.path;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import defpackage.j90;
import defpackage.k34;
import defpackage.o40;
import defpackage.oh3;
import defpackage.p83;
import defpackage.pn1;
import defpackage.s31;
import java.nio.file.FileSystemLoopException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;

/* JADX INFO: loaded from: classes5.dex */
@j90(c = "kotlin.io.path.PathTreeWalk$dfsIterator$1", f = "PathTreeWalk.kt", l = {184, MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_TIME, 199, 205}, m = "invokeSuspend")
final class PathTreeWalk$dfsIterator$1 extends RestrictedSuspendLambda implements s31<oh3<? super Path>, o40<? super k34>, Object> {
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    final /* synthetic */ PathTreeWalk this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PathTreeWalk$dfsIterator$1(PathTreeWalk pathTreeWalk, o40<? super PathTreeWalk$dfsIterator$1> o40Var) {
        super(2, o40Var);
        this.this$0 = pathTreeWalk;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final o40<k34> create(Object obj, o40<?> o40Var) {
        PathTreeWalk$dfsIterator$1 pathTreeWalk$dfsIterator$1 = new PathTreeWalk$dfsIterator$1(this.this$0, o40Var);
        pathTreeWalk$dfsIterator$1.L$0 = obj;
        return pathTreeWalk$dfsIterator$1;
    }

    @Override // defpackage.s31
    public final Object invoke(oh3<? super Path> oh3Var, o40<? super k34> o40Var) {
        return ((PathTreeWalk$dfsIterator$1) create(oh3Var, o40Var)).invokeSuspend(k34.f23233a);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01d1  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:52:0x01cf -> B:36:0x0142). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:53:0x01d1 -> B:36:0x0142). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws FileSystemLoopException {
        oh3 oh3Var;
        kotlin.collections.f fVar;
        b bVar;
        d dVar;
        PathTreeWalk pathTreeWalk;
        Path pathD;
        PathTreeWalk pathTreeWalk2;
        oh3 oh3Var2;
        d dVar2;
        kotlin.collections.f fVar2;
        Path path;
        kotlin.collections.f fVar3;
        b bVar2;
        LinkOption[] linkOptionArr;
        PathTreeWalk$dfsIterator$1 pathTreeWalk$dfsIterator$1;
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i = this.label;
        if (i == 0) {
            p83.b(obj);
            oh3Var = (oh3) this.L$0;
            fVar = new kotlin.collections.f();
            bVar = new b(this.this$0.g());
            dVar = new d(this.this$0.f23460a, f.d(this.this$0.f23460a, this.this$0.i()), null);
            pathTreeWalk = this.this$0;
            pathD = dVar.d();
            LinkOption[] linkOptionArrI = pathTreeWalk.i();
            LinkOption[] linkOptionArr2 = (LinkOption[]) Arrays.copyOf(linkOptionArrI, linkOptionArrI.length);
            if (!Files.isDirectory(pathD, (LinkOption[]) Arrays.copyOf(linkOptionArr2, linkOptionArr2.length))) {
                if (Files.exists(pathD, (LinkOption[]) Arrays.copyOf(new LinkOption[]{LinkOption.NOFOLLOW_LINKS}, 1))) {
                    this.L$0 = oh3Var;
                    this.L$1 = fVar;
                    this.L$2 = bVar;
                    this.label = 2;
                    if (oh3Var.a(pathD, this) == objD) {
                        return objD;
                    }
                }
                fVar3 = fVar;
                bVar2 = bVar;
                pathTreeWalk$dfsIterator$1 = this;
                while (!fVar3.isEmpty()) {
                }
                return k34.f23233a;
            }
            if (f.c(dVar)) {
                throw new FileSystemLoopException(pathD.toString());
            }
            if (pathTreeWalk.h()) {
                this.L$0 = oh3Var;
                this.L$1 = fVar;
                this.L$2 = bVar;
                this.L$3 = dVar;
                this.L$4 = pathTreeWalk;
                this.L$5 = pathD;
                this.label = 1;
                if (oh3Var.a(pathD, this) == objD) {
                    return objD;
                }
                pathTreeWalk2 = pathTreeWalk;
                oh3Var2 = oh3Var;
                dVar2 = dVar;
                fVar2 = fVar;
                path = pathD;
            }
            LinkOption[] linkOptionArrI2 = pathTreeWalk.i();
            linkOptionArr = (LinkOption[]) Arrays.copyOf(linkOptionArrI2, linkOptionArrI2.length);
            if (Files.isDirectory(pathD, (LinkOption[]) Arrays.copyOf(linkOptionArr, linkOptionArr.length))) {
                dVar.e(bVar.b(dVar).iterator());
                fVar.addLast(dVar);
            }
            fVar3 = fVar;
            bVar2 = bVar;
            pathTreeWalk$dfsIterator$1 = this;
            while (!fVar3.isEmpty()) {
            }
            return k34.f23233a;
        }
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    Path path2 = (Path) this.L$5;
                    PathTreeWalk pathTreeWalk3 = (PathTreeWalk) this.L$4;
                    d dVar3 = (d) this.L$3;
                    b bVar3 = (b) this.L$2;
                    kotlin.collections.f fVar4 = (kotlin.collections.f) this.L$1;
                    oh3 oh3Var3 = (oh3) this.L$0;
                    p83.b(obj);
                    oh3 oh3Var4 = oh3Var3;
                    kotlin.collections.f fVar5 = fVar4;
                    b bVar4 = bVar3;
                    pathTreeWalk$dfsIterator$1 = this;
                    oh3 oh3Var5 = oh3Var4;
                    Path pathD2 = path2;
                    bVar2 = bVar4;
                    d next = dVar3;
                    oh3Var = oh3Var5;
                    kotlin.collections.f fVar6 = fVar5;
                    PathTreeWalk pathTreeWalk4 = pathTreeWalk3;
                    fVar3 = fVar6;
                    LinkOption[] linkOptionArrI3 = pathTreeWalk4.i();
                    LinkOption[] linkOptionArr3 = (LinkOption[]) Arrays.copyOf(linkOptionArrI3, linkOptionArrI3.length);
                    if (Files.isDirectory(pathD2, (LinkOption[]) Arrays.copyOf(linkOptionArr3, linkOptionArr3.length))) {
                        next.e(bVar2.b(next).iterator());
                        fVar3.addLast(next);
                    }
                    while (!fVar3.isEmpty()) {
                        Iterator<d> itA = ((d) fVar3.last()).a();
                        pn1.c(itA);
                        if (itA.hasNext()) {
                            next = itA.next();
                            pathTreeWalk4 = pathTreeWalk$dfsIterator$1.this$0;
                            pathD2 = next.d();
                            LinkOption[] linkOptionArrI4 = pathTreeWalk4.i();
                            LinkOption[] linkOptionArr4 = (LinkOption[]) Arrays.copyOf(linkOptionArrI4, linkOptionArrI4.length);
                            if (Files.isDirectory(pathD2, (LinkOption[]) Arrays.copyOf(linkOptionArr4, linkOptionArr4.length))) {
                                if (f.c(next)) {
                                    throw new FileSystemLoopException(pathD2.toString());
                                }
                                if (pathTreeWalk4.h()) {
                                    pathTreeWalk$dfsIterator$1.L$0 = oh3Var;
                                    pathTreeWalk$dfsIterator$1.L$1 = fVar3;
                                    pathTreeWalk$dfsIterator$1.L$2 = bVar2;
                                    pathTreeWalk$dfsIterator$1.L$3 = next;
                                    pathTreeWalk$dfsIterator$1.L$4 = pathTreeWalk4;
                                    pathTreeWalk$dfsIterator$1.L$5 = pathD2;
                                    pathTreeWalk$dfsIterator$1.label = 3;
                                    if (oh3Var.a(pathD2, pathTreeWalk$dfsIterator$1) == objD) {
                                        return objD;
                                    }
                                    bVar4 = bVar2;
                                    path2 = pathD2;
                                    oh3Var4 = oh3Var;
                                    dVar3 = next;
                                    fVar5 = fVar3;
                                    pathTreeWalk3 = pathTreeWalk4;
                                    oh3 oh3Var52 = oh3Var4;
                                    Path pathD22 = path2;
                                    bVar2 = bVar4;
                                    d next2 = dVar3;
                                    oh3Var = oh3Var52;
                                    kotlin.collections.f fVar62 = fVar5;
                                    PathTreeWalk pathTreeWalk42 = pathTreeWalk3;
                                    fVar3 = fVar62;
                                }
                                LinkOption[] linkOptionArrI32 = pathTreeWalk42.i();
                                LinkOption[] linkOptionArr32 = (LinkOption[]) Arrays.copyOf(linkOptionArrI32, linkOptionArrI32.length);
                                if (Files.isDirectory(pathD22, (LinkOption[]) Arrays.copyOf(linkOptionArr32, linkOptionArr32.length))) {
                                }
                                while (!fVar3.isEmpty()) {
                                }
                            } else if (Files.exists(pathD22, (LinkOption[]) Arrays.copyOf(new LinkOption[]{LinkOption.NOFOLLOW_LINKS}, 1))) {
                                pathTreeWalk$dfsIterator$1.L$0 = oh3Var;
                                pathTreeWalk$dfsIterator$1.L$1 = fVar3;
                                pathTreeWalk$dfsIterator$1.L$2 = bVar2;
                                pathTreeWalk$dfsIterator$1.L$3 = null;
                                pathTreeWalk$dfsIterator$1.L$4 = null;
                                pathTreeWalk$dfsIterator$1.L$5 = null;
                                pathTreeWalk$dfsIterator$1.label = 4;
                                if (oh3Var.a(pathD22, pathTreeWalk$dfsIterator$1) == objD) {
                                    return objD;
                                }
                            } else {
                                continue;
                            }
                        } else {
                            fVar3.removeLast();
                        }
                    }
                    return k34.f23233a;
                }
                if (i != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
            bVar2 = (b) this.L$2;
            fVar3 = (kotlin.collections.f) this.L$1;
            oh3Var = (oh3) this.L$0;
            p83.b(obj);
            pathTreeWalk$dfsIterator$1 = this;
            while (!fVar3.isEmpty()) {
            }
            return k34.f23233a;
        }
        path = (Path) this.L$5;
        pathTreeWalk2 = (PathTreeWalk) this.L$4;
        dVar2 = (d) this.L$3;
        bVar = (b) this.L$2;
        fVar2 = (kotlin.collections.f) this.L$1;
        oh3Var2 = (oh3) this.L$0;
        p83.b(obj);
        pathD = path;
        fVar = fVar2;
        dVar = dVar2;
        oh3Var = oh3Var2;
        pathTreeWalk = pathTreeWalk2;
        LinkOption[] linkOptionArrI22 = pathTreeWalk.i();
        linkOptionArr = (LinkOption[]) Arrays.copyOf(linkOptionArrI22, linkOptionArrI22.length);
        if (Files.isDirectory(pathD, (LinkOption[]) Arrays.copyOf(linkOptionArr, linkOptionArr.length))) {
        }
        fVar3 = fVar;
        bVar2 = bVar;
        pathTreeWalk$dfsIterator$1 = this;
        while (!fVar3.isEmpty()) {
        }
        return k34.f23233a;
    }
}
