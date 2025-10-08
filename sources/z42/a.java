package z42;

import y42.o;

/* loaded from: classes2.dex */
public final class a extends o {
    /* JADX WARN: Removed duplicated region for block: B:23:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006b  */
    @Override // y42.k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m() throws org.json.JSONException {
        /*
            r18 = this;
            r1 = r18
            y42.l0 r0 = r1.f429587b
            java.lang.String r2 = ""
            if (r0 == 0) goto L18
            com.tencent.mm.protocal.protobuf.FinderJumpInfo r0 = r0.f429607a
            if (r0 == 0) goto L18
            com.tencent.mm.protocal.protobuf.NativeInfo r0 = r0.getNative_info()
            if (r0 == 0) goto L18
            java.lang.String r0 = r0.getNecessary_params()
            if (r0 != 0) goto L19
        L18:
            r0 = r2
        L19:
            r3 = 0
            org.json.JSONObject r4 = new org.json.JSONObject     // Catch: java.lang.Exception -> L20
            r4.<init>(r0)     // Catch: java.lang.Exception -> L20
            goto L39
        L20:
            r0 = move-exception
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "err "
            r4.<init>(r5)
            java.lang.String r0 = r0.getMessage()
            r4.append(r0)
            java.lang.String r0 = r4.toString()
            java.lang.String r4 = "FinderAuthorCircleTagEventHandler"
            vc5.g.c(r4, r0)
            r4 = r3
        L39:
            java.lang.String r5 = "safeGetString"
            r6 = 1
            r7 = 0
            java.lang.String r0 = "object_id"
            if (r4 == 0) goto L4b
            boolean r8 = r4.has(r0)     // Catch: java.lang.Exception -> L49
            if (r8 != r6) goto L4b
            r8 = r6
            goto L4c
        L49:
            r0 = move-exception
            goto L53
        L4b:
            r8 = r7
        L4c:
            if (r8 == 0) goto L5c
            java.lang.String r0 = r4.getString(r0)     // Catch: java.lang.Exception -> L49
            goto L5d
        L53:
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            com.tencent.mm.sdk.platformtools.m2.m(r5, r2, r0)
            r8 = r3
            goto L5e
        L5c:
            r0 = r3
        L5d:
            r8 = r0
        L5e:
            java.lang.String r0 = "object_nonce_id"
            if (r4 == 0) goto L6b
            boolean r9 = r4.has(r0)     // Catch: java.lang.Exception -> L69
            if (r9 != r6) goto L6b
            goto L6c
        L69:
            r0 = move-exception
            goto L74
        L6b:
            r6 = r7
        L6c:
            if (r6 == 0) goto L7b
            java.lang.String r0 = r4.getString(r0)     // Catch: java.lang.Exception -> L69
            r3 = r0
            goto L7b
        L74:
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            com.tencent.mm.sdk.platformtools.m2.m(r5, r2, r0)
        L7b:
            r12 = r3
            c75.s0 r0 = r1.f429586a
            if (r0 == 0) goto Lc5
            java.lang.Class<pp2.d6> r2 = pp2.d6.class
            bv4.m r2 = bv4.n0.c(r2)
            java.lang.String r3 = "getService(...)"
            kotlin.jvm.internal.o.f(r2, r3)
            r9 = r2
            pp2.d6 r9 = (pp2.d6) r9
            long r10 = ah0.v.Y(r8)
            java.lang.String r2 = "getContext(...)"
            android.content.Context r0 = r0.f20431e
            kotlin.jvm.internal.o.f(r0, r2)
            d05.z r2 = d05.z.f207384a
            boolean r3 = r0 instanceof androidx.appcompat.app.AppCompatActivity
            if (r3 == 0) goto Lb9
            androidx.appcompat.app.AppCompatActivity r0 = (androidx.appcompat.app.AppCompatActivity) r0
            d05.v r0 = r2.a(r0)
            java.lang.Class<com.tencent.mm.plugin.finder.viewmodel.component.jz> r2 = com.tencent.mm.plugin.finder.viewmodel.component.jz.class
            androidx.lifecycle.c1 r0 = r0.a(r2)
            com.tencent.mm.plugin.finder.viewmodel.component.jz r0 = (com.tencent.mm.plugin.finder.viewmodel.component.jz) r0
            int r13 = r0.f126830m
            r14 = 1
            r15 = 0
            r16 = 16
            r17 = 0
            pp2.d6.Mg(r9, r10, r12, r13, r14, r15, r16, r17)
            goto Lc5
        Lb9:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "Check failed."
            java.lang.String r2 = r2.toString()
            r0.<init>(r2)
            throw r0
        Lc5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: z42.a.m():void");
    }
}
