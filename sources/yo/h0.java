package yo;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class h0 extends vh5.l implements di5.p {
    public h0(Continuation continuation) {
        super(2, continuation);
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h0(continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        h0 h0Var = new h0((Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        h0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        m2.j("MicroMsg.ImageQuerySDKCore", Thread.currentThread().getName() + ", per Image to set startTimeStamp", null);
        long jCurrentTimeMillis = System.currentTimeMillis();
        m2.j("MicroMsg.ImageQueryConsumeTimeReporter", "setClsStartPerTimeStamp >> timeStamp: " + jCurrentTimeMillis, null);
        fs4.i.f233208c = jCurrentTimeMillis;
        m2.j("MicroMsg.ImageQueryConsumeTimeReporter", "setOCRStartPerTimeStamp >> timeStamp: " + jCurrentTimeMillis, null);
        fs4.i.f233211f = jCurrentTimeMillis;
        return oh5.f0.f319900a;
    }
}
