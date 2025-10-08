package z65;

import android.util.Pair;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes4.dex */
public final class c0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f442110d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Pair f442111e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ n0 f442112f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(Pair pair, n0 n0Var, Continuation continuation) {
        super(2, continuation);
        this.f442111e = pair;
        this.f442112f = n0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c0(this.f442111e, this.f442112f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c0) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f442110d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            Pair pair = this.f442111e;
            boolean zIsEmpty = ((ArrayList) pair.second).isEmpty();
            n0 n0Var = this.f442112f;
            if (zIsEmpty) {
                n0Var.f442184f.setValue(o0.f442206f);
                int size = n0Var.f442192q.size();
                p0 p0Var = (p0) n0Var.f442190o.getValue();
                int size2 = kotlin.jvm.internal.o.b(p0Var != null ? p0Var.name() : null, "PERSON") ? n0Var.f442193r.size() : 0;
                m2.j("MicroMsg.ImageQueryReportProvider", "reportSearchIfDone >> " + size + ", " + yo.o.f438023a + ", " + size2, null);
                if (!yo.o.f438023a) {
                    fs4.k.f233226h = size;
                    fs4.k kVar = fs4.k.f233219a;
                    kVar.d(size2);
                    kVar.c(size > 0 ? 56 : 57);
                }
            } else {
                Object first = pair.first;
                kotlin.jvm.internal.o.f(first, "first");
                n0Var.getClass();
                ArrayList arrayList = n0Var.f442195t;
                arrayList.clear();
                arrayList.addAll((ArrayList) first);
                Object second = pair.second;
                kotlin.jvm.internal.o.f(second, "second");
                this.f442110d = 1;
                if (n0.A3(n0Var, (ArrayList) second, this) == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return oh5.f0.f319900a;
    }
}
