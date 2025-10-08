package yw2;

import android.content.Intent;
import android.os.Bundle;
import bv4.n0;
import com.tencent.mm.ipcinvoker.d0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z9;
import com.tencent.wechat.aff.data_report.c;
import java.util.Map;
import kotlin.jvm.internal.o;
import lq1.v;
import mz.m;
import nz.r;
import oh5.l;
import org.json.JSONObject;
import ph5.c1;
import qy1.d;
import rg0.j1;
import s01.f;
import wq4.p5;
import y20.i;

/* loaded from: classes9.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public static final b f440082a = new b();

    /* renamed from: b, reason: collision with root package name */
    public static Boolean f440083b;

    public final com.tencent.wechat.aff.data_report.b a() {
        if (!j1.h() || !j1.a()) {
            return null;
        }
        ((f) ((i) n0.c(i.class))).aa();
        return com.tencent.wechat.aff.data_report.b.f202680b;
    }

    public final String b(Intent intent, boolean z16) {
        String stringExtra;
        l[] lVarArr = new l[5];
        ((m) ((r) n0.c(r.class))).getClass();
        String strC = fx1.b.c();
        String str = "";
        if (strC == null) {
            strC = "";
        }
        lVarArr[0] = new l("finder_context_id", strC);
        ((m) ((r) n0.c(r.class))).getClass();
        String strD = fx1.b.d();
        if (strD == null) {
            strD = "";
        }
        lVarArr[1] = new l("finder_tab_context_id", strD);
        if (intent != null && (stringExtra = intent.getStringExtra("finder_extraInfo_key")) != null) {
            str = stringExtra;
        }
        lVarArr[2] = new l("extra_info", str);
        lVarArr[3] = new l("is_finder_task", Integer.valueOf(z16 ? 1 : 0));
        ((kq1.a) ((v) n0.c(v.class))).getClass();
        lVarArr[4] = new l("mode_flag", Long.valueOf(zr1.a.d()));
        Map mapJ = c1.j(lVarArr);
        ue.f.d(mapJ);
        String string = new JSONObject(mapJ).toString();
        o.f(string, "toString(...)");
        return string;
    }

    public final boolean c() {
        if (f440083b == null) {
            f440083b = Boolean.valueOf(d.g().l("clicfg_finder_time_report_open_aff_config", true, true, true));
            m2.j("MicroMsg.AffFinderReport", "isOpenAffReport: " + f440083b, null);
        }
        Boolean bool = f440083b;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final void d(int i16, int i17, String targetSimpleName, long j16) {
        o.g(targetSimpleName, "targetSimpleName");
        if (c()) {
            if (!a3.q()) {
                String str = z9.f182649a;
                Bundle bundle = new Bundle();
                p5 p5Var = new p5();
                p5Var.f407086d = targetSimpleName;
                p5Var.f407088f = i17;
                p5Var.f407090h = j16;
                p5Var.f407089g = i16;
                p5Var.f407092m = false;
                bundle.putByteArray("finderReportAffFinderTask", p5Var.toByteArray());
                d0.f(str, bundle, a.class);
                return;
            }
            com.tencent.wechat.aff.data_report.b bVarA = a();
            if (bVarA != null) {
                c cVar = new c();
                cVar.f202682d = targetSimpleName;
                cVar.f202684f = i17;
                cVar.f202686h = j16;
                cVar.f202685g = i16;
                bVarA.e(cVar);
            }
            m2.j("MicroMsg.AffFinderReport", "onPageDisappear: taskId: " + i16 + ", targetPageHC: " + i17 + ", targetSimpleName: " + targetSimpleName + ", timestamp: " + j16, null);
        }
    }

    public final void e(int i16, String pageName, int i17, long j16, Intent intent) {
        o.g(pageName, "pageName");
        if (c()) {
            com.tencent.wechat.aff.data_report.b bVarA = a();
            if (bVarA != null) {
                c cVar = new c();
                cVar.f202682d = pageName;
                cVar.f202684f = i16;
                cVar.f202685g = i17;
                cVar.f202686h = j16;
                bVarA.f(cVar);
            }
            m2.j("MicroMsg.AffFinderReport", "onPopStack: pageHC: " + i16 + ", pageName: " + pageName + ", taskId: " + i17 + ", timestamp: " + j16 + ", intent: " + intent, null);
        }
    }
}
