package y62;

import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.en1;

/* loaded from: classes.dex */
public final class yn extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f432266d;

    /* renamed from: e */
    public final /* synthetic */ zn f432267e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yn(zn znVar, Continuation continuation) {
        super(2, continuation);
        this.f432267e = znVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new yn(this.f432267e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((yn) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        com.tencent.mm.plugin.finder.live.widget.zs zsVarO3;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f432266d;
        zn znVar = this.f432267e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f432266d = 1;
            if (zn.N3(znVar, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        en1 en1Var = znVar.f432358n;
        if (en1Var != null && (zsVarO3 = znVar.O3()) != null) {
            LinkedList list = en1Var.getList(1);
            kotlin.jvm.internal.o.f(list, "getItem_list(...)");
            zsVarO3.K = list;
            ((com.tencent.mm.plugin.finder.live.widget.qs) ((oh5.n) zsVarO3.U).getValue()).notifyDataSetChanged();
            zsVarO3.V();
        }
        return oh5.f0.f319900a;
    }
}
