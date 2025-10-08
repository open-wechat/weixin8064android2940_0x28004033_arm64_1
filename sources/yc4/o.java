package yc4;

import android.content.Context;
import android.os.SystemClock;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.dialog.r3;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.h0;
import kotlinx.coroutines.e1;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.x0;
import oh5.f0;
import z75.d0;

/* loaded from: classes12.dex */
public final class o extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f434768d;

    /* renamed from: e */
    public Object f434769e;

    /* renamed from: f */
    public int f434770f;

    /* renamed from: g */
    public /* synthetic */ Object f434771g;

    /* renamed from: h */
    public final /* synthetic */ String f434772h;

    /* renamed from: i */
    public final /* synthetic */ long f434773i;

    /* renamed from: m */
    public final /* synthetic */ boolean f434774m;

    /* renamed from: n */
    public final /* synthetic */ Context f434775n;

    /* renamed from: o */
    public final /* synthetic */ di5.p f434776o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(String str, long j16, boolean z16, Context context, di5.p pVar, Continuation continuation) {
        super(2, continuation);
        this.f434772h = str;
        this.f434773i = j16;
        this.f434774m = z16;
        this.f434775n = context;
        this.f434776o = pVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        o oVar = new o(this.f434772h, this.f434773i, this.f434774m, this.f434775n, this.f434776o, continuation);
        oVar.f434771g = obj;
        return oVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((o) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        h0 h0Var;
        e1 e1Var;
        kotlin.jvm.internal.c0 c0Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f434770f;
        String str = this.f434772h;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            x0 x0Var = (x0) this.f434771g;
            kotlin.jvm.internal.c0 c0Var2 = new kotlin.jvm.internal.c0();
            h0Var = new h0();
            e1 e1VarB = kotlinx.coroutines.l.b(x0Var, null, null, new n(c0Var2, h0Var, this.f434775n, null), 3, null);
            s95.n nVar = (s95.n) n0.c(s95.n.class);
            this.f434771g = c0Var2;
            this.f434768d = h0Var;
            this.f434769e = e1VarB;
            this.f434770f = 1;
            Object objDa = ((d0) nVar).da(str, this);
            if (objDa == aVar) {
                return aVar;
            }
            e1Var = e1VarB;
            c0Var = c0Var2;
            obj = objDa;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            e1Var = (e1) this.f434769e;
            h0Var = (h0) this.f434768d;
            c0Var = (kotlin.jvm.internal.c0) this.f434771g;
            ResultKt.throwOnFailure(obj);
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        c0Var.f292771d = true;
        o2.a(e1Var, null, 1, null);
        r3 r3Var = (r3) h0Var.f292782d;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        StringBuilder sb6 = new StringBuilder("checkUseNew: getILinkModeRet ");
        sb6.append(zBooleanValue);
        sb6.append(", cost ");
        boolean z16 = x8.f182599a;
        sb6.append(SystemClock.elapsedRealtime() - this.f434773i);
        m2.j("MicroMsg.ILinkVoIP.ILinkSdkKtHelper", sb6.toString(), null);
        if (!zBooleanValue) {
            this.f434776o.invoke(Boolean.FALSE, Boolean.valueOf(v.fa().f166574a.f166416w));
        } else if (((s95.o) n0.c(s95.o.class)).P2()) {
            ((s95.o) n0.c(s95.o.class)).M3(str, ph5.c0.d(str), this.f434774m);
        } else {
            bv4.m mVarC = n0.c(s95.m.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            s95.m.l8((s95.m) mVarC, this.f434775n, ph5.b0.c(str), this.f434774m, "", true, false, 32, null);
        }
        return f0.f319900a;
    }
}
