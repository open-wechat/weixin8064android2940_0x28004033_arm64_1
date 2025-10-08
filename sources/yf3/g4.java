package yf3;

import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class g4 implements tw4.o4 {

    /* renamed from: d */
    public final /* synthetic */ b5 f435561d;

    public g4(b5 b5Var) {
        this.f435561d = b5Var;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(tw4.g4 g4Var) {
        b5 b5Var = this.f435561d;
        vj.o oVar = b5Var.f435398g;
        if (oVar != null && oVar.P0()) {
            g4Var.a(1, R.string.bgy);
            g4Var.a(4, R.string.bcm);
            g4Var.a(5, R.string.bbi);
            return;
        }
        vj.o oVar2 = b5Var.f435398g;
        if (oVar2 != null && oVar2.O0()) {
            g4Var.a(5, R.string.bbi);
            return;
        }
        g4Var.a(1, R.string.bgy);
        g4Var.a(2, R.string.bbv);
        if (!nt0.b2.Z(b5Var.f435397f.h1())) {
            g4Var.a(3, R.string.ak6);
            g4Var.a(4, R.string.bcm);
        }
        g4Var.a(5, R.string.bbi);
    }
}
