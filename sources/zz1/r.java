package zz1;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import wq4.b20;
import wq4.fm0;
import yy0.j1;

/* loaded from: classes4.dex */
public final class r extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LinkedList f448395d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a0 f448396e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(LinkedList linkedList, a0 a0Var, Continuation continuation) {
        super(2, continuation);
        this.f448395d = linkedList;
        this.f448396e = a0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new r(this.f448395d, this.f448396e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        r rVar = (r) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        rVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        byte[] bArrD;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        while (true) {
            LinkedList linkedList = this.f448395d;
            if (linkedList.isEmpty()) {
                return f0.f319900a;
            }
            b20 b20Var = (b20) linkedList.getFirst();
            linkedList.removeFirst();
            if (b20Var.f395256d == 229 && (bArrD = j1.d(b20Var.f395257e)) != null) {
                m2.j("MicroMsg.FavSyncService", "[handleCmdListToDBForTags] cmd id = " + b20Var.f395256d + ", buffer size = " + bArrD.length, null);
                com.tencent.mm.protobuf.f from = new fm0().parseFrom(bArrD);
                kotlin.jvm.internal.o.e(from, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FavTag");
                a0.I3(this.f448396e, (fm0) from);
            }
        }
    }
}
