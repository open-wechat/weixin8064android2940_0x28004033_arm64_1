package yb;

import bv4.n0;
import com.tencent.mm.plugin.appbrand.jsapi.appdownload.h1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.v9;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.b3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import java.util.concurrent.Executor;
import org.chromium.net.CronetEngine;
import pn.k;
import pn.o;

/* loaded from: classes14.dex */
public class c {

    /* renamed from: a */
    public final CronetEngine f433496a;

    /* renamed from: b */
    public final Executor f433497b;

    public c(a aVar) {
        boolean zT;
        String strI = w6.i("wcf://WxaChromiumCronetCache/", true);
        z7 z7VarA = z7.a(strI);
        String str = z7VarA.f199965f;
        if (str != null) {
            String strK = e8.k(str, false, false);
            if (!str.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        b3 b3Var = a3.f199467a;
        z2 z2VarO = b3Var.o(z7VarA, null);
        if (!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b)) {
            zT = true;
        } else {
            z2 z2VarO2 = b3Var.o(z7VarA, z2VarO);
            zT = !z2VarO2.a() ? false : z2VarO2.f199952a.t(z2VarO2.f199953b);
        }
        CronetEngine.Builder builder = new CronetEngine.Builder(com.tencent.mm.sdk.platformtools.a3.f181960a);
        builder.enableBrotli(true).enableHttp2(true).enableQuic(true).enableHttpCache(0, 524288000L).addQuicHint("launchwxacode.wxqcloud.qq.com.cn", h1.CTRL_INDEX, h1.CTRL_INDEX);
        if (zT) {
            builder.setStoragePath(strI);
        } else {
            m2.s("MicroMsg.CronetGlobalEngine", "make cache dir failed. disable cronet storage path", null);
        }
        CronetEngine cronetEngineBuild = builder.build();
        this.f433496a = cronetEngineBuild;
        ((pn.a) ((k) n0.c(k.class))).getClass();
        Executor executorA = o.f328977a.a("MicroMsg.CronetGlobalEngine", null);
        this.f433497b = executorA;
        if (v9.f182561c) {
            cronetEngineBuild.addRequestFinishedListener(new a(this, executorA));
        }
    }
}
