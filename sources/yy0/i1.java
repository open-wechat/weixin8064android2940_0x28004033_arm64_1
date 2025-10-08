package yy0;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.app.f7;
import com.tencent.mm.pluginsdk.ui.BioHelperUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import nt0.l8;
import r53.i3;
import wq4.pw2;

/* loaded from: classes7.dex */
public abstract class i1 {
    public static void a(Context context, String str) {
        l8.f314322c.d("login_user_name", str);
    }

    public static void b(Activity activity, Runnable runnable, boolean z16, int i16) {
        if (rz0.p0.b() != dr.h0.SUCC && rz0.p0.b() != dr.h0.SUCC_UNLOAD) {
            m2.e("MicroMsg.PostLoginUtil", "not successfully binded, skip addrbook confirm", null);
        } else if (!x8.n1((Boolean) rg0.j1.u().d().l(12322, null)) && (z16 || !x8.n1((Boolean) rg0.j1.u().d().l(12323, null)))) {
            rz0.p0.j(false);
            String strT = x8.T(activity);
            if (strT == null) {
                strT = "";
            }
            if (strT.length() > 0 && strT.equals(rg0.j1.u().d().l(6, null))) {
                rz0.p0.j(true);
                m2.j("MicroMsg.PostLoginUtil", "same none-nil phone number, leave it", null);
            } else if (i16 != 2) {
                tw4.e1.j(activity, R.string.afr, R.string.yv, R.string.zu, R.string.wx, new d1(i16, activity, runnable), new e1(runnable, activity));
                rg0.j1.u().d().w(12323, Boolean.TRUE);
                return;
            }
        }
        if (runnable != null) {
            runnable.run();
        }
    }

    public static void c(Context context, String str, int i16) {
        tl.a aVarB = tl.a.b(str);
        if (aVarB != null) {
            if (aVarB.f365353c == 8) {
                c01.b.c(context, aVarB.f365351a, i16, false);
                return;
            }
            tl.i iVar = aVarB.f365356f;
            String string = iVar.f365389f;
            String string2 = iVar.f365390g;
            if (x8.K0(string)) {
                string = context.getString(R.string.x1);
            }
            String str2 = string;
            if (x8.K0(string2)) {
                string2 = context.getString(R.string.sg);
            }
            String str3 = string2;
            h1 h1Var = new h1(context, aVarB, i16);
            int i17 = aVarB.f365353c;
            if (i17 == 1 || i17 == 4) {
                if (x8.K0(aVarB.f365351a)) {
                    tw4.e1.r(context, aVarB.f365352b, aVarB.f365354d);
                } else {
                    tw4.e1.z(context, aVarB.f365352b, aVarB.f365354d, str2, str3, h1Var, null);
                }
            }
        }
    }

    public static void d(Context context) {
        tw4.e1.z(context, context.getString(R.string.hz), "", context.getString(R.string.bb1), context.getString(R.string.baz), new f1(context.getString(R.string.hy), context), null);
    }

    public static void e(Context context, String str, String str2) {
        tl.a aVarB = tl.a.b(str);
        if (aVarB != null) {
            aVarB.c(context, new g1(str2, context), null);
        }
    }

    public static void f(Context context, com.tencent.mm.modelsimple.u0 u0Var, int i16) {
        Intent intent = new Intent(context, (Class<?>) BioHelperUI.class);
        intent.putExtra("k_type", u0Var.f67271a);
        intent.putExtra("KVoiceHelpCode", i16);
        intent.putExtra("Kvertify_key", u0Var.f67272b);
        intent.putExtra("KVoiceHelpUrl", u0Var.f67273c);
        intent.putExtra("KVoiceHelpWording", u0Var.f67274d);
        intent.putExtra("Kusername", u0Var.f67275e);
        if (u0Var.f67276f != null) {
            intent.getExtras().putAll(u0Var.f67276f);
        }
    }

    public static void g(boolean z16, boolean z17) {
        int iQ = nt0.w1.q();
        rg0.j1.u().d().w(7, Integer.valueOf(z16 ? iQ & (-131073) : iQ | 131072));
        int i16 = !z16 ? 1 : 2;
        pw2 pw2Var = new pw2();
        pw2Var.f407714d = 17;
        pw2Var.f407715e = i16;
        ((lv0.b0) ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).Ma()).f(new s53.h0(23, pw2Var));
        if (z17) {
            ((f7) ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).aa()).Ca();
        }
    }
}
