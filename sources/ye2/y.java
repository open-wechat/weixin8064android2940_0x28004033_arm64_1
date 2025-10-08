package ye2;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.feed.model.internal.DataBuffer;
import xm2.f7;

/* loaded from: classes2.dex */
public final class y implements f7 {

    /* renamed from: a */
    public final /* synthetic */ p0 f435224a;

    public y(p0 p0Var) {
        this.f435224a = p0Var;
    }

    @Override // xm2.f7
    public boolean a() {
        return true;
    }

    @Override // xm2.f7
    public ym2.a0 b() {
        x xVar = new x();
        p0 p0Var = this.f435224a;
        p0Var.B = xVar;
        com.tencent.mm.plugin.finder.megavideo.topstory.flow.f fVar = p0Var.B;
        kotlin.jvm.internal.o.d(fVar);
        return new com.tencent.mm.plugin.finder.megavideo.topstory.flow.b(fVar);
    }

    @Override // xm2.f7
    public boolean c() {
        return true;
    }

    @Override // xm2.f7
    public RecyclerView d() {
        b bVar = this.f435224a.f435184e;
        kotlin.jvm.internal.o.d(bVar);
        return ((f1) bVar).getRecyclerView();
    }

    @Override // xm2.f7
    public DataBuffer getData() {
        return this.f435224a.j().getDataListJustForAdapter();
    }
}
