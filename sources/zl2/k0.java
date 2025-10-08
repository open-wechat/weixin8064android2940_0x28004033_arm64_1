package zl2;

import com.tencent.mm.plugin.finder.assist.m9;
import com.tencent.mm.plugin.finder.assist.r8;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.r3;

/* loaded from: classes2.dex */
public final class k0 implements r8 {

    /* renamed from: a */
    public final /* synthetic */ o0 f446098a;

    public k0(o0 o0Var) {
        this.f446098a = o0Var;
    }

    @Override // com.tencent.mm.plugin.finder.assist.r8
    public void c(m9 result) {
        r8 r8Var;
        kotlin.jvm.internal.o.g(result, "result");
        StringBuilder sb6 = new StringBuilder("[checkFinderUtils] end result:");
        boolean z16 = result.f96919a;
        sb6.append(z16);
        m2.j("FinderSafePreCheckUIC", sb6.toString(), null);
        o0 o0Var = this.f446098a;
        r3 r3Var = o0Var.f446127n;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        o0Var.f446127n = null;
        if (!z16 || (r8Var = o0Var.f446124h) == null) {
            return;
        }
        o0Var.f446125i = result;
        r8Var.c(result);
    }
}
