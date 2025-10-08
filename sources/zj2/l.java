package zj2;

import android.widget.ImageView;
import android.widget.SeekBar;

/* loaded from: classes9.dex */
public final class l implements SeekBar.OnSeekBarChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f445246d;

    public l(o oVar) {
        this.f445246d = oVar;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int i16, boolean z16) {
        kotlin.jvm.internal.o.g(seekBar, "seekBar");
        o oVar = this.f445246d;
        o.P3(oVar, seekBar);
        oVar.T3(o.N3(oVar, seekBar), o.O3(oVar, seekBar));
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
        kotlin.jvm.internal.o.g(seekBar, "seekBar");
        o oVar = this.f445246d;
        float fN3 = o.N3(oVar, seekBar);
        float fO3 = o.O3(oVar, seekBar);
        oVar.S3(false);
        oVar.T3(fN3, fO3);
        o.P3(oVar, seekBar);
        oVar.T3(o.N3(oVar, seekBar), o.O3(oVar, seekBar));
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) {
        kotlin.jvm.internal.o.g(seekBar, "seekBar");
        o oVar = this.f445246d;
        ImageView imageView = oVar.f445252o;
        if (imageView != null) {
            imageView.setImageDrawable(null);
        }
        oVar.Q3();
    }
}
