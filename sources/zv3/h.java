package zv3;

import android.animation.Animator;
import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class h extends cv3.f {

    /* renamed from: e */
    public final /* synthetic */ View f447677e;

    /* renamed from: f */
    public final /* synthetic */ i f447678f;

    public h(i iVar, View view) {
        this.f447678f = iVar;
        this.f447677e = view;
    }

    @Override // cv3.f, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.widget.touchparticle.ParticleGenerator$1");
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.widget.touchparticle.ParticleGenerator");
        i iVar = this.f447678f;
        LinkedList linkedList = iVar.f447680b;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.widget.touchparticle.ParticleGenerator");
        View view = this.f447677e;
        linkedList.remove(view);
        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.widget.touchparticle.ParticleGenerator");
        LinkedList linkedList2 = iVar.f447681c;
        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.widget.touchparticle.ParticleGenerator");
        linkedList2.offerFirst(view);
        SnsMethodCalculate.markEndTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.widget.touchparticle.ParticleGenerator$1");
    }
}
