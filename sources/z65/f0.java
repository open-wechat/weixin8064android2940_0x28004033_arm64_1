package z65;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import nt0.fa;

/* loaded from: classes4.dex */
public final class f0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f442123d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f442124e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ n0 f442125f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(String str, n0 n0Var, Continuation continuation) {
        super(2, continuation);
        this.f442124e = str;
        this.f442125f = n0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f0(this.f442124e, this.f442125f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((f0) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f442123d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f442123d = 1;
            obj = kotlinx.coroutines.l.g(p1.f293216c, new fa(this.f442124e, null), this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        m2.j("MicroMsg.ImageQueryViewModel", "RelatedWordDataStore >> thread: " + Thread.currentThread().getName() + ", res: " + zBooleanValue, null);
        n0 n0Var = this.f442125f;
        if (zBooleanValue) {
            n0Var.f442184f.setValue(o0.f442206f);
            m2.j("MicroMsg.ImageQueryReportProvider", "reportSearchIfDone >> 0, " + yo.o.f438023a + ", 0", null);
            if (!yo.o.f438023a) {
                fs4.k.f233226h = 0;
                fs4.k kVar = fs4.k.f233219a;
                kVar.d(0);
                kVar.c(57);
            }
        } else {
            List list = n0.E;
            n0Var.B3();
        }
        return oh5.f0.f319900a;
    }
}
