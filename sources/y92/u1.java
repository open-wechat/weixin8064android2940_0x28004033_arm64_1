package y92;

import android.app.Activity;
import android.content.Context;
import com.tencent.mm.ui.tools.z3;

/* loaded from: classes3.dex */
public final class u1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ Context f433198d;

    /* renamed from: e */
    public final /* synthetic */ z1 f433199e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u1(Context context, z1 z1Var) {
        super(0);
        this.f433198d = context;
        this.f433199e = z1Var;
    }

    @Override // di5.a
    public Object invoke() {
        Context context = this.f433198d;
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
        z3 z3Var = new z3((Activity) context);
        z3Var.f197543b = new t1(this.f433199e);
        return z3Var;
    }
}
