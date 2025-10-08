package yv0;

import bv4.n0;
import com.tencent.mm.autogen.events.FMessageMobileFilterEvent;
import com.tencent.mm.modelavatar.b1;
import com.tencent.mm.modelavatar.q0;
import com.tencent.mm.modelbase.i1;
import com.tencent.mm.modelbase.p0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.b8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.o3;
import com.tencent.mm.storage.q6;
import com.tencent.mm.storage.t6;
import dl.l9;
import nt0.n8;
import rt.c0;
import wq4.b4;
import yy0.j1;

/* loaded from: classes7.dex */
public class t extends nt0.j implements i1 {
    @Override // nt0.j
    public i8 b(p0 p0Var, String str, String str2, String str3) {
        int i16;
        b4 b4Var = p0Var.f66635a;
        String strG = j1.g(b4Var.f395287h);
        if (strG == null || strG.length() <= 0) {
            m2.e("MicroMsg.FMessageExtension", "possible friend msg : content is null", null);
            return null;
        }
        b8 b8VarI = b8.i(strG);
        if ((b8VarI.f183266h != null || b8VarI.f183267i != null) && ((i16 = b8VarI.f183265g) == 10 || i16 == 11)) {
            FMessageMobileFilterEvent fMessageMobileFilterEvent = new FMessageMobileFilterEvent();
            String str4 = b8VarI.f183266h;
            l9 l9Var = fMessageMobileFilterEvent.f51575g;
            l9Var.f213490a = str4;
            l9Var.f213491b = b8VarI.f183267i;
            fMessageMobileFilterEvent.e();
            if (fMessageMobileFilterEvent.f51576h.f213581a) {
                return null;
            }
        }
        if (b8VarI.f183268j > 0) {
            ((com.tencent.mm.feature.avatar.w) ((c0) n0.c(c0.class))).Na(b8VarI.f183268j, b8VarI.f183264f);
        }
        String str5 = b8VarI.f183259a;
        boolean z16 = x8.f182599a;
        if (str5 == null) {
            str5 = "";
        }
        if (str5.length() > 0) {
            q0 q0Var = new q0();
            q0Var.f66410a = b8VarI.f183259a;
            q0Var.f66411b = 3;
            q0Var.f66415f = 1;
            q0Var.f66414e = b8VarI.f183280v;
            q0Var.f66413d = b8VarI.f183281w;
            q0Var.f66418i = -1;
            ((com.tencent.mm.feature.avatar.w) ((rt.a0) n0.c(rt.a0.class))).getClass();
            b1.ma().x0(q0Var);
        }
        t6 t6Var = new t6();
        t6Var.field_createTime = v.a(str, b4Var.f395291o);
        t6Var.field_isSend = 0;
        t6Var.field_msgContent = j1.g(b4Var.f395287h);
        t6Var.field_svrId = b4Var.f395294r;
        t6Var.field_talker = b8VarI.f183259a;
        t6Var.field_type = 0;
        q6 q6VarG0 = w.aa().G0(t6Var.field_talker);
        if (q6VarG0 != null) {
            String str6 = t6Var.field_talker;
            String str7 = q6VarG0.field_talker;
            t6Var.field_encryptTalker = str6;
            t6Var.field_talker = str7;
        }
        d3 d3VarN = ((o3) n8.b().r()).n(t6Var.field_talker, true);
        if (d3VarN != null && d3VarN.u2() && d3VarN.f61774x2 > 0) {
            return null;
        }
        w.da().insert(t6Var);
        return null;
    }
}
