package yl0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes7.dex */
public final class n extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f437579d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z f437580e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(z zVar, Continuation continuation) {
        super(2, continuation);
        this.f437580e = zVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new n(this.f437580e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((n) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f437579d;
        z zVar = this.f437580e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            di5.l lVar = zVar.E;
            if (lVar != null) {
                this.f437579d = 1;
                if (lVar.invoke(this) == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        zVar.E = null;
        return f0.f319900a;
    }
}
