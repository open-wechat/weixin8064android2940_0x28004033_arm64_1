package y92;

import android.content.Context;
import android.content.res.Resources;
import com.tencent.mm.R;
import java.util.ArrayList;
import tw4.u7;
import zd2.d4;

/* loaded from: classes3.dex */
public final class f0 implements y45.u1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h0 f433005a;

    public f0(h0 h0Var) {
        this.f433005a = h0Var;
    }

    @Override // y45.u1
    public final void onStatusChange(boolean z16) throws Resources.NotFoundException {
        boolean z17;
        int i16;
        int i17 = 2;
        h0 h0Var = this.f433005a;
        if (!z16) {
            h0Var.g(new ArrayList());
            h0Var.f433043s.setVisibility(0);
            if (h0Var.f433048x == 2) {
                h0Var.b(false);
                i16 = 3;
            } else {
                h0Var.d(false);
                i16 = 1;
            }
            h0Var.f433047w = i16;
            h0Var.k(h0Var.f433032e.m());
            h0Var.e(h0Var.f433047w != h0Var.f433046v);
            return;
        }
        if (h0Var.f()) {
            int i18 = h0Var.f433048x;
            n92.c cVar = h0Var.f433032e;
            if (i18 == 2 || ((d4) cVar.m().a(d4.class)).f443714w.size() < 4) {
                z17 = true;
            } else {
                Context context = h0Var.f433034g;
                u7.m(context, context.getResources().getString(R.string.f47494dm4));
                z17 = false;
            }
            if (z17) {
                if (h0Var.f433048x == 2) {
                    h0Var.l(4, h0Var.a());
                    i17 = 4;
                } else {
                    h0Var.l(2, h0Var.c());
                }
                h0Var.f433047w = i17;
                h0Var.k(cVar.m());
                h0Var.e(h0Var.f433047w != h0Var.f433046v);
                return;
            }
        }
        h0Var.f433042r.setCheck(false);
    }
}
