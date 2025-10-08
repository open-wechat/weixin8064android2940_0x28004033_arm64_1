package z4;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class k2 implements kotlinx.coroutines.flow.k {

    /* renamed from: d */
    public final /* synthetic */ l2 f441607d;

    public k2(l2 l2Var) {
        this.f441607d = l2Var;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        this.f441607d.f441621f.offer((oh5.f0) obj);
        return oh5.f0.f319900a;
    }
}
