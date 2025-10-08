package ys0;

import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes6.dex */
public final class l extends vh5.l implements p {

    /* renamed from: d */
    public int f439126d;

    /* renamed from: e */
    public final /* synthetic */ int f439127e;

    /* renamed from: f */
    public final /* synthetic */ String f439128f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(int i16, String str, Continuation continuation) {
        super(2, continuation);
        this.f439127e = i16;
        this.f439128f = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new l(this.f439127e, this.f439128f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((l) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f439126d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            o oVar = o.f439136a;
            this.f439126d = 1;
            if (o.a(oVar, this.f439127e, this.f439128f, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return f0.f319900a;
    }
}
