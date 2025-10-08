package yf3;

import com.tencent.mm.plugin.profile.ui.ContactInfoUI;

/* loaded from: classes7.dex */
public class g1 implements com.tencent.mm.pluginsdk.ui.span.x {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ContactInfoUI f435557a;

    public g1(ContactInfoUI contactInfoUI) {
        this.f435557a = contactInfoUI;
    }

    @Override // com.tencent.mm.pluginsdk.ui.span.x
    public Object a(xp4.l3 l3Var) {
        com.tencent.mm.storage.d3 d3Var;
        int i16 = l3Var.f426039d;
        if ((i16 == 1 || i16 == 25 || i16 == 30 || i16 == 31) && (d3Var = this.f435557a.f144916o) != null) {
            return d3Var.h1();
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0059  */
    @Override // com.tencent.mm.pluginsdk.ui.span.x
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object b(xp4.l3 r12) {
        /*
            r11 = this;
            java.lang.String r0 = ""
            int r1 = r12.f426039d
            r2 = 45
            if (r1 != r2) goto L98
            java.lang.String r6 = new java.lang.String
            java.lang.String r1 = r12.e()
            r2 = 0
            byte[] r1 = android.util.Base64.decode(r1, r2)
            r6.<init>(r1)
            java.lang.Class<java.lang.String> r1 = java.lang.String.class
            java.lang.Object r12 = r12.b(r1)
            java.lang.String r12 = (java.lang.String) r12
            lf0.g r1 = new lf0.g     // Catch: lf0.f -> L47
            r1.<init>(r12)     // Catch: lf0.f -> L47
            java.lang.String r12 = "fullText"
            java.lang.String r12 = r1.optString(r12)     // Catch: lf0.f -> L47
            java.lang.String r3 = "linkText"
            java.lang.String r3 = r1.optString(r3)     // Catch: lf0.f -> L45
            java.lang.String r4 = new java.lang.String     // Catch: lf0.f -> L49
            java.lang.String r5 = "path"
            java.lang.String r1 = r1.optString(r5)     // Catch: lf0.f -> L49
            boolean r5 = com.tencent.mm.sdk.platformtools.x8.f182599a     // Catch: lf0.f -> L49
            if (r1 != 0) goto L3c
            r1 = r0
        L3c:
            byte[] r1 = android.util.Base64.decode(r1, r2)     // Catch: lf0.f -> L49
            r4.<init>(r1)     // Catch: lf0.f -> L49
            r9 = r4
            goto L4a
        L45:
            r3 = r0
            goto L49
        L47:
            r12 = r0
            r3 = r12
        L49:
            r9 = r0
        L4a:
            com.tencent.mm.plugin.appbrand.report.AppBrandStatObject r10 = new com.tencent.mm.plugin.appbrand.report.AppBrandStatObject
            r10.<init>()
            r0 = 1082(0x43a, float:1.516E-42)
            r10.f82713f = r0
            com.tencent.mm.plugin.profile.ui.ContactInfoUI r0 = r11.f435557a
            com.tencent.mm.storage.d3 r1 = r0.f144916o
            if (r1 == 0) goto L83
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            com.tencent.mm.storage.d3 r2 = r0.f144916o
            java.lang.String r2 = r2.h1()
            r1.append(r2)
            java.lang.String r2 = ":2:"
            r1.append(r2)
            r1.append(r12)
            java.lang.String r12 = ":"
            r1.append(r12)
            r1.append(r3)
            r1.append(r12)
            r1.append(r9)
            java.lang.String r12 = r1.toString()
            r10.f82714g = r12
        L83:
            java.lang.Class<com.tencent.mm.plugin.appbrand.service.b5> r12 = com.tencent.mm.plugin.appbrand.service.b5.class
            bv4.m r12 = bv4.n0.c(r12)
            com.tencent.mm.plugin.appbrand.service.b5 r12 = (com.tencent.mm.plugin.appbrand.service.b5) r12
            androidx.appcompat.app.AppCompatActivity r4 = r0.getContext()
            r5 = 0
            r7 = 0
            r8 = 0
            r3 = r12
            com.tencent.mm.plugin.appbrand.launching.oc r3 = (com.tencent.mm.plugin.appbrand.launching.oc) r3
            r3.Fa(r4, r5, r6, r7, r8, r9, r10)
        L98:
            r12 = 0
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: yf3.g1.b(xp4.l3):java.lang.Object");
    }
}
