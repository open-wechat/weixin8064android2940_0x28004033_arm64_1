package yh;

import android.text.TextUtils;
import android.view.View;
import bv4.n0;
import com.eclipsesource.mmv8.Platform;
import com.tencent.matrix.battery.accumulate.persist.FlattProperty;
import com.tencent.mm.app.c5;
import com.tencent.mm.app.m2;
import com.tencent.mm.plugin.ball.view.FloatBallView;
import com.tencent.mm.plugin.ball.view.FloatMenuView;
import com.tencent.mm.sdk.platformtools.a3;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import vt.r0;

/* loaded from: classes11.dex */
public abstract class i {
    public static String a(String str) {
        if (str == null || str.length() == 0) {
            return str;
        }
        return Character.toTitleCase(str.charAt(0)) + str.substring(1);
    }

    /* JADX WARN: Removed duplicated region for block: B:239:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x0221  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static f4.d b(yg.o2 r14) {
        /*
            Method dump skipped, instructions count: 603
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: yh.i.b(yg.o2):f4.d");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:49:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String c(yg.c1 r3) {
        /*
            java.lang.String r0 = r3.f436327s
            int r1 = r0.hashCode()
            r2 = 1
            switch(r1) {
                case -1462962565: goto L33;
                case -1367725928: goto L29;
                case -1068784020: goto L1f;
                case 97555: goto L15;
                case 1192142491: goto Lb;
                default: goto La;
            }
        La:
            goto L3d
        Lb:
            java.lang.String r1 = "alertThermal"
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto L3d
            r1 = 3
            goto L3e
        L15:
            java.lang.String r1 = "biz"
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto L3d
            r1 = r2
            goto L3e
        L1f:
            java.lang.String r1 = "module"
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto L3d
            r1 = 0
            goto L3e
        L29:
            java.lang.String r1 = "canary"
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto L3d
            r1 = 2
            goto L3e
        L33:
            java.lang.String r1 = "alertBatt"
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto L3d
            r1 = 4
            goto L3e
        L3d:
            r1 = -1
        L3e:
            if (r1 == 0) goto L65
            if (r1 == r2) goto L47
            java.lang.String r3 = a(r0)
            return r3
        L47:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r0 = a(r0)
            r1.append(r0)
            nh.w0 r3 = (nh.w0) r3
            java.lang.String r3 = r3.z()
            java.lang.String r3 = a(r3)
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            return r3
        L65:
            nh.w0 r3 = (nh.w0) r3
            java.lang.String r3 = r3.z()
            java.lang.String r3 = a(r3)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: yh.i.c(yg.c1):java.lang.String");
    }

    public static int d() {
        return e(com.tencent.mm.app.x.INSTANCE.f51246n);
    }

    public static int e(boolean z16) {
        List listK0;
        int iD = dh.m.d(a3.f181960a, z16);
        if (iD != 2) {
            return iD;
        }
        c5.b().getClass();
        boolean z17 = true;
        boolean z18 = false;
        if (a3.q()) {
            ((r0) ((m2) n0.c(m2.class))).getClass();
            if (a3.q() && (listK0 = ((vt.i0) ((wt.e0) n0.c(wt.e0.class))).da().k0()) != null) {
                z18 = !listK0.isEmpty();
            }
        } else {
            ((r0) ((m2) n0.c(m2.class))).getClass();
            List listAsList = Arrays.asList(FloatBallView.class, FloatMenuView.class);
            if (!listAsList.isEmpty()) {
                Iterator it = c5.c().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z17 = false;
                        break;
                    }
                    if (listAsList.contains(((View) it.next()).getClass())) {
                        break;
                    }
                }
                z18 = z17;
            }
        }
        if (z18) {
            return 4;
        }
        return iD;
    }

    public static int f() {
        return dh.m.r(a3.f181960a);
    }

    public static String g() {
        String str = com.tencent.mm.app.z.f51272c;
        return TextUtils.isEmpty(str) ? "" : h(str);
    }

    public static String h(String str) {
        return !str.contains(a3.f181961b) ? str : str.contains(":") ? str.substring(str.lastIndexOf(":") + 1) : FlattProperty.PROC_MM;
    }

    public static f4.d i(xg.b bVar) {
        String str = bVar.f423245i;
        int i16 = bVar.f423246j;
        if ("background".equals(str)) {
            if (TextUtils.isEmpty(bVar.f423247k)) {
                String str2 = nh.p.f311291b;
                if (!Platform.UNKNOWN.equals(str2)) {
                    i16 = -1;
                    str = str2;
                }
            } else {
                str = bVar.f423247k;
                i16 = bVar.f423248l;
            }
        }
        return new f4.d(str, Integer.valueOf(i16));
    }
}
