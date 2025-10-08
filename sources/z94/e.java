package z94;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.h3;

/* loaded from: classes14.dex */
public class e extends x94.d {
    public static h3 e(x94.b bVar) {
        View childAt;
        int i16 = 0;
        while (true) {
            if (i16 >= bVar.getRecyclerView().getChildCount()) {
                childAt = null;
                break;
            }
            childAt = bVar.getRecyclerView().getChildAt(i16);
            h3 h3VarV0 = bVar.getRecyclerView().v0(childAt);
            if (childAt.getTag() != null && childAt.getTag().equals("video") && childAt.getTop() > 0 && h3VarV0.getAdapterPosition() >= 0) {
                break;
            }
            i16++;
        }
        if (childAt != null) {
            return bVar.getRecyclerView().v0(childAt);
        }
        return null;
    }

    @Override // x94.d
    public void b(x94.b bVar) {
        RecyclerView recyclerView = bVar.getRecyclerView();
        h3 h3VarE = e(bVar);
        if (h3VarE instanceof d0) {
            d0 d0Var = (d0) h3VarE;
            int iU = d0Var != null ? d0Var.u() : -1;
            if (iU != bVar.S2() && bVar.B2().f421715e) {
                bVar.B2().m();
            }
            bVar.t();
            for (int i16 = 0; i16 < recyclerView.getChildCount(); i16++) {
                View childAt = recyclerView.getChildAt(i16);
                if (childAt.getTag() != null) {
                    d0 d0Var2 = (d0) bVar.getRecyclerView().v0(childAt);
                    if (d0Var2.u() == iU) {
                        d0Var2.s();
                        d0Var2.m();
                        if (!bVar.B2().f421715e) {
                            d0Var2.f442904h.g();
                        }
                    } else {
                        d0Var2.v();
                        d0Var2.f442904h.h();
                    }
                }
            }
        }
    }

    @Override // x94.d
    public void c(x94.b bVar) {
        h3 h3VarE = e(bVar);
        if (h3VarE instanceof d0) {
            d0 d0Var = (d0) h3VarE;
            if (!bVar.B2().f421715e) {
                if (bVar.u1().b()) {
                    d0Var.r(true);
                } else {
                    d0Var.f442904h.j();
                    bVar.B2().m();
                }
            }
            d0Var.m();
            bVar.T1(d0Var.u());
            bVar.q4().c();
        }
    }

    @Override // x94.d
    public void d(x94.b bVar, int i16) {
        View childAt = null;
        for (int i17 = 0; i17 < bVar.getRecyclerView().getChildCount(); i17++) {
            childAt = bVar.getRecyclerView().getChildAt(i17);
            if (bVar.getRecyclerView().t0(childAt) == i16) {
                break;
            }
        }
        if (childAt != null) {
            bVar.getRecyclerView().smoothScrollBy(0, bVar.Y1().e(childAt) - bVar.n4());
        }
    }
}
