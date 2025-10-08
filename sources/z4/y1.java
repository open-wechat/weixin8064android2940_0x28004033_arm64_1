package z4;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class y1 implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y2 f441830d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a1 f441831e;

    public y1(y2 y2Var, a1 a1Var) {
        this.f441830d = y2Var;
        this.f441831e = a1Var;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) throws Throwable {
        Object objE = this.f441830d.e(this.f441831e, (t0) obj, continuation);
        return objE == uh5.a.f373049d ? objE : oh5.f0.f319900a;
    }
}
