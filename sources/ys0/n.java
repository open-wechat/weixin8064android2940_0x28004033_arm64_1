package ys0;

import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import wq4.re3;

/* loaded from: classes6.dex */
public final class n extends vh5.l implements p {

    /* renamed from: d */
    public int f439133d;

    /* renamed from: e */
    public final /* synthetic */ String f439134e;

    /* renamed from: f */
    public final /* synthetic */ int f439135f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(String str, int i16, Continuation continuation) {
        super(2, continuation);
        this.f439134e = str;
        this.f439135f = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new n(this.f439134e, this.f439135f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((n) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f439133d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            d dVar = d.f439102a;
            this.f439133d = 1;
            obj = dVar.c(this.f439134e, this.f439135f, false, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        re3 re3Var = (re3) obj;
        if (re3Var != null) {
            return re3Var.f408988d;
        }
        return null;
    }
}
