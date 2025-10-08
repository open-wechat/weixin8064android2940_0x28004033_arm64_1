package yq0;

import com.tencent.mm.mj_publisher.finder.shoot_composing.beautify.MakeupView;

/* loaded from: classes6.dex */
public final class f3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MakeupView f438508d;

    public f3(MakeupView makeupView) {
        this.f438508d = makeupView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MakeupView makeupView = this.f438508d;
        makeupView.setVisibility(8);
        makeupView.f65526h.invoke();
    }
}
