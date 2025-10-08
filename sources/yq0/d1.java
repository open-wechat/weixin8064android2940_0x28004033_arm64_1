package yq0;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.shoot_composing.beautify.BeautyView;

/* loaded from: classes6.dex */
public final class d1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ BeautyView f438492d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(BeautyView beautyView) {
        super(0);
        this.f438492d = beautyView;
    }

    @Override // di5.a
    public Object invoke() {
        return (RecyclerView) this.f438492d.findViewById(R.id.pu3);
    }
}
