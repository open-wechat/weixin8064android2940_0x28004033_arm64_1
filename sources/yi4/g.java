package yi4;

import com.tencent.mm.modelbase.h3;

/* loaded from: classes9.dex */
public final class g implements h3 {

    /* renamed from: d */
    public final /* synthetic */ String f437096d;

    public g(String str) {
        this.f437096d = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x008d  */
    @Override // com.tencent.mm.modelbase.h3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int callback(int r6, int r7, java.lang.String r8, com.tencent.mm.modelbase.o r9, com.tencent.mm.modelbase.n1 r10) {
        /*
            r5 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "getDownloadAppInfo callback errType: "
            r0.<init>(r1)
            r0.append(r6)
            java.lang.String r1 = ", errCode: "
            r0.append(r1)
            r0.append(r7)
            java.lang.String r1 = ", errMsg: "
            r0.append(r1)
            r0.append(r8)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "MicroMsg.GetDownloadAppInfoManager"
            r2 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r2)
            java.util.concurrent.ConcurrentHashMap r0 = yi4.h.f437097a
            r1 = 0
            if (r10 == 0) goto L2e
            int r10 = r10.hashCode()
            goto L2f
        L2e:
            r10 = r1
        L2f:
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            java.lang.Object r10 = r0.remove(r10)
            yi4.f r10 = (yi4.f) r10
            if (r10 == 0) goto Lbe
            yi4.e r10 = r10.f437095b
            java.lang.String r0 = r5.f437096d
            if (r6 != 0) goto Lb9
            if (r7 != 0) goto Lb9
            if (r9 == 0) goto L4a
            com.tencent.mm.modelbase.n r9 = r9.f66621b
            com.tencent.mm.protobuf.f r9 = r9.f66604a
            goto L4b
        L4a:
            r9 = r2
        L4b:
            boolean r3 = r9 instanceof wq4.j53
            if (r3 == 0) goto L52
            r2 = r9
            wq4.j53 r2 = (wq4.j53) r2
        L52:
            if (r2 == 0) goto Lb3
            java.util.concurrent.ConcurrentHashMap r9 = yi4.h.f437097a
            wq4.vb0 r9 = r2.f402107d
            if (r9 != 0) goto L5b
            goto L8d
        L5b:
            java.lang.String r3 = r9.f412388i
            r4 = 1
            if (r3 == 0) goto L69
            int r3 = r3.length()
            if (r3 != 0) goto L67
            goto L69
        L67:
            r3 = r1
            goto L6a
        L69:
            r3 = r4
        L6a:
            if (r3 != 0) goto L8d
            java.lang.String r3 = r9.f412384e
            if (r3 == 0) goto L79
            int r3 = r3.length()
            if (r3 != 0) goto L77
            goto L79
        L77:
            r3 = r1
            goto L7a
        L79:
            r3 = r4
        L7a:
            if (r3 != 0) goto L8d
            java.lang.String r9 = r9.f412387h
            if (r9 == 0) goto L89
            int r9 = r9.length()
            if (r9 != 0) goto L87
            goto L89
        L87:
            r9 = r1
            goto L8a
        L89:
            r9 = r4
        L8a:
            if (r9 != 0) goto L8d
            goto L8e
        L8d:
            r4 = r1
        L8e:
            if (r4 == 0) goto Lb3
            wq4.vb0 r6 = r2.f402107d
            java.lang.String r7 = "download_app_info"
            kotlin.jvm.internal.o.f(r6, r7)
            com.tencent.mm.plugin.webview.ui.tools.j4 r10 = (com.tencent.mm.plugin.webview.ui.tools.j4) r10
            r10.getClass()
            java.lang.String r7 = r6.f412384e
            java.lang.String r8 = r10.f174807a
            java.lang.Object[] r7 = new java.lang.Object[]{r8, r7}
            java.lang.String r8 = "MicroMsg.WebViewDownloadUI"
            java.lang.String r9 = "getDownloadAppInfo onSuccess downloadAppId: %s, name: %s"
            com.tencent.mm.sdk.platformtools.m2.j(r8, r9, r7)
            java.util.List r7 = com.tencent.mm.plugin.webview.ui.tools.WebViewDownloadUI.K
            com.tencent.mm.plugin.webview.ui.tools.WebViewDownloadUI r7 = r10.f174808b
            r7.R6(r6)
            goto Lbe
        Lb3:
            com.tencent.mm.plugin.webview.ui.tools.j4 r10 = (com.tencent.mm.plugin.webview.ui.tools.j4) r10
            r10.a(r0, r6, r7, r8)
            goto Lbe
        Lb9:
            com.tencent.mm.plugin.webview.ui.tools.j4 r10 = (com.tencent.mm.plugin.webview.ui.tools.j4) r10
            r10.a(r0, r6, r7, r8)
        Lbe:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: yi4.g.callback(int, int, java.lang.String, com.tencent.mm.modelbase.o, com.tencent.mm.modelbase.n1):int");
    }
}
