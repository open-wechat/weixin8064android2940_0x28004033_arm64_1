package ye2;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.sdk.platformtools.m2;
import n53.g1;
import sf2.j5;
import urgen.ur_54A4.UR_6075;

/* loaded from: classes2.dex */
public final class v implements c75.x {

    /* renamed from: d */
    public final /* synthetic */ p0 f435218d;

    /* renamed from: e */
    public final /* synthetic */ RecyclerView f435219e;

    public v(p0 p0Var, RecyclerView recyclerView) {
        this.f435218d = p0Var;
        this.f435219e = recyclerView;
    }

    @Override // c75.x
    public void y1(c2 adapter, View view, int i16, h3 h3Var) {
        c75.s0 holder = (c75.s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        j5 j5Var = (j5) holder.f20435i;
        boolean z16 = j5Var instanceof af2.a;
        RecyclerView recyclerView = this.f435219e;
        p0 p0Var = this.f435218d;
        if (z16) {
            af2.a aVar = (af2.a) j5Var;
            p0Var.o(aVar, i16);
            Context context = recyclerView.getContext();
            FinderItem feedObject = aVar.getFeedObject();
            String str = aVar.f2892i;
            boolean zH = p0Var.h();
            p0 p0Var2 = this.f435218d;
            kotlin.jvm.internal.o.d(context);
            p0Var2.n(1, context, holder, feedObject, i16, str, zH);
            return;
        }
        if (!(j5Var instanceof af2.c)) {
            m2.j(p0Var.f435182c, "click position=" + i16 + " feed:" + j5Var, null);
            return;
        }
        m2.j(p0Var.f435182c, "click position=" + i16 + ",finderContextId=" + p0Var.f435181b + ",SeeLaterCardFeed:" + j5Var, null);
        Context context2 = recyclerView.getContext();
        FinderItem feedObject2 = ((af2.c) j5Var).getFeedObject();
        int i17 = g1.f308956d;
        String strUR_BC6E = UR_6075.UR_BC6E();
        p0 p0Var3 = this.f435218d;
        kotlin.jvm.internal.o.d(context2);
        p0Var3.n(3, context2, holder, feedObject2, i16, strUR_BC6E, false);
    }
}
