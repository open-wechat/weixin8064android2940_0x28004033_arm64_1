package z4;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class g implements kotlinx.coroutines.flow.k {

    /* renamed from: d */
    public final /* synthetic */ h f441498d;

    public g(h hVar) {
        this.f441498d = hVar;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        ph5.u0 u0Var = (ph5.u0) obj;
        h hVar = this.f441498d;
        hVar.f441525g.f292775d = u0Var.f327446a;
        Object objP = ((n4) hVar.f441523e).p(u0Var.f327447b, continuation);
        return objP == uh5.a.f373049d ? objP : oh5.f0.f319900a;
    }
}
