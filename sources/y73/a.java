package y73;

import di5.p;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;

/* loaded from: classes8.dex */
public final class a extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f432768d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(b bVar, Continuation continuation) {
        super(2, continuation);
        this.f432768d = bVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a(this.f432768d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((a) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objM311constructorimpl;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        b bVar = this.f432768d;
        try {
            Result.Companion companion = Result.INSTANCE;
            bVar.f432769a.close();
            objM311constructorimpl = Result.m311constructorimpl(f0.f319900a);
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        return Result.m310boximpl(objM311constructorimpl);
    }
}
