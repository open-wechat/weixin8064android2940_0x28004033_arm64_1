package zd2;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class o4 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f443973d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r4 f443974e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o4(m82.h hVar, Continuation continuation, r4 r4Var) {
        super(2, continuation);
        this.f443973d = hVar;
        this.f443974e = r4Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new o4(this.f443973d, continuation, this.f443974e);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        o4 o4Var = (o4) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        o4Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        m82.a aVar2 = (m82.a) ((m82.b) this.f443973d).f303333b;
        com.tencent.mm.sdk.platformtools.m2.j(this.f443974e.f444051f, "getLotteryInfo " + aVar2, null);
        return oh5.f0.f319900a;
    }
}
