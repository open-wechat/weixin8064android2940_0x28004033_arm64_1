package yf3;

import com.tencent.mm.plugin.profile.ui.SayHiPictureHalfScreenDialogFragment;
import di5.a;

/* loaded from: classes3.dex */
public final class rb extends kotlin.jvm.internal.q implements a {

    /* renamed from: d */
    public final /* synthetic */ SayHiPictureHalfScreenDialogFragment f435901d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rb(SayHiPictureHalfScreenDialogFragment sayHiPictureHalfScreenDialogFragment) {
        super(0);
        this.f435901d = sayHiPictureHalfScreenDialogFragment;
    }

    @Override // di5.a
    public Object invoke() {
        int i16 = SayHiPictureHalfScreenDialogFragment.f145041w;
        return Integer.valueOf((int) (this.f435901d.Y() * 0.75d));
    }
}
