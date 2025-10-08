package y94;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes14.dex */
public class d extends x94.d {
    @Override // x94.d
    public void b(x94.b bVar) {
        RecyclerView recyclerView = bVar.getRecyclerView();
        x94.m mVarA = x94.d.a(bVar);
        if (mVarA instanceof d0) {
            d0 d0Var = (d0) mVarA;
            int adapterPosition = d0Var != null ? d0Var.getAdapterPosition() : -1;
            if (adapterPosition != bVar.S2() && bVar.B2().f421715e) {
                bVar.B2().m();
                if (d0Var != null) {
                    bVar.q4().e(d0Var.f421723e);
                }
            }
            bVar.t();
            for (int i16 = 0; i16 < recyclerView.getChildCount(); i16++) {
                View childAt = recyclerView.getChildAt(i16);
                if (childAt.getTag() != null) {
                    d0 d0Var2 = (d0) bVar.getRecyclerView().v0(childAt);
                    if (d0Var2.getAdapterPosition() == adapterPosition) {
                        d0Var2.m();
                        if (!bVar.B2().f421715e) {
                            d0Var2.f433280h.g();
                        }
                    } else {
                        d0Var2.f433280h.h();
                    }
                }
            }
        }
    }

    @Override // x94.d
    public void c(x94.b bVar) {
        x94.m mVarA = x94.d.a(bVar);
        if (mVarA != null && (mVarA instanceof d0)) {
            if (!bVar.B2().f421715e) {
                if (bVar.u1().b()) {
                    bVar.u4(mVarA.f421723e);
                    mVarA.r(true);
                } else {
                    mVarA.h().j();
                    bVar.B2().m();
                }
            }
            mVarA.m();
            bVar.T1(mVarA.u());
        }
        bVar.q4().c();
    }
}
