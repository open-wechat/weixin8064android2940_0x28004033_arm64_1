package yf3;

import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import uh5.a;
import wq4.dp3;
import wq4.q30;

/* loaded from: classes.dex */
public final class rc extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f435902d;

    /* renamed from: e, reason: collision with root package name */
    public int f435903e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f435904f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ud f435905g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ dp3 f435906h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rc(kotlin.jvm.internal.h0 h0Var, ud udVar, dp3 dp3Var, Continuation continuation) {
        super(2, continuation);
        this.f435904f = h0Var;
        this.f435905g = udVar;
        this.f435906h = dp3Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new rc(this.f435904f, this.f435905g, this.f435906h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((rc) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        kotlin.jvm.internal.h0 h0Var;
        LinkedList linkedList;
        a aVar = a.f373049d;
        int i16 = this.f435903e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            fe feVar = fe.f435552a;
            String strA = tf1.a.a();
            this.f435905g.getClass();
            dp3 dp3Var = this.f435906h;
            q30 q30Var = (dp3Var == null || (linkedList = dp3Var.f397477e) == null) ? null : (q30) ph5.n0.X(linkedList);
            kotlin.jvm.internal.h0 h0Var2 = this.f435904f;
            this.f435902d = h0Var2;
            this.f435903e = 1;
            obj = feVar.c(strA, q30Var, this);
            if (obj == aVar) {
                return aVar;
            }
            h0Var = h0Var2;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            h0Var = (kotlin.jvm.internal.h0) this.f435902d;
            ResultKt.throwOnFailure(obj);
        }
        h0Var.f292782d = obj;
        return oh5.f0.f319900a;
    }
}
