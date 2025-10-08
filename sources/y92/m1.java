package y92;

import com.tencent.mm.R;
import qb2.h4;
import tw4.g4;
import tw4.o4;
import zd2.d4;

/* loaded from: classes3.dex */
public final class m1 implements o4 {

    /* renamed from: d */
    public final /* synthetic */ r1 f433115d;

    public m1(r1 r1Var) {
        this.f433115d = r1Var;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        g4Var.clear();
        r1 r1Var = this.f433115d;
        h4 h4Var = ((d4) r1Var.f433172b.a(d4.class)).Y;
        boolean z16 = false;
        if (h4Var != null && h4Var.f334440g == 2) {
            z16 = true;
        }
        if (!z16) {
            g4Var.f(1, r1Var.f433171a.getResources().getString(R.string.jz6));
        }
        if (((zd2.v0) r1Var.f433172b.a(zd2.v0.class)).I && r1Var.f433179i) {
            g4Var.f(2, r1Var.f433171a.getResources().getString(R.string.lmr));
        }
    }
}
