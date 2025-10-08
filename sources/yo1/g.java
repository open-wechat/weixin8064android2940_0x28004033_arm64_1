package yo1;

import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;

/* loaded from: classes13.dex */
public final class g extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f438142d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(j jVar, Continuation continuation) {
        super(2, continuation);
        this.f438142d = jVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g(this.f438142d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        j jVar = this.f438142d;
        lm0.c cVarB = (lm0.c) jVar.f438159e.poll();
        if (cVarB == null) {
            cVarB = lm0.b.b(true, 19L);
            jVar.f438160f.add(cVarB);
        }
        return new d(jVar, cVarB);
    }
}
