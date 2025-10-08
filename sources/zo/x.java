package zo;

import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import rg0.j1;

/* loaded from: classes2.dex */
public final class x {
    public x(kotlin.jvm.internal.i iVar) {
    }

    public static /* synthetic */ byte[] e(x xVar, int i16, int i17, String str, boolean z16, int i18, Object obj) {
        if ((i18 & 8) != 0) {
            z16 = xVar.b();
        }
        return xVar.d(i16, i17, str, z16);
    }

    public final int a(int i16) {
        if (i16 == 1) {
            x xVar = y.f446449t;
            return 2;
        }
        if (i16 != 2) {
            return 0;
        }
        x xVar2 = y.f446449t;
        return 1;
    }

    public final boolean b() {
        r2 r2VarD = j1.u().d();
        y2 y2Var = y2.USERINFO_FINDER_GET_MENTION_CONFIG_INT_SYNC;
        x xVar = y.f446449t;
        return r2VarD.r(y2Var, 0) == 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:83:0x004d A[PHI: r0
  0x004d: PHI (r0v6 java.lang.String) = 
  (r0v3 java.lang.String)
  (r0v8 java.lang.String)
  (r0v11 java.lang.String)
  (r0v14 java.lang.String)
  (r0v17 java.lang.String)
  (r0v20 java.lang.String)
 binds: [B:81:0x004a, B:76:0x0041, B:71:0x0038, B:66:0x002f, B:61:0x0026, B:56:0x001d] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final byte[] c(int r5, java.lang.String r6) {
        /*
            r4 = this;
            k12.b r0 = k12.b.f285577e
            r1 = 1
            q12.b r0 = r0.r0(r6, r1)
            r1 = 3
            r2 = 0
            java.lang.String r3 = ""
            if (r5 == r1) goto L44
            r1 = 4
            if (r5 == r1) goto L3b
            r1 = 5
            if (r5 == r1) goto L32
            switch(r5) {
                case 12: goto L29;
                case 13: goto L20;
                case 14: goto L17;
                default: goto L16;
            }
        L16:
            goto L4e
        L17:
            if (r0 == 0) goto L1c
            java.lang.String r0 = r0.field_memberMessageJoinBuf
            goto L1d
        L1c:
            r0 = r2
        L1d:
            if (r0 != 0) goto L4d
            goto L4e
        L20:
            if (r0 == 0) goto L25
            java.lang.String r0 = r0.field_memberMessageCommentBuf
            goto L26
        L25:
            r0 = r2
        L26:
            if (r0 != 0) goto L4d
            goto L4e
        L29:
            if (r0 == 0) goto L2e
            java.lang.String r0 = r0.field_memberMessageLikeBuf
            goto L2f
        L2e:
            r0 = r2
        L2f:
            if (r0 != 0) goto L4d
            goto L4e
        L32:
            if (r0 == 0) goto L37
            java.lang.String r0 = r0.field_messageFollowBuf
            goto L38
        L37:
            r0 = r2
        L38:
            if (r0 != 0) goto L4d
            goto L4e
        L3b:
            if (r0 == 0) goto L40
            java.lang.String r0 = r0.field_messageCommentBuf
            goto L41
        L40:
            r0 = r2
        L41:
            if (r0 != 0) goto L4d
            goto L4e
        L44:
            if (r0 == 0) goto L49
            java.lang.String r0 = r0.field_messageLikeBuf
            goto L4a
        L49:
            r0 = r2
        L4a:
            if (r0 != 0) goto L4d
            goto L4e
        L4d:
            r3 = r0
        L4e:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "getBufByUserName type:"
            r0.<init>(r1)
            r0.append(r5)
            java.lang.String r5 = " finderUserName:"
            r0.append(r5)
            r0.append(r6)
            java.lang.String r5 = " userBuf:"
            r0.append(r5)
            r0.append(r3)
            java.lang.String r5 = r0.toString()
            java.lang.String r6 = "Finder.FinderGetMentionListCGI"
            com.tencent.mm.sdk.platformtools.m2.j(r6, r5, r2)
            byte[] r5 = com.tencent.mm.sdk.platformtools.x8.h(r3)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: zo.x.c(int, java.lang.String):byte[]");
    }

    public final byte[] d(int i16, int i17, String finderUserName, boolean z16) {
        kotlin.jvm.internal.o.g(finderUserName, "finderUserName");
        if (z16) {
            byte[] bArr = (byte[]) y.f446450u.get(Integer.valueOf(i17));
            return bArr == null ? new byte[0] : bArr;
        }
        int iA = a(i16);
        x xVar = y.f446449t;
        if (iA == 2) {
            if (i17 == 1) {
                Object objM = j1.u().d().m(y2.USERINFO_FINDER_GET_FINDER_IDENTITY_NORMAL_MSG_LAST_BUF_STRING_SYNC, "");
                kotlin.jvm.internal.o.e(objM, "null cannot be cast to non-null type kotlin.String");
                return x8.h((String) objM);
            }
            if (i17 == 2) {
                Object objM2 = j1.u().d().m(y2.USERINFO_FINDER_GET_FINDER_IDENTITY_SYSTEM_MSG_LAST_BUF_STRING_SYNC, "");
                kotlin.jvm.internal.o.e(objM2, "null cannot be cast to non-null type kotlin.String");
                return x8.h((String) objM2);
            }
            if (i17 == 3) {
                byte[] bArrC = c(i17, finderUserName);
                kotlin.jvm.internal.o.b(j1.u().d().m(y2.USERINFO_FINDER_GET_FINDER_IDENTITY_LIKE_MSG_LAST_BUF_WRITE_INT_SYNC, 0), 1);
                return bArrC;
            }
            if (i17 == 4) {
                byte[] bArrC2 = c(i17, finderUserName);
                kotlin.jvm.internal.o.b(j1.u().d().m(y2.USERINFO_FINDER_GET_FINDER_IDENTITY_COMMENT_MSG_LAST_BUF_WRITE_INT_SYNC, 0), 1);
                return bArrC2;
            }
            if (i17 == 5) {
                byte[] bArrC3 = c(i17, finderUserName);
                kotlin.jvm.internal.o.b(j1.u().d().m(y2.USERINFO_FINDER_GET_FINDER_IDENTITY_FOLLOW_MSG_LAST_BUF_WRITE_INT_SYNC, 0), 1);
                return bArrC3;
            }
            switch (i17) {
                case 12:
                    return c(i17, finderUserName);
                case 13:
                    return c(i17, finderUserName);
                case 14:
                    return c(i17, finderUserName);
            }
        }
        if (iA == 1) {
            if (i17 == 1) {
                Object objM3 = j1.u().d().m(y2.USERINFO_FINDER_GET_WX_IDENTITY_NORMAL_MSG_LAST_BUF_STRING_SYNC, "");
                kotlin.jvm.internal.o.e(objM3, "null cannot be cast to non-null type kotlin.String");
                return x8.h((String) objM3);
            }
            if (i17 == 7) {
                Object objM4 = j1.u().d().m(y2.USERINFO_FINDER_GET_WX_IDENTITY_LIKE_MSG_LAST_BUF_STRING_SYNC, "");
                kotlin.jvm.internal.o.e(objM4, "null cannot be cast to non-null type kotlin.String");
                return x8.h((String) objM4);
            }
            if (i17 == 8) {
                Object objM5 = j1.u().d().m(y2.USERINFO_FINDER_GET_WX_IDENTITY_COMMENT_MSG_LAST_BUF_STRING_SYNC, "");
                kotlin.jvm.internal.o.e(objM5, "null cannot be cast to non-null type kotlin.String");
                return x8.h((String) objM5);
            }
        }
        return new byte[0];
    }

    public final void f(int i16, byte[] bArr, String str) {
        q12.c cVar = new q12.c(str);
        if (i16 == 3) {
            cVar.field_messageLikeBuf = x8.l(bArr);
        } else if (i16 == 4) {
            cVar.field_messageCommentBuf = x8.l(bArr);
        } else if (i16 != 5) {
            switch (i16) {
                case 12:
                    cVar.field_memberMessageLikeBuf = x8.l(bArr);
                    break;
                case 13:
                    cVar.field_memberMessageCommentBuf = x8.l(bArr);
                    break;
                case 14:
                    cVar.field_memberMessageJoinBuf = x8.l(bArr);
                    break;
            }
        } else {
            cVar.field_messageFollowBuf = x8.l(bArr);
        }
        k12.b.f285577e.P2(cVar, q12.j.f332229h);
    }

    public final void g(int i16, int i17, byte[] lastBuf, String finderUserName, boolean z16) {
        kotlin.jvm.internal.o.g(lastBuf, "lastBuf");
        kotlin.jvm.internal.o.g(finderUserName, "finderUserName");
        if (z16) {
            y.f446450u.put(Integer.valueOf(i17), lastBuf);
        }
        int iA = a(i16);
        x xVar = y.f446449t;
        if (iA != 2) {
            if (iA == 1) {
                if (i17 == 1) {
                    j1.u().d().x(y2.USERINFO_FINDER_GET_WX_IDENTITY_NORMAL_MSG_LAST_BUF_STRING_SYNC, x8.l(lastBuf));
                    j1.u().d().x(y2.USERINFO_FINDER_GET_WX_IDENTITY_NORMAL_MSG_LAST_BUF_WRITE_INT_SYNC, 1);
                    return;
                } else if (i17 == 7) {
                    j1.u().d().x(y2.USERINFO_FINDER_GET_WX_IDENTITY_LIKE_MSG_LAST_BUF_STRING_SYNC, x8.l(lastBuf));
                    j1.u().d().x(y2.USERINFO_FINDER_GET_WX_IDENTITY_LIKE_MSG_LAST_BUF_WRITE_INT_SYNC, 1);
                    return;
                } else {
                    if (i17 != 8) {
                        return;
                    }
                    j1.u().d().x(y2.USERINFO_FINDER_GET_WX_IDENTITY_COMMENT_MSG_LAST_BUF_STRING_SYNC, x8.l(lastBuf));
                    j1.u().d().x(y2.USERINFO_FINDER_GET_WX_IDENTITY_COMMENT_MSG_LAST_BUF_WRITE_INT_SYNC, 1);
                    return;
                }
            }
            return;
        }
        if (i17 == 1) {
            j1.u().d().x(y2.USERINFO_FINDER_GET_FINDER_IDENTITY_NORMAL_MSG_LAST_BUF_STRING_SYNC, x8.l(lastBuf));
            j1.u().d().x(y2.USERINFO_FINDER_GET_FINDER_IDENTITY_NORMAL_MSG_LAST_BUF_WRITE_INT_SYNC, 1);
            return;
        }
        if (i17 == 2) {
            j1.u().d().x(y2.USERINFO_FINDER_GET_FINDER_IDENTITY_SYSTEM_MSG_LAST_BUF_STRING_SYNC, x8.l(lastBuf));
            j1.u().d().x(y2.USERINFO_FINDER_GET_FINDER_IDENTITY_SYSTEM_MSG_LAST_BUF_WRITE_INT_SYNC, 1);
            return;
        }
        if (i17 == 3) {
            f(i17, lastBuf, finderUserName);
            j1.u().d().x(y2.USERINFO_FINDER_GET_FINDER_IDENTITY_LIKE_MSG_LAST_BUF_WRITE_INT_SYNC, 1);
            return;
        }
        if (i17 == 4) {
            f(i17, lastBuf, finderUserName);
            j1.u().d().x(y2.USERINFO_FINDER_GET_FINDER_IDENTITY_COMMENT_MSG_LAST_BUF_WRITE_INT_SYNC, 1);
            return;
        }
        if (i17 == 5) {
            f(i17, lastBuf, finderUserName);
            j1.u().d().x(y2.USERINFO_FINDER_GET_FINDER_IDENTITY_FOLLOW_MSG_LAST_BUF_WRITE_INT_SYNC, 1);
            return;
        }
        switch (i17) {
            case 12:
                f(i17, lastBuf, finderUserName);
                break;
            case 13:
                f(i17, lastBuf, finderUserName);
                break;
            case 14:
                f(i17, lastBuf, finderUserName);
                break;
        }
    }
}
