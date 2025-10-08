package y62;

import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.ny2;
import wq4.sx2;

/* loaded from: classes3.dex */
public final class zf extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f432343d;

    /* renamed from: e */
    public final /* synthetic */ ag f432344e;

    /* renamed from: f */
    public final /* synthetic */ FinderObjectDesc f432345f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zf(ag agVar, FinderObjectDesc finderObjectDesc, Continuation continuation) {
        super(2, continuation);
        this.f432344e = agVar;
        this.f432345f = finderObjectDesc;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new zf(this.f432344e, this.f432345f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((zf) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objT2;
        sx2 sx2Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f432343d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            ag agVar = this.f432344e;
            ((zd2.x0) agVar.business(zd2.x0.class)).f444320t = this.f432345f;
            zd2.v0 v0Var = (zd2.v0) agVar.business(zd2.v0.class);
            String string = (String) ((kotlinx.coroutines.flow.g3) agVar.O3().f444370q).getValue();
            if (string == null) {
                ny2 ny2VarQ3 = agVar.Q3();
                string = (ny2VarQ3 == null || (sx2Var = (sx2) ny2VarQ3.getCustom(3)) == null) ? null : sx2Var.getString(0);
                if (string == null) {
                    string = "";
                }
            }
            v0Var.L1 = string;
            qb2.nc ncVar = qb2.nc.f334681a;
            boolean z16 = ((zd2.l1) agVar.business(zd2.l1.class)).f443911p;
            yf yfVar = new yf(agVar);
            this.f432343d = 1;
            tb2.e eVar = qb2.nc.E;
            if (eVar == null || (objT2 = md2.k4.f304092a.t2(eVar, new qb2.yb(eVar, z16, yfVar), this)) != aVar) {
                objT2 = f0Var;
            }
            if (objT2 == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return f0Var;
    }
}
