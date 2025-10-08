package z4;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class r1 implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m4 f441736d;

    public r1(m4 m4Var) {
        this.f441736d = m4Var;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        Object objP = ((n4) this.f441736d).p((j3) obj, continuation);
        return objP == uh5.a.f373049d ? objP : oh5.f0.f319900a;
    }
}
