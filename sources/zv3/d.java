package zv3;

import android.graphics.Bitmap;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x;

/* loaded from: classes4.dex */
public class d implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f447649d;

    /* renamed from: e */
    public final /* synthetic */ e f447650e;

    public d(e eVar, String str) {
        this.f447650e = eVar;
        this.f447649d = str;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.widget.touchparticle.ParticleAnimConfig$2$1");
        f fVar = this.f447650e.f447651a;
        Bitmap bitmapF = x.F(this.f447649d, null);
        SnsMethodCalculate.markStartTimeMs("access$002", "com.tencent.mm.plugin.sns.ad.widget.touchparticle.ParticleAnimConfig");
        fVar.f447667p = bitmapF;
        SnsMethodCalculate.markEndTimeMs("access$002", "com.tencent.mm.plugin.sns.ad.widget.touchparticle.ParticleAnimConfig");
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.widget.touchparticle.ParticleAnimConfig$2$1");
    }
}
