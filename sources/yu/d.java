package yu;

import java.util.List;
import ph5.c0;
import tw4.g4;
import tw4.o4;

/* loaded from: classes.dex */
public final class d implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f439700d;

    public d(List list) {
        this.f439700d = list;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        int i16 = 0;
        for (Object obj : this.f439700d) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                c0.p();
                throw null;
            }
            g4Var.t(i16, ((a) obj).f439696a, false);
            i16 = i17;
        }
    }
}
