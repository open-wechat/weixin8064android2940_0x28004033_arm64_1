package yd2;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import wq4.yl;

/* loaded from: classes3.dex */
public final class m extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f434935d;

    /* renamed from: e */
    public final /* synthetic */ String f434936e;

    /* renamed from: f */
    public final /* synthetic */ yl f434937f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(String str, yl ylVar, Continuation continuation) {
        super(2, continuation);
        this.f434936e = str;
        this.f434937f = ylVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new m(this.f434936e, this.f434937f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((m) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f434935d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.o0 o0Var = p1.f293216c;
            l lVar = new l(this.f434936e, this.f434937f, null);
            this.f434935d = 1;
            if (kotlinx.coroutines.l.g(o0Var, lVar, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return oh5.f0.f319900a;
    }
}
