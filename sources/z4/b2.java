package z4;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class b2 implements kotlinx.coroutines.flow.j {

    /* renamed from: d */
    public final /* synthetic */ kotlinx.coroutines.flow.j f441412d;

    /* renamed from: e */
    public final /* synthetic */ int f441413e;

    public b2(kotlinx.coroutines.flow.j jVar, int i16) {
        this.f441412d = jVar;
        this.f441413e = i16;
    }

    @Override // kotlinx.coroutines.flow.j
    public Object a(kotlinx.coroutines.flow.k kVar, Continuation continuation) {
        Object objA = this.f441412d.a(new a2(kVar, this), continuation);
        return objA == uh5.a.f373049d ? objA : oh5.f0.f319900a;
    }
}
