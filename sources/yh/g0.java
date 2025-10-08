package yh;

import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;
import wk5.n0;

/* loaded from: classes8.dex */
public final class g0 {

    /* renamed from: a */
    public static final g0 f436683a = new g0();

    /* JADX WARN: Removed duplicated region for block: B:42:0x0033 A[ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int a(java.lang.String r3) {
        /*
            r2 = this;
            int r0 = r3.hashCode()
            r1 = -2021012075(0xffffffff8789cd95, float:-2.07343E-34)
            if (r0 == r1) goto L28
            r1 = 2035172(0x1f0de4, float:2.851883E-39)
            if (r0 == r1) goto L1d
            r1 = 2217378(0x21d5a2, float:3.107208E-39)
            if (r0 == r1) goto L14
            goto L30
        L14:
            java.lang.String r0 = "HIGH"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L33
            goto L30
        L1d:
            java.lang.String r0 = "BEST"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L26
            goto L30
        L26:
            r3 = 0
            goto L35
        L28:
            java.lang.String r0 = "MIDDLE"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L33
        L30:
            r3 = 20
            goto L35
        L33:
            r3 = 10
        L35:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: yh.g0.a(java.lang.String):int");
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0032 A[ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int b(java.lang.String r3) {
        /*
            r2 = this;
            int r0 = r3.hashCode()
            r1 = -2021012075(0xffffffff8789cd95, float:-2.07343E-34)
            if (r0 == r1) goto L28
            r1 = 2035172(0x1f0de4, float:2.851883E-39)
            if (r0 == r1) goto L1d
            r1 = 2217378(0x21d5a2, float:3.107208E-39)
            if (r0 == r1) goto L14
            goto L30
        L14:
            java.lang.String r0 = "HIGH"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L32
            goto L30
        L1d:
            java.lang.String r0 = "BEST"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L26
            goto L30
        L26:
            r3 = 0
            goto L33
        L28:
            java.lang.String r0 = "MIDDLE"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L32
        L30:
            r3 = 6
            goto L33
        L32:
            r3 = 3
        L33:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: yh.g0.b(java.lang.String):int");
    }

    public final boolean c(String scene) {
        kotlin.jvm.internal.o.g(scene, "scene");
        return n0.y(scene, "FinderLiveVisitorWithoutAffinityUI", false) || n0.y(scene, "FinderLiveVisitorAffinityUI", false);
    }

    public final void d(String scene, JSONObject content) {
        kotlin.jvm.internal.o.g(scene, "scene");
        kotlin.jvm.internal.o.g(content, "content");
        if (c(scene)) {
            long jOptLong = content.optLong("cost");
            String strOptString = content.optString("stack");
            String strOptString2 = content.optString("stackKey");
            m2.j("MicroMsg.MatrixFinderReporter", "onEvilMethod stackCost:" + jOptLong, null);
            m2.j("MicroMsg.MatrixFinderReporter", "onEvilMethod stack:" + strOptString, null);
            m2.j("MicroMsg.MatrixFinderReporter", "onEvilMethod stackKey:" + strOptString2, null);
            content.remove("cost");
            content.remove("stack");
            content.remove("stackKey");
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            kotlin.jvm.internal.o.d(strOptString);
            kotlin.jvm.internal.o.d(strOptString2);
            String string = content.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            g0Var.c(26388, Long.valueOf(jOptLong), -1, wk5.i0.r(wk5.i0.r(strOptString, ",", ";", false), "\n", "|", false), wk5.i0.r(wk5.i0.r(strOptString2, ",", ";", false), "\n", "|", false), com.tencent.mm.sdk.platformtools.z.f182620e, com.tencent.mm.app.x.INSTANCE.h(), wk5.i0.r(wk5.i0.r(string, ",", ";", false), "\n", "|", false));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void e(java.lang.String r21, org.json.JSONObject r22) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 881
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: yh.g0.e(java.lang.String, org.json.JSONObject):void");
    }
}
