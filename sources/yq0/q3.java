package yq0;

import android.widget.SeekBar;
import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.shoot_composing.beautify.SeekBarWithValueView;

/* loaded from: classes3.dex */
public final class q3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ SeekBarWithValueView f438607d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q3(SeekBarWithValueView seekBarWithValueView) {
        super(0);
        this.f438607d = seekBarWithValueView;
    }

    @Override // di5.a
    public Object invoke() {
        return (SeekBar) this.f438607d.findViewById(R.id.pu0);
    }
}
