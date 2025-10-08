package zz1;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes.dex */
public final class b0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public long f448331d;

    /* renamed from: e, reason: collision with root package name */
    public int f448332e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f448333f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.p f448334g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(di5.p pVar, Continuation continuation) {
        super(2, continuation);
        this.f448334g = pVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        b0 b0Var = new b0(this.f448334g, continuation);
        b0Var.f448333f = obj;
        return b0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b0) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        long j16;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f448332e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            x0 x0Var = (x0) this.f448333f;
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.f448331d = jCurrentTimeMillis;
            this.f448332e = 1;
            obj = this.f448334g.invoke(x0Var, this);
            if (obj == aVar) {
                return aVar;
            }
            j16 = jCurrentTimeMillis;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j16 = this.f448331d;
            ResultKt.throwOnFailure(obj);
        }
        m2.j("MicroMsg.SyncDBCoreCoroutines", "[launchAsync] total cost = " + (System.currentTimeMillis() - j16), null);
        return obj;
    }
}
