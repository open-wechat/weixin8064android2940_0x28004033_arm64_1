package z4;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class t3 implements kotlinx.coroutines.flow.j {

    /* renamed from: d */
    public final /* synthetic */ kotlinx.coroutines.flow.j f441771d;

    /* renamed from: e */
    public final /* synthetic */ di5.p f441772e;

    public t3(kotlinx.coroutines.flow.j jVar, di5.p pVar) {
        this.f441771d = jVar;
        this.f441772e = pVar;
    }

    @Override // kotlinx.coroutines.flow.j
    public Object a(kotlinx.coroutines.flow.k kVar, Continuation continuation) {
        Object objA = this.f441771d.a(new s3(kVar, this), continuation);
        return objA == uh5.a.f373049d ? objA : oh5.f0.f319900a;
    }
}
