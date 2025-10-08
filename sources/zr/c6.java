package zr;

/* loaded from: classes7.dex */
public class c6 extends com.tencent.mm.sdk.event.n {
    public c6() {
        super(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x007a  */
    @Override // com.tencent.mm.sdk.event.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean callback(com.tencent.mm.sdk.event.IEvent r11) {
        /*
            r10 = this;
            com.tencent.mm.autogen.events.UpdateWxaOptionsEvent r11 = (com.tencent.mm.autogen.events.UpdateWxaOptionsEvent) r11
            boolean r0 = rg0.j1.a()
            r1 = 0
            if (r0 != 0) goto Lb
            goto L9a
        Lb:
            dl.f00 r0 = r11.f52268g
            java.lang.String r0 = r0.f212766a
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.K0(r0)
            if (r0 == 0) goto L17
            goto L9a
        L17:
            h21.q3 r0 = h21.q3.f()
            dl.f00 r2 = r11.f52268g
            java.lang.String r3 = r2.f212766a
            int r4 = r2.f212768c
            int r2 = r2.f212767b
            r5 = 1
            if (r2 != r5) goto L28
            r2 = r5
            goto L29
        L28:
            r2 = r1
        L29:
            r0.getClass()
            h21.s3 r0 = com.tencent.mm.plugin.appbrand.app.h9.Pa()
            r0.getClass()
            boolean r6 = com.tencent.mm.sdk.platformtools.x8.K0(r3)
            java.lang.String r7 = "appOpt"
            if (r6 == 0) goto L3c
            goto L7a
        L3c:
            java.lang.String[] r6 = new java.lang.String[]{r7}
            h21.b5 r6 = r0.G1(r3, r6)
            if (r6 != 0) goto L47
            goto L7a
        L47:
            int r6 = r6.field_appOpt
            if (r2 != 0) goto L4e
            int r2 = ~r4
            r2 = r2 & r6
            goto L50
        L4e:
            r2 = r4 | r6
        L50:
            android.content.ContentValues r4 = new android.content.ContentValues
            r4.<init>(r5)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r4.put(r7, r2)
            java.lang.String r2 = r0.getTableName()
            java.lang.String r6 = "username"
            java.lang.Object[] r6 = new java.lang.Object[]{r6}
            java.lang.String r8 = "%s=?"
            java.lang.String r6 = java.lang.String.format(r8, r6)
            java.lang.String[] r8 = new java.lang.String[]{r3}
            ht4.i0 r9 = r0.f258287d
            int r2 = r9.e(r2, r4, r6, r8)
            if (r2 <= 0) goto L7a
            goto L7b
        L7a:
            r5 = r1
        L7b:
            if (r5 == 0) goto L95
            java.lang.String[] r2 = new java.lang.String[]{r7}
            h21.b5 r0 = r0.G1(r3, r2)
            com.tencent.mm.autogen.events.OnWxaOptionsChangedEvent r2 = new com.tencent.mm.autogen.events.OnWxaOptionsChangedEvent
            r2.<init>()
            dl.in r4 = r2.f51935g
            r4.f213171a = r3
            int r0 = r0.field_appOpt
            r4.f213172b = r0
            r2.e()
        L95:
            dl.g00 r11 = r11.f52269h
            r11.getClass()
        L9a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: zr.c6.callback(com.tencent.mm.sdk.event.IEvent):boolean");
    }
}
