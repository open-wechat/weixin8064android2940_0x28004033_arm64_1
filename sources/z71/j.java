package z71;

import android.graphics.SurfaceTexture;
import android.util.Size;
import bv4.n0;
import com.tencent.mm.plugin.appbrand.jsapi.j0;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.plugin.cloudvoip.cloudvoice.service.o2;
import com.tencent.mm.plugin.cloudvoip.cloudvoice.service.y2;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.o;
import org.json.JSONObject;
import t81.r0;
import zc1.z;

/* loaded from: classes8.dex */
public final class j extends lf.a implements com.tencent.mm.plugin.cloudvoip.cloudvoice.service.g {

    /* renamed from: g, reason: collision with root package name */
    public SurfaceTexture f442313g;

    /* renamed from: h, reason: collision with root package name */
    public com.tencent.mm.plugin.cloudvoip.cloudvoice.service.d f442314h;

    /* renamed from: m, reason: collision with root package name */
    public int f442316m;

    /* renamed from: n, reason: collision with root package name */
    public int f442317n;

    /* renamed from: o, reason: collision with root package name */
    public int f442318o;

    /* renamed from: p, reason: collision with root package name */
    public int f442319p;

    /* renamed from: i, reason: collision with root package name */
    public final List f442315i = new ArrayList();

    /* renamed from: q, reason: collision with root package name */
    public String f442320q = "cover";

    /* renamed from: r, reason: collision with root package name */
    public final r0 f442321r = new r0();

    @Override // lf.b
    public String b(ze.f invokeContext) {
        com.tencent.mm.plugin.appbrand.extendplugin.b bVar;
        l lVarL;
        o.g(invokeContext, "invokeContext");
        if (!(invokeContext instanceof com.tencent.mm.plugin.appbrand.extendplugin.b) || (lVarL = (bVar = (com.tencent.mm.plugin.appbrand.extendplugin.b) invokeContext).l()) == null) {
            return null;
        }
        String strQ = q();
        j0 j0Var = bVar.f73600c;
        String strK = j0Var.k();
        JSONObject jSONObject = bVar.f73599b;
        m2.j("MicroMsg.AppBrand.SameLayer.VoipRoomPluginHandler", "*** handler(%s) handleJsApi(%s), data:%s", strQ, strK, jSONObject.toString());
        lVarL.p(new e(this, invokeContext, new f(j0Var, this, lVarL, invokeContext, jSONObject)));
        return null;
    }

    @Override // lf.b
    public void f() {
        this.f442313g = null;
        t();
        ((ArrayList) this.f442315i).clear();
    }

    @Override // lf.b
    public boolean g(ze.f invokeContext) {
        o.g(invokeContext, "invokeContext");
        return true;
    }

    @Override // lf.b
    public void p(SurfaceTexture surfaceTexture) {
        this.f442313g = surfaceTexture;
        if (surfaceTexture != null) {
            List list = this.f442315i;
            Iterator it = list.iterator();
            while (it.hasNext()) {
                b((ze.f) it.next());
            }
            ((ArrayList) list).clear();
        }
    }

    public final void r(JSONObject jSONObject, com.tencent.mm.plugin.cloudvoip.cloudvoice.service.h hVar) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("position");
        if (jSONObjectOptJSONObject != null) {
            int iC = z.c(jSONObjectOptJSONObject.optInt("width", 0));
            int iC2 = z.c(jSONObjectOptJSONObject.optInt("height", 0));
            m2.j("MicroMsg.AppBrand.SameLayer.VoipRoomPluginHandler", "adjustSurfaceSize, size:[%d, %d]", Integer.valueOf(iC), Integer.valueOf(iC2));
            if (iC <= 0 || iC2 <= 0) {
                return;
            }
            this.f442316m = iC;
            this.f442317n = iC2;
            SurfaceTexture surfaceTexture = this.f442313g;
            if (surfaceTexture != null) {
                surfaceTexture.setDefaultBufferSize(iC, iC2);
            }
            if (hVar != null) {
                y2 y2Var = (y2) hVar;
                y2Var.f90710n = iC;
                y2Var.f90711o = iC2;
                y2Var.f90721y = new Size(iC, iC2);
            }
            if (hVar != null) {
                int iOptInt = jSONObjectOptJSONObject.optInt("width", 0);
                int iOptInt2 = jSONObjectOptJSONObject.optInt("height", 0);
                y2 y2Var2 = (y2) hVar;
                y2Var2.f90712p = iOptInt;
                y2Var2.f90713q = iOptInt2;
            }
        }
    }

    public final void s() {
        r0 r0Var = this.f442321r;
        if (r0Var.a(this.f442320q, this.f442316m, this.f442317n, this.f442318o, this.f442319p)) {
            ze.i.c(this.f298016f, this.f298015e, this.f298014d, r0Var.f362318h, r0Var.f362319i);
        }
    }

    public final void t() {
        if (this.f442314h != null) {
            ((uw.e) ((vw.e) n0.c(vw.e.class))).getClass();
            o2.INSTANCE.f90566h.a(this.f442314h);
            this.f442314h = null;
        }
    }
}
