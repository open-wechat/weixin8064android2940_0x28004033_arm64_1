package zc2;

import com.tencent.mm.sdk.platformtools.m2;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import m82.h;
import oh5.f0;
import vh5.l;

/* loaded from: classes.dex */
public final class d extends l implements p {

    /* renamed from: d */
    public final /* synthetic */ h f443525d;

    /* renamed from: e */
    public final /* synthetic */ long f443526e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(h hVar, Continuation continuation, long j16) {
        super(2, continuation);
        this.f443525d = hVar;
        this.f443526e = j16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d(this.f443525d, continuation, this.f443526e);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        d dVar = (d) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        dVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        m2.j("FinderLiveShortcutWordingController", "GetShortcutWordingRequest success liveId: " + this.f443526e, null);
        return f0.f319900a;
    }
}
