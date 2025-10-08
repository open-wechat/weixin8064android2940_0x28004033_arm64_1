package yl3;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.l2;
import oh5.f0;

/* loaded from: classes9.dex */
public final class d extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f437664d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f437665e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h f437666f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(h hVar, Continuation continuation) {
        super(2, continuation);
        this.f437666f = hVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        d dVar = new d(this.f437666f, continuation);
        dVar.f437665e = obj;
        return dVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((d) create((vl3.a) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f437664d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            vl3.a aVar2 = (vl3.a) this.f437665e;
            this.f437664d = 1;
            h hVar = this.f437666f;
            hVar.getClass();
            obj = new l2(new c(aVar2, hVar, null));
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }
}
