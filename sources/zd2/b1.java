package zd2;

import android.content.Context;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.ny2;

/* loaded from: classes3.dex */
public final class b1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f443583d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f443584e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l1 f443585f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b1(String str, l1 l1Var, Continuation continuation) {
        super(2, continuation);
        this.f443584e = str;
        this.f443585f = l1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b1(this.f443584e, this.f443585f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objG;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f443583d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            s00.x0 x0Var = (s00.x0) bv4.n0.c(s00.x0.class);
            Context contextN = com.tencent.mm.app.x.INSTANCE.n();
            kotlin.jvm.internal.o.f(contextN, "getTopContext(...)");
            String appid = this.f443584e;
            kotlin.jvm.internal.o.f(appid, "$appid");
            this.f443583d = 1;
            obj = ((com.tencent.mm.feature.finder.live.v4) x0Var).rd(contextN, appid, false, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        ny2 ny2Var = (ny2) obj;
        l1 l1Var = this.f443585f;
        String str = l1Var.f443904f;
        StringBuilder sb6 = new StringBuilder("[initGameModeFromCache] gameInfo = ");
        if (ny2Var == null || (objG = ah0.b0.g(ny2Var)) == null) {
            objG = "null";
        }
        sb6.append(objG);
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        if (ny2Var != null) {
            ((z0) l1Var.business(z0.class)).J3(ny2Var);
        }
        return oh5.f0.f319900a;
    }
}
