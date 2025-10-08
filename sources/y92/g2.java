package y92;

import com.tencent.mm.R;
import md2.j4;
import tw4.g4;
import tw4.o4;
import x52.nl;
import zd2.d4;

/* loaded from: classes3.dex */
public final class g2 implements o4 {

    /* renamed from: d */
    public final /* synthetic */ k2 f433026d;

    public g2(k2 k2Var) {
        this.f433026d = k2Var;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        g4Var.clear();
        k2 k2Var = this.f433026d;
        g4Var.f(1, k2Var.f433085a.getResources().getString(R.string.jz6));
        if (j4.f304079a.E()) {
            nl nlVar = nl.f420402a;
            if (((Number) ((o32.g) ((oh5.n) nl.G1).getValue()).p()).intValue() == 1 && ((d4) k2Var.f433086b.a(d4.class)).Y == null) {
                g4Var.f(2, k2Var.f433085a.getResources().getString(R.string.df2));
            }
        }
    }
}
