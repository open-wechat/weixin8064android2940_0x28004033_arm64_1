package yf3;

import android.os.Message;

/* loaded from: classes7.dex */
public class j5 extends com.tencent.mm.sdk.platformtools.q3 {

    /* renamed from: a */
    public final /* synthetic */ boolean f435659a;

    /* renamed from: b */
    public final /* synthetic */ com.tencent.mm.ui.r9 f435660b;

    public j5(boolean z16, com.tencent.mm.ui.r9 r9Var) {
        this.f435659a = z16;
        this.f435660b = r9Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        int iO = nt0.w1.o();
        boolean z16 = this.f435659a;
        int i16 = z16 ? iO & (-8193) : iO | 8192;
        nt0.n8.b().q().w(34, Integer.valueOf(i16));
        ((lv0.b0) nt0.n8.b().x()).f(new lv0.t(2048, "", "", 0, "", "", "", 0, 0, 0, "", "", "", i16, "", 0, "", 0));
        if (!z16) {
            nz0.k.fa().f350921d.i("facebookfriend", "delete from facebookfriend");
            nt0.n8.b().q().w(65828, "");
            ((com.tencent.mm.storage.q3) nt0.n8.b().s()).k("facebookapp");
            ((com.tencent.mm.storage.k8) nt0.n8.b().v()).R0("facebookapp");
        }
        com.tencent.mm.ui.r9 r9Var = this.f435660b;
        if (r9Var != null) {
            r9Var.onNotifyChange(null, null);
        }
    }
}
