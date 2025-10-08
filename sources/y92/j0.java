package y92;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import org.json.JSONException;
import yc2.f4;

/* loaded from: classes3.dex */
public final class j0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f433068d;

    /* renamed from: e */
    public final /* synthetic */ k0 f433069e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(k0 k0Var, Continuation continuation) {
        super(2, continuation);
        this.f433069e = k0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j0(this.f433069e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((j0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException {
        l92.a aVar;
        Object next;
        Integer num;
        String str;
        uh5.a aVar2 = uh5.a.f373049d;
        int i16 = this.f433068d;
        k0 k0Var = this.f433069e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            if (((zd2.x0) k0Var.f433076h.a(zd2.x0.class)).S3() && (aVar = k0Var.f433081p) != null) {
                Set setEntrySet = k0Var.f433079n.entrySet();
                kotlin.jvm.internal.o.f(setEntrySet, "<get-entries>(...)");
                Iterator it = setEntrySet.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (kotlin.jvm.internal.o.b(((l92.a) ((Map.Entry) next).getValue()).b(), aVar.b())) {
                        break;
                    }
                }
                Map.Entry entry = (Map.Entry) next;
                if (entry == null || (num = (Integer) entry.getKey()) == null) {
                    num = 0;
                }
                int iIntValue = num.intValue();
                qa2.s sVar = qa2.s.f334078a;
                f4 f4Var = f4.f433873q;
                xd2.p pVar = aVar.f296806a;
                if (pVar == null || (str = pVar.f422721c) == null) {
                    str = "";
                }
                sVar.f(f4Var, str, aVar.f296807b.f296835e, iIntValue);
            }
            wa2.o0 o0Var = k0Var.f433077i;
            HashMap map = k0Var.f433079n;
            this.f433068d = 1;
            obj = o0Var.M(map, this);
            if (obj == aVar2) {
                return aVar2;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        if (((Boolean) obj).booleanValue()) {
            k0Var.a();
        }
        return oh5.f0.f319900a;
    }
}
