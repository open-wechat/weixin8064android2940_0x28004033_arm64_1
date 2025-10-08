package z42;

import android.view.View;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.assist.m3;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import fk2.x1;
import kotlin.jvm.internal.o;
import oh5.l;
import ph5.b1;
import y42.l0;
import y42.y0;

/* loaded from: classes2.dex */
public final class c extends d {
    @Override // z42.d, y42.k, y42.u2
    public void i(s0 holder, View jumpView, l0 infoEx) {
        o.g(holder, "holder");
        o.g(jumpView, "jumpView");
        o.g(infoEx, "infoEx");
        super.i(holder, jumpView, infoEx);
        View viewFindViewById = jumpView.findViewById(R.id.sxc);
        if (viewFindViewById != null) {
            x1.f(x1.f230685a, viewFindViewById, "finder_feed_avatar", null, 0, b1.d(new l("if_living", 1)), null, 44, null);
        }
    }

    @Override // z42.d, y42.o, y42.k
    public void s(s0 holder, View jumpView, l0 infoEx) {
        o.g(holder, "holder");
        o.g(jumpView, "jumpView");
        o.g(infoEx, "infoEx");
        BaseFinderFeed baseFinderFeed = infoEx.f429616f;
        y0 y0Var = infoEx.S;
        if (baseFinderFeed != null && y0Var != null) {
            m3.f96899a.a(holder, baseFinderFeed, y0Var.c(), 5, y0Var.b(holder), true, 1);
        }
        super.s(holder, jumpView, infoEx);
    }
}
