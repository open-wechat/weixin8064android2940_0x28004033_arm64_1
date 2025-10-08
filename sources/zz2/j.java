package zz2;

import com.tencent.mm.protocal.JsapiPermissionWrapper;
import com.tencent.mm.sdk.platformtools.m2;
import gj4.y2;
import java.util.HashMap;

/* loaded from: classes.dex */
public class j implements gj4.i {

    /* renamed from: b, reason: collision with root package name */
    public static final HashMap f448469b;

    /* renamed from: c, reason: collision with root package name */
    public static j f448470c;

    static {
        HashMap map = new HashMap();
        f448469b = map;
        map.put("webTransfer", ok4.f.f320358d);
        f448470c = null;
    }

    @Override // gj4.i
    public boolean a(gj4.j jVar, y2 y2Var) {
        HashMap map = f448469b;
        if (!map.containsKey(y2Var.f247564i)) {
            return false;
        }
        jj4.a aVar = (jj4.a) map.get(y2Var.f247564i);
        if (aVar != null) {
            int iB = aVar.b();
            JsapiPermissionWrapper jsapiPermissionWrapper = jVar.f247397b;
            if (jsapiPermissionWrapper != null ? jsapiPermissionWrapper.f(iB) : false) {
                aVar.a(jVar, y2Var);
                return true;
            }
        }
        m2.e("LiteAppWebViewJsApiPool", "handleMsg access denied func: %s", y2Var.f247564i);
        jVar.f247399d.c(y2Var.f247558c, "system:access_denied", null);
        return true;
    }

    @Override // gj4.i
    public boolean b(gj4.j jVar, y2 y2Var) {
        return !f448469b.isEmpty() && jVar.f247399d.f() == this;
    }
}
