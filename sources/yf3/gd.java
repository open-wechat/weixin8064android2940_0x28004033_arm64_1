package yf3;

import com.tencent.mm.R;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import uh5.a;

/* loaded from: classes.dex */
public final class gd extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f435570d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ud f435571e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gd(kotlin.jvm.internal.h0 h0Var, ud udVar, Continuation continuation) {
        super(2, continuation);
        this.f435570d = h0Var;
        this.f435571e = udVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new gd(this.f435570d, this.f435571e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        gd gdVar = (gd) create((x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        gdVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.f373049d;
        ResultKt.throwOnFailure(obj);
        ud udVar = this.f435571e;
        this.f435570d.f292782d = tw4.e1.P(udVar.getContext(), udVar.getString(R.string.f46545yv), udVar.getString(R.string.f46927bd4), true, false, null);
        return oh5.f0.f319900a;
    }
}
