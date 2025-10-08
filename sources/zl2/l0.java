package zl2;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.assist.m9;
import com.tencent.mm.plugin.finder.assist.r8;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.r3;
import tw4.u7;
import wq4.zj2;

/* loaded from: classes2.dex */
public final class l0 implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ o0 f446100a;

    public l0(o0 o0Var) {
        this.f446100a = o0Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        m2.j("FinderSafePreCheckUIC", "[checkRealName] end, errType:" + fVar.f66520a + " errCode:" + fVar.f66521b + " last_verify_result:" + ((zj2) fVar.f66523d).getInteger(2), null);
        o0 o0Var = this.f446100a;
        r3 r3Var = o0Var.f446127n;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        o0Var.f446127n = null;
        boolean z16 = ((zj2) fVar.f66523d).getInteger(2) == 1;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (z16) {
            m9 m9Var = new m9(true, false, null, 6, null);
            r8 r8Var = o0Var.f446124h;
            if (r8Var == null) {
                return null;
            }
            o0Var.f446125i = m9Var;
            r8Var.c(m9Var);
        } else {
            u7.g(o0Var.getContext(), o0Var.getString(R.string.ewm));
        }
        return f0Var;
    }
}
