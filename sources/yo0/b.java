package yo0;

import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.m;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.n;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.o;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.p;
import com.tencent.mm.plugin.appbrand.utils.s4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;
import ph5.q;

/* loaded from: classes6.dex */
public final class b implements e {

    /* renamed from: a, reason: collision with root package name */
    public final q f438113a = new q();

    /* renamed from: b, reason: collision with root package name */
    public n f438114b;

    public final boolean d(BaseComposingPanel baseComposingPanel, ViewGroup viewGroup, kq0.e eVar, m mVar, o oVar, n nVar, boolean z16) {
        boolean z17;
        if (!s4.a()) {
            String str = z.f182616a;
        }
        String name = baseComposingPanel.getClass().getName();
        q qVar = this.f438113a;
        if ((qVar instanceof Collection) && qVar.isEmpty()) {
            z17 = false;
        } else {
            Iterator it = qVar.iterator();
            while (it.hasNext()) {
                if (kotlin.jvm.internal.o.b(((BaseComposingPanel) it.next()).getClass().getName(), name)) {
                    z17 = true;
                    break;
                }
            }
            z17 = false;
        }
        if (!(!z17)) {
            return false;
        }
        n nVar2 = this.f438114b;
        ArrayList arrayList = baseComposingPanel.f65128m;
        if (nVar2 != null) {
            b bVar = (b) baseComposingPanel.getChildPanelNavigation();
            bVar.getClass();
            if (bVar.f438114b == null) {
                bVar.f438114b = nVar2;
            }
            if (!arrayList.contains(nVar2)) {
                arrayList.add(nVar2);
            }
        }
        if (baseComposingPanel.getF65123e() == p.f65160d) {
            if (nVar != null && !arrayList.contains(nVar)) {
                arrayList.add(nVar);
            }
            if (viewGroup.getId() != R.id.q8n) {
                String str2 = z.f182616a;
            }
            baseComposingPanel.d(viewGroup, this);
        }
        if (baseComposingPanel.getF65123e() == p.f65168o) {
            if (viewGroup.getId() != R.id.q8n) {
                String str3 = z.f182616a;
            }
            baseComposingPanel.d(viewGroup, this);
        }
        if (baseComposingPanel.getF65123e() == p.f65163g || baseComposingPanel.getF65123e() == p.f65165i) {
            return false;
        }
        if (baseComposingPanel.isShown()) {
            Objects.toString(baseComposingPanel.getF65123e());
            String str4 = z.f182616a;
            return false;
        }
        p f65123e = baseComposingPanel.getF65123e();
        p pVar = p.f65162f;
        if (f65123e != pVar) {
            p f65123e2 = baseComposingPanel.getF65123e();
            p pVar2 = p.f65166m;
            if (f65123e2 != pVar2) {
                Objects.toString(baseComposingPanel.getF65123e());
                pVar.toString();
                pVar2.toString();
                String str5 = z.f182616a;
                return false;
            }
        }
        if (mVar != null) {
            baseComposingPanel.f65127i.add(mVar);
        }
        if (oVar != null) {
            baseComposingPanel.setPanelResultListener(oVar);
        }
        baseComposingPanel.A(z16, false, eVar);
        qVar.addFirst(baseComposingPanel);
        return true;
    }

    public boolean e(boolean z16) {
        if (!s4.a()) {
            String str = z.f182616a;
        }
        StringBuilder sb6 = new StringBuilder("close: ----> stack ");
        q qVar = this.f438113a;
        sb6.append(qVar.d());
        m2.j("DefaultPanelNavigation", sb6.toString(), null);
        if (qVar.isEmpty()) {
            return false;
        }
        if (qVar.isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        BaseComposingPanel baseComposingPanel = (BaseComposingPanel) qVar.f327430e[qVar.f327429d];
        if (!((b) baseComposingPanel.getChildPanelNavigation()).e(z16)) {
            return e.a(this, baseComposingPanel, z16, false, 4, null);
        }
        m2.j("DefaultPanelNavigation", "close: ----> childPanelNavigation stack " + qVar.d(), null);
        return false;
    }
}
