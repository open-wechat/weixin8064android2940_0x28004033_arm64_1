package yf3;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import uh5.a;

/* loaded from: classes.dex */
public final class zd extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.p f436153d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zd(di5.p pVar, Continuation continuation) {
        super(2, continuation);
        this.f436153d = pVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new zd(this.f436153d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((zd) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.f373049d;
        ResultKt.throwOnFailure(obj);
        di5.p pVar = this.f436153d;
        if (pVar == null) {
            return null;
        }
        pVar.invoke(null, null);
        return oh5.f0.f319900a;
    }
}
