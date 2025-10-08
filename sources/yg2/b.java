package yg2;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import androidx.recyclerview.widget.c2;
import c75.c;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import kotlin.jvm.internal.o;
import ph5.n0;
import wq4.ry3;

/* loaded from: classes2.dex */
public abstract class b {
    public final ArrayList a(int i16, int i17, RecyclerView recyclerView, WxRecyclerAdapter wxRecyclerAdapter) {
        ry3 ry3Var;
        ArrayList arrayList = new ArrayList();
        if (i16 <= i17) {
            while (true) {
                c cVar = (c) n0.Y(wxRecyclerAdapter.getData(), i16);
                if (cVar != null) {
                    boolean z16 = false;
                    if (cVar instanceof vg2.b) {
                        vg2.b bVar = (vg2.b) cVar;
                        ry3Var = bVar.f381535s;
                        ry3 ry3Var2 = new ry3();
                        ry3Var2.set(0, Long.valueOf(bVar.getFeedObject().getFeedObject().getId()));
                        bVar.f381535s = ry3Var2;
                    } else {
                        ry3Var = null;
                    }
                    if (ry3Var != null) {
                        arrayList.add(ry3Var);
                        z16 = true;
                    }
                    if (!z16) {
                        Object objS0 = wxRecyclerAdapter.s0(cVar.h());
                        a aVar = objS0 instanceof a ? (a) objS0 : null;
                        if (aVar != null) {
                            ArrayList arrayList2 = new ArrayList();
                            RecyclerView recyclerViewB = aVar.b();
                            if (recyclerViewB != null) {
                                arrayList2 = b(recyclerViewB);
                            }
                            if (arrayList2.size() > 0) {
                                arrayList.addAll(arrayList2);
                            }
                        }
                    }
                }
                if (i16 == i17) {
                    break;
                }
                i16++;
            }
        }
        return arrayList;
    }

    public final ArrayList b(RecyclerView recyclerView) {
        o.g(recyclerView, "recyclerView");
        ArrayList arrayList = new ArrayList();
        c2 adapter = recyclerView.getAdapter();
        WxRecyclerAdapter wxRecyclerAdapter = adapter instanceof WxRecyclerAdapter ? (WxRecyclerAdapter) adapter : null;
        if (wxRecyclerAdapter != null) {
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            if (layoutManager instanceof LinearLayoutManager) {
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
                arrayList.addAll(a(linearLayoutManager.w(), linearLayoutManager.y(), recyclerView, wxRecyclerAdapter));
            } else if (layoutManager instanceof StaggeredGridLayoutManager) {
                StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager;
                arrayList.addAll(a(staggeredGridLayoutManager.u(new int[staggeredGridLayoutManager.f7602d])[0], staggeredGridLayoutManager.v(new int[staggeredGridLayoutManager.f7602d])[staggeredGridLayoutManager.f7602d - 1], recyclerView, wxRecyclerAdapter));
            }
        }
        return arrayList;
    }
}
