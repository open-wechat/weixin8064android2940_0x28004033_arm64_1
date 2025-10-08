package yr0;

import ch0.h;
import com.tencent.mm.modelbase.i;
import com.tencent.mm.sdk.platformtools.m2;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;
import wq4.cw5;

/* loaded from: classes2.dex */
public final class a extends l implements p {

    /* renamed from: d */
    public int f438919d;

    /* renamed from: e */
    public final /* synthetic */ d f438920e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(d dVar, Continuation continuation) {
        super(2, continuation);
        this.f438920e = dVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a(this.f438920e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((a) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f438919d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            StringBuilder sb6 = new StringBuilder("cancelServerRequest taskId:");
            d dVar = this.f438920e;
            sb6.append(dVar.f438928m);
            m2.j("MicroMsg.AIGC.AIMGSnsPollingTask", sb6.toString(), null);
            cw5 cw5Var = new cw5();
            cw5Var.set(1, dVar.f438928m);
            i iVarD = cw5Var.d();
            this.f438919d = 1;
            obj = h.b(iVarD, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        m2.j("MicroMsg.AIGC.AIMGSnsPollingTask", "cancelServerRequest result:" + ((com.tencent.mm.modelbase.f) obj).b(), null);
        return f0.f319900a;
    }
}
