package yo;

import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class l extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ ArrayList f437999d;

    /* renamed from: e */
    public final /* synthetic */ ArrayList f438000e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(ArrayList arrayList, ArrayList arrayList2, Continuation continuation) {
        super(2, continuation);
        this.f437999d = arrayList;
        this.f438000e = arrayList2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new l(this.f437999d, this.f438000e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        l lVar = (l) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        lVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ArrayList arrayList = this.f438000e;
        ArrayList arrayList2 = this.f437999d;
        arrayList2.addAll(arrayList);
        fs4.l.f233247h = arrayList2.size();
        r0.f438043a.j(arrayList2);
        return oh5.f0.f319900a;
    }
}
