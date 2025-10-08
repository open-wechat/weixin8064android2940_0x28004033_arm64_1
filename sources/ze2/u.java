package ze2;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import bv4.n0;
import c75.s0;
import com.tencent.mm.R;
import lq1.v;

/* loaded from: classes2.dex */
public final class u extends n {

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.plugin.finder.megavideo.topstory.flow.e f444459e;

    public u(com.tencent.mm.plugin.finder.megavideo.topstory.flow.e eVar) {
        this.f444459e = eVar;
    }

    @Override // ze2.n, c75.r
    public int e() {
        return R.layout.dkd;
    }

    @Override // ze2.n, c75.r
    public void i(RecyclerView recyclerView, s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
        super.i(recyclerView, holder, i16);
        View viewN = holder.n(R.id.f43045yg);
        kq1.a aVar = (kq1.a) ((v) n0.c(v.class));
        aVar.pe(viewN, "watch_later_area_expand");
        aVar.xd(viewN, 40, 1, true);
        aVar.da(viewN, new s(this));
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0043  */
    @Override // ze2.n, c75.r
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void h(c75.s0 r21, af2.b r22, int r23, int r24, boolean r25, java.util.List r26) {
        /*
            Method dump skipped, instructions count: 279
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ze2.u.h(c75.s0, af2.b, int, int, boolean, java.util.List):void");
    }

    @Override // ze2.n
    public void o(s0 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        super.o(holder);
        View viewN = holder.n(R.id.f43045yg);
        if (viewN != null) {
            viewN.setOnClickListener(new t(this, holder));
        }
    }
}
