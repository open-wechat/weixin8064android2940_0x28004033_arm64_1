package yf3;

import com.tencent.mm.R;
import com.tencent.mm.plugin.profile.ui.RecommendDeleteContactUI;
import com.tencent.mm.ui.widget.button.WeButton;
import di5.a;

/* loaded from: classes3.dex */
public final class sa extends kotlin.jvm.internal.q implements a {

    /* renamed from: d */
    public final /* synthetic */ RecommendDeleteContactUI f435938d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sa(RecommendDeleteContactUI recommendDeleteContactUI) {
        super(0);
        this.f435938d = recommendDeleteContactUI;
    }

    @Override // di5.a
    public Object invoke() {
        return (WeButton) this.f435938d.findViewById(R.id.b0c);
    }
}
