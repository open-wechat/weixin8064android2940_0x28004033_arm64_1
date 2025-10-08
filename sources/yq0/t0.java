package yq0;

import android.widget.SeekBar;
import com.tencent.mm.mj_publisher.finder.shoot_composing.beautify.BeautyView;

/* loaded from: classes6.dex */
public final class t0 extends p3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BeautyView f438629d;

    public t0(BeautyView beautyView) {
        this.f438629d = beautyView;
    }

    @Override // yq0.p3, android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int i16, boolean z16) {
        if (z16) {
            BeautyView beautyView = this.f438629d;
            beautyView.f65504v = true;
            v vVar = beautyView.f65497o;
            if (vVar != null) {
                vVar.f438645e = i16 / 100.0f;
                androidx.recyclerview.widget.c2 adapter = beautyView.getRecyclerView().getAdapter();
                if (adapter != null) {
                    adapter.notifyItemChanged(beautyView.f65498p);
                }
            }
            androidx.recyclerview.widget.c2 adapter2 = beautyView.getRecyclerView().getAdapter();
            if (adapter2 != null) {
                BeautyView.c(beautyView, ((u) adapter2).w());
            }
            beautyView.f(k1.f438549d);
        }
    }
}
