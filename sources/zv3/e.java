package zv3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import mx3.e0;
import rd5.t0;

/* loaded from: classes4.dex */
public class e implements e0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f447651a;

    public e(f fVar) {
        this.f447651a = fVar;
    }

    @Override // mx3.e0
    public void b(String str) {
        SnsMethodCalculate.markStartTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.ad.widget.touchparticle.ParticleAnimConfig$2");
        f fVar = this.f447651a;
        SnsMethodCalculate.markStartTimeMs("access$102", "com.tencent.mm.plugin.sns.ad.widget.touchparticle.ParticleAnimConfig");
        fVar.f447668q = false;
        SnsMethodCalculate.markEndTimeMs("access$102", "com.tencent.mm.plugin.sns.ad.widget.touchparticle.ParticleAnimConfig");
        m2.j("ParticleAnimConfig", "onDownloaded, url=" + this.f447651a.imgUrl, null);
        ((t0) t0.f344539d).g(new d(this, str));
        SnsMethodCalculate.markEndTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.ad.widget.touchparticle.ParticleAnimConfig$2");
    }

    @Override // mx3.e0
    public void c() {
        SnsMethodCalculate.markStartTimeMs("onStartDownload", "com.tencent.mm.plugin.sns.ad.widget.touchparticle.ParticleAnimConfig$2");
        SnsMethodCalculate.markEndTimeMs("onStartDownload", "com.tencent.mm.plugin.sns.ad.widget.touchparticle.ParticleAnimConfig$2");
    }

    @Override // mx3.e0
    public void d() {
        SnsMethodCalculate.markStartTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.ad.widget.touchparticle.ParticleAnimConfig$2");
        SnsMethodCalculate.markStartTimeMs("access$102", "com.tencent.mm.plugin.sns.ad.widget.touchparticle.ParticleAnimConfig");
        f fVar = this.f447651a;
        fVar.f447668q = false;
        SnsMethodCalculate.markEndTimeMs("access$102", "com.tencent.mm.plugin.sns.ad.widget.touchparticle.ParticleAnimConfig");
        m2.s("ParticleAnimConfig", "onDownloadError, url=" + fVar.imgUrl, null);
        SnsMethodCalculate.markEndTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.ad.widget.touchparticle.ParticleAnimConfig$2");
    }
}
