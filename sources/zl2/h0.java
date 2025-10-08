package zl2;

import com.tencent.mm.plugin.finder.assist.l9;
import com.tencent.mm.plugin.finder.assist.r8;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes11.dex */
public final class h0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f446081d;

    /* renamed from: e, reason: collision with root package name */
    public int f446082e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ j0 f446083f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ l9 f446084g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ r8 f446085h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(j0 j0Var, l9 l9Var, r8 r8Var, Continuation continuation) {
        super(2, continuation);
        this.f446083f = j0Var;
        this.f446084g = l9Var;
        this.f446085h = r8Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h0(this.f446083f, this.f446084g, this.f446085h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((h0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        j0 j0Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f446082e;
        j0 j0Var2 = this.f446083f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            m2.j("Finder.PostSafePreCheckUIC", "[preCheckInner] wait for watermark detect result", null);
            x32.k kVar = (x32.k) ((oh5.n) j0Var2.f446096r).getValue();
            this.f446081d = j0Var2;
            this.f446082e = 1;
            obj = kVar.c(this);
            if (obj == aVar) {
                return aVar;
            }
            j0Var = j0Var2;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j0Var = (j0) this.f446081d;
            ResultKt.throwOnFailure(obj);
        }
        j0Var.f446094p = ((Number) obj).intValue();
        m2.j("Finder.PostSafePreCheckUIC", "[preCheckInner] receive watermark detect result, " + j0Var2.f446094p, null);
        j0 j0Var3 = this.f446083f;
        d05.e.launchUI$default(j0Var3, null, null, new g0(this.f446084g, j0Var3, this.f446085h, null), 3, null);
        return oh5.f0.f319900a;
    }
}
