package yf3;

/* loaded from: classes7.dex */
public class k5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.r3 f435691d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.sdk.platformtools.q3 f435692e;

    public k5(com.tencent.mm.ui.widget.dialog.r3 r3Var, com.tencent.mm.sdk.platformtools.q3 q3Var) {
        this.f435691d = r3Var;
        this.f435692e = q3Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f435691d;
        if (r3Var != null) {
            r3Var.dismiss();
            this.f435692e.sendEmptyMessage(0);
        }
    }
}
