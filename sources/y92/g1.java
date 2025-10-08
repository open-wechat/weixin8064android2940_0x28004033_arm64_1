package y92;

import android.content.res.Resources;
import com.tencent.mm.R;
import tw4.g4;
import tw4.o4;

/* loaded from: classes3.dex */
public final class g1 implements o4 {

    /* renamed from: d */
    public final /* synthetic */ l1 f433025d;

    public g1(l1 l1Var) {
        this.f433025d = l1Var;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        Resources resources;
        int i16;
        g4Var.clear();
        l1 l1Var = this.f433025d;
        if (((zd2.x0) l1Var.f433097c.P0(zd2.x0.class)).N3()) {
            resources = l1Var.f433095a.getResources();
            i16 = R.string.nl9;
        } else {
            resources = l1Var.f433095a.getResources();
            i16 = R.string.dxj;
        }
        g4Var.f(1, resources.getString(i16));
    }
}
