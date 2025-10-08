package zl3;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import oh5.f0;

/* loaded from: classes.dex */
public final class n extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f446187d;

    public n(Continuation continuation) {
        super(2, continuation);
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new n(continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return new n((Continuation) obj2).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f446187d;
        f0 f0Var = f0.f319900a;
        try {
            if (i16 == 0) {
                ResultKt.throwOnFailure(obj);
                bm3.b bVar = new bm3.b();
                this.f446187d = 1;
                if (ch0.h.a(bVar, 3000L, null, this, 2, null) == aVar) {
                    return aVar;
                }
            } else {
                if (i16 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return f0Var;
        } catch (Exception e16) {
            m2.e("MicroMsg.RingtoneHistoryManager", "ClearAllHistoryRingBackCgi failed: " + e16.getMessage(), null);
            return f0Var;
        }
    }
}
