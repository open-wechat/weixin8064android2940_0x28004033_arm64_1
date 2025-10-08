package y62;

import android.graphics.Point;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.live.core.view.DebugCanvasView;
import com.tencent.mm.live.core.view.LiveVideoView;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.plugin.finder.live.plugin.h90;
import com.tencent.mm.plugin.finder.live.widget.FinderLiveViewBottomSheetPanel;
import com.tencent.mm.plugin.finder.shopping.LivePanelHalfScreenListener;
import com.tencent.rtmp.ui.TXCloudVideoView;
import java.util.ArrayList;
import java.util.LinkedList;
import wq4.v61;

/* loaded from: classes3.dex */
public final class y2 extends d72.b implements h72.q, h72.c {

    /* renamed from: m, reason: collision with root package name */
    public lc0.y f432206m;

    /* renamed from: n, reason: collision with root package name */
    public String f432207n;

    /* renamed from: o, reason: collision with root package name */
    public float f432208o;

    /* renamed from: p, reason: collision with root package name */
    public int f432209p;

    /* renamed from: q, reason: collision with root package name */
    public kotlinx.coroutines.q2 f432210q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y2(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f432207n = "";
    }

    public static final RectF[] N3(y2 y2Var, RectF[] rectFArr, int i16, int i17) {
        oh5.f0 f0Var;
        y2Var.getClass();
        Point pointB = com.tencent.mm.ui.nk.b(com.tencent.mm.sdk.platformtools.a3.f181960a);
        int i18 = pointB.x;
        int i19 = pointB.y;
        System.nanoTime();
        boolean z16 = com.tencent.mm.ui.oj.y() || com.tencent.mm.ui.oj.Q() || com.tencent.mm.ui.oj.A();
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        if (!z16) {
            if (i19 >= i18) {
                i18 = i19;
            }
            i19 = i18;
        }
        float f16 = i19 / i17;
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveRenderController", "scaleRate: " + f16, null);
        if (rectFArr != null) {
            ArrayList arrayList = new ArrayList(rectFArr.length);
            for (RectF rectF : rectFArr) {
                if (rectF != null) {
                    rectF.left *= f16;
                    rectF.top *= f16;
                    rectF.bottom *= f16;
                    rectF.right *= f16;
                    f0Var = oh5.f0.f319900a;
                } else {
                    f0Var = null;
                }
                arrayList.add(f0Var);
            }
        }
        return rectFArr;
    }

    @Override // h72.c
    public void O1(l92.b micInfoData) {
        kotlin.jvm.internal.o.g(micInfoData, "micInfoData");
        if (micInfoData.f296816i.size() > 1) {
            if (this.f432208o == 0.0f) {
                return;
            }
            Q3();
        }
    }

    public final View O3() {
        h90 h90Var = (h90) E3(h90.class);
        if (h90Var != null) {
            return h90Var.z1();
        }
        return null;
    }

    public final boolean P3(Object obj) {
        LinkedList linkedList;
        x52.nl nlVar = x52.nl.f420402a;
        if (((Number) ((o32.g) ((oh5.n) x52.nl.O).getValue()).p()).intValue() != 1 || md2.k4.f304092a.B1()) {
            return false;
        }
        ei0.v0 v0VarD3 = D3();
        if ((v0VarD3 != null && v0VarD3.V()) || ((zd2.v0) business(zd2.v0.class)).M6() || !((zd2.x0) business(zd2.x0.class)).P3()) {
            return false;
        }
        l92.c cVar = (l92.c) ((zd2.d4) business(zd2.d4.class)).B.getValue();
        if (((cVar == null || (linkedList = cVar.f296817a) == null) ? 0 : linkedList.size()) > 1) {
            return false;
        }
        if (!(obj instanceof LivePanelHalfScreenListener) && !(obj instanceof ne2.h)) {
            if (obj instanceof FinderLiveViewBottomSheetPanel) {
                int id6 = ((FinderLiveViewBottomSheetPanel) obj).getId();
                if (id6 != R.id.g2z && id6 != R.id.fpu && id6 != R.id.f1_ && id6 != R.id.f9h) {
                    return false;
                }
            } else if (!(obj instanceof com.tencent.mm.plugin.finder.live.widget.fm) && (!(obj instanceof cc2.l6) || !(((cc2.l6) obj).f22417i2 instanceof cc2.p8))) {
                return false;
            }
        }
        return true;
    }

    public final void Q3() {
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveRenderController", "resetTranslationY", null);
        View viewO3 = O3();
        if (viewO3 != null) {
            viewO3.setTranslationY(0.0f);
        }
        this.f432209p = 0;
        this.f432208o = 0.0f;
        kotlinx.coroutines.q2 q2Var = this.f432210q;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveDeactivate() {
        super.onLiveDeactivate();
        try {
            lc0.y yVar = this.f432206m;
            if (yVar != null) {
                ((wm4.k4) yVar).o();
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("FinderLiveRenderController", "onLiveDeactivate", th6);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveStart(v61 v61Var) {
        super.onLiveStart(v61Var);
        x52.nl nlVar = x52.nl.f420402a;
        boolean z16 = true;
        if (((Number) ((o32.g) ((oh5.n) x52.nl.O).getValue()).p()).intValue() != 1) {
            return;
        }
        ld2.u.d(this, kotlinx.coroutines.p1.f293216c, null, new t2(this, null), 2, null);
        if (((Number) ((o32.g) ((oh5.n) x52.nl.f420578w).getValue()).p()).intValue() == 1) {
            Point pointB = com.tencent.mm.ui.nk.b(com.tencent.mm.sdk.platformtools.a3.f181960a);
            int i16 = pointB.x;
            int i17 = pointB.y;
            System.nanoTime();
            if (!com.tencent.mm.ui.oj.y() && !com.tencent.mm.ui.oj.Q() && !com.tencent.mm.ui.oj.A()) {
                z16 = false;
            }
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            if (!z16) {
                if (i17 >= i16) {
                    i16 = i17;
                }
                i17 = i16;
            }
            float f16 = i17 * (((zd2.v0) business(zd2.v0.class)).f444162i2 / ((zd2.v0) business(zd2.v0.class)).f444167j2);
            h90 h90Var = (h90) E3(h90.class);
            TXCloudVideoView tXCloudVideoViewZ1 = h90Var != null ? h90Var.z1() : null;
            LiveVideoView liveVideoView = tXCloudVideoViewZ1 instanceof LiveVideoView ? (LiveVideoView) tXCloudVideoViewZ1 : null;
            if (liveVideoView != null) {
                liveVideoView.removeView(liveVideoView.debugCanvasView);
                DebugCanvasView debugCanvasView = liveVideoView.debugCanvasView;
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                layoutParams.gravity = 17;
                liveVideoView.addView(debugCanvasView, layoutParams);
                DebugCanvasView debugCanvasView2 = liveVideoView.getDebugCanvasView();
                if (debugCanvasView2 != null) {
                    ViewGroup.LayoutParams layoutParams2 = debugCanvasView2.getLayoutParams();
                    FrameLayout.LayoutParams layoutParams3 = layoutParams2 instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams2 : null;
                    if (layoutParams3 == null) {
                        return;
                    }
                    layoutParams3.width = (int) f16;
                }
            }
        }
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewUnmount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        this.f208505i = null;
        Q3();
    }
}
