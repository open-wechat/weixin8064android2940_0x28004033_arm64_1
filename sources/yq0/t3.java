package yq0;

import android.widget.SeekBar;
import com.tencent.mm.mj_publisher.finder.shoot_composing.beautify.SeekBarWithValueView;

/* loaded from: classes3.dex */
public final class t3 implements SeekBar.OnSeekBarChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SeekBarWithValueView f438632d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p3 f438633e;

    public t3(SeekBarWithValueView seekBarWithValueView, p3 p3Var) {
        this.f438632d = seekBarWithValueView;
        this.f438633e = p3Var;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int i16, boolean z16) {
        this.f438632d.setValueChangeWithProgress(i16);
        this.f438633e.onProgressChanged(seekBar, i16, z16);
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
        this.f438633e.getClass();
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) {
        this.f438633e.getClass();
    }
}
