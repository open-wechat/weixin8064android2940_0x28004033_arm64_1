package yq0;

import com.tencent.mm.mj_publisher.finder.shoot_composing.beautify.BeautyView;

/* loaded from: classes6.dex */
public final class s0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ BeautyView f438623d;

    public s0(BeautyView beautyView) {
        this.f438623d = beautyView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BeautyView beautyView = this.f438623d;
        beautyView.setVisibility(8);
        beautyView.f65501s.invoke();
    }
}
