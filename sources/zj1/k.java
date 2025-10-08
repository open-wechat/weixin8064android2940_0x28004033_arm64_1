package zj1;

import com.tencent.mm.ipcinvoker.wx_extension.x;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wechat.iam.biz.u;
import com.tencent.wechat.iam.biz.y;
import gl.c1;
import kotlin.jvm.internal.o;
import lt4.d0;
import rj1.z0;
import wk5.n0;
import wq4.gp5;
import wq4.hp5;

/* loaded from: classes9.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public static final k f445220a = new k();

    public final void a(String identityName, int i16, boolean z16, di5.l onBlockFinished) {
        o.g(identityName, "identityName");
        o.g(onBlockFinished, "onBlockFinished");
        gp5 gp5Var = new gp5();
        String strC = u.f203017b.c();
        o.f(strC, "getPersonalCenterBizSync(...)");
        gp5Var.f400136d = strC;
        gp5Var.f400137e = i16;
        gp5Var.f400138f = n0.W(identityName, "@bizfansmsg");
        gp5Var.f400139g = z16;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 26275;
        lVar.f66576c = "/cgi-bin/mmbiz-bin/mp/setblacklist";
        lVar.f66574a = gp5Var;
        lVar.f66575b = new hp5();
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        ((z30.i) ((x) bv4.n0.c(x.class))).aa(oVarA, new e(onBlockFinished));
    }

    public final void b(Boolean bool) {
        int i16 = 0;
        if (!o.b(bool, Boolean.TRUE)) {
            xj1.h hVarFa = z0.fa();
            String strC = u.f203017b.c();
            o.f(strC, "getPersonalCenterBizSync(...)");
            String selfBiz = l.a(strC);
            hVarFa.getClass();
            o.g(selfBiz, "selfBiz");
            d0 d0VarH = c1.f248634v.h(c1.f248637y.y());
            d0VarH.f300465d = c1.f248636x.j(selfBiz).d(c1.B.i(0));
            d0VarH.f300464c = "BizFans.ConversationStorage";
            int iM = d0VarH.a().m(hVarFa.f424074d);
            m2.j("BizFans.ConversationStorage", "[getAllUnreadCount] type=0 selfBiz:" + selfBiz + " count=" + iM, null);
            i16 = iM;
        }
        y yVar = y.f203019b;
        String strC2 = u.f203017b.c();
        o.f(strC2, "getPersonalCenterBizSync(...)");
        yVar.f(strC2, i16);
    }
}
