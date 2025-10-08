package yg1;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import iw1.c0;
import iw1.e0;
import oh5.u;
import org.json.JSONException;
import org.json.JSONObject;
import wk5.i0;

/* loaded from: classes7.dex */
public final class d {

    /* renamed from: a */
    public static final d f436588a = new d();

    public final boolean a(JSONObject jobj, String key, boolean z16) throws JSONException {
        kotlin.jvm.internal.o.g(jobj, "jobj");
        kotlin.jvm.internal.o.g(key, "key");
        if (!jobj.has(key)) {
            return z16;
        }
        Object obj = jobj.get(key);
        return obj instanceof Boolean ? ((Boolean) obj).booleanValue() : obj instanceof Integer ? kotlin.jvm.internal.o.b(obj, 1) : obj instanceof String ? kotlin.jvm.internal.o.b("true", obj) || kotlin.jvm.internal.o.b("1", obj) || kotlin.jvm.internal.o.b("True", obj) : z16;
    }

    public final boolean b(ih1.d device) {
        kotlin.jvm.internal.o.g(device, "device");
        return i0.x(device.f270021a, "#OnlineDeviceId@", false, 2, null);
    }

    public final boolean c(ih1.d device) throws NumberFormatException {
        kotlin.jvm.internal.o.g(device, "device");
        i0.x(device.f270021a, "#OnlineDeviceId@", false, 2, null);
        String strSubstring = device.f270021a.substring(16);
        kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
        int i16 = Integer.parseInt(strSubstring);
        if (i0.x(device.f270026f, "UNIFY_MAC", false, 2, null)) {
            int iSa = ((oy1.e) ((e0) n0.c(e0.class))).sa(c0.clicfg_roam_xwechat_version_update_mac, -228327424);
            m2.j("AutoBindHelper", "isVersionSatisfied [Mac]: onlineVersion=" + ((Object) u.a(i16)) + ", exptVersion=" + ((Object) u.a(iSa)), null);
            return Integer.compare(i16 ^ Integer.MIN_VALUE, iSa ^ Integer.MIN_VALUE) >= 0;
        }
        if (!i0.x(device.f270026f, "UNIFY_WINDOWS", false, 2, null)) {
            m2.s("AutoBindHelper", "isVersionSatisfied [Others]: deviceInfo = " + device, null);
            return false;
        }
        int iSa2 = ((oy1.e) ((e0) n0.c(e0.class))).sa(c0.clicfg_roam_xwechat_version_update_pc, -229376000);
        m2.j("AutoBindHelper", "isVersionSatisfied [Windows]: onlineVersion=" + ((Object) u.a(i16)) + ", exptVersion=" + ((Object) u.a(iSa2)), null);
        return Integer.compare(i16 ^ Integer.MIN_VALUE, iSa2 ^ Integer.MIN_VALUE) >= 0;
    }
}
