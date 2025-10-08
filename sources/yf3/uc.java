package yf3;

import android.widget.Button;

/* loaded from: classes.dex */
public final class uc extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ud f435993d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uc(ud udVar) {
        super(1);
        this.f435993d = udVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ud udVar = this.f435993d;
            udVar.f436004q = null;
            Button button = (Button) ((oh5.n) udVar.f435998h).getValue();
            if (button != null && wk5.n0.K(udVar.F3().getText())) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SayHiPictureUIC", "sendSayHiBtn disable", null);
                button.setEnabled(false);
            }
        }
        return oh5.f0.f319900a;
    }
}
