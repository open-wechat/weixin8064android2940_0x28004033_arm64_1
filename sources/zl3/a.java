package zl3;

import java.util.HashSet;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import yq4.n0;
import yq4.s;

/* loaded from: classes9.dex */
public final class a extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f446159d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f446160e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ b f446161f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(boolean z16, List list, b bVar, Continuation continuation) {
        super(2, continuation);
        this.f446159d = z16;
        this.f446160e = list;
        this.f446161f = bVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a(this.f446159d, this.f446160e, this.f446161f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        a aVar = (a) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        aVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        boolean z16 = this.f446159d;
        List<s> list = this.f446160e;
        b bVar = this.f446161f;
        if (!z16 && list.isEmpty() && bVar.f446166h.isEmpty()) {
            bVar.f446162d.postValue(null);
        } else {
            for (s sVar : list) {
                n0 n0Var = sVar.f438807d;
                if (n0Var != null) {
                    long j16 = bVar.f446164f;
                    long j17 = sVar.f438809f;
                    if (j16 > j17) {
                        bVar.f446164f = j17;
                    }
                    cm3.i iVarI = cm3.l.E.i(n0Var);
                    if (iVarI != null) {
                        xl3.d.c(iVarI.f25290o, iVarI);
                        String strE = iVarI.e();
                        HashSet hashSet = bVar.f446165g;
                        if (!hashSet.contains(strE)) {
                            hashSet.add(strE);
                            bVar.f446166h.add(new vl3.g(n0Var));
                        }
                    }
                }
            }
            bVar.f446162d.postValue(bVar.f446166h);
        }
        return f0.f319900a;
    }
}
