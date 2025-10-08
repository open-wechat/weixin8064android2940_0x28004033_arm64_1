package yl3;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.l2;
import oh5.f0;

/* loaded from: classes9.dex */
public final class p extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f437693d;

    public p(Continuation continuation) {
        super(2, continuation);
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        p pVar = new p(continuation);
        pVar.f437693d = obj;
        return pVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((p) create((vl3.g) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        return new l2(new o((vl3.g) this.f437693d, null));
    }
}
