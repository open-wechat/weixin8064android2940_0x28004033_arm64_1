package ys;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.h0;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes7.dex */
public final class x extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f439082d;

    /* renamed from: e, reason: collision with root package name */
    public Object f439083e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ js.a0 f439084f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ h0 f439085g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(js.a0 a0Var, h0 h0Var, Continuation continuation) {
        super(2, continuation);
        this.f439084f = a0Var;
        this.f439085g = h0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new x(this.f439084f, this.f439085g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((x) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        h0 h0Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f439082d;
        h0 h0Var2 = this.f439085g;
        js.a0 a0Var = this.f439084f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            a0Var.q();
            this.f439083e = h0Var2;
            this.f439082d = 1;
            obj = a0Var.a(this);
            if (obj == aVar) {
                return aVar;
            }
            h0Var = h0Var2;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            h0Var = (h0) this.f439083e;
            ResultKt.throwOnFailure(obj);
        }
        h0Var.f292782d = obj;
        a0Var.r();
        StringBuilder sb6 = new StringBuilder();
        sb6.append(a0Var.j());
        sb6.append(" upload retCode:");
        i73.q qVar = (i73.q) h0Var2.f292782d;
        sb6.append(qVar != null ? new Integer(qVar.f268071a) : null);
        m2.j("MicroMsg.AppMsg.FileAsyncSendFSC", sb6.toString(), null);
        return f0.f319900a;
    }
}
