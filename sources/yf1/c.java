package yf1;

import com.tencent.mm.modelavatar.q0;
import com.tencent.mm.vfs.r6;

/* loaded from: classes13.dex */
public abstract class c extends pe0.l {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(ct4.r pipeline) {
        super(pipeline);
        kotlin.jvm.internal.o.g(pipeline, "pipeline");
    }

    @Override // ct4.f, ct4.t
    public void c() {
        super.c();
        f(b.f435295d);
    }

    @dt4.a
    public ft4.b handleAvatarImgFlag(ct4.z state, e action) {
        kotlin.jvm.internal.o.g(state, "state");
        kotlin.jvm.internal.o.g(action, "action");
        r6 r6Var = (r6) state.i("Common_TempFolder");
        q0 q0Var = action.f435300b;
        if (q0Var == null) {
            return new ct4.v(null, 1, null);
        }
        String strE = q0Var.e();
        kotlin.jvm.internal.o.f(strE, "getUsername(...)");
        return new wf1.a(strE, r6Var);
    }

    @Override // pe0.l, ct4.f
    public String i() {
        return h().k("Common_ImageKey");
    }
}
