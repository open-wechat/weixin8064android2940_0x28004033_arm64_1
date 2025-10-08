package yf3;

import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.profile.ui.RecommendDeleteContactUI;
import di5.a;

/* loaded from: classes3.dex */
public final class ua extends kotlin.jvm.internal.q implements a {

    /* renamed from: d */
    public final /* synthetic */ RecommendDeleteContactUI f435990d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ua(RecommendDeleteContactUI recommendDeleteContactUI) {
        super(0);
        this.f435990d = recommendDeleteContactUI;
    }

    @Override // di5.a
    public Object invoke() {
        return (ViewGroup) this.f435990d.findViewById(R.id.rgw);
    }
}
