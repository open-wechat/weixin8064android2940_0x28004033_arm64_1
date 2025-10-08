package zk2;

import androidx.recyclerview.widget.RecyclerView;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class w3 extends androidx.recyclerview.widget.z0 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a4 f445834c;

    public w3(a4 a4Var) {
        this.f445834c = a4Var;
    }

    @Override // androidx.recyclerview.widget.z0
    public int c(RecyclerView p06, androidx.recyclerview.widget.h3 p16) {
        kotlin.jvm.internal.o.g(p06, "p0");
        kotlin.jvm.internal.o.g(p16, "p1");
        vk2.e eVar = (vk2.e) ph5.n0.Y(this.f445834c.f445398q.f383880i, p16.getAdapterPosition());
        sf2.j5 j5Var = eVar != null ? eVar.f383744a : null;
        return ((j5Var instanceof qd2.m0) && ((qd2.m0) j5Var).f335606v.getInteger(43) == 10) ? androidx.recyclerview.widget.z0.g(0, 0) : androidx.recyclerview.widget.z0.g(3, 0);
    }

    @Override // androidx.recyclerview.widget.z0
    public boolean e() {
        return false;
    }

    @Override // androidx.recyclerview.widget.z0
    public boolean i(RecyclerView recyclerView, androidx.recyclerview.widget.h3 source, androidx.recyclerview.widget.h3 target) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(source, "source");
        kotlin.jvm.internal.o.g(target, "target");
        int adapterPosition = source.getAdapterPosition();
        int adapterPosition2 = target.getAdapterPosition();
        a4 a4Var = this.f445834c;
        vk2.r rVar = a4Var.f445398q;
        rVar.getClass();
        try {
            Collections.swap(rVar.f383880i, adapterPosition, adapterPosition2);
        } catch (Exception e16) {
            j42.c.a(e16, "FinderLiveShoppingEditAdapter,moveProductItem:");
        }
        a4Var.f445398q.notifyItemMoved(adapterPosition, adapterPosition2);
        md2.k4.f304092a.M2(a4Var.f445392h, "onMove from:" + adapterPosition + " - to:" + adapterPosition2);
        vk2.r rVar2 = a4Var.f445398q;
        rVar2.notifyItemRangeChanged(0, rVar2.getItemCount(), 1);
        return true;
    }

    @Override // androidx.recyclerview.widget.z0
    public void l(androidx.recyclerview.widget.h3 p06, int i16) {
        kotlin.jvm.internal.o.g(p06, "p0");
    }
}
