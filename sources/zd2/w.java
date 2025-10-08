package zd2;

import android.view.ViewGroup;
import com.tencent.mm.plugin.finder.live.infrastructure.livedata.LiveMutableData;
import dz0.ra;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import qb2.nc;

/* loaded from: classes3.dex */
public final class w extends e {

    /* renamed from: u */
    public static final g f444276u = new g(null);

    /* renamed from: v */
    public static final ConcurrentHashMap f444277v = new ConcurrentHashMap();

    /* renamed from: f */
    public final LiveMutableData f444278f;

    /* renamed from: g */
    public final CopyOnWriteArrayList f444279g;

    /* renamed from: h */
    public final LiveMutableData f444280h;

    /* renamed from: i */
    public i f444281i;

    /* renamed from: m */
    public final LiveMutableData f444282m;

    /* renamed from: n */
    public String f444283n;

    /* renamed from: o */
    public final LiveMutableData f444284o;

    /* renamed from: p */
    public h f444285p;

    /* renamed from: q */
    public int f444286q;

    /* renamed from: r */
    public int f444287r;

    /* renamed from: s */
    public final xh0.x f444288s;

    /* renamed from: t */
    public final di5.p f444289t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(tb2.e liveContext) {
        super(liveContext);
        kotlin.jvm.internal.o.g(liveContext, "liveContext");
        this.f444278f = new LiveMutableData();
        this.f444279g = new CopyOnWriteArrayList();
        this.f444280h = new LiveMutableData();
        this.f444281i = i.f443828d;
        this.f444282m = new LiveMutableData();
        this.f444283n = "";
        LiveMutableData liveMutableData = new LiveMutableData();
        liveMutableData.setValue(f.f443757d);
        this.f444284o = liveMutableData;
        this.f444288s = new p(this);
        this.f444289t = new v(this);
    }

    public static final void A3(w wVar, String str) {
        wVar.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("LiveAdVideoSlice", "handleOnMiniVideoViewStop liveAdId:" + str, null);
        ((f12.d1) ((ra) bv4.n0.c(ra.class))).getClass();
        ei0.v0 v0Var = nc.f334685c;
        ni0.s sVar = v0Var instanceof ni0.s ? (ni0.s) v0Var : null;
        if (sVar != null) {
            sVar.a1(false);
        }
        wVar.f444284o.setValue(f.f443760g);
        h hVar = wVar.f444285p;
        Object parent = hVar != null ? hVar.getParent() : null;
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(wVar.f444285p);
        }
        wVar.E3();
    }

    public final boolean B3() {
        if (C3()) {
            return true;
        }
        return ((f) this.f444284o.getValue()) == f.f443760g;
    }

    public final boolean C3() {
        f fVar = (f) this.f444284o.getValue();
        return fVar == f.f443758e || fVar == f.f443762i;
    }

    public final void D3(long j16) {
        this.f444278f.postValue(Long.valueOf(j16));
        ah0.v.V(new u(this, j16));
    }

    public final void E3() {
        StringBuilder sb6 = new StringBuilder("stopPlayer state:");
        LiveMutableData liveMutableData = this.f444284o;
        sb6.append(liveMutableData.getValue());
        sb6.append(" videoView:");
        sb6.append(this.f444285p);
        com.tencent.mm.sdk.platformtools.m2.j("LiveAdVideoSlice", sb6.toString(), null);
        if (this.f444285p != null) {
            com.tencent.mm.sdk.platformtools.m2.j("LiveAdVideoSlice", "stopPlayer videoView release.", null);
            h hVar = this.f444285p;
            if (hVar != null) {
                hVar.t();
            }
        }
        liveMutableData.setValue(f.f443757d);
    }

    @Override // androidx.lifecycle.c1
    public void onCleared() {
        xh0.w wVar;
        com.tencent.mm.sdk.platformtools.m2.j("LiveAdVideoSlice", "stopPolling", null);
        ((f12.d1) ((ra) bv4.n0.c(ra.class))).getClass();
        nc.f334695h.f(16);
        E3();
        ((f12.d1) ((ra) bv4.n0.c(ra.class))).getClass();
        ei0.v0 v0Var = nc.f334685c;
        ni0.s sVar = v0Var instanceof ni0.s ? (ni0.s) v0Var : null;
        if (sVar != null && (wVar = sVar.G1.f356126a) != null) {
            ((xh0.t) wVar).z(this.f444288s);
        }
        h hVar = this.f444285p;
        if (hVar != null) {
            hVar.t();
            hVar.getPlayer().release();
        }
        this.f444285p = null;
    }
}
