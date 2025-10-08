package yf3;

import android.app.ProgressDialog;
import com.tencent.thumbplayer.core.common.TPMediaCodecProfileLevel;
import wq4.rw4;

/* loaded from: classes7.dex */
public class s5 implements com.tencent.mm.sdk.platformtools.d4 {

    /* renamed from: d */
    public final /* synthetic */ ProgressDialog f435929d;

    /* renamed from: e */
    public final /* synthetic */ boolean f435930e;

    /* renamed from: f */
    public final /* synthetic */ com.tencent.mm.ui.r9 f435931f;

    public s5(ProgressDialog progressDialog, boolean z16, com.tencent.mm.ui.r9 r9Var) {
        this.f435929d = progressDialog;
        this.f435930e = z16;
        this.f435931f = r9Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        int i16;
        ProgressDialog progressDialog = this.f435929d;
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
        int iO = nt0.w1.o();
        boolean z16 = this.f435930e;
        if (z16) {
            i16 = iO & (-16777217);
        } else {
            i16 = iO | TPMediaCodecProfileLevel.HEVCMainTierLevel62;
            nt0.n8.b().q().w(286722, "");
            nt0.n8.b().q().w(286721, "");
            nt0.n8.b().q().w(286723, "");
        }
        nt0.n8.b().q().w(34, Integer.valueOf(i16));
        rw4 rw4Var = new rw4();
        rw4Var.f409365d = TPMediaCodecProfileLevel.HEVCMainTierLevel62;
        rw4Var.f409366e = !z16 ? 1 : 0;
        ((lv0.b0) nt0.n8.b().x()).f(new s53.h0(39, rw4Var));
        com.tencent.mm.ui.r9 r9Var = this.f435931f;
        if (r9Var == null) {
            return false;
        }
        r9Var.onNotifyChange(null, null);
        return false;
    }
}
