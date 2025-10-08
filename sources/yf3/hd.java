package yf3;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import uh5.a;

/* loaded from: classes.dex */
public final class hd extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.r3 f435626d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hd(com.tencent.mm.ui.widget.dialog.r3 r3Var, Continuation continuation) {
        super(2, continuation);
        this.f435626d = r3Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new hd(this.f435626d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        hd hdVar = (hd) create((x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        hdVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.f373049d;
        ResultKt.throwOnFailure(obj);
        this.f435626d.dismiss();
        return oh5.f0.f319900a;
    }
}
