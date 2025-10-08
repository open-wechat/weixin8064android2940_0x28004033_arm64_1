package yf3;

import com.tencent.mm.plugin.profile.ui.RecommendDeleteContactUI;
import di5.a;

/* loaded from: classes3.dex */
public final class bb extends kotlin.jvm.internal.q implements a {

    /* renamed from: d */
    public final /* synthetic */ RecommendDeleteContactUI f435427d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bb(RecommendDeleteContactUI recommendDeleteContactUI) {
        super(0);
        this.f435427d = recommendDeleteContactUI;
    }

    @Override // di5.a
    public Object invoke() {
        String stringExtra = this.f435427d.getIntent().getStringExtra("INTENT_KEY_LAST_CGI_CONTEXT");
        return stringExtra == null ? "" : stringExtra;
    }
}
