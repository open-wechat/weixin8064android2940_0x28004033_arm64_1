package yc2;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import qb2.nc;
import wd2.e6;

/* loaded from: classes3.dex */
public abstract class q0 {
    public static final e6 a() {
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = nc.f334687d;
        Context context = k0Var != null ? k0Var.getContext() : null;
        if (!(context instanceof AppCompatActivity)) {
            return null;
        }
        AppCompatActivity activity = (AppCompatActivity) context;
        kotlin.jvm.internal.o.g(activity, "activity");
        return (e6) d05.z.f207384a.a(activity).a(e6.class);
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.String b(wq4.ok1 r7) throws org.json.JSONException {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.o.g(r7, r0)
            r0 = 18
            com.tencent.mm.protobuf.f r1 = r7.getCustom(r0)
            wq4.fv6 r1 = (wq4.fv6) r1
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L24
            java.lang.String r1 = r1.getString(r2)
            if (r1 == 0) goto L24
            int r1 = r1.length()
            if (r1 <= 0) goto L1f
            r1 = r3
            goto L20
        L1f:
            r1 = r2
        L20:
            if (r1 != r3) goto L24
            r1 = r3
            goto L25
        L24:
            r1 = r2
        L25:
            r4 = 0
            if (r1 != 0) goto L29
            return r4
        L29:
            org.json.JSONObject r1 = new org.json.JSONObject
            r1.<init>()
            r5 = 7
            com.tencent.mm.protobuf.f r5 = r7.getCustom(r5)
            wq4.qx2 r5 = (wq4.qx2) r5
            if (r5 == 0) goto L3c
            java.lang.String r5 = r5.getString(r3)
            goto L3d
        L3c:
            r5 = r4
        L3d:
            java.lang.String r6 = "teamid"
            r1.put(r6, r5)
            com.tencent.mm.protobuf.f r5 = r7.getCustom(r0)
            wq4.fv6 r5 = (wq4.fv6) r5
            if (r5 == 0) goto L4f
            java.lang.String r5 = r5.getString(r2)
            goto L50
        L4f:
            r5 = r4
        L50:
            java.lang.String r6 = "appid"
            r1.put(r6, r5)
            com.tencent.mm.protobuf.f r0 = r7.getCustom(r0)
            wq4.fv6 r0 = (wq4.fv6) r0
            r5 = 2
            if (r0 == 0) goto L66
            int r0 = r0.getInteger(r5)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
        L66:
            java.lang.String r0 = "version_type"
            r1.put(r0, r4)
            java.lang.String r0 = "gametype"
            r1.put(r0, r3)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r3 = r7.getString(r3)
            r0.append(r3)
            r3 = 47
            r0.append(r3)
            java.lang.String r4 = r7.getString(r5)
            r0.append(r4)
            r0.append(r3)
            r3 = 3
            java.lang.String r7 = r7.getString(r3)
            r0.append(r7)
            java.lang.String r7 = r0.toString()
            java.lang.String r0 = "custom"
            r1.put(r0, r7)
            java.lang.String r7 = r1.toString()
            java.lang.String r0 = "toString(...)"
            kotlin.jvm.internal.o.f(r7, r0)
            java.lang.String r0 = ","
            java.lang.String r1 = ";"
            java.lang.String r7 = wk5.i0.r(r7, r0, r1, r2)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: yc2.q0.b(wq4.ok1):java.lang.String");
    }
}
