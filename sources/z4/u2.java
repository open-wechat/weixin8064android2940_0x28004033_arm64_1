package z4;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class u2 implements kotlinx.coroutines.flow.j {

    /* renamed from: d */
    public final /* synthetic */ kotlinx.coroutines.flow.j f441786d;

    /* renamed from: e */
    public final /* synthetic */ v2 f441787e;

    public u2(kotlinx.coroutines.flow.j jVar, v2 v2Var) {
        this.f441786d = jVar;
        this.f441787e = v2Var;
    }

    @Override // kotlinx.coroutines.flow.j
    public Object a(kotlinx.coroutines.flow.k kVar, Continuation continuation) {
        Object objA = this.f441786d.a(new t2(kVar, this), continuation);
        return objA == uh5.a.f373049d ? objA : oh5.f0.f319900a;
    }
}
