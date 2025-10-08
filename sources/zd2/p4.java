package zd2;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.om1;
import wq4.ws1;

/* loaded from: classes3.dex */
public final class p4 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f443998d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f443999e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ r4 f444000f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p4(m82.h hVar, Continuation continuation, kotlin.jvm.internal.h0 h0Var, r4 r4Var) {
        super(2, continuation);
        this.f443998d = hVar;
        this.f443999e = h0Var;
        this.f444000f = r4Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new p4(this.f443998d, continuation, this.f443999e, this.f444000f);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        p4 p4Var = (p4) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        p4Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        om1 om1Var = (om1) ((m82.i) this.f443998d).f303345b;
        ws1 ws1Var = om1Var.f406673d;
        if (ws1Var != null) {
            this.f444000f.A3(ws1Var, "cgi");
        }
        this.f443999e.f292782d = om1Var.f406673d;
        return oh5.f0.f319900a;
    }
}
