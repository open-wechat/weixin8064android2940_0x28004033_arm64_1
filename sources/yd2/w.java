package yd2;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.f3;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import wq4.cl1;

/* loaded from: classes3.dex */
public final class w extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f434968d;

    /* renamed from: e */
    public final /* synthetic */ cl1 f434969e;

    /* renamed from: f */
    public final /* synthetic */ h0 f434970f;

    /* renamed from: g */
    public final /* synthetic */ com.tencent.mm.modelbase.i f434971g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(cl1 cl1Var, h0 h0Var, com.tencent.mm.modelbase.i iVar, Continuation continuation) {
        super(2, continuation);
        this.f434969e = cl1Var;
        this.f434970f = h0Var;
        this.f434971g = iVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new w(this.f434969e, this.f434970f, this.f434971g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((w) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f434968d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.o0 o0Var = p1.f293214a;
            f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
            v vVar = new v(this.f434969e, this.f434970f, this.f434971g, null);
            this.f434968d = 1;
            if (kotlinx.coroutines.l.g(f3Var, vVar, this) == aVar) {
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
