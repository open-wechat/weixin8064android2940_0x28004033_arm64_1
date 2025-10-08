package yf3;

import com.tencent.mm.R;
import com.tencent.mm.plugin.profile.ui.SayHiPictureUI;
import com.tencent.mm.ui.base.MMLimitedClearEditTextWithPhoto;
import di5.a;

/* loaded from: classes.dex */
public final class ac extends kotlin.jvm.internal.q implements a {

    /* renamed from: d */
    public final /* synthetic */ SayHiPictureUI f435377d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ac(SayHiPictureUI sayHiPictureUI) {
        super(0);
        this.f435377d = sayHiPictureUI;
    }

    @Override // di5.a
    public Object invoke() {
        return (MMLimitedClearEditTextWithPhoto) this.f435377d.findViewById(R.id.m9y);
    }
}
