package z4;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class o implements kotlinx.coroutines.flow.j {

    /* renamed from: d */
    public final /* synthetic */ kotlinx.coroutines.flow.j f441663d;

    /* renamed from: e */
    public final /* synthetic */ kotlinx.coroutines.x0 f441664e;

    public o(kotlinx.coroutines.flow.j jVar, kotlinx.coroutines.x0 x0Var) {
        this.f441663d = jVar;
        this.f441664e = x0Var;
    }

    @Override // kotlinx.coroutines.flow.j
    public Object a(kotlinx.coroutines.flow.k kVar, Continuation continuation) {
        Object objA = this.f441663d.a(new n(kVar, this), continuation);
        return objA == uh5.a.f373049d ? objA : oh5.f0.f319900a;
    }
}
