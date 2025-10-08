package y92;

/* loaded from: classes3.dex */
public final class i1 implements com.tencent.mm.ui.widget.dialog.y0 {

    /* renamed from: d */
    public final /* synthetic */ l1 f433056d;

    public i1(l1 l1Var) {
        this.f433056d = l1Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.y0
    public final void onDismiss() {
        k72.r0 r0Var = (k72.r0) this.f433056d.f433097c.T0(k72.r0.class);
        if (r0Var != null) {
            r0Var.f286877q = null;
            r0Var.f286878r = null;
        }
    }
}
