package z94;

import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes14.dex */
public class a0 implements d4 {

    /* renamed from: d */
    public final /* synthetic */ c0 f442898d;

    public a0(c0 c0Var) {
        this.f442898d = c0Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        c0 c0Var = this.f442898d;
        c0Var.z();
        c0Var.F.d();
        return false;
    }
}
