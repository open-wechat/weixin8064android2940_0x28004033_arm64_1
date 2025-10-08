package zk2;

import com.tencent.mm.view.MMPAGView;

/* loaded from: classes3.dex */
public final class h6 implements s65.v1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j6 f445549d;

    public h6(j6 j6Var) {
        this.f445549d = j6Var;
    }

    @Override // s65.v1
    public void a(MMPAGView mMPAGView) {
        j6 j6Var = this.f445549d;
        j6Var.s().setVisibility(0);
        if (mMPAGView != null) {
            mMPAGView.i(this);
            j6Var.t(mMPAGView);
        }
    }

    @Override // s65.v1
    public void b(MMPAGView mMPAGView) {
    }

    @Override // s65.v1
    public void c(MMPAGView mMPAGView) {
        j6 j6Var = this.f445549d;
        j6Var.s().setVisibility(0);
        if (mMPAGView != null) {
            mMPAGView.i(this);
            j6Var.t(mMPAGView);
        }
    }

    @Override // s65.v1
    public void e(MMPAGView mMPAGView) {
    }
}
