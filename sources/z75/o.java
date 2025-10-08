package z75;

import android.graphics.SurfaceTexture;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import u75.c4;
import u75.e3;

/* loaded from: classes13.dex */
public final class o extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f442626d;

    /* renamed from: e, reason: collision with root package name */
    public int f442627e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f442628f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f442629g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ s f442630h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(kotlin.jvm.internal.f0 f0Var, kotlin.jvm.internal.f0 f0Var2, s sVar, Continuation continuation) {
        super(2, continuation);
        this.f442628f = f0Var;
        this.f442629g = f0Var2;
        this.f442630h = sVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new o(this.f442628f, this.f442629g, this.f442630h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((o) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        rd4.a aVar;
        uh5.a aVar2 = uh5.a.f373049d;
        int i16 = this.f442627e;
        s sVar = this.f442630h;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            rd4.a aVar3 = new rd4.a(this.f442628f.f292775d, this.f442629g.f292775d);
            sVar.f442648g = aVar3;
            aVar3.b(sVar, true);
            this.f442626d = aVar3;
            this.f442627e = 1;
            c4 c4Var = sVar.f442645d;
            Object objF = c4Var.f("camera", 134217728, (e85.e) c4Var.f370882d.f209098g.getValue(), e3.f370929d, this);
            if (objF == aVar2) {
                return aVar2;
            }
            aVar = aVar3;
            obj = objF;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aVar = (rd4.a) this.f442626d;
            ResultKt.throwOnFailure(obj);
        }
        aVar.f344472n = (SurfaceTexture) obj;
        aVar.c();
        sVar.f();
        return oh5.f0.f319900a;
    }
}
