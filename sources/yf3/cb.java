package yf3;

import com.tencent.mm.plugin.profile.ui.RecommendDeleteContactUI;
import di5.a;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class cb extends kotlin.jvm.internal.q implements a {

    /* renamed from: d */
    public final /* synthetic */ RecommendDeleteContactUI f435455d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cb(RecommendDeleteContactUI recommendDeleteContactUI) {
        super(0);
        this.f435455d = recommendDeleteContactUI;
    }

    @Override // di5.a
    public Object invoke() {
        ArrayList<String> stringArrayListExtra = this.f435455d.getIntent().getStringArrayListExtra("INTENT_KEY_USERNAME_LIST");
        return stringArrayListExtra == null ? new ArrayList() : stringArrayListExtra;
    }
}
