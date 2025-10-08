package zk2;

import com.tencent.mm.ui.MMActivity;
import qb2.dd;
import qb2.nc;
import wq4.fn2;
import wq4.ms0;

/* loaded from: classes.dex */
public final class c4 implements y45.u1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b5 f445448a;

    public c4(b5 b5Var) {
        this.f445448a = b5Var;
    }

    @Override // y45.u1
    public final void onStatusChange(boolean z16) {
        b5 b5Var = this.f445448a;
        b4 b4Var = new b4(b5Var);
        b5Var.getClass();
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        kotlinx.coroutines.h2 h2Var = kotlinx.coroutines.h2.f293122d;
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        kotlinx.coroutines.q2 q2VarD = kotlinx.coroutines.l.d(h2Var, kotlinx.coroutines.internal.b0.f293133a, null, new x4(h0Var, b5Var, null), 2, null);
        nc ncVar = nc.f334681a;
        tb2.e eVar = b5Var.f445417i;
        dd ddVarK = ncVar.k(eVar);
        if (ddVarK != null) {
            MMActivity mMActivity = b5Var.f445416h;
            long j16 = ((zd2.x0) eVar.a(zd2.x0.class)).f444317q.getLong(0);
            long j17 = ((zd2.x0) eVar.a(zd2.x0.class)).f444313m;
            String str = ((zd2.v0) eVar.a(zd2.v0.class)).f444185n;
            ms0 ms0Var = new ms0();
            fn2 fn2Var = new fn2();
            fn2Var.set(0, Integer.valueOf(z16 ? 1 : 0));
            ms0Var.set(1, j42.b.a(fn2Var));
            ms0Var.set(0, 112);
            ((qb2.e4) ddVarK).W(mMActivity, j16, j17, str, ms0Var, new w4(q2VarD, h0Var, b4Var, z16));
        }
    }
}
