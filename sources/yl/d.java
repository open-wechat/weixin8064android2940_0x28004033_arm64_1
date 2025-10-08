package yl;

import android.text.TextUtils;
import com.tencent.mm.network.h2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.b3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.q7;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import eo.d0;

/* loaded from: classes8.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    public static final String f437527a = q7.b("PublicResource") + "/cara/so";

    /* renamed from: b, reason: collision with root package name */
    public static boolean f437528b = false;

    /* renamed from: c, reason: collision with root package name */
    public static boolean f437529c = false;

    /* renamed from: d, reason: collision with root package name */
    public static boolean f437530d = false;

    public static boolean a(c cVar) throws Throwable {
        String strD = d();
        if (!TextUtils.isEmpty(strD)) {
            z7 z7VarA = z7.a(strD);
            String str = z7VarA.f199965f;
            if (str != null) {
                String strK = e8.k(str, false, false);
                if (!str.equals(strK)) {
                    z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                }
            }
            z2 z2VarO = a3.f199467a.o(z7VarA, null);
            if (!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b)) {
                String strQ = w6.q(strD);
                if (strQ.equals(cVar.f437525b)) {
                    return true;
                }
                m2.e("Cara.CaraEnv", "so md5 error: %s", strQ);
                return false;
            }
        }
        return false;
    }

    public static synchronized void b() {
        boolean z16;
        String str = f437527a;
        z7 z7VarA = z7.a(str);
        String str2 = z7VarA.f199965f;
        if (str2 != null) {
            String strK = e8.k(str2, false, false);
            if (!z7VarA.f199965f.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        b3 b3Var = a3.f199467a;
        z2 z2VarO = b3Var.o(z7VarA, null);
        if (!(!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b))) {
            z2 z2VarO2 = b3Var.o(z7VarA, z2VarO);
            if (z2VarO2.a()) {
                z2VarO2.f199952a.t(z2VarO2.f199953b);
            }
        }
        c cVarC = c();
        if (cVarC == null) {
            m2.e("Cara.CaraEnv", "env null", null);
            return;
        }
        for (r6 r6Var : new r6(z7.a(str)).F(new b(".zst"))) {
            if (r6Var != null) {
                r6Var.l();
            }
        }
        if (!a(cVarC)) {
            m2.e("Cara.CaraEnv", "so md5 not match", null);
            String strD = d();
            if (TextUtils.isEmpty(strD)) {
                m2.e("Cara.CaraEnv", "checkSoMd5 so path null", null);
            } else {
                r6 r6Var2 = new r6(strD);
                if (r6Var2.m()) {
                    r6Var2.l();
                }
            }
        }
        if (c() == null ? false : w6.k(d())) {
            m2.j("Cara.CaraEnv", "env ready! just use it!", null);
            return;
        }
        if (!(x8.O(qy1.d.g().j("clicfg_plugin_cara_so_download_open", "1", false, true), 1) != 0)) {
            m2.e("Cara.CaraEnv", "so can't download", null);
            return;
        }
        String str3 = cVarC.f437525b;
        f437528b = true;
        r4 r4VarH = r4.H("cara");
        long j16 = r4VarH.getLong("cara_so_download", 0L);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - j16 < 86400000) {
            z16 = true;
        } else {
            r4VarH.putLong("cara_so_download", jCurrentTimeMillis);
            z16 = false;
        }
        if (z16) {
            m2.e("Cara.CaraEnv", "so download repeat in 24 hours", null);
            return;
        }
        if (!f437529c) {
            d0.n("wechatzstd");
            f437529c = true;
        }
        String strD2 = d();
        String str4 = cVarC.f437526c;
        String str5 = strD2 + "." + System.currentTimeMillis() + ".zst";
        a aVar = new a(strD2, str3);
        h2 h2Var = new h2(str4, 0);
        h2Var.f67895k = false;
        h2Var.f67893i = "GET";
        h2Var.f67897m = true;
        h2Var.f67904t = true;
        h2Var.f67899o = 2;
        h2Var.f67896l = str5;
        h2Var.f67898n = new zl.a(h2Var, aVar, str5);
        h2Var.i();
    }

    public static c c() {
        String strJ = qy1.d.g().j("clicfg_plugin_cara_env_so_name_64", "", true, true);
        String strJ2 = qy1.d.g().j("clicfg_plugin_cara_env_so_md5_64", "", true, true);
        String strJ3 = qy1.d.g().j("clicfg_plugin_cara_env_so_min_version", "", true, true);
        String strJ4 = qy1.d.g().j("clicfg_plugin_cara_env_so_download_url_64", "", true, true);
        if (TextUtils.isEmpty(strJ) || TextUtils.isEmpty(strJ2) || TextUtils.isEmpty(strJ3) || TextUtils.isEmpty(strJ4)) {
            return null;
        }
        c cVar = new c(null);
        cVar.f437524a = strJ;
        cVar.f437525b = strJ2;
        cVar.f437526c = strJ4;
        return cVar;
    }

    public static String d() {
        c cVarC = c();
        if (cVarC == null) {
            return null;
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append(f437527a);
        sb6.append("/");
        sb6.append(cVarC.f437524a + "_" + cVarC.f437525b + ".so");
        return sb6.toString();
    }
}
