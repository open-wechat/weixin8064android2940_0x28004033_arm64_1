package za5;

import al5.v;
import di5.p;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.j1;
import kotlinx.coroutines.x0;
import oh5.f0;
import ph5.c0;
import th5.m;
import vh5.l;
import zk5.u;

/* loaded from: classes12.dex */
public final class b extends l implements p {

    /* renamed from: d */
    public int f443198d;

    /* renamed from: e */
    public final /* synthetic */ f f443199e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(f fVar, Continuation continuation) {
        super(2, continuation);
        this.f443199e = fVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b(this.f443199e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f443198d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            f fVar = this.f443199e;
            ya5.e eVar = fVar.f443220d;
            List listI = c0.i(eVar.f433491r, eVar.f433493t, eVar.f433494u, eVar.f433483j);
            int i17 = j1.f292947a;
            v vVar = new v(listI, m.f364638d, -2, u.SUSPEND);
            a aVar2 = new a(fVar);
            this.f443198d = 1;
            if (vVar.a(aVar2, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return f0.f319900a;
    }
}
