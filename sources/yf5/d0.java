package yf5;

import android.widget.ImageView;
import com.tencent.xwebsdk.R;

/* loaded from: classes6.dex */
public class d0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f436232d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a1 f436233e;

    public d0(a1 a1Var, boolean z16) {
        this.f436233e = a1Var;
        this.f436232d = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        a1 a1Var = this.f436233e;
        ImageView imageView = a1Var.A;
        if (imageView != null) {
            if (this.f436232d) {
                imageView.setImageResource(R.drawable.xweb_video_play_btn_play);
                a1Var.A.setContentDescription(a1Var.p().getString(R.string.xweb_video_fullscreen_play));
            } else {
                imageView.setImageResource(R.drawable.xweb_video_play_btn_pause);
                a1Var.A.setContentDescription(a1Var.p().getString(R.string.xweb_video_fullscreen_pause));
            }
        }
    }
}
