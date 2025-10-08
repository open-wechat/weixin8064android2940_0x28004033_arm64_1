package yc2;

import android.text.TextUtils;
import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.platformtools.x8;
import wq4.r50;

/* loaded from: classes9.dex */
public final class z implements jy1.e {

    /* renamed from: a */
    public final /* synthetic */ a0 f434728a;

    public z(a0 a0Var) {
        this.f434728a = a0Var;
    }

    @Override // jy1.e
    public void a(Object obj, px1.h hVar, View view) {
    }

    @Override // jy1.e
    public void b(Object obj, px1.h hVar, View view) {
        TimeLineObject timeLineObject;
        r50 r50Var;
        if (hVar == null || view == null || !(view.getTag() instanceof uz3.r)) {
            return;
        }
        boolean zIsEmpty = TextUtils.isEmpty(hVar.f331680h);
        a0 a0Var = this.f434728a;
        if (!zIsEmpty) {
            a0Var.getClass();
            String str = hVar.f331679g;
            int i16 = hVar.f331674b;
            String str2 = TextUtils.isEmpty(hVar.f331681i) ? hVar.f331673a.f414667d : hVar.f331681i;
            kotlin.jvm.internal.o.d(str2);
            long jE1 = x8.E1(hVar.f331673a.f414667d);
            long jE12 = x8.E1(hVar.f331675c);
            u1 u1Var = u1.f434586f;
            String userName = hVar.f331673a.f414685y;
            kotlin.jvm.internal.o.f(userName, "userName");
            c0 c0Var = c0.f433765e;
            l3[] l3VarArr = l3.f434084d;
            d0 d0Var = new d0(null, str, i16, str2, jE1, jE12, u1Var, "37", -1, userName, c0Var, true, true, 3, null, null, null, hVar.f331682j, 0L, null, 0, x8.E1(hVar.f331673a.f414667d), x8.D1(a0Var.f433719k, 0), null, null, null, 60669952, null);
            v0 v0Var = a0Var.f433709a;
            if (v0Var != null) {
                ((b) v0Var).a(d0Var, false);
                return;
            }
            return;
        }
        a0Var.getClass();
        r90.q4 q4Var = (r90.q4) bv4.n0.c(r90.q4.class);
        Object tag = view.getTag();
        ((q90.v4) q4Var).getClass();
        SnsMethodCalculate.markStartTimeMs("fromTagToFinderLiveShareObject", "com.tencent.mm.feature.sns.SnsFinderService");
        com.tencent.mm.plugin.sns.ui.item.p pVar = tag instanceof com.tencent.mm.plugin.sns.ui.item.p ? (com.tencent.mm.plugin.sns.ui.item.p) tag : null;
        s12Var = (pVar == null || (timeLineObject = pVar.timeLineObject) == null || (r50Var = timeLineObject.ContentObj) == null) ? null : r50Var.f408758s;
        SnsMethodCalculate.markEndTimeMs("fromTagToFinderLiveShareObject", "com.tencent.mm.feature.sns.SnsFinderService");
        if (s12Var == null) {
            return;
        }
        String string = s12Var.getString(1);
        String str3 = string == null ? "" : string;
        int i17 = hVar.f331674b;
        String string2 = s12Var.getString(2);
        String str4 = string2 == null ? "" : string2;
        long jE13 = x8.E1(s12Var.getString(2));
        long jE14 = x8.E1(s12Var.getString(0));
        u1 u1Var2 = u1.f434586f;
        String str5 = a0Var.f433719k;
        String string3 = s12Var.getString(3);
        String str6 = string3 == null ? "" : string3;
        c0 c0Var2 = s12Var.getInteger(13) == 1 ? c0.f433765e : c0.f433766f;
        l3[] l3VarArr2 = l3.f434084d;
        d0 d0Var2 = new d0(null, str3, i17, str4, jE13, jE14, u1Var2, str5, -1, str6, c0Var2, true, true, 3, null, null, null, hVar.f331682j, 0L, null, 0, x8.E1(s12Var.getString(2)), x8.D1(a0Var.f433719k, 0), null, null, null, 60669952, null);
        v0 v0Var2 = a0Var.f433709a;
        if (v0Var2 != null) {
            ((b) v0Var2).a(d0Var2, false);
        }
    }
}
