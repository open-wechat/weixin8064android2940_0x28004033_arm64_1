package zp3;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.plugin.mvvmlist.SingleItemConvertFactory;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.recyclerview.WxLinearLayoutManager;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import pb3.n0;
import pb3.t0;
import ph5.c0;

/* loaded from: classes.dex */
public final class k extends ob3.a {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f446765d;

    /* renamed from: e, reason: collision with root package name */
    public List f446766e;

    /* renamed from: f, reason: collision with root package name */
    public MvvmList f446767f;

    /* renamed from: g, reason: collision with root package name */
    public t0 f446768g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f446765d = oh5.h.a(new j(this));
        this.f446766e = new ArrayList();
    }

    public final l I3(String key) {
        Iterable iterable;
        kotlin.jvm.internal.o.g(key, "key");
        MvvmList mvvmList = this.f446767f;
        if (mvvmList == null || (iterable = mvvmList.f143239o) == null) {
            iterable = this.f446766e;
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            l lVarO = ((d) it.next()).o(key);
            if (lVarO != null) {
                return lVarO;
            }
        }
        return null;
    }

    public final void J3(String key, boolean z16) {
        Iterable<d> iterable;
        kotlin.jvm.internal.o.g(key, "key");
        MvvmList mvvmList = this.f446767f;
        if (mvvmList == null || (iterable = mvvmList.f143239o) == null) {
            iterable = this.f446766e;
        }
        for (d dVar : iterable) {
            l lVarO = dVar.o(key);
            if (lVarO != null) {
                m2.j(d05.o.TAG, dVar + ' ' + key + " hideItem", null);
                lVarO.f446772d = z16;
                K3(dVar);
            }
        }
    }

    public final void K3(d group) {
        Iterable iterable;
        t0 t0Var;
        kotlin.jvm.internal.o.g(group, "group");
        MvvmList mvvmList = this.f446767f;
        if (mvvmList == null || (iterable = mvvmList.f143239o) == null) {
            iterable = this.f446766e;
        }
        int i16 = 0;
        for (Object obj : iterable) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                c0.p();
                throw null;
            }
            if (kotlin.jvm.internal.o.b(((d) obj).f446755d, group.f446755d) && (t0Var = this.f446768g) != null) {
                t0Var.notifyItemChanged(i16);
            }
            i16 = i17;
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateAfter(Bundle bundle) {
        MvvmList mvvmList = new MvvmList(new g(this.f446766e), new n0(), getActivity(), null, this.f446766e, 8, null);
        this.f446767f = mvvmList;
        ArrayList arrayList = mvvmList.f143239o;
        kotlin.jvm.internal.o.d(arrayList);
        this.f446766e = ph5.n0.T0(arrayList);
        MvvmList mvvmList2 = this.f446767f;
        kotlin.jvm.internal.o.d(mvvmList2);
        this.f446768g = new t0(mvvmList2, new SingleItemConvertFactory(e.class), false);
        oh5.g gVar = this.f446765d;
        ((WxRecyclerView) ((oh5.n) gVar).getValue()).setAdapter(this.f446768g);
        ((WxRecyclerView) ((oh5.n) gVar).getValue()).setLayoutManager(new WxLinearLayoutManager(getContext()));
        ((WxRecyclerView) ((oh5.n) gVar).getValue()).getRecycledViewPool().e(0, 0);
        ((WxRecyclerView) ((oh5.n) gVar).getValue()).setItemAnimator(null);
        Iterator it = ((ArrayList) this.f446766e).iterator();
        while (it.hasNext()) {
            ((d) it.next()).m(new i(this));
        }
        MvvmList mvvmList3 = this.f446767f;
        if (mvvmList3 != null) {
            MvvmList.q(mvvmList3, null, 1, null);
        }
    }
}
