package yf3;

import com.tencent.mm.plugin.profile.ui.RecommendDeleteContactUI;
import di5.a;

/* loaded from: classes3.dex */
public final class ib extends kotlin.jvm.internal.q implements a {

    /* renamed from: d */
    public final /* synthetic */ RecommendDeleteContactUI f435644d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ib(RecommendDeleteContactUI recommendDeleteContactUI) {
        super(0);
        this.f435644d = recommendDeleteContactUI;
    }

    @Override // di5.a
    public Object invoke() {
        String stringExtra = this.f435644d.getIntent().getStringExtra("INTENT_KEY_REPORT_SESSION_ID");
        return stringExtra == null ? "" : stringExtra;
    }
}
