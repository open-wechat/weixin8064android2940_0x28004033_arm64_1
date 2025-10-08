package zk2;

import android.os.Bundle;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import qb2.nc;
import wq4.qx1;

/* loaded from: classes3.dex */
public final class g3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f445531d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m3 f445532e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ qd2.k0 f445533f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g3(m3 m3Var, qd2.k0 k0Var, Continuation continuation) {
        super(2, continuation);
        this.f445532e = m3Var;
        this.f445533f = k0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g3(this.f445532e, this.f445533f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f445531d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            long j16 = this.f445532e.Q;
            this.f445531d = 1;
            if (kotlinx.coroutines.j1.b(j16, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        nc ncVar = nc.f334681a;
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = nc.f334687d;
        if (k0Var != null) {
            aj0.b bVar = aj0.b.H2;
            Bundle bundle = new Bundle();
            qx1 qx1Var = new qx1();
            qx1Var.set(0, 6);
            qd2.k0 k0Var2 = this.f445533f;
            qx1Var.set(2, new com.tencent.mm.protobuf.g(k0Var2.f335598v.toByteArray()));
            qx1Var.set(4, Long.valueOf(k0Var2.f335623d));
            bundle.putByteArray("PARAM_FINDER_LIVE_PROMOTE_DATA", qx1Var.toByteArray());
            k0Var.statusChange(bVar, bundle);
        }
        return oh5.f0.f319900a;
    }
}
