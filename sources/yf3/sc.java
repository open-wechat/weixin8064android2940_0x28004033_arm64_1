package yf3;

import android.text.TextUtils;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import uh5.a;
import wq4.dp3;

/* loaded from: classes.dex */
public final class sc extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f435940d;

    /* renamed from: e */
    public int f435941e;

    /* renamed from: f */
    public final /* synthetic */ ud f435942f;

    /* renamed from: g */
    public final /* synthetic */ dp3 f435943g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sc(ud udVar, dp3 dp3Var, Continuation continuation) {
        super(2, continuation);
        this.f435942f = udVar;
        this.f435943g = dp3Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new sc(this.f435942f, this.f435943g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((sc) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        kotlin.jvm.internal.h0 h0Var;
        a aVar = a.f373049d;
        int i16 = this.f435941e;
        ud udVar = this.f435942f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlin.jvm.internal.h0 h0Var2 = new kotlin.jvm.internal.h0();
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            rc rcVar = new rc(h0Var2, udVar, this.f435943g, null);
            this.f435940d = h0Var2;
            this.f435941e = 1;
            if (kotlinx.coroutines.l.g(o0Var, rcVar, this) == aVar) {
                return aVar;
            }
            h0Var = h0Var2;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            h0Var = (kotlin.jvm.internal.h0) this.f435940d;
            ResultKt.throwOnFailure(obj);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SayHiPictureUIC", "[initCommonSayHiDirectly] commonSayHiPicPath:" + ((String) h0Var.f292782d), null);
        if (!TextUtils.isEmpty((CharSequence) h0Var.f292782d)) {
            udVar.N3((String) h0Var.f292782d);
        }
        return oh5.f0.f319900a;
    }
}
