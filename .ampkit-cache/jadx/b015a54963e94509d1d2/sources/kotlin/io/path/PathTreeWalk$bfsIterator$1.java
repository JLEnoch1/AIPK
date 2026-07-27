package kotlin.io.path;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import defpackage.j90;
import defpackage.k34;
import defpackage.o40;
import defpackage.oh3;
import defpackage.p83;
import defpackage.s31;
import java.nio.file.FileSystemLoopException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.util.Arrays;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;

/* JADX INFO: loaded from: classes5.dex */
@j90(c = "kotlin.io.path.PathTreeWalk$bfsIterator$1", f = "PathTreeWalk.kt", l = {184, MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_TIME}, m = "invokeSuspend")
final class PathTreeWalk$bfsIterator$1 extends RestrictedSuspendLambda implements s31<oh3<? super Path>, o40<? super k34>, Object> {
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    final /* synthetic */ PathTreeWalk this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PathTreeWalk$bfsIterator$1(PathTreeWalk pathTreeWalk, o40<? super PathTreeWalk$bfsIterator$1> o40Var) {
        super(2, o40Var);
        this.this$0 = pathTreeWalk;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final o40<k34> create(Object obj, o40<?> o40Var) {
        PathTreeWalk$bfsIterator$1 pathTreeWalk$bfsIterator$1 = new PathTreeWalk$bfsIterator$1(this.this$0, o40Var);
        pathTreeWalk$bfsIterator$1.L$0 = obj;
        return pathTreeWalk$bfsIterator$1;
    }

    @Override // defpackage.s31
    public final Object invoke(oh3<? super Path> oh3Var, o40<? super k34> o40Var) {
        return ((PathTreeWalk$bfsIterator$1) create(oh3Var, o40Var)).invokeSuspend(k34.f23233a);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00f4  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x00f2 -> B:11:0x0080). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00f4 -> B:11:0x0080). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws FileSystemLoopException {
        oh3 oh3Var;
        PathTreeWalk$bfsIterator$1 pathTreeWalk$bfsIterator$1;
        kotlin.collections.f fVar;
        b bVar;
        Path pathD;
        PathTreeWalk pathTreeWalk;
        d dVar;
        LinkOption[] linkOptionArr;
        oh3 oh3Var2;
        kotlin.collections.f fVar2;
        b bVar2;
        d dVar2;
        PathTreeWalk pathTreeWalk2;
        Path path;
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i = this.label;
        if (i == 0) {
            p83.b(obj);
            oh3 oh3Var3 = (oh3) this.L$0;
            kotlin.collections.f fVar3 = new kotlin.collections.f();
            b bVar3 = new b(this.this$0.g());
            fVar3.addLast(new d(this.this$0.f23460a, f.d(this.this$0.f23460a, this.this$0.i()), null));
            oh3Var = oh3Var3;
            pathTreeWalk$bfsIterator$1 = this;
            fVar = fVar3;
            bVar = bVar3;
        } else if (i == 1) {
            path = (Path) this.L$5;
            pathTreeWalk2 = (PathTreeWalk) this.L$4;
            dVar2 = (d) this.L$3;
            bVar2 = (b) this.L$2;
            fVar2 = (kotlin.collections.f) this.L$1;
            oh3Var2 = (oh3) this.L$0;
            p83.b(obj);
            pathTreeWalk$bfsIterator$1 = this;
            oh3 oh3Var4 = oh3Var2;
            pathD = path;
            bVar = bVar2;
            dVar = dVar2;
            oh3Var = oh3Var4;
            kotlin.collections.f fVar4 = fVar2;
            pathTreeWalk = pathTreeWalk2;
            fVar = fVar4;
            LinkOption[] linkOptionArrI = pathTreeWalk.i();
            linkOptionArr = (LinkOption[]) Arrays.copyOf(linkOptionArrI, linkOptionArrI.length);
            if (Files.isDirectory(pathD, (LinkOption[]) Arrays.copyOf(linkOptionArr, linkOptionArr.length))) {
                fVar.addAll(bVar.b(dVar));
            }
        } else {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bVar = (b) this.L$2;
            fVar = (kotlin.collections.f) this.L$1;
            oh3Var = (oh3) this.L$0;
            p83.b(obj);
            pathTreeWalk$bfsIterator$1 = this;
        }
        while (!fVar.isEmpty()) {
            dVar = (d) fVar.removeFirst();
            pathTreeWalk = pathTreeWalk$bfsIterator$1.this$0;
            pathD = dVar.d();
            LinkOption[] linkOptionArrI2 = pathTreeWalk.i();
            LinkOption[] linkOptionArr2 = (LinkOption[]) Arrays.copyOf(linkOptionArrI2, linkOptionArrI2.length);
            if (Files.isDirectory(pathD, (LinkOption[]) Arrays.copyOf(linkOptionArr2, linkOptionArr2.length))) {
                if (f.c(dVar)) {
                    throw new FileSystemLoopException(pathD.toString());
                }
                if (pathTreeWalk.h()) {
                    pathTreeWalk$bfsIterator$1.L$0 = oh3Var;
                    pathTreeWalk$bfsIterator$1.L$1 = fVar;
                    pathTreeWalk$bfsIterator$1.L$2 = bVar;
                    pathTreeWalk$bfsIterator$1.L$3 = dVar;
                    pathTreeWalk$bfsIterator$1.L$4 = pathTreeWalk;
                    pathTreeWalk$bfsIterator$1.L$5 = pathD;
                    pathTreeWalk$bfsIterator$1.label = 1;
                    if (oh3Var.a(pathD, pathTreeWalk$bfsIterator$1) == objD) {
                        return objD;
                    }
                    bVar2 = bVar;
                    path = pathD;
                    oh3Var2 = oh3Var;
                    dVar2 = dVar;
                    fVar2 = fVar;
                    pathTreeWalk2 = pathTreeWalk;
                    oh3 oh3Var42 = oh3Var2;
                    pathD = path;
                    bVar = bVar2;
                    dVar = dVar2;
                    oh3Var = oh3Var42;
                    kotlin.collections.f fVar42 = fVar2;
                    pathTreeWalk = pathTreeWalk2;
                    fVar = fVar42;
                }
                LinkOption[] linkOptionArrI3 = pathTreeWalk.i();
                linkOptionArr = (LinkOption[]) Arrays.copyOf(linkOptionArrI3, linkOptionArrI3.length);
                if (Files.isDirectory(pathD, (LinkOption[]) Arrays.copyOf(linkOptionArr, linkOptionArr.length))) {
                }
                while (!fVar.isEmpty()) {
                }
            } else if (Files.exists(pathD, (LinkOption[]) Arrays.copyOf(new LinkOption[]{LinkOption.NOFOLLOW_LINKS}, 1))) {
                pathTreeWalk$bfsIterator$1.L$0 = oh3Var;
                pathTreeWalk$bfsIterator$1.L$1 = fVar;
                pathTreeWalk$bfsIterator$1.L$2 = bVar;
                pathTreeWalk$bfsIterator$1.L$3 = null;
                pathTreeWalk$bfsIterator$1.L$4 = null;
                pathTreeWalk$bfsIterator$1.L$5 = null;
                pathTreeWalk$bfsIterator$1.label = 2;
                if (oh3Var.a(pathD, pathTreeWalk$bfsIterator$1) == objD) {
                    return objD;
                }
            }
        }
        return k34.f23233a;
    }
}
