package yx4;

import android.util.Pair;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import oh5.f0;

/* loaded from: classes4.dex */
public final class e extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f440283d;

    /* renamed from: e */
    public /* synthetic */ Object f440284e;

    /* renamed from: f */
    public final /* synthetic */ o f440285f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(o oVar, Continuation continuation) {
        super(2, continuation);
        this.f440285f = oVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        e eVar = new e(this.f440285f, continuation);
        eVar.f440284e = obj;
        return eVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((e) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        yo.n nVar;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f440283d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            x0 x0Var = (x0) this.f440284e;
            Pair pairG = a.f440275a.g(this.f440285f.f440301b, false);
            m2.j("MicroMsg.MediaHistoryQueryHeaderUI", "get result >> " + ((ArrayList) pairG.first).size() + ", " + ((ArrayList) pairG.second).size(), null);
            if (y0.h(x0Var) && (nVar = yo.o.f438025c) != null) {
                Object first = pairG.first;
                kotlin.jvm.internal.o.f(first, "first");
                Object second = pairG.second;
                kotlin.jvm.internal.o.f(second, "second");
                this.f440283d = 1;
                if (nVar.c((ArrayList) first, (ArrayList) second, this) == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return f0.f319900a;
    }
}
