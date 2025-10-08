package yq0;

import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.shoot_composing.beautify.BeautyView;
import com.tencent.mm.mj_publisher.finder.shoot_composing.beautify.SeekBarWithValueView;

/* loaded from: classes6.dex */
public final class f1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ BeautyView f438506d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1(BeautyView beautyView) {
        super(0);
        this.f438506d = beautyView;
    }

    @Override // di5.a
    public Object invoke() {
        return (SeekBarWithValueView) this.f438506d.findViewById(R.id.rdk);
    }
}
