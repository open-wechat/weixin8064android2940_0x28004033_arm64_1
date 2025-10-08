package yf3;

import com.tencent.mm.repairer.config.profile.RepairerConfigSayHiPictureEnable;
import di5.a;

/* loaded from: classes.dex */
public final class ad extends kotlin.jvm.internal.q implements a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ud f435378d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ad(ud udVar) {
        super(0);
        this.f435378d = udVar;
    }

    @Override // di5.a
    public Object invoke() {
        boolean z16 = false;
        if ((qy1.d.g().c(new RepairerConfigSayHiPictureEnable()) == 1) && !((Boolean) ((oh5.n) this.f435378d.f435995e).getValue()).booleanValue()) {
            z16 = true;
        }
        return Boolean.valueOf(z16);
    }
}
