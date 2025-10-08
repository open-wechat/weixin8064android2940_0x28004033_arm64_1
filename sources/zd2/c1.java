package zd2;

import android.content.Context;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.hu1;
import wq4.ny2;
import wq4.sx2;

/* loaded from: classes3.dex */
public final class c1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f443629d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f443630e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l1 f443631f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f443632g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ hu1 f443633h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(String str, l1 l1Var, String str2, hu1 hu1Var, Continuation continuation) {
        super(2, continuation);
        this.f443630e = str;
        this.f443631f = l1Var;
        this.f443632g = str2;
        this.f443633h = hu1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c1(this.f443630e, this.f443631f, this.f443632g, this.f443633h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objG;
        sx2 sx2Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f443629d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            s00.x0 x0Var = (s00.x0) bv4.n0.c(s00.x0.class);
            Context contextN = com.tencent.mm.app.x.INSTANCE.n();
            kotlin.jvm.internal.o.f(contextN, "getTopContext(...)");
            this.f443629d = 1;
            obj = ((com.tencent.mm.feature.finder.live.v4) x0Var).rd(contextN, this.f443630e, true, this);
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
        l1 l1Var = this.f443631f;
        String str = l1Var.f443904f;
        StringBuilder sb6 = new StringBuilder("[initGameModeFromCache] gameInfo = ");
        if (ny2Var == null || (objG = ah0.b0.g(ny2Var)) == null) {
            objG = "null";
        }
        sb6.append(objG);
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        if (ny2Var != null) {
            String str2 = this.f443632g;
            if (str2 != null && (sx2Var = (sx2) ny2Var.getCustom(3)) != null) {
                sx2Var.set(0, str2);
            }
            l1Var.G3(this.f443633h);
            ((g2) l1Var.business(g2.class)).A3(ny2Var);
            ((kotlinx.coroutines.flow.g3) ((z0) l1Var.business(z0.class)).f444365i).i(ny2Var);
        }
        return oh5.f0.f319900a;
    }
}
