package zx;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.d8;
import com.tencent.mm.ui.widget.dialog.r3;
import gf5.k40;
import gf5.n40;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.f3;
import kotlinx.coroutines.p1;
import org.json.JSONObject;
import ox.o1;
import ox.y1;

/* loaded from: classes8.dex */
public final class s0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f447856d;

    /* renamed from: e */
    public final /* synthetic */ JSONObject f447857e;

    /* renamed from: f */
    public final /* synthetic */ r3 f447858f;

    /* renamed from: g */
    public final /* synthetic */ t0 f447859g;

    /* renamed from: h */
    public final /* synthetic */ Context f447860h;

    /* renamed from: i */
    public final /* synthetic */ y1 f447861i;

    /* renamed from: m */
    public final /* synthetic */ JSONObject f447862m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(JSONObject jSONObject, r3 r3Var, t0 t0Var, Context context, y1 y1Var, JSONObject jSONObject2, Continuation continuation) {
        super(2, continuation);
        this.f447857e = jSONObject;
        this.f447858f = r3Var;
        this.f447859g = t0Var;
        this.f447860h = context;
        this.f447861i = y1Var;
        this.f447862m = jSONObject2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new s0(this.f447857e, this.f447858f, this.f447859g, this.f447860h, this.f447861i, this.f447862m, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((s0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f447856d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            k40 k40Var = new k40();
            JSONObject jSONObject = this.f447857e;
            k40Var.c(d8.b(jSONObject.optString("productId")));
            k40Var.f241528m = jSONObject.optString("passBuffer");
            k40Var.f241529n[7] = true;
            o1 o1Var = (o1) bv4.n0.c(o1.class);
            this.f447856d = 1;
            obj = ((nx.l) o1Var).Ta(k40Var, 5, false, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return oh5.f0.f319900a;
            }
            ResultKt.throwOnFailure(obj);
        }
        n40 n40Var = (n40) obj;
        kotlinx.coroutines.o0 o0Var = p1.f293214a;
        f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
        r0 r0Var = new r0(this.f447858f, n40Var, this.f447859g, this.f447857e, this.f447860h, this.f447861i, this.f447862m, null);
        this.f447856d = 2;
        if (kotlinx.coroutines.l.g(f3Var, r0Var, this) == aVar) {
            return aVar;
        }
        return oh5.f0.f319900a;
    }
}
