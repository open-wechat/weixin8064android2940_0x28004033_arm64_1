package yf3;

import android.app.Activity;
import android.content.Context;

/* loaded from: classes7.dex */
public abstract class h7 {
    public static dq4.r[] a(Context context, com.tencent.mm.storage.d3 d3Var, int i16) {
        String stringExtra = ((Activity) context).getIntent().getStringExtra("Verify_ticket");
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (stringExtra == null) {
            stringExtra = "";
        }
        if (d3Var.u2() || com.tencent.mm.sdk.platformtools.x8.K0(stringExtra)) {
            return null;
        }
        dq4.r[] rVarArrH = i16 == 18 ? dq4.r.h(context, yv0.w.fa().R0(d3Var.h1(), 3)) : nt0.g9.y(i16) ? dq4.r.g(context, yv0.w.ga().R0(d3Var.h1(), 3)) : dq4.r.f(context, yv0.w.da().R0(d3Var.h1(), 3));
        if (rVarArrH == null || rVarArrH.length == 0) {
            return null;
        }
        return rVarArrH;
    }

    public static String b(Context context, com.tencent.mm.storage.d3 d3Var, int i16) {
        String stringExtra = ((Activity) context).getIntent().getStringExtra("Verify_ticket");
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (stringExtra == null) {
            stringExtra = "";
        }
        if (d3Var.u2() || com.tencent.mm.sdk.platformtools.x8.K0(stringExtra)) {
            return null;
        }
        if (i16 == 18) {
            com.tencent.mm.storage.w7[] w7VarArrR0 = yv0.w.fa().R0(d3Var.h1(), 3);
            if (w7VarArrR0.length < 1) {
                return "";
            }
            return w7VarArrR0[0].field_svrid + "";
        }
        if (nt0.g9.y(i16)) {
            com.tencent.mm.storage.m9[] m9VarArrR0 = yv0.w.ga().R0(d3Var.h1(), 3);
            if (m9VarArrR0.length < 1) {
                return "";
            }
            return m9VarArrR0[0].field_svrid + "";
        }
        com.tencent.mm.storage.t6[] t6VarArrR0 = yv0.w.da().R0(d3Var.h1(), 3);
        if (t6VarArrR0.length < 1) {
            return "";
        }
        return t6VarArrR0[0].field_svrId + "";
    }
}
