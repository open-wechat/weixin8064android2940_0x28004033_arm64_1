package zd0;

import android.content.Context;
import android.os.Build;
import bv4.n0;
import bv4.w;
import com.tencent.matrix.lifecycle.owners.ProcessExplicitBackgroundOwner;
import com.tencent.mm.app.z;
import com.tencent.mm.plugin.zero.n1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import iw1.d0;
import iw1.e0;
import rd5.t0;
import tq4.lf;

@cv4.b(dependencies = {n1.class})
/* loaded from: classes6.dex */
public class f extends w implements com.tencent.mm.matrix.dice.a {

    /* renamed from: d, reason: collision with root package name */
    public final String f443549d = "GPU_MEMORY_OPENGL_HOOK";

    @Override // com.tencent.mm.matrix.dice.a
    public long c2() {
        return 0L;
    }

    @Override // com.tencent.mm.matrix.dice.a
    public void d9(double d16) {
        boolean zNa = ((oy1.e) ((e0) n0.c(e0.class))).Na(d0.clicfg_gpu_process_open, true);
        m2.j("MicroMsg.GpuResService", "openGpuProcess = " + zNa, null);
        if (zNa) {
            m2.e("MicroMsg.GpuResService", "sample success & do action", null);
            ((t0) t0.f344539d).g(new e(this));
        }
    }

    @Override // com.tencent.mm.matrix.dice.a
    public String key() {
        return this.f443549d;
    }

    @Override // bv4.w
    public void onCreate(Context context) {
        int i16 = Build.VERSION.SDK_INT;
        if (i16 == 29 || i16 == 30) {
            int iO = x8.O(qy1.d.g().j("clicfg_background_graphic_release_v2", "1", false, true), 0);
            m2.e("MicroMsg.GpuResService", "[OpenglLeakPlugin: graphic_release open = %d]", Integer.valueOf(iO));
            if (iO > 0) {
                if (!bx2.b.f18615g) {
                    bx2.b.f18615g = true;
                    ProcessExplicitBackgroundOwner.INSTANCE.observeForever(bx2.b.f18614f);
                }
                m2.e("MicroMsg.GpuResService", "[OpenglLeakPlugin: GraphicCacheRelease start success, processName = %s]", z.f51272c);
            }
        }
    }

    @Override // com.tencent.mm.matrix.dice.a
    public double v2() {
        long jBa;
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        if (lf.f366630k) {
            jBa = 1;
        } else {
            jBa = ((oy1.e) ((e0) n0.c(e0.class))).Ba(d0.clicfg_gpu_opengl_hook_open_sample, 100000000L);
        }
        if (jBa > 0) {
            return 1.0d / jBa;
        }
        m2.e("MicroMsg.GpuResService", "denominator <= -0L, does not need to rate()", null);
        return -1.0d;
    }
}
