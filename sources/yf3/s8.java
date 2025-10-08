package yf3;

import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class s8 implements tw4.o4 {

    /* renamed from: d */
    public final /* synthetic */ t8 f435936d;

    public s8(t8 t8Var) {
        this.f435936d = t8Var;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(tw4.g4 g4Var) {
        t8 t8Var = this.f435936d;
        if (!t8Var.f435964d) {
            if (com.tencent.mm.storage.d3.d4(t8Var.f435966f.f435374e.K.h1())) {
                g4Var.b(1, R.string.bkj, R.raw.bottomsheet_icon_remarks);
            } else {
                g4Var.b(1, R.string.bf9, R.raw.bottomsheet_icon_remarks);
            }
        }
        if (t8Var.f435965e) {
            return;
        }
        if (t8Var.f435966f.f435374e.K.r2()) {
            g4Var.b(8, R.string.bfh, R.raw.bottomsheet_icon_blacklist);
        } else {
            if (com.tencent.mm.storage.d3.u4(t8Var.f435966f.f435374e.K.h1())) {
                return;
            }
            g4Var.b(5, R.string.bfc, R.raw.bottomsheet_icon_blacklist);
        }
    }
}
