package yf3;

import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import uh5.a;
import wq4.dp3;
import wq4.q30;

/* loaded from: classes.dex */
public final class lc extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f435726d;

    /* renamed from: e, reason: collision with root package name */
    public int f435727e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f435728f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ud f435729g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ dp3 f435730h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lc(kotlin.jvm.internal.h0 h0Var, ud udVar, dp3 dp3Var, Continuation continuation) {
        super(2, continuation);
        this.f435728f = h0Var;
        this.f435729g = udVar;
        this.f435730h = dp3Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new lc(this.f435728f, this.f435729g, this.f435730h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((lc) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        kotlin.jvm.internal.h0 h0Var;
        LinkedList linkedList;
        a aVar = a.f373049d;
        int i16 = this.f435727e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            fe feVar = fe.f435552a;
            String strA = tf1.a.a();
            this.f435729g.getClass();
            dp3 dp3Var = this.f435730h;
            q30 q30Var = (dp3Var == null || (linkedList = dp3Var.f397477e) == null) ? null : (q30) ph5.n0.X(linkedList);
            kotlin.jvm.internal.h0 h0Var2 = this.f435728f;
            this.f435726d = h0Var2;
            this.f435727e = 1;
            obj = feVar.c(strA, q30Var, this);
            if (obj == aVar) {
                return aVar;
            }
            h0Var = h0Var2;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            h0Var = (kotlin.jvm.internal.h0) this.f435726d;
            ResultKt.throwOnFailure(obj);
        }
        h0Var.f292782d = obj;
        return oh5.f0.f319900a;
    }
}
