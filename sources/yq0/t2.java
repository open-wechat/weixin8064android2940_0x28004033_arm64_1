package yq0;

import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.shoot_composing.beautify.FilterView;
import com.tencent.mm.mj_publisher.finder.shoot_composing.beautify.SeekBarWithValueView;

/* loaded from: classes6.dex */
public final class t2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FilterView f438631d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t2(FilterView filterView) {
        super(0);
        this.f438631d = filterView;
    }

    @Override // di5.a
    public Object invoke() {
        return (SeekBarWithValueView) this.f438631d.findViewById(R.id.rks);
    }
}
