package z75;

import com.tencent.mm.app.k2;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class i0 extends k2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j0 f442605d;

    public i0(j0 j0Var) {
        this.f442605d = j0Var;
    }

    @Override // com.tencent.mm.app.l2
    public void onAppBackground(String str) {
        m2.j("vqm", "onAppBackground ...", null);
        this.f442605d.f442611a = true;
    }

    @Override // com.tencent.mm.app.l2
    public void onAppForeground(String str) {
        m2.j("vqm", "onAppForeground ...", null);
        j0 j0Var = this.f442605d;
        if (j0Var.f442611a) {
            j0Var.f442611a = false;
        }
    }
}
