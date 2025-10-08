package ye2;

import com.tencent.mm.autogen.events.FeedDeleteEvent;
import com.tencent.mm.plugin.finder.view.ph;
import java.util.ArrayList;
import java.util.Iterator;
import sf2.j5;

/* loaded from: classes2.dex */
public final class n extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p0 f435170d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FeedDeleteEvent f435171e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(p0 p0Var, FeedDeleteEvent feedDeleteEvent) {
        super(0);
        this.f435170d = p0Var;
        this.f435171e = feedDeleteEvent;
    }

    @Override // di5.a
    public Object invoke() {
        int i16;
        b bVar;
        Object next;
        if (!this.f435170d.i()) {
            ArrayList dataListJustForAdapter = this.f435170d.j().getDataListJustForAdapter();
            FeedDeleteEvent feedDeleteEvent = this.f435171e;
            Iterator it = dataListJustForAdapter.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                j5 j5Var = (j5) next;
                if ((j5Var instanceof af2.a) && j5Var.getItemId() == feedDeleteEvent.f51594g.f212690a) {
                    break;
                }
            }
            j5 j5Var2 = (j5) next;
            if (j5Var2 != null) {
                p0.b(this.f435170d, j5Var2, true);
            }
        } else if (this.f435171e.f51594g.f212690a != 0) {
            ArrayList dataListJustForAdapter2 = this.f435170d.j().getDataListJustForAdapter();
            FeedDeleteEvent feedDeleteEvent2 = this.f435171e;
            synchronized (dataListJustForAdapter2) {
                Iterator it5 = dataListJustForAdapter2.iterator();
                i16 = 0;
                while (true) {
                    if (!it5.hasNext()) {
                        i16 = -1;
                        break;
                    }
                    if (((j5) it5.next()).getItemId() == feedDeleteEvent2.f51594g.f212690a) {
                        break;
                    }
                    i16++;
                }
            }
            we2.u0.f391426a.m(this.f435170d.f435182c, "feedDeleteListener delete = " + ah0.v.t(this.f435171e.f51594g.f212690a) + ",index=" + i16);
            ah0.v.H(this.f435170d.j().getDataListJustForAdapter(), new m(this.f435171e));
            if (i16 >= 0 && (bVar = this.f435170d.f435184e) != null) {
                ((ph) ((f1) bVar).a()).onItemRangeRemoved(i16, 1);
            }
        }
        return oh5.f0.f319900a;
    }
}
