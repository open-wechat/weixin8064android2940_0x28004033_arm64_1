package yt4;

import android.app.Activity;
import android.content.Context;
import android.util.Pair;
import com.tencent.mm.R;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sensitive.RepairConfigAppBrandPermissionNullBusinessTest;
import com.tencent.mm.sensitive.business.BusinessStackRecorder;
import com.tencent.mm.storage.y2;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlinx.coroutines.h2;
import nt0.b2;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import pa0.z2;
import vj.q8;

@cv4.b
/* loaded from: classes8.dex */
public final class e1 extends bv4.w implements n0 {

    /* renamed from: f */
    public static final Map f439585f = ph5.c1.k(new oh5.l(h0.LOCAION, new String[]{"android.permission.ACCESS_FINE_LOCATION"}), new oh5.l(h0.CONTRACT, new String[]{"android.permission.READ_CONTACTS"}), new oh5.l(h0.STORAGE, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE"}), new oh5.l(h0.MICRO_PHONE, new String[]{"android.permission.RECORD_AUDIO"}), new oh5.l(h0.HEALTHY, new String[]{"android.permission.ACTIVITY_RECOGNITION"}), new oh5.l(h0.CAMERA, new String[]{"android.permission.CAMERA"}));

    /* renamed from: d */
    public final String f439586d = "PluginSensitive";

    /* renamed from: e */
    public final oh5.g f439587e = oh5.h.b(oh5.i.f319903d, y0.f439692d);

    public Pair Ba(String permission, String business) {
        g0 g0Var;
        zt4.g gVar;
        int i16;
        kotlin.jvm.internal.o.g(permission, "permission");
        kotlin.jvm.internal.o.g(business, "business");
        try {
        } catch (IllegalArgumentException unused) {
        }
        try {
            for (h0 h0Var : h0.values()) {
                if (!wk5.i0.n(h0Var.f439632d, permission, true)) {
                }
                break;
            }
            break;
            g0[] g0VarArrValues = g0.values();
            int length = g0VarArrValues.length;
            for (int i17 = 0; i17 < length; i17++) {
                g0Var = g0VarArrValues[i17];
                if (wk5.i0.n(g0Var.f439616d, business, true)) {
                    break;
                }
            }
        } catch (IllegalArgumentException unused2) {
        }
        h0Var = null;
        g0Var = null;
        if (h0Var == null || g0Var == null) {
            return null;
        }
        HashMap map = zt4.i.f447424a;
        zt4.h hVar = (zt4.h) zt4.i.f447424a.get(h0Var);
        if (hVar == null || (gVar = (zt4.g) hVar.f447423c.get(g0Var)) == null) {
            return null;
        }
        g0 g0Var2 = g0.f439606q;
        int i18 = gVar.f447418b;
        return (g0Var == g0Var2 && h0Var == h0.MICRO_PHONE && ((z2) ((q8) bv4.n0.c(q8.class))).Ca()) ? new Pair(Integer.valueOf(R.string.m4z), Integer.valueOf(i18)) : new Pair(Integer.valueOf(gVar.f447417a), Integer.valueOf(i18));
    }

    public r4 Ca(String permission) {
        h0 h0Var;
        kotlin.jvm.internal.o.g(permission, "permission");
        try {
            h0[] h0VarArrValues = h0.values();
            int length = h0VarArrValues.length;
            for (int i16 = 0; i16 < length; i16++) {
                h0Var = h0VarArrValues[i16];
                if (wk5.i0.n(h0Var.f439632d, permission, true)) {
                    break;
                }
            }
        } catch (IllegalArgumentException unused) {
        }
        h0Var = null;
        if (h0Var == null) {
            return null;
        }
        return r4.H(rg0.m.i() + '_' + permission);
    }

    public Integer Fa(String permission) {
        h0 h0Var;
        Integer num;
        kotlin.jvm.internal.o.g(permission, "permission");
        try {
            h0[] h0VarArrValues = h0.values();
            int length = h0VarArrValues.length;
            for (int i16 = 0; i16 < length; i16++) {
                h0Var = h0VarArrValues[i16];
                if (wk5.i0.n(h0Var.f439632d, permission, true)) {
                    break;
                }
            }
        } catch (IllegalArgumentException unused) {
        }
        h0Var = null;
        int iIntValue = -1;
        if (h0Var != null) {
            HashMap map = zt4.i.f447424a;
            zt4.h hVar = (zt4.h) zt4.i.f447424a.get(h0Var);
            if (hVar != null && (num = hVar.f447421a) != null) {
                iIntValue = num.intValue();
            }
        }
        return Integer.valueOf(iIntValue);
    }

    public String Ia(String permission, String str) {
        h0 h0Var;
        g0 g0Var;
        String string;
        String string2;
        kotlin.jvm.internal.o.g(permission, "permission");
        try {
            h0[] h0VarArrValues = h0.values();
            int length = h0VarArrValues.length;
            for (int i16 = 0; i16 < length; i16++) {
                h0Var = h0VarArrValues[i16];
                if (wk5.i0.n(h0Var.f439632d, permission, true)) {
                    break;
                }
            }
        } catch (IllegalArgumentException unused) {
        }
        h0Var = null;
        String strConcat = "";
        if (str == null && (str = BusinessStackRecorder.f182699f.c()) == null) {
            str = "";
        }
        try {
            g0[] g0VarArrValues = g0.values();
            int length2 = g0VarArrValues.length;
            for (int i17 = 0; i17 < length2; i17++) {
                g0Var = g0VarArrValues[i17];
                if (wk5.i0.n(g0Var.f439616d, str, true)) {
                    break;
                }
            }
        } catch (IllegalArgumentException unused2) {
        }
        g0Var = null;
        if (h0Var != null && g0Var != null) {
            HashMap map = zt4.i.f447424a;
            zt4.h hVar = (zt4.h) zt4.i.f447424a.get(h0Var);
            if (hVar != null) {
                zt4.g gVar = (zt4.g) hVar.f447423c.get(g0Var);
                Pair pair = gVar != null ? new Pair(Integer.valueOf(gVar.f447417a), Integer.valueOf(gVar.f447418b)) : null;
                Context context = a3.f181960a;
                Integer num = pair != null ? (Integer) pair.first : null;
                if (!(num == null || num.intValue() != -1)) {
                    num = null;
                }
                if (num == null || (string = context.getString(num.intValue())) == null) {
                    string = "";
                }
                Integer num2 = pair != null ? (Integer) pair.second : null;
                Integer num3 = num2 == null || num2.intValue() != -1 ? num2 : null;
                if (num3 != null && (string2 = context.getString(num3.intValue())) != null) {
                    strConcat = string2;
                }
                strConcat = string.concat(strConcat);
            }
        }
        if ((!(strConcat.length() == 0) && g0Var != null) || h0Var == null) {
            return strConcat;
        }
        String value = h0Var.f439632d;
        kotlin.jvm.internal.o.f(value, "value");
        String string3 = a3.f181960a.getString(Fa(value).intValue());
        kotlin.jvm.internal.o.f(string3, "getString(...)");
        return string3;
    }

    public Integer Ka(String permission) {
        h0 h0Var;
        Integer num;
        kotlin.jvm.internal.o.g(permission, "permission");
        try {
            h0[] h0VarArrValues = h0.values();
            int length = h0VarArrValues.length;
            for (int i16 = 0; i16 < length; i16++) {
                h0Var = h0VarArrValues[i16];
                if (wk5.i0.n(h0Var.f439632d, permission, true)) {
                    break;
                }
            }
        } catch (IllegalArgumentException unused) {
        }
        h0Var = null;
        int iIntValue = -1;
        if (h0Var != null) {
            HashMap map = zt4.i.f447424a;
            zt4.h hVar = (zt4.h) zt4.i.f447424a.get(h0Var);
            if (hVar != null && (num = hVar.f447422b) != null) {
                iIntValue = num.intValue();
            }
        }
        return Integer.valueOf(iIntValue);
    }

    public String Ma(String permission) {
        kotlin.jvm.internal.o.g(permission, "permission");
        HashMap map = zt4.i.f447424a;
        String str = (String) zt4.i.f447426c.get(permission);
        if (!(true ^ (str == null || str.length() == 0))) {
            str = null;
        }
        if (str != null) {
            return str;
        }
        return null;
    }

    public boolean Na(h0 permission) {
        Activity activity;
        kotlin.jvm.internal.o.g(permission, "permission");
        fu4.t tVar = fu4.t.f233727a;
        WeakReference weakReferenceI = com.tencent.mm.app.x.INSTANCE.i();
        if (weakReferenceI != null && (activity = (Activity) weakReferenceI.get()) != null) {
            oh5.l lVar = (oh5.l) fu4.t.f233728b.get(activity + '_' + permission.f439632d);
            if (lVar != null) {
                return ((Boolean) lVar.f319907d).booleanValue();
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x008f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public yt4.i0 Pa(android.content.Context r9, java.lang.String r10, int r11) {
        /*
            r8 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.o.g(r9, r0)
            java.lang.String r0 = "permission"
            kotlin.jvm.internal.o.g(r10, r0)
            java.util.HashMap r0 = zt4.i.f447425b
            java.lang.Object r0 = r0.get(r10)
            yt4.h0 r0 = (yt4.h0) r0
            r1 = 0
            r2 = 0
            yt4.g0[] r3 = yt4.g0.values()     // Catch: java.lang.IllegalArgumentException -> L26
            int r4 = r3.length     // Catch: java.lang.IllegalArgumentException -> L26
            r5 = r1
        L1a:
            if (r5 >= r4) goto L26
            r6 = r3[r5]     // Catch: java.lang.IllegalArgumentException -> L26
            int r7 = r6.f439617e     // Catch: java.lang.IllegalArgumentException -> L26
            if (r7 != r11) goto L23
            goto L27
        L23:
            int r5 = r5 + 1
            goto L1a
        L26:
            r6 = r2
        L27:
            if (r0 == 0) goto L2e
            eu4.g r3 = eu4.g.f224072a
            r3.c(r0, r6, r2)
        L2e:
            r3 = 1
            boolean r10 = pp4.u.d(r9, r10, r3)
            v55.c1 r4 = v55.c1.f378898a
            com.tencent.mm.sensitive.RepairConfigAppBrandPermissionNullBusinessTest r5 = new com.tencent.mm.sensitive.RepairConfigAppBrandPermissionNullBusinessTest
            r5.<init>()
            int r4 = r4.g(r5)
            if (r4 != r3) goto L41
            r6 = r2
        L41:
            if (r10 != 0) goto L46
            yt4.i0 r9 = yt4.i0.SYSTEM_REFUSE
            return r9
        L46:
            yt4.i0 r10 = yt4.i0.GRANTED
            if (r6 != 0) goto L6f
            java.lang.String r0 = com.tencent.mm.sdk.platformtools.z.f182616a
            boolean r0 = vs4.c.a()
            if (r0 == 0) goto L5a
            yt4.x0 r0 = new yt4.x0
            r0.<init>(r9)
            ah0.v.V(r0)
        L5a:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r0 = "unknown business: "
            r9.<init>(r0)
            r9.append(r11)
            java.lang.String r9 = r9.toString()
            java.lang.String r11 = r8.f439586d
            com.tencent.mm.sdk.platformtools.m2.j(r11, r9, r2)
            return r10
        L6f:
            if (r0 == 0) goto L92
            java.lang.String r9 = r0.f439632d
            java.lang.String r11 = "value"
            kotlin.jvm.internal.o.f(r9, r11)
            com.tencent.mm.sdk.platformtools.r4 r9 = r8.Ca(r9)
            if (r9 == 0) goto L8f
            java.lang.Boolean r11 = r6.f439618f
            boolean r11 = r11.booleanValue()
            r11 = r11 ^ r3
            java.lang.String r0 = r6.f439616d
            boolean r9 = r9.getBoolean(r0, r11)
            if (r9 != r3) goto L8f
            goto L90
        L8f:
            r3 = r1
        L90:
            oh5.f0 r2 = oh5.f0.f319900a
        L92:
            if (r2 != 0) goto L95
            goto L96
        L95:
            r1 = r3
        L96:
            if (r1 != 0) goto L9a
            yt4.i0 r10 = yt4.i0.BUSINESS_REFUSE
        L9a:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: yt4.e1.Pa(android.content.Context, java.lang.String, int):yt4.i0");
    }

    public boolean Ra(String permission, String business) {
        kotlin.jvm.internal.o.g(permission, "permission");
        kotlin.jvm.internal.o.g(business, "business");
        return b2.X() && kotlin.jvm.internal.o.b(permission, h0.LOCAION.f439632d) && n0.f439661m1.contains(business);
    }

    public boolean Sa(h0 permission, g0 business) {
        kotlin.jvm.internal.o.g(permission, "permission");
        kotlin.jvm.internal.o.g(business, "business");
        return b2.X() && permission == h0.LOCAION && n0.f439661m1.contains(business.f439616d);
    }

    public void Ta(g0 business) {
        kotlin.jvm.internal.o.g(business, "business");
        BusinessStackRecorder.f182699f.b().a("com.tencent.mm.sensitive.SENSITIVE_PAGE_ENTER", business.name());
    }

    public g0 aa(int i16) {
        Object next;
        Iterator<E> it = t0.f439684a.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((g0) next).f439617e == i16) {
                break;
            }
        }
        return (g0) next;
    }

    public void cb(g0 business) {
        kotlin.jvm.internal.o.g(business, "business");
        BusinessStackRecorder.f182699f.b().a("com.tencent.mm.sensitive.SENSITIVE_PAGE_EXIT", business.name());
    }

    public g0 da(String str) {
        Object next;
        Iterator<E> it = t0.f439684a.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (kotlin.jvm.internal.o.b(((g0) next).f439616d, str)) {
                break;
            }
        }
        return (g0) next;
    }

    public boolean fa(Activity activity, h0 h0Var, g0 g0Var, l0 l0Var) {
        if (h0Var == null || g0Var == null) {
            return false;
        }
        eu4.g.f224072a.c(h0Var, g0Var, null);
        return fu4.t.f233727a.c(activity, h0Var, g0Var, new w0(l0Var));
    }

    public boolean ga(h0 permission, g0 business, l0 listener) {
        kotlin.jvm.internal.o.g(permission, "permission");
        kotlin.jvm.internal.o.g(business, "business");
        kotlin.jvm.internal.o.g(listener, "listener");
        eu4.g.f224072a.c(permission, business, null);
        return fu4.t.f233727a.d(permission, business, new v0(listener));
    }

    public void hb(String business) {
        kotlin.jvm.internal.o.g(business, "business");
        BusinessStackRecorder.f182699f.b().b("com.tencent.mm.sensitive.SENSITIVE_PAGE_ENTER", business, "");
    }

    public void lb(String business) {
        kotlin.jvm.internal.o.g(business, "business");
        BusinessStackRecorder.f182699f.b().b("com.tencent.mm.sensitive.SENSITIVE_PAGE_EXIT", business, "");
    }

    public boolean ma(h0 permission, l0 l0Var) {
        g0 g0Var;
        kotlin.jvm.internal.o.g(permission, "permission");
        String strC = BusinessStackRecorder.f182699f.c();
        if (strC != null) {
            try {
                g0[] g0VarArrValues = g0.values();
                int length = g0VarArrValues.length;
                for (int i16 = 0; i16 < length; i16++) {
                    g0Var = g0VarArrValues[i16];
                    if (wk5.i0.n(g0Var.f439616d, strC, true)) {
                        break;
                    }
                }
            } catch (IllegalArgumentException unused) {
            }
            g0Var = null;
        } else {
            g0Var = null;
        }
        boolean zD = g0Var != null ? l0Var != null ? fu4.t.f233727a.d(permission, g0Var, new u0(l0Var)) : fu4.t.f233727a.d(permission, g0Var, null) : false;
        eu4.g.f224072a.c(permission, g0Var, null);
        return zD;
    }

    public void ob(String str, String str2, boolean z16) {
        if (kotlin.jvm.internal.o.b(str, h0.LOCAION.f439632d) && z16) {
            r4.H("MMKV_NAME_SENSITIVE_LOCATION_LAST_RESET_TIME").putLong(str2, System.currentTimeMillis());
        }
        if (str == null) {
            str = "";
        }
        r4 r4VarCa = Ca(str);
        if (r4VarCa != null) {
            if (str2 == null) {
                str2 = "";
            }
            r4VarCa.putBoolean(str2, z16);
        }
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        fu4.t tVar = fu4.t.f233727a;
        IListener iListener = fu4.t.f233732f;
        tVar.g();
        iListener.alive();
        int iR = rg0.j1.u().d().r(y2.USERINFO_EXT_USER_STATUS_INT_SYNC, 0);
        boolean z16 = (iR & 4) == 4;
        m2.j("MicroMsg.ConfigStorageLogic", "extUserStatus: " + iR + ", isSensitiveRegion: " + z16, null);
        if (z16) {
            List<String> wechatBussinessDefaultCloseList = n0.f439661m1;
            kotlin.jvm.internal.o.f(wechatBussinessDefaultCloseList, "wechatBussinessDefaultCloseList");
            for (String str : wechatBussinessDefaultCloseList) {
                long j16 = r4.H("MMKV_NAME_SENSITIVE_LOCATION_LAST_RESET_TIME").getLong(str, 0L);
                String value = h0.LOCAION.f439632d;
                kotlin.jvm.internal.o.f(value, "value");
                r4 r4VarCa = Ca(value);
                if ((r4VarCa != null ? r4VarCa.getBoolean(str, false) : false) && System.currentTimeMillis() - j16 >= 172800000) {
                    ob(value, str, false);
                }
            }
        }
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        fu4.t tVar = fu4.t.f233727a;
        IListener iListener = fu4.t.f233732f;
        fu4.t.f233731e.putBoolean(fu4.t.f233730d, true);
        iListener.dead();
    }

    @Override // bv4.w
    public void onCreate(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        super.onCreate(context);
        kotlinx.coroutines.l.d(h2.f293122d, null, null, new z0(this, null), 3, null);
    }

    public boolean sa(h0 permission, g0 g0Var) {
        Boolean bool;
        g0 g0Var2;
        kotlin.jvm.internal.o.g(permission, "permission");
        boolean zBooleanValue = false;
        if (g0Var == null) {
            String strC = BusinessStackRecorder.f182699f.c();
            if (strC != null) {
                try {
                    g0[] g0VarArrValues = g0.values();
                    int length = g0VarArrValues.length;
                    for (int i16 = 0; i16 < length; i16++) {
                        g0Var2 = g0VarArrValues[i16];
                        if (wk5.i0.n(g0Var2.f439616d, strC, true)) {
                            break;
                        }
                    }
                } catch (IllegalArgumentException unused) {
                }
                g0Var2 = null;
                g0Var = g0Var2;
            } else {
                g0Var = null;
            }
        }
        eu4.g.f224072a.c(permission, g0Var, null);
        String value = permission.f439632d;
        kotlin.jvm.internal.o.f(value, "value");
        r4 r4VarCa = Ca(value);
        if (r4VarCa == null) {
            return true;
        }
        String str = g0Var != null ? g0Var.f439616d : null;
        if (g0Var != null && (bool = g0Var.f439618f) != null) {
            zBooleanValue = bool.booleanValue();
        }
        return r4VarCa.getBoolean(str, !zBooleanValue);
    }

    public void sb(h0 p16, long j16, String str) {
        g0 g0Var;
        HashMap map;
        kotlin.jvm.internal.o.g(p16, "p");
        if (j16 == 162) {
            HashMap map2 = zt4.i.f447424a;
            zt4.h hVar = (zt4.h) zt4.i.f447424a.get(p16);
            if (hVar != null && (map = hVar.f447423c) != null) {
                for (Map.Entry entry : map.entrySet()) {
                    ((e1) ((n0) bv4.n0.c(n0.class))).ob(p16.f439632d, ((g0) entry.getKey()).f439616d, !r3.Sa(p16, (g0) entry.getKey()));
                }
            }
        }
        if (str == null) {
            str = "";
        }
        int i16 = 0;
        g0 g0Var2 = null;
        try {
            g0[] g0VarArrValues = g0.values();
            int length = g0VarArrValues.length;
            for (int i17 = 0; i17 < length; i17++) {
                g0Var = g0VarArrValues[i17];
                if (wk5.i0.n(g0Var.f439616d, str, true)) {
                    break;
                }
            }
        } catch (IllegalArgumentException unused) {
        }
        g0Var = null;
        if (g0Var == null) {
            String strC = BusinessStackRecorder.f182699f.c();
            if (strC != null) {
                try {
                    g0[] g0VarArrValues2 = g0.values();
                    int length2 = g0VarArrValues2.length;
                    while (true) {
                        if (i16 >= length2) {
                            break;
                        }
                        g0 g0Var3 = g0VarArrValues2[i16];
                        if (wk5.i0.n(g0Var3.f439616d, strC, true)) {
                            g0Var2 = g0Var3;
                            break;
                        }
                        i16++;
                    }
                } catch (IllegalArgumentException unused2) {
                }
            }
        } else {
            g0Var2 = g0Var;
        }
        eu4.h.f224079a.a(j16, Long.valueOf(p16.f439633e), Long.valueOf(g0Var2 != null ? g0Var2.f439617e : -1L), Boolean.TRUE);
    }

    public void vb(Activity activity, String appid, String permission, int i16, m0 callback) {
        g0 g0Var;
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(appid, "appid");
        kotlin.jvm.internal.o.g(permission, "permission");
        kotlin.jvm.internal.o.g(callback, "callback");
        h0 h0Var = (h0) zt4.i.f447425b.get(permission);
        try {
            g0[] g0VarArrValues = g0.values();
            int length = g0VarArrValues.length;
            for (int i17 = 0; i17 < length; i17++) {
                g0Var = g0VarArrValues[i17];
                if (g0Var.f439617e == i16) {
                    break;
                }
            }
        } catch (IllegalArgumentException unused) {
        }
        g0Var = null;
        if (h0Var == null) {
            i0 i0Var = i0.ERROR;
            i0Var.f439641d = "unknown permission";
            callback.a(i0Var);
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append(appid);
        sb6.append('_');
        sb6.append(h0Var != null ? h0Var.f439632d : null);
        String string = sb6.toString();
        r4 r4VarH = r4.H("freq_mmkv_key_ver_2");
        if (r4VarH != null) {
            r4VarH.putLong(string, System.currentTimeMillis() / 1000);
        }
        g0 g0Var2 = v55.c1.f378898a.g(new RepairConfigAppBrandPermissionNullBusinessTest()) == 1 ? null : g0Var;
        i0 i0Var2 = i0.GRANTED;
        if (h0Var != null && g0Var2 == null) {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            if (vs4.c.a()) {
                ah0.v.V(new a1(activity));
            }
            eu4.g.f224072a.c(h0Var, null, appid);
            m2.j(this.f439586d, "unknown business: " + i16, null);
            if (pp4.u.d(activity, permission, true)) {
                callback.a(i0Var2);
                return;
            } else {
                pp4.u.j(activity, 0, new b1(callback), new String[]{permission}, Ma(permission), Ia(permission, null));
                return;
            }
        }
        if (h0Var == null || g0Var2 == null) {
            return;
        }
        eu4.g.f224072a.c(h0Var, g0Var2, appid);
        int iOrdinal = Pa(activity, permission, i16).ordinal();
        if (iOrdinal == 0) {
            BusinessStackRecorder.f182699f.b().a("com.tencent.mm.sensitive.SENSITIVE_PAGE_ENTER", g0Var2.name());
            String value = h0Var.f439632d;
            kotlin.jvm.internal.o.f(value, "value");
            pp4.u.j(activity, 0, new c1(g0Var2, callback, this, activity, appid, permission, i16), new String[]{permission}, Ma(value), Ia(value, g0Var2.f439616d));
            return;
        }
        if (iOrdinal != 1) {
            callback.a(i0Var2);
        } else {
            if (fu4.t.f233727a.c(activity, h0Var, g0Var2, new d1(callback))) {
                return;
            }
            callback.a(i0Var2);
        }
    }

    public String ya() throws JSONException {
        JSONArray jSONArray = new JSONArray();
        HashMap map = zt4.i.f447424a;
        for (Map.Entry entry : zt4.i.f447424a.entrySet()) {
            h0 h0Var = (h0) entry.getKey();
            String[] strArr = (String[]) ((LinkedHashMap) f439585f).get(h0Var);
            if (strArr != null ? pp4.u.h(a3.f181960a, (String[]) Arrays.copyOf(strArr, strArr.length)) : false) {
                Iterator it = ((zt4.h) entry.getValue()).f447423c.entrySet().iterator();
                while (it.hasNext()) {
                    g0 g0Var = (g0) ((Map.Entry) it.next()).getKey();
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("type", h0Var.f439633e);
                    jSONObject.put("biz", g0Var.f439617e);
                    String value = h0Var.f439632d;
                    kotlin.jvm.internal.o.f(value, "value");
                    r4 r4VarCa = Ca(value);
                    int i16 = 1;
                    if (!(r4VarCa != null && r4VarCa.getBoolean(g0Var.f439616d, true))) {
                        i16 = 2;
                    }
                    jSONObject.put("status", i16);
                    jSONArray.put(jSONObject);
                }
            }
        }
        String string = jSONArray.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return wk5.i0.s(string, ',', ';', false, 4, null);
    }
}
