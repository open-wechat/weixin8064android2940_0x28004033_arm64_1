package z6;

import java.io.IOException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlinx.coroutines.q;
import oh5.f0;
import pl5.a1;
import pl5.n;
import pl5.o;
import pl5.u0;

/* loaded from: classes14.dex */
public final class i implements o, di5.l {

    /* renamed from: d */
    public final n f442021d;

    /* renamed from: e */
    public final q f442022e;

    public i(n call, q continuation) {
        kotlin.jvm.internal.o.g(call, "call");
        kotlin.jvm.internal.o.g(continuation, "continuation");
        this.f442021d = call;
        this.f442022e = continuation;
    }

    @Override // pl5.o
    public void a(n call, IOException e16) {
        kotlin.jvm.internal.o.g(call, "call");
        kotlin.jvm.internal.o.g(e16, "e");
        if (((u0) call).f328627e.f365749d) {
            return;
        }
        q qVar = this.f442022e;
        Result.Companion companion = Result.INSTANCE;
        qVar.resumeWith(Result.m311constructorimpl(ResultKt.createFailure(e16)));
    }

    @Override // pl5.o
    public void d(n call, a1 response) {
        kotlin.jvm.internal.o.g(call, "call");
        kotlin.jvm.internal.o.g(response, "response");
        this.f442022e.resumeWith(Result.m311constructorimpl(response));
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        try {
            ((u0) this.f442021d).a();
        } catch (Throwable unused) {
        }
        return f0.f319900a;
    }
}
