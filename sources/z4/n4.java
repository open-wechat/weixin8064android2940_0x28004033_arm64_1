package z4;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class n4 implements m4, kotlinx.coroutines.x0, zk5.y0 {

    /* renamed from: d, reason: collision with root package name */
    public final zk5.y0 f441661d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.x0 f441662e;

    public n4(kotlinx.coroutines.x0 scope, zk5.y0 channel) {
        kotlin.jvm.internal.o.g(scope, "scope");
        kotlin.jvm.internal.o.g(channel, "channel");
        this.f441662e = scope;
        this.f441661d = channel;
    }

    @Override // kotlinx.coroutines.x0
    public th5.l getCoroutineContext() {
        return this.f441662e.getCoroutineContext();
    }

    @Override // zk5.y0
    public boolean o(Throwable th6) {
        return this.f441661d.o(th6);
    }

    @Override // zk5.y0
    public Object p(Object obj, Continuation continuation) {
        return this.f441661d.p(obj, continuation);
    }
}
