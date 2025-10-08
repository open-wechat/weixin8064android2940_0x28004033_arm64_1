package yf3;

import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.profile.ui.RecommendDeleteContactUI;
import di5.a;

/* loaded from: classes3.dex */
public final class wa extends kotlin.jvm.internal.q implements a {

    /* renamed from: d */
    public final /* synthetic */ RecommendDeleteContactUI f436052d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wa(RecommendDeleteContactUI recommendDeleteContactUI) {
        super(0);
        this.f436052d = recommendDeleteContactUI;
    }

    @Override // di5.a
    public Object invoke() {
        return (TextView) this.f436052d.findViewById(R.id.s9g);
    }
}
