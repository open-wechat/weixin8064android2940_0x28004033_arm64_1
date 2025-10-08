package zs;

import android.os.SystemClock;
import bv4.n0;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.i8;
import i73.m;
import i73.n;
import i73.q;
import i73.r;
import j50.u;
import java.util.LinkedHashMap;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import lq1.v;
import oh5.f0;
import ph5.c0;
import sn0.g0;
import xn4.h0;
import xn4.w;

/* loaded from: classes7.dex */
public final class l extends a {

    /* renamed from: i, reason: collision with root package name */
    public final qs.k f447273i;

    public l(qs.k params) {
        o.g(params, "params");
        this.f447273i = params;
    }

    public static final void s(l lVar, g73.f fVar, int i16) {
        lVar.getClass();
        StringBuilder sb6 = new StringBuilder("onMsgSendFail Id:");
        sb6.append(fVar.getLong(fVar.f236587d + 0));
        sb6.append(" Talker:");
        int i17 = fVar.f236587d;
        int i18 = i17 + 3;
        sb6.append(fVar.getString(i18));
        sb6.append(" retCode:");
        sb6.append(i16);
        m2.j("MicroMsg.AppMsg.SendRecordTask", sb6.toString(), null);
        switch (i16) {
            case -520019:
            case -520008:
            case -520002:
            case -510001:
                break;
            default:
                i8 i8VarK = g0.U0.k(fVar.getString(i18), fVar.getLong(i17 + 0));
                if (i8VarK != null) {
                    i8VarK.C1(5);
                    ((u1) n0.c(u1.class)).Ka().vb(i8VarK.getMsgId(), i8VarK, true);
                    ((oh3.u1) ((a80.i) n0.c(a80.i.class))).da(i8VarK.getMsgId());
                    ((com.tencent.mm.insane_statistic.a) ((u) n0.c(u.class))).aa(i8VarK);
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Override // i73.k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object a(kotlin.coroutines.Continuation r19) {
        /*
            Method dump skipped, instructions count: 249
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: zs.l.a(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // i73.k
    public Object b(Continuation continuation) {
        int i16;
        String str;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        qs.k kVar = this.f447273i;
        linkedHashMap.putAll(kVar.f339445g);
        n nVar = kVar.f339449k;
        String str2 = "PrepareError";
        if (nVar != null) {
            i16 = 0;
            str = "Success";
        } else {
            i16 = -520009;
            str = "PrepareError";
        }
        if (nVar != null) {
            linkedHashMap.putAll(nVar.f268060b);
            int i17 = nVar.f268059a;
            if (i17 != 0) {
                i16 = i17;
            } else {
                str2 = str;
            }
            str = str2;
        }
        q qVar = kVar.f339450l;
        if (qVar != null) {
            linkedHashMap.putAll(qVar.f268072b);
            int i18 = qVar.f268071a;
            if (i18 != 0) {
                str = "UploadError";
                i16 = i18;
            }
        }
        i73.l lVar = kVar.f339451m;
        if (lVar != null) {
            linkedHashMap.putAll(lVar.f268046b);
            int i19 = lVar.f268045a;
            if (i19 != 0) {
                str = "SendCgiError";
                i16 = i19;
            }
        }
        r rVar = kVar.f339452n;
        if (rVar != null) {
            linkedHashMap.putAll(rVar.f268074b);
            int i26 = rVar.f268073a;
            if (i26 != 0) {
                str = "UpdateMsgError";
                i16 = i26;
            }
        }
        if (i16 == -520007) {
            ss4.f fVarCa = ((mo3.h) ((ss4.e) n0.c(ss4.e.class))).Ca();
            linkedHashMap.put("send_from_last_screen", new Integer(fVarCa.s()));
            linkedHashMap.put("send_network_tick_rate", new Float(fVarCa.x()));
            linkedHashMap.put("send_from_last_network_min", new Integer(fVarCa.p()));
            linkedHashMap.put("send_process_status", new Integer(fVarCa.y()));
        }
        linkedHashMap.put("send_result_ret_code", new Integer(i16));
        linkedHashMap.put("send_result_type", str);
        linkedHashMap.put("send_total_cost", new Long(SystemClock.elapsedRealtime() - this.f268038e));
        linkedHashMap.put("inner_version", new Integer(31));
        ((kq1.a) ((v) n0.c(v.class))).ob(32784, linkedHashMap, 10);
        ((kq1.a) ((v) n0.c(v.class))).lc(kVar.f339441c, linkedHashMap, 32784);
        m2.j("MicroMsg.AppMsg.SendRecordTask", "report32784: " + kVar.f339441c + ' ' + linkedHashMap, null);
        return f0.f319900a;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // i73.k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object c(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof zs.h
            if (r0 == 0) goto L13
            r0 = r6
            zs.h r0 = (zs.h) r0
            int r1 = r0.f447241g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f447241g = r1
            goto L18
        L13:
            zs.h r0 = new zs.h
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.f447239e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f447241g
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            java.lang.Object r0 = r0.f447238d
            i73.r r0 = (i73.r) r0
            kotlin.ResultKt.throwOnFailure(r6)
            goto L6c
        L2b:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L33:
            kotlin.ResultKt.throwOnFailure(r6)
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r2 = r5.j()
            r6.append(r2)
            java.lang.String r2 = " start to updateMsg"
            r6.append(r2)
            java.lang.String r6 = r6.toString()
            java.lang.String r2 = "MicroMsg.AppMsg.SendRecordTask"
            r4 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r2, r6, r4)
            i73.r r6 = new i73.r
            r2 = 0
            r6.<init>(r2)
            qs.k r2 = r5.f447273i
            r2.f339452n = r6
            zs.i r2 = new zs.i
            r2.<init>(r5, r6, r4)
            r0.f447238d = r6
            r0.f447241g = r3
            java.lang.Object r0 = r2.invoke(r0)
            if (r0 != r1) goto L6b
            return r1
        L6b:
            r0 = r6
        L6c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: zs.l.c(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Override // i73.k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object d(di5.l r37, kotlin.coroutines.Continuation r38) {
        /*
            Method dump skipped, instructions count: 1047
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: zs.l.d(di5.l, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // i73.k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object e(kotlin.coroutines.Continuation r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof zs.f
            if (r0 == 0) goto L13
            r0 = r8
            zs.f r0 = (zs.f) r0
            int r1 = r0.f447234h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f447234h = r1
            goto L18
        L13:
            zs.f r0 = new zs.f
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.f447232f
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f447234h
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            long r1 = r0.f447230d
            java.lang.Object r0 = r0.f447231e
            i73.l r0 = (i73.l) r0
            kotlin.ResultKt.throwOnFailure(r8)
            goto L75
        L2d:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L35:
            kotlin.ResultKt.throwOnFailure(r8)
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            java.lang.String r2 = r7.j()
            r8.append(r2)
            java.lang.String r2 = " start to sendCgi"
            r8.append(r2)
            java.lang.String r8 = r8.toString()
            java.lang.String r2 = "MicroMsg.AppMsg.SendRecordTask"
            r4 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r2, r8, r4)
            long r5 = android.os.SystemClock.elapsedRealtime()
            i73.l r8 = new i73.l
            r2 = 0
            r8.<init>(r2)
            qs.k r2 = r7.f447273i
            r2.f339451m = r8
            zs.g r2 = new zs.g
            r2.<init>(r7, r8, r4)
            r0.f447231e = r8
            r0.f447230d = r5
            r0.f447234h = r3
            java.lang.Object r0 = r2.invoke(r0)
            if (r0 != r1) goto L73
            return r1
        L73:
            r0 = r8
            r1 = r5
        L75:
            java.util.Map r8 = r0.f268046b
            long r3 = android.os.SystemClock.elapsedRealtime()
            long r3 = r3 - r1
            java.lang.Long r1 = new java.lang.Long
            r1.<init>(r3)
            java.lang.String r2 = "send_cost"
            r8.put(r2, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: zs.l.e(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // i73.c
    public Integer g(boolean z16) {
        Integer numG = super.g(z16);
        if (numG != null) {
            return numG;
        }
        g73.f fVar = this.f447273i.f339446h;
        if (fVar == null) {
            return -520009;
        }
        sn0.f0 f0Var = g0.U0;
        int i16 = fVar.f236587d;
        i8 i8VarK = f0Var.k(fVar.getString(i16 + 3), fVar.getLong(i16 + 0));
        if (i8VarK != null) {
            return (i8VarK.P0() == 0 || i8VarK.S0() != 2) ? null : -520008;
        }
        return -520002;
    }

    @Override // i73.c
    public m i() {
        g73.a aVar;
        m mVar = new m(this.f268039f, this);
        g73.f fVar = this.f447273i.f339446h;
        if (fVar != null) {
            int i16 = fVar.f236587d;
            aVar = new g73.a(fVar.getLong(i16 + 0), fVar.getString(i16 + 3));
        } else {
            aVar = null;
        }
        mVar.f268057f = aVar;
        return mVar;
    }

    public final void a(w wVar, boolean z16) {
        String strO;
        xn4.i iVarS;
        String strO2;
        xn4.i iVarS2;
        String strK;
        h0 h0VarL;
        w wVarK;
        String strO3;
        int i16 = 0;
        for (Object obj : wVar.k()) {
            int i17 = i16 + 1;
            if (i16 >= 0) {
                xn4.h hVar = (xn4.h) obj;
                xn4.i iVarS3 = hVar.s();
                if (iVarS3 == null || (strO = iVarS3.o()) == null) {
                    strO = "";
                }
                if (d3.I4(strO)) {
                    xn4.i iVarS4 = hVar.s();
                    if (iVarS4 != null) {
                        xn4.i iVarS5 = hVar.s();
                        if (iVarS5 == null || (strO3 = iVarS5.o()) == null) {
                            strO3 = "";
                        }
                        iVarS4.p(strO3);
                    }
                    xn4.i iVarS6 = hVar.s();
                    if (iVarS6 != null) {
                        iVarS6.s("");
                    }
                } else {
                    xn4.i iVarS7 = hVar.s();
                    if (((iVarS7 == null || (strK = iVarS7.k()) == null || !(wk5.n0.K(strK) ^ true)) ? false : true) && (iVarS2 = hVar.s()) != null) {
                        iVarS2.p("");
                    }
                    xn4.i iVarS8 = hVar.s();
                    if (((iVarS8 == null || (strO2 = iVarS8.o()) == null || !(wk5.n0.K(strO2) ^ true)) ? false : true) && (iVarS = hVar.s()) != null) {
                        iVarS.s("");
                    }
                }
                if (hVar.getInteger(hVar.f329097d + 2) == 17 && (h0VarL = hVar.L()) != null && (wVarK = h0VarL.k()) != null) {
                    a(wVarK, true);
                }
                i16 = i17;
            } else {
                c0.p();
                throw null;
            }
        }
        if (z16) {
            wVar.set(wVar.f329098d + 1, ((gs.m) n0.c(gs.m.class)).Fa(wVar));
        }
    }
}
