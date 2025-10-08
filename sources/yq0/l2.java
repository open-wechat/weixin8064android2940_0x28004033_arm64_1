package yq0;

import android.widget.SeekBar;
import com.tencent.mm.mj_publisher.finder.shoot_composing.beautify.FilterView;

/* loaded from: classes6.dex */
public final class l2 extends p3 {

    /* renamed from: d */
    public final /* synthetic */ FilterView f438559d;

    public l2(FilterView filterView) {
        this.f438559d = filterView;
    }

    @Override // yq0.p3, android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int i16, boolean z16) {
        FilterView filterView;
        i2 i2Var;
        if (!z16 || (i2Var = (filterView = this.f438559d).f65516g) == null) {
            return;
        }
        i2Var.f438537e = i16 / 100.0f;
        kotlinx.coroutines.h2 h2Var = kotlinx.coroutines.h2.f293122d;
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        kotlinx.coroutines.l.d(h2Var, kotlinx.coroutines.internal.b0.f293133a, null, new k2(filterView, i2Var, null), 2, null);
    }
}
