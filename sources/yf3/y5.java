package yf3;

/* loaded from: classes7.dex */
public class y5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.r3 f436095d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.sdk.platformtools.q3 f436096e;

    public y5(com.tencent.mm.ui.widget.dialog.r3 r3Var, com.tencent.mm.sdk.platformtools.q3 q3Var) {
        this.f436095d = r3Var;
        this.f436096e = q3Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f436095d;
        if (r3Var != null) {
            r3Var.dismiss();
            this.f436096e.sendEmptyMessage(0);
        }
    }
}
