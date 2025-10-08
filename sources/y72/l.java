package y72;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.f3;
import kotlinx.coroutines.internal.b0;
import kotlinx.coroutines.j1;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes.dex */
public final class l extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f432743d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f432744e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(long j16, Continuation continuation) {
        super(2, continuation);
        this.f432744e = j16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new l(this.f432744e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((l) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f432743d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f432743d = 1;
            if (j1.b(10000L, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return f0.f319900a;
            }
            ResultKt.throwOnFailure(obj);
        }
        StringBuilder sb6 = new StringBuilder("startEnterLiveCountDown launch timeout feedId: ");
        long j16 = this.f432744e;
        sb6.append(j16);
        m2.j("FinderFluentSwitchManager", sb6.toString(), null);
        o0 o0Var = p1.f293214a;
        f3 f3Var = b0.f293133a;
        k kVar = new k(j16, null);
        this.f432743d = 2;
        if (kotlinx.coroutines.l.g(f3Var, kVar, this) == aVar) {
            return aVar;
        }
        return f0.f319900a;
    }
}
