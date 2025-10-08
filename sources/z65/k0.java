package z65;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.f3;
import kotlinx.coroutines.j1;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;

/* loaded from: classes3.dex */
public final class k0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f442152d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n0 f442153e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(n0 n0Var, Continuation continuation) {
        super(2, continuation);
        this.f442153e = n0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k0(this.f442153e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((k0) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f442152d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            m2.j("MicroMsg.ImageQueryViewModel", "loadingTextUpdateTask >> start to update loading text", null);
            this.f442152d = 1;
            if (j1.b(3000L, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return oh5.f0.f319900a;
            }
            ResultKt.throwOnFailure(obj);
        }
        kotlinx.coroutines.o0 o0Var = p1.f293214a;
        f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
        j0 j0Var = new j0(this.f442153e, null);
        this.f442152d = 2;
        if (kotlinx.coroutines.l.g(f3Var, j0Var, this) == aVar) {
            return aVar;
        }
        return oh5.f0.f319900a;
    }
}
