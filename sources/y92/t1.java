package y92;

import com.tencent.mm.ui.tools.w3;

/* loaded from: classes3.dex */
public final class t1 implements w3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z1 f433187d;

    public t1(z1 z1Var) {
        this.f433187d = z1Var;
    }

    @Override // com.tencent.mm.ui.tools.w3
    public final void n2(int i16, boolean z16) {
        z1 z1Var = this.f433187d;
        if (i16 > 0) {
            v72.m1 m1Var = z1Var.K;
            if (m1Var != null) {
                m1Var.f379873w.animate().translationY(-is4.a.b(z1Var.f111497e, 64)).setDuration(240L).start();
                return;
            } else {
                kotlin.jvm.internal.o.o("uiBinding");
                throw null;
            }
        }
        v72.m1 m1Var2 = z1Var.K;
        if (m1Var2 != null) {
            m1Var2.f379873w.animate().translationY(0.0f).setDuration(240L).start();
        } else {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
    }
}
