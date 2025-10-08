package yf3;

/* loaded from: classes7.dex */
public class m5 implements com.tencent.mm.sdk.platformtools.d4 {

    /* renamed from: d */
    public final /* synthetic */ boolean f435745d;

    /* renamed from: e */
    public final /* synthetic */ com.tencent.mm.ui.r9 f435746e;

    /* renamed from: f */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.r3 f435747f;

    public m5(boolean z16, com.tencent.mm.ui.r9 r9Var, com.tencent.mm.ui.widget.dialog.r3 r3Var) {
        this.f435745d = z16;
        this.f435746e = r9Var;
        this.f435747f = r3Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        int iO = nt0.w1.o();
        boolean z16 = this.f435745d;
        int i16 = z16 ? iO & (-32769) : iO | 32768;
        nt0.n8.b().q().w(34, Integer.valueOf(i16));
        ((lv0.b0) nt0.n8.b().x()).f(new lv0.t(2048, "", "", 0, "", "", "", 0, 0, 0, "", "", "", i16, "", 0, "", 0));
        if (!z16) {
            o5.e();
        }
        com.tencent.mm.ui.r9 r9Var = this.f435746e;
        if (r9Var != null) {
            r9Var.onNotifyChange(null, null);
        }
        com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f435747f;
        if (r3Var == null) {
            return true;
        }
        r3Var.dismiss();
        return true;
    }
}
