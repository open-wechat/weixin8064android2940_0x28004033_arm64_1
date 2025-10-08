package z12;

import com.tencent.mm.R;
import tw4.g4;
import tw4.o4;

/* loaded from: classes2.dex */
public final class d implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f441032d;

    public d(g gVar) {
        this.f441032d = gVar;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        if (g4Var.z()) {
            g gVar = this.f441032d;
            boolean zM = gVar.m();
            if (gVar.l() || !gVar.t()) {
                return;
            }
            g4Var.l(20005, gVar.f441035d.getResources().getString(R.string.f47587dy4), R.raw.icons_outlined_report_problem, zM);
        }
    }
}
