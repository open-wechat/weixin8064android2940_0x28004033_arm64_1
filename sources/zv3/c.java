package zv3;

import android.graphics.Bitmap;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x;

/* loaded from: classes4.dex */
public class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f447647d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f f447648e;

    public c(f fVar, String str) {
        this.f447648e = fVar;
        this.f447647d = str;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.widget.touchparticle.ParticleAnimConfig$1");
        Bitmap bitmapF = x.F(this.f447647d, null);
        SnsMethodCalculate.markStartTimeMs("access$002", "com.tencent.mm.plugin.sns.ad.widget.touchparticle.ParticleAnimConfig");
        this.f447648e.f447667p = bitmapF;
        SnsMethodCalculate.markEndTimeMs("access$002", "com.tencent.mm.plugin.sns.ad.widget.touchparticle.ParticleAnimConfig");
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.widget.touchparticle.ParticleAnimConfig$1");
    }
}
