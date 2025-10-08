package yf3;

import android.content.Context;
import android.os.Message;

/* loaded from: classes7.dex */
public class x5 extends com.tencent.mm.sdk.platformtools.q3 {

    /* renamed from: a */
    public final /* synthetic */ boolean f436068a;

    /* renamed from: b */
    public final /* synthetic */ Context f436069b;

    /* renamed from: c */
    public final /* synthetic */ com.tencent.mm.ui.r9 f436070c;

    public x5(boolean z16, Context context, com.tencent.mm.ui.r9 r9Var) {
        this.f436068a = z16;
        this.f436069b = context;
        this.f436070c = r9Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        boolean z16 = this.f436068a;
        if (z16) {
            b6.d(true);
        }
        int iO = nt0.w1.o();
        int i16 = z16 ? iO & (-17) : iO | 16;
        nt0.n8.b().q().w(34, Integer.valueOf(i16));
        ((lv0.b0) nt0.n8.b().x()).f(new lv0.t(2048, "", "", 0, "", "", "", 0, 0, 0, "", "", "", i16, "", 0, "", 0));
        if (!z16) {
            b6.a(this.f436069b);
        }
        com.tencent.mm.ui.r9 r9Var = this.f436070c;
        if (r9Var != null) {
            r9Var.onNotifyChange(null, null);
        }
    }
}
