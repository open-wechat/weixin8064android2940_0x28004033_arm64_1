package zp0;

import android.view.View;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.sticker.subviews.FancyTextView;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes6.dex */
public final class c implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ g f446550d;

    public c(g gVar) {
        this.f446550d = gVar;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        Object next;
        vp0.e eVar = (vp0.e) obj;
        dq0.f fVar = dq0.f.f215437f;
        Iterator it = this.f446550d.F.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((dq0.n) next).f215450b == fVar) {
                    break;
                }
            }
        }
        dq0.n nVar = (dq0.n) next;
        View view = nVar != null ? nVar.f215451c : null;
        FancyTextView fancyTextView = (FancyTextView) (view instanceof FancyTextView ? view : null);
        if (fancyTextView == null || eVar.f385298a.isEmpty()) {
            return;
        }
        vp0.f fVar2 = vp0.f.f385301a;
        vp0.k kVar = eVar.f385300c;
        if (kotlin.jvm.internal.o.b(kVar, fVar2)) {
            return;
        }
        boolean z16 = kVar instanceof vp0.g;
        List<vp0.a> list = eVar.f385298a;
        if (!z16) {
            if (kotlin.jvm.internal.o.b(kVar, vp0.i.f385303a)) {
                fancyTextView.setDataList(list);
                return;
            } else {
                kotlin.jvm.internal.o.b(kVar, vp0.j.f385304a);
                return;
            }
        }
        vp0.g gVar = (vp0.g) kVar;
        vp0.a aVar = (vp0.a) ph5.n0.Y(list, gVar.f385302a);
        if (aVar != null) {
            fancyTextView.a(gVar.f385302a, aVar);
        }
    }
}
