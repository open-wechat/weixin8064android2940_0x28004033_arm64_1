package yd;

import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.jsapi.x0;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.platform.window.activity.r0;
import com.tencent.mm.plugin.appbrand.utils.u4;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;
import zc1.z;

/* loaded from: classes8.dex */
public final class r {

    /* renamed from: b, reason: collision with root package name */
    public int f434819b;

    /* renamed from: c, reason: collision with root package name */
    public int f434820c;

    /* renamed from: g, reason: collision with root package name */
    public final p5 f434824g;

    /* renamed from: a, reason: collision with root package name */
    public boolean f434818a = false;

    /* renamed from: d, reason: collision with root package name */
    public boolean f434821d = false;

    /* renamed from: e, reason: collision with root package name */
    public final Map f434822e = new HashMap();

    /* renamed from: f, reason: collision with root package name */
    public boolean f434823f = false;

    /* renamed from: h, reason: collision with root package name */
    public final x0 f434825h = new x0();

    public r(p5 p5Var) {
        this.f434824g = p5Var;
    }

    public final void a(x0 x0Var) {
        p5 p5Var = this.f434824g;
        h21.f fVarW0 = p5Var.W0();
        if (fVarW0 == null) {
            return;
        }
        int[] iArrA = u4.a(p5Var.c1());
        Map map = this.f434822e;
        HashMap map2 = new HashMap(map);
        ((HashMap) map).clear();
        String strG1 = p5Var.g1();
        String str = fVarW0.f258328m;
        if (!TextUtils.isEmpty(str) || !TextUtils.isEmpty(strG1)) {
            map2.put("originalPageOrientation", str);
            map2.put("lastPageOrientation", strG1);
        }
        int componentId = p5Var.getComponentId();
        int width = p5Var.I.getWidth();
        int height = p5Var.I.getHeight();
        int i16 = iArrA[0];
        int i17 = iArrA[1];
        nb1.m mVarA = p5Var.Y.getOrientationHandler().a();
        x0Var.getClass();
        HashMap map3 = new HashMap(10);
        map3.put("windowWidth", Integer.valueOf(z.e(width)));
        map3.put("windowHeight", Integer.valueOf(z.e(height)));
        map3.put("screenWidth", Integer.valueOf(z.e(i16)));
        map3.put("screenHeight", Integer.valueOf(z.e(i17)));
        HashMap map4 = new HashMap();
        map4.put("size", map3);
        map4.put("changedWebviewIds", new int[]{componentId});
        if (ym5.a.b(nb1.m.f309628n, mVarA)) {
            map4.put("deviceOrientation", "landscape");
        } else if (nb1.m.PORTRAIT == mVarA) {
            map4.put("deviceOrientation", "portrait");
        }
        if (!map2.isEmpty()) {
            map4.put("pageOrientation", new HashMap(map2));
        }
        String string = new JSONObject(map4).toString();
        m2.j("MicroMsg.AppBrandOnViewDidResize[pageOrientation]", "dispatch(%s) with page(%s:%s) data(%s)", x0Var.k(), p5Var.getAppId(), p5Var.e1(), string);
        x0Var.f76779f = string;
        x0Var.v(p5Var, p5Var.getComponentId());
        x0Var.m();
        x0Var.f76779f = string;
        x0Var.v(p5Var.c1(), p5Var.getComponentId());
        x0Var.m();
    }

    public final boolean b(int i16, int i17) {
        p5 p5Var = this.f434824g;
        nb1.m mVarA = p5Var.Q0() != null ? p5Var.Q0().a() : null;
        if (mVarA == null) {
            mVarA = nb1.m.c(p5Var.g1());
        }
        nb1.m mVar = nb1.m.PORTRAIT;
        if (mVarA == null) {
            mVarA = mVar;
        }
        boolean z16 = false;
        if (ym5.a.b(nb1.m.f309628n, mVarA)) {
            return i16 > i17;
        }
        if (mVar != mVarA) {
            return true;
        }
        if (i17 > i16) {
            return true;
        }
        if ((p5Var.Y instanceof r0) && p5Var.L0() != null && p5Var.L0().isInMultiWindowMode()) {
            if (p5Var.Y.getOrientationHandler().a() == mVar || p5Var.L0().getRequestedOrientation() == 1) {
                if ((i16 > 0) & (i17 > 0)) {
                    z16 = true;
                }
            }
            m2.j("Luggage.AppBrandPageViewResizedEmitter[pageOrientation]", "isViewSizeMatchedByRequestedOrientation, activityInMultiWindowMode width[%d] height[%d] ret[%b]", Integer.valueOf(i16), Integer.valueOf(i17), Boolean.valueOf(z16));
        }
        return z16;
    }

    public final void c() {
        p5 p5Var = this.f434824g;
        if (p5Var.isRunning()) {
            if (!this.f434823f) {
                a(this.f434825h);
                return;
            }
            a(new q(null));
            this.f434823f = false;
            m2.j("Luggage.AppBrandPageViewResizedEmitter[pageOrientation]", "tryDispatchViewDidResize, appId[%s], url[%s], now_orientation[%s], send onAppRouteResized instead", p5Var.getAppId(), p5Var.e1(), p5Var.g1());
        }
    }
}
