package yp3;

import com.tencent.mm.plugin.setting.ui.setting.cg;

/* loaded from: classes9.dex */
public class s implements cg {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i90.s0 f438390a;

    public s(i90.s0 s0Var) {
        this.f438390a = s0Var;
    }

    @Override // com.tencent.mm.plugin.setting.ui.setting.cg
    public void a(boolean z16) {
        i90.s0 s0Var = this.f438390a;
        if (z16) {
            s0Var.onSuccess();
        } else {
            s0Var.a();
        }
    }
}
