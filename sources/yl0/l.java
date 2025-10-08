package yl0;

import android.util.Size;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes13.dex */
public final class l extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f437574d;

    /* renamed from: e */
    public final /* synthetic */ z f437575e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(z zVar, Continuation continuation) {
        super(2, continuation);
        this.f437575e = zVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new l(this.f437575e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((l) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f437574d;
        z zVar = this.f437575e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            Size size = z.F;
            ql0.x xVar = zVar.f384194h;
            if (xVar != null) {
                this.f437574d = 1;
                obj = xVar.k(this);
                if (obj == aVar) {
                    return aVar;
                }
            }
            zVar.E = new k(zVar, null);
            return f0.f319900a;
        }
        if (i16 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        zVar.E = new k(zVar, null);
        return f0.f319900a;
    }
}
