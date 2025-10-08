package z4;

import kotlin.coroutines.Continuation;

/* loaded from: classes10.dex */
public final class z implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final zk5.y0 f441845d;

    public z(zk5.y0 channel) {
        kotlin.jvm.internal.o.g(channel, "channel");
        this.f441845d = channel;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        Object objP = this.f441845d.p(obj, continuation);
        return objP == uh5.a.f373049d ? objP : oh5.f0.f319900a;
    }
}
