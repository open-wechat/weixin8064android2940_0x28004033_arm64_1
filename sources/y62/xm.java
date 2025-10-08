package y62;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class xm extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f432182d;

    /* renamed from: e */
    public final /* synthetic */ ym f432183e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xm(ym ymVar, Continuation continuation) {
        super(2, continuation);
        this.f432183e = ymVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new xm(this.f432183e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((xm) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        xh0.d0 d0VarK;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f432182d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            ei0.v0 v0Var = qb2.nc.f334685c;
            ni0.s sVar = v0Var instanceof ni0.s ? (ni0.s) v0Var : null;
            xh0.w wVar = sVar != null ? sVar.G1.f356126a : null;
            ym ymVar = this.f432183e;
            ymVar.f432263m = wVar;
            if ((wVar == null || (d0VarK = ((xh0.t) wVar).k()) == null || !d0VarK.f423630z) ? false : true) {
                ymVar.f432265o = 2;
            }
            xh0.w wVar2 = ymVar.f432263m;
            if (wVar2 != null) {
                wm wmVar = new wm(ymVar);
                this.f432182d = 1;
                xh0.t.b((xh0.t) wVar2, wmVar, this);
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return oh5.f0.f319900a;
    }
}
