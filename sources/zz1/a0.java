package zz1;

import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.sdk.platformtools.m2;
import vz1.z3;
import wq4.fm0;

/* loaded from: classes13.dex */
public final class a0 extends ug0.g implements z3 {

    /* renamed from: f */
    public final oh5.g f448325f;

    /* renamed from: g */
    public long f448326g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(ug0.o service) {
        super(service);
        kotlin.jvm.internal.o.g(service, "service");
        this.f448325f = oh5.h.a(new u(service));
    }

    public static final void I3(a0 a0Var, fm0 fm0Var) {
        a0Var.getClass();
        m2.j("MicroMsg.FavSyncService", "[favTagInfo] id = " + fm0Var.f399162d + ", name = " + fm0Var.f399163e + ", isDeleted = " + fm0Var.f399164f + ", seq = " + fm0Var.f399165g, null);
        a02.b bVar = a02.b.f63a;
        a02.a aVarE = bVar.e(fm0Var.f399162d);
        if (fm0Var.f399164f == 1) {
            if (aVarE == null) {
                m2.j("MicroMsg.FavSyncService", "not in database, return flow", null);
                return;
            } else {
                bVar.a(aVarE);
                return;
            }
        }
        if (aVarE != null) {
            aVarE.field_id = fm0Var.f399162d;
            aVarE.field_name = fm0Var.f399163e;
            bVar.g(aVarE);
        } else {
            a02.a aVar = new a02.a();
            aVar.field_id = fm0Var.f399162d;
            aVar.field_name = fm0Var.f399163e;
            bVar.b(aVar);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object J3(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof zz1.j
            if (r0 == 0) goto L13
            r0 = r6
            zz1.j r0 = (zz1.j) r0
            int r1 = r0.f448356g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f448356g = r1
            goto L18
        L13:
            zz1.j r0 = new zz1.j
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.f448354e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f448356g
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            java.lang.Object r0 = r0.f448353d
            zz1.a0 r0 = (zz1.a0) r0
            kotlin.ResultKt.throwOnFailure(r6)
            goto L4a
        L2b:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L33:
            kotlin.ResultKt.throwOnFailure(r6)
            r6 = 0
            java.lang.String r2 = "MicroMsg.FavSyncService"
            java.lang.String r4 = "[getAllFavTagsWithSuspend] start"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r4, r6)
            r0.f448353d = r5
            r0.f448356g = r3
            java.lang.Object r6 = r5.K3(r0)
            if (r6 != r1) goto L49
            return r1
        L49:
            r0 = r5
        L4a:
            r0.getClass()
            rg0.b0 r6 = rg0.j1.u()
            com.tencent.mm.storage.r2 r6 = r6.d()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            r1 = 352281(0x56019, float:4.93651E-40)
            r6.w(r1, r0)
            oh5.f0 r6 = oh5.f0.f319900a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: zz1.a0.J3(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0106 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0138 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x00e0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object K3(kotlin.coroutines.Continuation r23) {
        /*
            Method dump skipped, instructions count: 376
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: zz1.a0.K3(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final LifecycleScope L3() {
        return (LifecycleScope) ((oh5.n) this.f448325f).getValue();
    }

    /* JADX WARN: Path cross not found for [B:95:0x019d, B:99:0x01a6], limit reached: 52 */
    /* JADX WARN: Removed duplicated region for block: B:101:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0170  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:89:0x0158 -> B:90:0x0162). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object M3(long r26, kotlin.coroutines.Continuation r28) {
        /*
            Method dump skipped, instructions count: 487
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: zz1.a0.M3(long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00e8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object N3(java.util.List r12, kotlin.coroutines.Continuation r13) {
        /*
            Method dump skipped, instructions count: 297
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: zz1.a0.N3(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object O3(kotlin.coroutines.Continuation r9) {
        /*
            Method dump skipped, instructions count: 405
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: zz1.a0.O3(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:135:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x02be A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:185:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x02d5  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0381  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0389  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0390  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0398  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x03d4  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x03d8  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x03df  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x03f3  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x03fa  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0421  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0435  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:185:0x02bf -> B:186:0x02c6). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:240:0x0421 -> B:151:0x0126). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object P3(int r28, kotlin.coroutines.Continuation r29) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1182
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: zz1.a0.P3(int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Path cross not found for [B:204:0x0288, B:208:0x028f], limit reached: 108 */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x02b0  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:198:0x0242 -> B:199:0x0253). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object Q3(kotlin.coroutines.Continuation r36) {
        /*
            Method dump skipped, instructions count: 719
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: zz1.a0.Q3(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public void R3(int i16, int i17, di5.a callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        m2.j("MicroMsg.FavSyncService", "[syncFavWithCallback] selector = " + i16, null);
        us4.i.d(L3(), null, new y(this, i16, i17, callback, null), 1, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object S3(int r9, int r10, kotlin.coroutines.Continuation r11) throws java.lang.Throwable {
        /*
            r8 = this;
            boolean r0 = r11 instanceof zz1.z
            if (r0 == 0) goto L13
            r0 = r11
            zz1.z r0 = (zz1.z) r0
            int r1 = r0.f448449g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f448449g = r1
            goto L18
        L13:
            zz1.z r0 = new zz1.z
            r0.<init>(r8, r11)
        L18:
            java.lang.Object r11 = r0.f448447e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f448449g
            oh5.f0 r3 = oh5.f0.f319900a
            r4 = 0
            r5 = 2
            r6 = 1
            if (r2 == 0) goto L3d
            if (r2 == r6) goto L35
            if (r2 != r5) goto L2d
            kotlin.ResultKt.throwOnFailure(r11)
            goto L8d
        L2d:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L35:
            java.lang.Object r9 = r0.f448446d
            zz1.a0 r9 = (zz1.a0) r9
            kotlin.ResultKt.throwOnFailure(r11)
            goto L62
        L3d:
            kotlin.ResultKt.throwOnFailure(r11)
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r2 = "[syncFavWithSuspend] selector = "
            r11.<init>(r2)
            r11.append(r9)
            java.lang.String r11 = r11.toString()
            java.lang.String r2 = "MicroMsg.FavSyncService"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r11, r4)
            vz1.r1.m(r10)
            r0.f448446d = r8
            r0.f448449g = r6
            java.lang.Object r11 = r8.P3(r9, r0)
            if (r11 != r1) goto L61
            return r1
        L61:
            r9 = r8
        L62:
            java.lang.Number r11 = (java.lang.Number) r11
            long r10 = r11.longValue()
            r9.getClass()
            rg0.b0 r2 = rg0.j1.u()
            com.tencent.mm.storage.r2 r2 = r2.d()
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            r7 = 8217(0x2019, float:1.1514E-41)
            r2.w(r7, r6)
            r6 = 0
            int r2 = (r10 > r6 ? 1 : (r10 == r6 ? 0 : -1))
            if (r2 <= 0) goto L8d
            r0.f448446d = r4
            r0.f448449g = r5
            java.lang.Object r9 = r9.M3(r10, r0)
            if (r9 != r1) goto L8d
            return r1
        L8d:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: zz1.a0.S3(int, int, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
