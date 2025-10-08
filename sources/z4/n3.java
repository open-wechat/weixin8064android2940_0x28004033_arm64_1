package z4;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class n3 implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o3 f441660d;

    public n3(o3 o3Var) {
        this.f441660d = o3Var;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        Object objG = kotlinx.coroutines.l.g(this.f441660d.f441675e.f441723k, new m3((l1) obj, null, this), continuation);
        return objG == uh5.a.f373049d ? objG : oh5.f0.f319900a;
    }
}
