package yc2;

import com.tencent.mm.autogen.mmdata.rpt.FinderLiveStayTimeLogStruct;
import com.tencent.mm.plugin.finder.extension.reddot.ra;
import com.tencent.mm.plugin.finder.feed.ui.FinderLiveVisitorWithoutAffinityUI;
import com.tencent.mm.ui.MMActivity;
import dz0.w6;
import java.util.HashSet;
import nt0.kc;
import pp2.f5;

/* loaded from: classes9.dex */
public final class r4 {

    /* renamed from: b */
    public static q4 f434489b;

    /* renamed from: a */
    public static final r4 f434488a = new r4();

    /* renamed from: c */
    public static final HashSet f434490c = new HashSet();

    public final void a(long j16) {
        if (f434490c.isEmpty()) {
            q4 q4Var = f434489b;
            if (q4Var != null) {
                if (j16 <= 0) {
                    j16 = kc.c();
                }
                long j17 = j16 - q4Var.f434409d;
                com.tencent.mm.sdk.platformtools.m2.j("LiveStayTimeReporter", "report stayTime:" + j17 + ", commentScene:" + q4Var.f434407b, null);
                FinderLiveStayTimeLogStruct finderLiveStayTimeLogStruct = new FinderLiveStayTimeLogStruct();
                finderLiveStayTimeLogStruct.f54538d = finderLiveStayTimeLogStruct.b("Contextid", q4Var.f434406a, true);
                finderLiveStayTimeLogStruct.f54539e = finderLiveStayTimeLogStruct.b("CommentScene", q4Var.f434407b, true);
                finderLiveStayTimeLogStruct.f54540f = j17;
                finderLiveStayTimeLogStruct.f54541g = finderLiveStayTimeLogStruct.b("RedDotTipsID", q4Var.f434408c, true);
                finderLiveStayTimeLogStruct.f54542h = q4Var.f434409d;
                finderLiveStayTimeLogStruct.f54543i = j16;
                finderLiveStayTimeLogStruct.f54544j = finderLiveStayTimeLogStruct.b("ExtraInfo", "", true);
                finderLiveStayTimeLogStruct.k();
            }
            f434489b = null;
        }
    }

    public final void b() {
        if (f434489b != null) {
            com.tencent.mm.sdk.platformtools.m2.j("LiveStayTimeReporter", "enterFloatBall", null);
            f434490c.add("floatBall");
        }
        ri2.a aVar = ri2.a.f346303a;
        ri2.a.f346311i = true;
        long j16 = ri2.a.f346306d;
        int i16 = ri2.a.f346309g + 1;
        ri2.a.f346309g = i16;
        if (i16 >= 1) {
            aVar.c(true, false, j16, true);
        }
    }

    public final void c(MMActivity activity, String commentScene) {
        String str;
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(commentScene, "commentScene");
        q4 q4Var = f434489b;
        HashSet hashSet = f434490c;
        if (q4Var == null) {
            hashSet.clear();
            ra raVarI0 = ((w6) ((f5) bv4.n0.c(f5.class))).ke().I0("FinderLiveEntrance");
            q4 q4Var2 = new q4();
            ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
            String strC = fx1.b.c();
            kotlin.jvm.internal.o.f(strC, "getFinderContextId(...)");
            q4Var2.f434406a = strC;
            if (commentScene.length() == 0) {
                ((mz.m) ((nz.q) bv4.n0.c(nz.q.class))).getClass();
                str = ex1.a.f224471n;
                if (str == null) {
                    str = "";
                }
            } else {
                str = commentScene;
            }
            q4Var2.f434407b = str;
            q4Var2.f434409d = kc.c();
            String str2 = raVarI0 != null ? raVarI0.field_tipsId : null;
            q4Var2.f434408c = str2 != null ? str2 : "";
            com.tencent.mm.sdk.platformtools.m2.j("LiveStayTimeReporter", "enter activity:" + activity + ", contextId:" + q4Var2.f434406a + ", commentScene:" + q4Var2.f434407b + ", commentSceneParams:" + commentScene + "enterTimeMs:" + q4Var2.f434409d + ", redDotTipsId:" + q4Var2.f434408c + ", extraInfo:", null);
            f434489b = q4Var2;
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("LiveStayTimeReporter", "enter activity:" + activity, null);
        }
        hashSet.add("activity_" + activity.hashCode());
        if (activity instanceof FinderLiveVisitorWithoutAffinityUI) {
            e();
        }
    }

    public final void d(MMActivity activity, long j16) {
        kotlin.jvm.internal.o.g(activity, "activity");
        com.tencent.mm.sdk.platformtools.m2.j("LiveStayTimeReporter", "exit finishTime:" + j16, null);
        f434490c.remove("activity_" + activity.hashCode());
        a(j16);
    }

    public final void e() {
        com.tencent.mm.sdk.platformtools.m2.j("LiveStayTimeReporter", "exitFloatBall", null);
        f434490c.remove("floatBall");
        a(0L);
        ri2.a aVar = ri2.a.f346303a;
        if (ri2.a.f346311i) {
            ri2.a.f346311i = false;
            long j16 = ri2.a.f346306d;
            if (!aVar.a()) {
                aVar.e();
            }
            if (ri2.a.f346309g <= 0 || ri2.a.f346306d == j16) {
                return;
            }
            ri2.a.f346306d = j16;
            aVar.e();
        }
    }

    public final void f(String commentScene) {
        q4 q4Var;
        kotlin.jvm.internal.o.g(commentScene, "commentScene");
        StringBuilder sb6 = new StringBuilder("modifyCommentScene ");
        sb6.append(commentScene);
        sb6.append(", floatBall:");
        HashSet hashSet = f434490c;
        sb6.append(hashSet.contains("floatBall"));
        com.tencent.mm.sdk.platformtools.m2.j("LiveStayTimeReporter", sb6.toString(), null);
        if (!(commentScene.length() > 0) || hashSet.contains("floatBall") || (q4Var = f434489b) == null) {
            return;
        }
        q4Var.f434407b = commentScene;
    }
}
