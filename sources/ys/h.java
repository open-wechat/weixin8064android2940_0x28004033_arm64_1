package ys;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.h0;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes7.dex */
public final class h extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f439026d;

    /* renamed from: e, reason: collision with root package name */
    public Object f439027e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ zs.a f439028f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ h0 f439029g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(zs.a aVar, h0 h0Var, Continuation continuation) {
        super(2, continuation);
        this.f439028f = aVar;
        this.f439029g = h0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h(this.f439028f, this.f439029g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((h) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        h0 h0Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f439026d;
        h0 h0Var2 = this.f439029g;
        zs.a aVar2 = this.f439028f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            aVar2.q();
            this.f439027e = h0Var2;
            this.f439026d = 1;
            obj = aVar2.a(this);
            if (obj == aVar) {
                return aVar;
            }
            h0Var = h0Var2;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            h0Var = (h0) this.f439027e;
            ResultKt.throwOnFailure(obj);
        }
        h0Var.f292782d = obj;
        aVar2.r();
        StringBuilder sb6 = new StringBuilder();
        sb6.append(aVar2.j());
        sb6.append(" upload retCode:");
        i73.q qVar = (i73.q) h0Var2.f292782d;
        sb6.append(qVar != null ? new Integer(qVar.f268071a) : null);
        m2.j("MicroMsg.AppMsg.AppMsgAsyncSendFSC", sb6.toString(), null);
        return f0.f319900a;
    }
}
