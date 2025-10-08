package y65;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class v0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f432666d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c3.g0 f432667e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ z65.n0 f432668f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ y1.d0 f432669g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(c3.g0 g0Var, z65.n0 n0Var, y1.d0 d0Var, Continuation continuation) {
        super(2, continuation);
        this.f432667e = g0Var;
        this.f432668f = n0Var;
        this.f432669g = d0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new v0(this.f432667e, this.f432668f, this.f432669g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((v0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f432666d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f432666d = 1;
            if (kotlinx.coroutines.j1.b(200L, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        c3.g0 g0Var = this.f432667e;
        if (g0Var == null) {
            m2.e("MicroMsg.ImageQuerySearchBar", "input service is null", null);
        }
        this.f432668f.D = false;
        if (g0Var != null && g0Var.f19291b.get() != null) {
            ((zk5.o) ((c3.p0) g0Var.f19290a).f19330j).g(c3.h0.ShowKeyboard);
        }
        this.f432669g.a();
        return oh5.f0.f319900a;
    }
}
