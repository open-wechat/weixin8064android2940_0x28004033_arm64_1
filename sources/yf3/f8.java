package yf3;

import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class f8 implements tw4.o4 {

    /* renamed from: d */
    public final /* synthetic */ o8 f435542d;

    public f8(o8 o8Var) {
        this.f435542d = o8Var;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(tw4.g4 g4Var) {
        o8 o8Var = this.f435542d;
        com.tencent.mm.plugin.profile.l1.fa(o8Var.f435803d.f435374e.C1.getIntent(), 7, 1, o8Var.f435803d.f435374e.K.h1());
        if (com.tencent.mm.storage.d3.d4(o8Var.f435803d.f435374e.K.h1())) {
            g4Var.b(1, R.string.bkj, R.raw.bottomsheet_icon_remarks);
        } else {
            g4Var.b(1, R.string.bf9, R.raw.bottomsheet_icon_remarks);
        }
        g4Var.g(2, o8Var.f435803d.f435374e.K.w2() ? o8Var.f435803d.f435374e.C1.getResources().getString(R.string.bj4) : o8Var.f435803d.f435374e.C1.getResources().getString(R.string.bdj), R.raw.bottomsheet_icon_star);
        if (!com.tencent.mm.storage.d3.d4(o8Var.f435803d.f435374e.K.h1())) {
            g4Var.b(3, R.string.bfn, R.raw.bottomsheet_icon_moment);
        }
        g4Var.b(4, R.string.bgz, R.raw.bottomsheet_icon_transmit);
        g4Var.b(9, R.string.ak6, R.raw.bottomsheet_icon_complain);
        g4Var.g(5, o8Var.f435803d.f435374e.K.r2() ? o8Var.f435803d.f435374e.C1.getString(R.string.bfh) : o8Var.f435803d.f435374e.C1.getString(R.string.bfc), R.raw.bottomsheet_icon_blacklist);
        if (!o8Var.f435803d.f435374e.Y) {
            g4Var.b(6, R.string.ag2, R.raw.bottomsheet_icon_del);
        }
        g4Var.b(7, R.string.bbi, R.raw.bottomsheet_icon_desktop);
    }
}
