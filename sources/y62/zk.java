package y62;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class zk extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f432352d;

    /* renamed from: e */
    public final /* synthetic */ fl f432353e;

    /* renamed from: f */
    public final /* synthetic */ String f432354f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zk(fl flVar, String str, Continuation continuation) {
        super(2, continuation);
        this.f432353e = flVar;
        this.f432354f = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new zk(this.f432353e, this.f432354f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((zk) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f432352d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            fl flVar = this.f432353e;
            j72.v0 v0Var = flVar.f430649p;
            if (v0Var != null) {
                v0Var.f278369d = null;
            }
            j72.c2 c2Var = flVar.f430650q;
            if (c2Var != null) {
                this.f432352d = 1;
                if (c2Var.c(this.f432354f, true, this) == aVar) {
                    return aVar;
                }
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
