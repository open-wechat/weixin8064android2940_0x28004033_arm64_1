package zl2;

import com.tencent.mm.plugin.finder.assist.m9;
import com.tencent.mm.plugin.finder.assist.r8;
import com.tencent.mm.sdk.platformtools.m2;
import g32.s3;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.j1;

/* loaded from: classes2.dex */
public final class m0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f446102d;

    /* renamed from: e */
    public final /* synthetic */ long f446103e;

    /* renamed from: f */
    public final /* synthetic */ kotlin.jvm.internal.c0 f446104f;

    /* renamed from: g */
    public final /* synthetic */ s3 f446105g;

    /* renamed from: h */
    public final /* synthetic */ o0 f446106h;

    /* renamed from: i */
    public final /* synthetic */ r8 f446107i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(long j16, kotlin.jvm.internal.c0 c0Var, s3 s3Var, o0 o0Var, r8 r8Var, Continuation continuation) {
        super(2, continuation);
        this.f446103e = j16;
        this.f446104f = c0Var;
        this.f446105g = s3Var;
        this.f446106h = o0Var;
        this.f446107i = r8Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new m0(this.f446103e, this.f446104f, this.f446105g, this.f446106h, this.f446107i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((m0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f446102d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f446102d = 1;
            if (j1.b(this.f446103e, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        StringBuilder sb6 = new StringBuilder("[preCheckInner] endCheck:");
        kotlin.jvm.internal.c0 c0Var = this.f446104f;
        sb6.append(c0Var.f292771d);
        m2.j("FinderSafePreCheckUIC", sb6.toString(), null);
        if (!c0Var.f292771d) {
            this.f446105g.e();
            m9 m9Var = new m9(true, false, null, 4, null);
            this.f446106h.f446125i = m9Var;
            this.f446107i.c(m9Var);
        }
        return oh5.f0.f319900a;
    }
}
