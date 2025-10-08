package yf3;

import android.os.Message;
import com.tencent.thumbplayer.core.common.TPMediaCodecProfileLevel;
import wq4.rw4;

/* loaded from: classes7.dex */
public class u6 extends com.tencent.mm.sdk.platformtools.q3 {

    /* renamed from: a */
    public final /* synthetic */ boolean f435985a;

    /* renamed from: b */
    public final /* synthetic */ com.tencent.mm.ui.r9 f435986b;

    public u6(boolean z16, com.tencent.mm.ui.r9 r9Var) {
        this.f435985a = z16;
        this.f435986b = r9Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        int iO = nt0.w1.o();
        boolean z16 = this.f435985a;
        nt0.n8.b().q().w(34, Integer.valueOf(z16 ? iO & (-33554433) : iO | TPMediaCodecProfileLevel.HEVCHighTierLevel62));
        rw4 rw4Var = new rw4();
        rw4Var.f409365d = TPMediaCodecProfileLevel.HEVCHighTierLevel62;
        rw4Var.f409366e = !z16 ? 1 : 0;
        ((lv0.b0) nt0.n8.b().x()).f(new s53.h0(39, rw4Var));
        com.tencent.mm.ui.r9 r9Var = this.f435986b;
        if (r9Var != null) {
            r9Var.onNotifyChange(null, null);
        }
    }
}
