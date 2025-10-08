package yo;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import mh4.c1;
import vj.t7;

/* loaded from: classes3.dex */
public final class p {

    /* renamed from: a, reason: collision with root package name */
    public static final p f438032a = new p();

    /* renamed from: b, reason: collision with root package name */
    public static t7 f438033b;

    public final void a(long j16, String str, Context context, int i16) {
        kotlin.jvm.internal.o.g(context, "context");
        if (f438033b != null) {
            m2.j("MicroMsg.ImageQueryComposeOp", "dealImageSearch: " + j16 + ", fromSource: " + i16, null);
            i8 i8VarN = sn0.g0.U0.n(str, j16);
            if (i8VarN == null) {
                m2.e("MicroMsg.ImageQueryComposeOp", "dealImageSearch msgInfo is null", null);
                return;
            }
            c1 c1Var = new c1();
            c1Var.f305042a = System.currentTimeMillis();
            c1Var.f305043b = context;
            c1Var.f305044c = i8VarN;
            c1Var.f305045d = i16 == 0 ? 3 : 2;
            ((com.tencent.mm.plugin.websearch.t0) ((mh4.t0) bv4.n0.c(mh4.t0.class))).Ma(c1Var);
        }
    }
}
