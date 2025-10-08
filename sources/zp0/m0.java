package zp0;

import com.tencent.maas.base.MJID;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import rq0.y8;

/* loaded from: classes6.dex */
public final class m0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f446607d;

    /* renamed from: e */
    public final /* synthetic */ v0 f446608e;

    /* renamed from: f */
    public final /* synthetic */ MJID f446609f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(v0 v0Var, MJID mjid, Continuation continuation) {
        super(2, continuation);
        this.f446608e = v0Var;
        this.f446609f = mjid;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new m0(this.f446608e, this.f446609f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((m0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f446607d;
        v0 v0Var = this.f446608e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            y8 y8VarG3 = v0Var.G3();
            kotlin.jvm.internal.o.f(y8VarG3, "<get-playbackControlUIC>(...)");
            this.f446607d = 1;
            if (y8.k4(y8VarG3, false, this, 1, null) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        MJID mjid = this.f446609f;
        v0.i4(v0Var, mjid);
        v0Var.t4(mjid);
        return oh5.f0.f319900a;
    }
}
