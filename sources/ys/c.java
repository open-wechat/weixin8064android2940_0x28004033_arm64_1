package ys;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes7.dex */
public final class c extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g73.a f439009d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(g73.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f439009d = aVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c(this.f439009d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        c cVar = (c) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        cVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        i73.k kVar;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        oh5.g gVar = k.f439035i;
        zs4.c cVar = (zs4.c) ((ConcurrentHashMap) ((oh5.n) k.f439035i).getValue()).get(this.f439009d.toString());
        if (cVar != null && (kVar = (i73.k) cVar.get()) != null) {
            ((i73.c) kVar).k();
        }
        return f0.f319900a;
    }
}
