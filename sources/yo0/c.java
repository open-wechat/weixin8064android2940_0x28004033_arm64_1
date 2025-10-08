package yo0;

import com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.n;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.q;
import java.util.Iterator;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class c implements n {

    /* renamed from: d, reason: collision with root package name */
    public final d f438115d;

    public c(d globalStack) {
        o.g(globalStack, "globalStack");
        this.f438115d = globalStack;
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.n
    public void A1(q composingPanel) {
        o.g(composingPanel, "composingPanel");
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.n
    public void G(q composingPanel) {
        o.g(composingPanel, "composingPanel");
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.n
    public void M2(q composingPanel) {
        o.g(composingPanel, "composingPanel");
        d dVar = this.f438115d;
        dVar.getClass();
        ph5.q qVar = dVar.f438117b;
        qVar.remove(composingPanel);
        q qVar2 = (q) qVar.j();
        Iterator it = dVar.f438116a.iterator();
        while (it.hasNext()) {
            f fVar = (f) it.next();
            fVar.a(true, composingPanel, dVar);
            if (qVar2 != null) {
                fVar.a(false, qVar2, dVar);
            }
        }
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.n
    public void U1(q composingPanel) {
        o.g(composingPanel, "composingPanel");
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.n
    public void V0(q composingPanel) {
        o.g(composingPanel, "composingPanel");
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.n
    public void d3(q composingPanel) {
        o.g(composingPanel, "composingPanel");
        d dVar = this.f438115d;
        dVar.getClass();
        ph5.q qVar = dVar.f438117b;
        q qVar2 = (q) qVar.j();
        qVar.addFirst(composingPanel);
        Iterator it = dVar.f438116a.iterator();
        while (it.hasNext()) {
            f fVar = (f) it.next();
            if (qVar2 != null) {
                fVar.a(true, qVar2, dVar);
            }
            fVar.a(false, composingPanel, dVar);
        }
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.n
    public void u(q composingPanel) {
        o.g(composingPanel, "composingPanel");
    }
}
