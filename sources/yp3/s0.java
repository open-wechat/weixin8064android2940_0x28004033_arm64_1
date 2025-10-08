package yp3;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class s0 {

    /* renamed from: a, reason: collision with root package name */
    public static final s0 f438391a = new s0();

    public final List a(String str) {
        List<np3.p> listE = e();
        ArrayList arrayList = new ArrayList(ph5.d0.q(listE, 10));
        for (np3.p pVar : listE) {
            e eVar = new e();
            s0 s0Var = f438391a;
            String strK = pVar.k().k();
            eVar.m(s0Var.f(strK) ? (!s0Var.g(strK) || lc3.b.f297466a.c()) ? 1 : 3 : 2);
            eVar.k(pVar.k());
            eVar.o(pVar.getPriority());
            String strO = pVar.o();
            String strD = "";
            if (strO == null) {
                strO = "";
            }
            eVar.p(strO);
            if (kotlin.jvm.internal.o.b(pVar.k().k(), str)) {
                if (s0Var.g(pVar.k().k())) {
                    Context context = a3.f181960a;
                    kotlin.jvm.internal.o.f(context, "getContext(...)");
                    PackageManager packageManager = context.getPackageManager();
                    kotlin.jvm.internal.o.f(packageManager, "getPackageManager(...)");
                    Intent intent = new Intent("android.intent.action.MAIN", (Uri) null);
                    intent.addCategory("android.intent.category.LAUNCHER");
                    intent.setPackage("com.tencent.wetype");
                    boolean z16 = packageManager.resolveActivity(intent, 0) != null;
                    if (s0Var.h(pVar.m())) {
                        np3.b enableTipsData = pVar.m();
                        kotlin.jvm.internal.o.g(enableTipsData, "enableTipsData");
                        strD = k2.l() ? enableTipsData.o() : k2.m() ? enableTipsData.p() : !k2.j() ? enableTipsData.m() : enableTipsData.o();
                    } else if (!z16) {
                        strD = s0Var.d(pVar.p());
                    }
                } else {
                    strD = s0Var.d(pVar.p());
                }
            }
            eVar.r(strD);
            arrayList.add(eVar);
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String b() {
        /*
            r8 = this;
            java.lang.String r0 = ""
            r1 = 0
            np3.p r2 = r8.c()     // Catch: java.lang.Exception -> La0
            if (r2 == 0) goto L9f
            yp3.p0 r3 = new yp3.p0     // Catch: java.lang.Exception -> La0
            r3.<init>()     // Catch: java.lang.Exception -> La0
            np3.a r2 = r2.k()     // Catch: java.lang.Exception -> La0
            java.lang.String r2 = r2.k()     // Catch: java.lang.Exception -> La0
            yp3.s0 r4 = yp3.s0.f438391a     // Catch: java.lang.Exception -> La0
            boolean r5 = r4.g(r2)     // Catch: java.lang.Exception -> La0
            if (r5 == 0) goto L2d
            boolean r5 = r4.f(r2)     // Catch: java.lang.Exception -> La0
            if (r5 == 0) goto L35
            lc3.a r5 = lc3.b.f297466a     // Catch: java.lang.Exception -> La0
            boolean r5 = r5.c()     // Catch: java.lang.Exception -> La0
            if (r5 != 0) goto L34
            goto L35
        L2d:
            boolean r5 = r4.f(r2)     // Catch: java.lang.Exception -> La0
            if (r5 != 0) goto L34
            goto L35
        L34:
            r2 = r0
        L35:
            r3.t(r2)     // Catch: java.lang.Exception -> La0
            com.tencent.mm.plugin.newtips.model.p r2 = jc3.i.ga()     // Catch: java.lang.Exception -> La0
            nc3.c r5 = new nc3.c     // Catch: java.lang.Exception -> La0
            r6 = 48
            r5.<init>(r6)     // Catch: java.lang.Exception -> La0
            android.util.Pair r2 = r2.c(r5)     // Catch: java.lang.Exception -> La0
            java.lang.Object r5 = r2.first     // Catch: java.lang.Exception -> La0
            com.tencent.mm.plugin.newtips.model.q r6 = com.tencent.mm.plugin.newtips.model.q.MMNEWTIPS_SHOWTYPE_REDPOINT     // Catch: java.lang.Exception -> La0
            r7 = 1
            if (r5 != r6) goto L56
            java.lang.Object r2 = r2.second     // Catch: java.lang.Exception -> La0
            if (r2 == 0) goto L56
            r3.r(r7)     // Catch: java.lang.Exception -> La0
            goto L59
        L56:
            r3.r(r1)     // Catch: java.lang.Exception -> La0
        L59:
            int r2 = r3.k()     // Catch: java.lang.Exception -> La0
            if (r2 != r7) goto L61
            r2 = 7
            goto L62
        L61:
            r2 = r7
        L62:
            r3.s(r2)     // Catch: java.lang.Exception -> La0
            java.util.LinkedList r2 = new java.util.LinkedList     // Catch: java.lang.Exception -> La0
            java.lang.String r5 = r3.m()     // Catch: java.lang.Exception -> La0
            java.util.List r4 = r4.a(r5)     // Catch: java.lang.Exception -> La0
            r2.<init>(r4)     // Catch: java.lang.Exception -> La0
            r3.o(r2)     // Catch: java.lang.Exception -> La0
            java.lang.Class<iw1.e0> r2 = iw1.e0.class
            bv4.m r2 = bv4.n0.c(r2)     // Catch: java.lang.Exception -> La0
            iw1.e0 r2 = (iw1.e0) r2     // Catch: java.lang.Exception -> La0
            iw1.c0 r4 = iw1.c0.clicfg_setting_tips_config_and     // Catch: java.lang.Exception -> La0
            oy1.e r2 = (oy1.e) r2     // Catch: java.lang.Exception -> La0
            java.lang.String r5 = "{}"
            java.lang.String r2 = r2.Fa(r4, r5, r7)     // Catch: java.lang.Exception -> La0
            java.lang.String r4 = "getExpt(...)"
            kotlin.jvm.internal.o.f(r2, r4)     // Catch: java.lang.Exception -> La0
            r3.p(r2)     // Catch: java.lang.Exception -> La0
            org.json.JSONObject r2 = r3.toJson()     // Catch: java.lang.Exception -> La0
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Exception -> La0
            java.lang.String r3 = "toString(...)"
            kotlin.jvm.internal.o.f(r2, r3)     // Catch: java.lang.Exception -> La0
            return r2
        L9f:
            return r0
        La0:
            r2 = move-exception
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.String r3 = "TipsUtils"
            java.lang.String r4 = "getJsonForLiteApp "
            com.tencent.mm.sdk.platformtools.m2.n(r3, r2, r4, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: yp3.s0.b():java.lang.String");
    }

    public final np3.p c() {
        s0 s0Var;
        List listE = e();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = (ArrayList) listE;
        Iterator it = arrayList2.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            s0Var = f438391a;
            boolean zR = true;
            if (!zHasNext) {
                break;
            }
            Object next = it.next();
            np3.p pVar = (np3.p) next;
            if (s0Var.g(pVar.k().k())) {
                Context context = a3.f181960a;
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                PackageManager packageManager = context.getPackageManager();
                kotlin.jvm.internal.o.f(packageManager, "getPackageManager(...)");
                Intent intent = new Intent("android.intent.action.MAIN", (Uri) null);
                intent.addCategory("android.intent.category.LAUNCHER");
                intent.setPackage("com.tencent.wetype");
                if (!(packageManager.resolveActivity(intent, 0) != null) ? !wk5.n0.K(s0Var.d(pVar.p())) : s0Var.h(pVar.m())) {
                    zR = false;
                }
            } else {
                zR = pVar.r();
            }
            if (zR) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it5 = arrayList2.iterator();
        while (it5.hasNext()) {
            Object next2 = it5.next();
            np3.p pVar2 = (np3.p) next2;
            if (s0Var.g(pVar2.k().k()) && s0Var.h(pVar2.m())) {
                arrayList3.add(next2);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        Iterator it6 = arrayList2.iterator();
        while (it6.hasNext()) {
            Object next3 = it6.next();
            if (!((np3.p) next3).r()) {
                arrayList4.add(next3);
            }
        }
        List listD0 = ph5.n0.D0(arrayList, new q0());
        List listD02 = ph5.n0.D0(arrayList4, new r0());
        m2.j("TipsUtils", "sortData: sortedInstalledItem:" + listD0.size() + " unEnableList:" + arrayList3.size() + " sortedInstalledItem:" + listD0.size(), null);
        return (np3.p) ph5.n0.X(ph5.n0.r0(ph5.n0.r0(listD02, arrayList3), listD0));
    }

    public final String d(np3.n textData) {
        kotlin.jvm.internal.o.g(textData, "textData");
        return k2.l() ? textData.m() : k2.m() ? textData.o() : !k2.j() ? textData.k() : textData.m();
    }

    public final List e() {
        ArrayList arrayList = new ArrayList();
        try {
            String strFa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Fa(iw1.c0.clicfg_setting_tips_config_and, "{}", true);
            kotlin.jvm.internal.o.f(strFa, "getExpt(...)");
            JSONObject jSONObject = new JSONObject(strFa);
            np3.o oVar = new np3.o();
            oVar.fromJson(jSONObject);
            for (np3.p pVar : oVar.k()) {
                s0 s0Var = f438391a;
                String strK = pVar.k().k();
                pVar.s(x8.K0(strK) ? false : s0Var.f(strK));
            }
            arrayList.addAll(oVar.k());
        } catch (Exception unused) {
            m2.e("TipsUtils", "getTipsTimeList" + oh5.f0.f319900a, null);
        }
        return arrayList;
    }

    public final boolean f(String str) {
        if (x8.K0(str)) {
            return false;
        }
        PackageManager packageManager = a3.f181960a.getPackageManager();
        kotlin.jvm.internal.o.f(packageManager, "getPackageManager(...)");
        Intent intent = new Intent("android.intent.action.MAIN", (Uri) null);
        intent.addCategory("android.intent.category.LAUNCHER");
        intent.setPackage(str);
        return packageManager.resolveActivity(intent, 0) != null;
    }

    public final boolean g(String str) {
        return kotlin.jvm.internal.o.b(str, "com.tencent.wetype");
    }

    public final boolean h(np3.b enableTipsData) throws NoSuchAlgorithmException {
        kotlin.jvm.internal.o.g(enableTipsData, "enableTipsData");
        lc3.a aVar = lc3.b.f297466a;
        Context context = a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        if (!aVar.b(context) || aVar.c()) {
            return false;
        }
        byte[] bytes = (k2.l() ? enableTipsData.o() : k2.m() ? enableTipsData.p() : !k2.j() ? enableTipsData.m() : enableTipsData.o()).getBytes(wk5.c.f393260a);
        kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
        String strG = rj.k.g(bytes);
        StringBuilder sb6 = new StringBuilder();
        o0 o0Var = o0.f438379a;
        Object value = ((oh5.n) o0.f438380b).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        sb6.append((String) value);
        sb6.append('_');
        sb6.append(strG);
        String string = sb6.toString();
        int iK = enableTipsData.k();
        long jO = o0Var.b().o(string);
        return !((jO > 0L ? 1 : (jO == 0L ? 0 : -1)) == 0 ? false : o0Var.d(jO, iK));
    }
}
