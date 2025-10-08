package yo0;

import android.widget.FrameLayout;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.m;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.p;
import com.tencent.mm.plugin.appbrand.utils.s4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.o;
import ph5.n0;
import ph5.q;

/* loaded from: classes6.dex */
public interface e {
    static boolean a(e eVar, BaseComposingPanel panel, boolean z16, boolean z17, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: closePanel");
        }
        boolean z18 = (i16 & 2) != 0 ? true : z16;
        boolean z19 = (i16 & 4) != 0 ? true : z17;
        b bVar = (b) eVar;
        bVar.getClass();
        o.g(panel, "panel");
        if (!s4.a()) {
            String str = z.f182616a;
        }
        StringBuilder sb6 = new StringBuilder("closePanel: ----> stack ");
        q qVar = bVar.f438113a;
        sb6.append(qVar.f327431f);
        m2.j("DefaultPanelNavigation", sb6.toString(), null);
        if (!qVar.isEmpty()) {
            if (!qVar.contains(panel)) {
                n0.e0(bVar.f438113a, null, null, null, 0, null, a.f438112d, 31, null);
                String str2 = z.f182616a;
            } else if (panel.getF65123e() != p.f65165i) {
                p f65123e = panel.getF65123e();
                p pVar = p.f65163g;
                if (f65123e == pVar) {
                    panel.animate().cancel();
                    panel.f65130o.animate().cancel();
                    panel.clearAnimation();
                    if (panel.getF65123e() == pVar) {
                        panel.A(false, true, new kq0.e(panel.getEntrance(), panel.getPanelLevel()));
                    }
                }
                if (panel.getF65123e() == p.f65164h) {
                    boolean zE = true;
                    while (zE) {
                        zE = ((b) panel.getChildPanelNavigation()).e(false);
                    }
                    BaseComposingPanel.f(panel, z18, z19, null, 4, null);
                    qVar.remove(panel);
                    return true;
                }
                Objects.toString(panel.getF65123e());
                String str3 = z.f182616a;
            }
        }
        return false;
    }

    static /* synthetic */ boolean b(e eVar, boolean z16, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: popupPanel");
        }
        if ((i16 & 1) != 0) {
            z16 = true;
        }
        return ((b) eVar).e(z16);
    }

    static boolean c(e eVar, k panelUIC, Map map, kq0.e eVar2, m mVar, com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.o oVar, boolean z16, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: openPanel");
        }
        Map map2 = (i16 & 2) != 0 ? null : map;
        kq0.e panelEntrance = (i16 & 4) != 0 ? new kq0.e(kq0.b.f293544e, kq0.d.f293554f) : eVar2;
        m mVar2 = (i16 & 8) != 0 ? null : mVar;
        com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.o oVar2 = (i16 & 16) != 0 ? null : oVar;
        boolean z17 = (i16 & 32) != 0 ? true : z16;
        b bVar = (b) eVar;
        bVar.getClass();
        o.g(panelUIC, "panelUIC");
        o.g(panelEntrance, "panelEntrance");
        BaseComposingPanel baseComposingPanelS3 = panelUIC.f65158w;
        if (baseComposingPanelS3 == null) {
            baseComposingPanelS3 = panelUIC.S3();
            panelUIC.f65158w = baseComposingPanelS3;
        }
        if (map2 != null) {
            baseComposingPanelS3.setArguments(map2);
        }
        FrameLayout frameLayout = panelUIC.f8207d;
        if (frameLayout != null) {
            return bVar.d(baseComposingPanelS3, frameLayout, panelEntrance, mVar2, oVar2, panelUIC, z17);
        }
        o.o("movieComposingPanelContainer");
        throw null;
    }
}
