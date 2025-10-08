package yf3;

import com.tencent.mm.plugin.profile.ui.SayHiPictureUI;
import di5.a;

/* loaded from: classes.dex */
public final class dc extends kotlin.jvm.internal.q implements a {

    /* renamed from: d */
    public final /* synthetic */ SayHiPictureUI f435491d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dc(SayHiPictureUI sayHiPictureUI) {
        super(0);
        this.f435491d = sayHiPictureUI;
    }

    @Override // di5.a
    public Object invoke() {
        String stringExtra = this.f435491d.getIntent().getStringExtra("Contact_User");
        return stringExtra == null ? "" : stringExtra;
    }
}
