package yq;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import com.eclipsesource.mmv8.Platform;

/* loaded from: classes8.dex */
public abstract class u {

    /* renamed from: a, reason: collision with root package name */
    public static final SparseArray f438429a;

    /* renamed from: b, reason: collision with root package name */
    public static final SparseArray f438430b;

    /* renamed from: c, reason: collision with root package name */
    public static Boolean f438431c;

    /* renamed from: d, reason: collision with root package name */
    public static Boolean f438432d;

    /* renamed from: e, reason: collision with root package name */
    public static Boolean f438433e;

    /* renamed from: f, reason: collision with root package name */
    public static final String f438434f;

    /* renamed from: g, reason: collision with root package name */
    public static Boolean f438435g;

    /* renamed from: h, reason: collision with root package name */
    public static Boolean f438436h;

    static {
        new Rect(0, 0, 0, 0);
        f438429a = new SparseArray(4);
        f438430b = new SparseArray(4);
        f438431c = null;
        f438432d = null;
        f438433e = null;
        f438434f = "xiaomi&28, redmi&28, samsung&28, vivo&28, oppo&29, huawei&29, honor&29, oneplus&29, meizu&24, smartisan&24, other&29";
        f438435g = null;
        f438436h = null;
    }

    public static ViewGroup a(Window window, View view) {
        ViewGroup viewGroup;
        ViewParent viewParent = null;
        if (window == null) {
            return null;
        }
        xq.c cVar = new xq.c(window, "mContentRoot", null);
        cVar.b();
        if (cVar.f426199c != null) {
            try {
                viewGroup = (ViewGroup) cVar.a();
            } catch (IllegalAccessException | IllegalArgumentException | NoSuchFieldException e16) {
                rc.c.b("MicroMsg.UIUtils", e16.toString(), new Object[0]);
            }
        } else {
            viewGroup = null;
        }
        if (viewGroup != null) {
            return viewGroup;
        }
        if (view != null) {
            for (ViewParent parent = view.getParent(); parent != window.getDecorView() && parent != null; parent = parent.getParent()) {
                viewParent = parent;
            }
        }
        if (viewParent == null) {
            View childAt = ((ViewGroup) window.getDecorView()).getChildAt(0);
            if (childAt instanceof ViewGroup) {
                return (ViewGroup) childAt;
            }
            window.clearFlags(Integer.MIN_VALUE);
        }
        return (ViewGroup) viewParent;
    }

    public static int b(Context context) {
        try {
            Resources resources = context.getResources();
            int identifier = resources.getIdentifier("status_bar_height", "dimen", Platform.ANDROID);
            if (identifier != 0) {
                return resources.getDimensionPixelSize(identifier);
            }
        } catch (Resources.NotFoundException e16) {
            rc.c.b("MicroMsg.ResourceCompat", "get res of status_bar_height fail %s", e16.toString());
        }
        return 25;
    }

    public static Point c(Context context) {
        Point point = new Point();
        if (context == null) {
            return point;
        }
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        defaultDisplay.getRealSize(point);
        Point point2 = new Point();
        defaultDisplay.getSize(point2);
        int i16 = point.x;
        double d16 = i16;
        int i17 = point2.x;
        if (d16 <= i17 * 1.7d && i16 != i17 && (context instanceof Activity)) {
            point.x = ((Activity) context).getWindow().getDecorView().getWidth();
        }
        return point;
    }

    public static Point d(Context context) {
        Point point = new Point();
        if (context == null) {
            return point;
        }
        ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getSize(point);
        return point;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x011d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean e(android.content.Context r11, boolean r12) {
        /*
            Method dump skipped, instructions count: 302
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: yq.u.e(android.content.Context, boolean):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean f() {
        /*
            java.lang.Boolean r0 = yq.u.f438435g
            if (r0 != 0) goto L8
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            yq.u.f438435g = r0
        L8:
            java.lang.Boolean r0 = yq.u.f438435g
            boolean r0 = r0.booleanValue()
            r1 = 0
            if (r0 == 0) goto L4d
            java.lang.Boolean r0 = yq.u.f438431c
            r2 = 1
            if (r0 != 0) goto L1d
            java.lang.Boolean r0 = new java.lang.Boolean
            r0.<init>(r2)
            yq.u.f438431c = r0
        L1d:
            java.lang.Boolean r0 = yq.u.f438431c
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L43
            java.lang.Boolean r0 = yq.u.f438436h
            if (r0 != 0) goto L2d
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            yq.u.f438436h = r0
        L2d:
            java.lang.Boolean r0 = yq.u.f438436h
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L3b
            boolean r0 = h()
            if (r0 == 0) goto L43
        L3b:
            int r0 = android.os.Build.VERSION.SDK_INT
            r3 = 26
            if (r0 < r3) goto L43
            r0 = r2
            goto L44
        L43:
            r0 = r1
        L44:
            if (r0 != 0) goto L4c
            boolean r0 = g()
            if (r0 == 0) goto L4d
        L4c:
            r1 = r2
        L4d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: yq.u.f():boolean");
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public static boolean g() throws NumberFormatException {
        if (f438431c == null) {
            f438431c = new Boolean(true);
        }
        if (f438431c.booleanValue()) {
            if (f438436h == null) {
                f438436h = Boolean.FALSE;
            }
            if (f438436h.booleanValue() || h()) {
                if (f438433e == null) {
                    f438433e = new Boolean(false);
                    try {
                        rc.c.c("MicroMsg.UIUtils", "dancy test darkModeUsableBrandAPI: %s", "");
                    } catch (Exception e16) {
                        rc.c.b("MicroMsg.UIUtils", "darModeUsableBrandAPI %s", e16.toString());
                    }
                    if (!TextUtils.isEmpty("")) {
                        String lowerCase = Build.BRAND.toLowerCase();
                        if (f438434f.contains(lowerCase)) {
                            for (String str : "".split(",")) {
                                if (str.contains(lowerCase)) {
                                    rc.c.c("MicroMsg.UIUtils", "dancy test usable brandAPI: %s", str);
                                    String[] strArrSplit = str.split("&");
                                    if (strArrSplit.length >= 2 && !TextUtils.isEmpty(strArrSplit[1])) {
                                        try {
                                            int i16 = Integer.parseInt(strArrSplit[1]);
                                            rc.c.a("MicroMsg.UIUtils", "dancy test api: %s", Integer.valueOf(i16));
                                            if (Build.VERSION.SDK_INT >= i16) {
                                                f438433e = new Boolean(true);
                                            }
                                        } catch (NumberFormatException e17) {
                                            rc.c.b("MicroMsg.UIUtils", "parse api error! %s", e17.toString());
                                        }
                                    }
                                }
                            }
                        } else if ("".contains("other") && Build.VERSION.SDK_INT >= 29) {
                            f438433e = new Boolean(true);
                        }
                    }
                }
                if (f438433e.booleanValue()) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean h() {
        if (f438432d == null) {
            try {
                f438432d = new Boolean(false);
            } catch (Exception e16) {
                rc.c.b("MicroMsg.UIUtils", "isDarkModeUnusedOn %s", e16.toString());
                f438432d = new Boolean(false);
            }
        }
        return f438432d.booleanValue();
    }
}
