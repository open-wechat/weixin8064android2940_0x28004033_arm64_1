package yq0;

import com.tencent.mm.mj_publisher.finder.shoot_composing.beautify.FaceEffectView;

/* loaded from: classes6.dex */
public final class v1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FaceEffectView f438647d;

    public v1(FaceEffectView faceEffectView) {
        this.f438647d = faceEffectView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FaceEffectView faceEffectView = this.f438647d;
        faceEffectView.setVisibility(8);
        faceEffectView.f65510h.invoke();
    }
}
