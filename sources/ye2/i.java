package ye2;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class i extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f435148d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p0 f435149e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(m82.h hVar, Continuation continuation, p0 p0Var) {
        super(2, continuation);
        this.f435148d = hVar;
        this.f435149e = p0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i(this.f435148d, continuation, this.f435149e);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        i iVar = (i) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        iVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        m82.a aVar2 = (m82.a) ((m82.b) this.f435148d).f303333b;
        long jCurrentTimeMillis = System.currentTimeMillis();
        p0 p0Var = this.f435149e;
        p0Var.f435201v = jCurrentTimeMillis;
        m2.j(p0Var.f435182c, "mega_verify CgiFeedSafeCheckNew fail: %s", String.valueOf(aVar2.f303331a));
        return oh5.f0.f319900a;
    }
}
