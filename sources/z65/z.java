package z65;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.h2;
import kotlinx.coroutines.flow.l2;
import kotlinx.coroutines.flow.q2;
import kotlinx.coroutines.j1;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import yo.r0;

/* loaded from: classes4.dex */
public final class z extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f442234d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n0 f442235e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(n0 n0Var, Continuation continuation) {
        super(2, continuation);
        this.f442235e = n0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new z(this.f442235e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((z) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        kotlinx.coroutines.flow.j jVarM;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f442234d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            m2.j("MicroMsg.ImageQueryViewModel", "applyNormalReq: " + Thread.currentThread().getName(), null);
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return oh5.f0.f319900a;
            }
            ResultKt.throwOnFailure(obj);
        }
        do {
            yo.n nVar = yo.o.f438025c;
            if ((nVar != null ? nVar.f438009a : null) != yo.b.f437938d) {
                m2.j("MicroMsg.ImageQueryViewModel", "applyNormalReq >> data is ready", null);
                yo.n nVar2 = yo.o.f438025c;
                if (nVar2 != null) {
                    nVar2.f438010b = p0.f442208d;
                    m2.j("MicroMsg.ImageDataManager", "applyQueryNormalReq >> dataType: " + nVar2.f438009a + ", currentIdentifyType: " + r0.f438056n, null);
                    yo.b bVar = nVar2.f438009a;
                    yo.b bVar2 = yo.b.f437939e;
                    fs4.j jVar = fs4.j.f233218a;
                    if (bVar == bVar2 || r0.f438056n == yo.c.f437948g) {
                        fs4.l.f233250k = nVar2.f438009a == bVar2 ? 3 : 1;
                        jVar.b(true);
                        jVar.a(true);
                        jVarM = kotlinx.coroutines.flow.l.m(new l2(new yo.f(null)), p1.f293216c);
                    } else {
                        fs4.l.f233250k = 2;
                        jVar.b(false);
                        jVar.a(false);
                        nVar2.f438011c = 0;
                        nVar2.f438012d = -2;
                        h2 h2VarB = q2.b(0, 0, null, 7, null);
                        nVar2.f438017i = h2VarB;
                        jVarM = h2VarB;
                    }
                    if (jVarM != null) {
                        kotlinx.coroutines.flow.h0 h0Var = new kotlinx.coroutines.flow.h0(jVarM, new w(this.f442235e, null));
                        y yVar = new y(this.f442235e);
                        this.f442234d = 2;
                        if (h0Var.a(yVar, this) == aVar) {
                            return aVar;
                        }
                    }
                }
                return oh5.f0.f319900a;
            }
            m2.j("MicroMsg.ImageQueryViewModel", "when apply normal req >> data is no ready", null);
            this.f442234d = 1;
        } while (j1.b(500L, this) != aVar);
        return aVar;
    }
}
