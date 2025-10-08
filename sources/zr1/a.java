package zr1;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.view.Window;
import androidx.fragment.app.Fragment;
import bv4.n0;
import com.tencent.midas.comm.log.util.APLogFileUtil;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.mm.ui.vas.VASActivity;
import com.tencent.mm.ui.vas.VASCommonFragment;
import j45.t;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import l44.a0;
import nt0.w1;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import pa0.z2;
import rg0.j1;
import vj.q8;
import ym5.l;

/* loaded from: classes9.dex */
public abstract class a {
    public static Object a(Object obj, int i16) throws JSONException {
        if (obj == null || i16 >= 20) {
            return null;
        }
        int i17 = 0;
        if (obj instanceof List) {
            List list = (List) obj;
            try {
                JSONArray jSONArray = new JSONArray();
                for (Object obj2 : list) {
                    if (i17 >= 100) {
                        break;
                    }
                    Object objA = a(obj2, i16 + 1);
                    if (objA != null) {
                        jSONArray.put(objA);
                        i17++;
                    }
                }
                return jSONArray;
            } catch (Exception e16) {
                m2.e("Amoeba.DataReportUtils", "[genJSONObject] List object : " + obj + ", throw Exception : " + e16.getMessage(), null);
            }
        } else if (obj instanceof Map) {
            Map map = (Map) obj;
            try {
                JSONObject jSONObject = new JSONObject();
                for (Object obj3 : map.keySet()) {
                    if (i17 >= 100) {
                        break;
                    }
                    Object obj4 = map.get(obj3);
                    if (obj4 != null && (obj3 instanceof String) && (!(obj4 instanceof String) || !l.e((String) obj4))) {
                        String lowerCase = ((String) obj3).toLowerCase(Locale.ROOT);
                        try {
                            Object objA2 = a(obj4, i16 + 1);
                            if (objA2 != null) {
                                jSONObject.put(lowerCase, objA2);
                                i17++;
                            }
                        } catch (Exception e17) {
                            m2.e("Amoeba.DataReportUtils", "[genJSONObject] jm object : " + obj + ", throw Exception : " + e17.getMessage(), null);
                        }
                    }
                }
                return jSONObject;
            } catch (Exception e18) {
                m2.e("Amoeba.DataReportUtils", "[genJSONObject] Map object : " + obj + ", throw Exception : " + e18.getMessage(), null);
            }
        } else if (obj instanceof Set) {
            Set set = (Set) obj;
            try {
                JSONArray jSONArray2 = new JSONArray();
                for (Object obj5 : set) {
                    if (i17 >= 100) {
                        break;
                    }
                    Object objA3 = a(obj5, i16 + 1);
                    if (objA3 != null) {
                        jSONArray2.put(objA3);
                        i17++;
                    }
                }
                return jSONArray2;
            } catch (Exception e19) {
                m2.e("Amoeba.DataReportUtils", "[genJSONObject] Set object : " + obj + ", throw Exception : " + e19.getMessage(), null);
            }
        } else {
            if (obj instanceof String) {
                String str = (String) obj;
                try {
                    if (str.contains(",")) {
                        str.contains("|");
                        return str.replace(",", "|");
                    }
                } catch (Exception e26) {
                    m2.e("Amoeba.DataReportUtils", "[genJSONObject] String object : " + obj + ", throw Exception : " + e26.getMessage(), null);
                }
                return str;
            }
            if ((obj instanceof Number) || (obj instanceof Boolean)) {
                return obj;
            }
            m2.e("Amoeba.DataReportUtils", "[genJSONObject] object type is error : " + obj, null);
        }
        return null;
    }

    public static Window b(Object obj) {
        Activity activity;
        Window window;
        if (obj == null || !(obj instanceof Activity)) {
            return null;
        }
        Activity activity2 = (Activity) obj;
        return (!(activity2 instanceof VASActivity) || (activity = ((VASActivity) activity2)._activity) == null || (window = activity.getWindow()) == null) ? activity2.getWindow() : window;
    }

    public static or1.a c(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof or1.a) {
            return (or1.a) obj;
        }
        if (!n(obj) || !(obj instanceof View)) {
            if (m(obj)) {
                return new or1.a(obj);
            }
            return null;
        }
        Context contextG = g((View) obj);
        if (contextG != null) {
            return new or1.a(contextG);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Type inference failed for: r0v25 */
    /* JADX WARN: Type inference failed for: r0v26 */
    /* JADX WARN: Type inference failed for: r0v27 */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r0v29 */
    /* JADX WARN: Type inference failed for: r0v30 */
    /* JADX WARN: Type inference failed for: r0v31 */
    /* JADX WARN: Type inference failed for: r0v32 */
    /* JADX WARN: Type inference failed for: r0v33 */
    /* JADX WARN: Type inference failed for: r0v34 */
    /* JADX WARN: Type inference failed for: r0v73 */
    /* JADX WARN: Type inference failed for: r0v74 */
    public static int d() {
        if (!j1.a()) {
            return 0;
        }
        boolean zB = js4.d.b();
        boolean z16 = zB;
        if (((a0) n0.c(a0.class)).isTeenMode()) {
            z16 = (zB ? 1 : 0) | 2;
        }
        boolean z17 = z16;
        if (((a0) n0.c(a0.class)).X7() == 2) {
            z17 = (z16 ? 1 : 0) | 4;
        }
        boolean z18 = z17;
        if (((a0) n0.c(a0.class)).X7() == 0) {
            z18 = (z17 ? 1 : 0) | '\b';
        }
        boolean z19 = z18;
        if (((a0) n0.c(a0.class)).X7() == 1) {
            z19 = (z18 ? 1 : 0) | 16;
        }
        boolean z26 = z19;
        if (((a0) n0.c(a0.class)).D3() == 2) {
            z26 = (z19 ? 1 : 0) | ' ';
        }
        boolean z27 = z26;
        if (((a0) n0.c(a0.class)).D3() == 0) {
            z27 = (z26 ? 1 : 0) | '@';
        }
        boolean z28 = z27;
        if (((a0) n0.c(a0.class)).D3() == 1) {
            z28 = (z27 ? 1 : 0) | '\u0080';
        }
        boolean z29 = z28;
        if (((a0) n0.c(a0.class)).Ob() == 2) {
            z29 = (z28 ? 1 : 0) | '\u0100';
        }
        boolean z36 = z29;
        if (((a0) n0.c(a0.class)).Ob() == 0) {
            z36 = (z29 ? 1 : 0) | '\u0200';
        }
        boolean z37 = z36;
        if (((a0) n0.c(a0.class)).Ob() == 1) {
            z37 = (z36 ? 1 : 0) | '\u0400';
        }
        boolean z38 = z37;
        if (js4.d.e()) {
            z38 = (z37 ? 1 : 0) | '\u0800';
        }
        boolean z39 = z38;
        if (js4.d.g()) {
            z39 = (z38 ? 1 : 0) | '\u1000';
        }
        ?? r06 = z39;
        if (((z2) ((q8) n0.c(q8.class))).Ca()) {
            r06 = (z39 ? 1 : 0) | 8192;
        }
        if (!((w1.i() & 32768) == 32768)) {
            r06 = (r06 == true ? 1 : 0) | '\u4000';
        }
        int i16 = r06;
        return ((z2) ((q8) n0.c(q8.class))).ga() ? i16 | 32768 : i16;
    }

    public static int e(Context context) {
        if (!w4.s(context)) {
            return -1;
        }
        if (w4.i(context) == 0) {
            return 1;
        }
        if (w4.o(context)) {
            return 2;
        }
        if (w4.p(context)) {
            return 3;
        }
        if (w4.q(context)) {
            return 4;
        }
        return w4.r(context) ? 5 : 0;
    }

    public static String f(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr == null || stackTraceElementArr.length <= 0) {
            return "";
        }
        StringBuilder sb6 = new StringBuilder(APLogFileUtil.SEPARATOR_LINE);
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            sb6.append(stackTraceElement.toString());
            sb6.append(APLogFileUtil.SEPARATOR_LINE);
        }
        return sb6.toString();
    }

    public static Context g(View view) {
        WeakReference weakReference;
        if (view == null) {
            return null;
        }
        Context context = null;
        for (int i16 = 0; i16 < 100; i16++) {
            Context context2 = view.getContext();
            if (context2 != null && (context2 instanceof Activity)) {
                context = context2;
            }
            cr1.c cVarL = br1.a.l(view, false);
            view = (cVarL == null || (weakReference = cVarL.f205529e) == null) ? null : (View) weakReference.get();
            if (view == null) {
                break;
            }
        }
        return context;
    }

    public static View h(Object obj) {
        Window window;
        Window windowB;
        WeakReference weakReference;
        Window windowB2;
        if (obj == null) {
            return null;
        }
        if (!(obj instanceof View)) {
            if (obj instanceof Activity) {
                Window windowB3 = b(obj);
                if (windowB3 != null) {
                    return windowB3.getDecorView();
                }
            } else if (obj instanceof Fragment) {
                Context context = ((Fragment) obj).getContext();
                if (context != null && (context instanceof Activity) && (windowB = b(context)) != null) {
                    return windowB.getDecorView();
                }
            } else if ((obj instanceof Dialog) && (window = ((Dialog) obj).getWindow()) != null) {
                return window.getDecorView();
            }
            return null;
        }
        View view = (View) obj;
        View view2 = view;
        for (int i16 = 0; i16 < 100; i16++) {
            Context contextG = g(view2);
            if (contextG != null && (contextG instanceof Activity) && (windowB2 = b(contextG)) != null) {
                return windowB2.getDecorView();
            }
            cr1.c cVarL = br1.a.l(view, false);
            Object parent = (cVarL == null || (weakReference = cVarL.f205529e) == null) ? null : (View) weakReference.get();
            if (parent == null) {
                parent = view.getParent();
            }
            if (parent == null || !(parent instanceof View)) {
                break;
            }
            view2 = (View) parent;
        }
        return view2;
    }

    public static boolean i(Object obj) {
        if (obj == null) {
            return false;
        }
        return obj instanceof v0;
    }

    public static boolean j() {
        if (vs4.c.a()) {
            return true;
        }
        String str = z.f182616a;
        return false;
    }

    public static boolean k(String str) {
        return l.c(str, "FinderHomeAffinityUI") || l.c(str, "FinderHomeUI") || l.c(str, "FinderMultiTaskUI");
    }

    public static boolean l(Object obj) {
        if (obj == null) {
            return false;
        }
        VASActivity vASActivity = null;
        if (obj instanceof View) {
            Context context = ((View) obj).getContext();
            if (context != null && (context instanceof VASActivity)) {
                vASActivity = (VASActivity) context;
            }
        } else if (obj instanceof VASActivity) {
            vASActivity = (VASActivity) obj;
        } else if (obj instanceof VASCommonFragment) {
            vASActivity = ((VASCommonFragment) obj).f197740p;
        }
        return vASActivity != null && t.c(vASActivity.getIntent());
    }

    public static boolean m(Object obj) {
        if (obj == null) {
            return false;
        }
        return (obj instanceof Activity) || (obj instanceof Fragment) || (obj instanceof or1.a);
    }

    public static boolean n(Object obj) {
        if (obj == null) {
            return false;
        }
        return obj instanceof View;
    }
}
