package yf5;

import android.widget.FrameLayout;
import com.tencent.xwebsdk.R;

/* loaded from: classes14.dex */
public class a0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a1 f436170d;

    public a0(a1 a1Var) {
        this.f436170d = a1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        a1 a1Var = this.f436170d;
        FrameLayout frameLayout = a1Var.f436197w;
        if (frameLayout != null) {
            frameLayout.setVisibility(0);
        }
        a1Var.C.setTextColor(a1Var.p().getColorStateList(R.color.xweb_white_text_color_selector));
        a1Var.D.setTextColor(a1Var.p().getColorStateList(R.color.xweb_white_text_color_selector));
        a1Var.E.setTextColor(a1Var.p().getColorStateList(R.color.xweb_white_text_color_selector));
        a1Var.F.setTextColor(a1Var.p().getColorStateList(R.color.xweb_white_text_color_selector));
        a1Var.G.setTextColor(a1Var.p().getColorStateList(R.color.xweb_white_text_color_selector));
        a1Var.H.setTextColor(a1Var.p().getColorStateList(R.color.xweb_white_text_color_selector));
        double d16 = a1Var.S;
        if (d16 == 0.5d) {
            a1Var.C.setTextColor(a1Var.p().getColorStateList(R.color.xweb_green_text_color_selector));
            return;
        }
        if (d16 == 0.75d) {
            a1Var.D.setTextColor(a1Var.p().getColorStateList(R.color.xweb_green_text_color_selector));
            return;
        }
        if (d16 == 1.0d) {
            a1Var.E.setTextColor(a1Var.p().getColorStateList(R.color.xweb_green_text_color_selector));
            return;
        }
        if (d16 == 1.5d) {
            a1Var.F.setTextColor(a1Var.p().getColorStateList(R.color.xweb_green_text_color_selector));
        } else if (d16 == 2.0d) {
            a1Var.G.setTextColor(a1Var.p().getColorStateList(R.color.xweb_green_text_color_selector));
        } else if (d16 == 3.0d) {
            a1Var.H.setTextColor(a1Var.p().getColorStateList(R.color.xweb_green_text_color_selector));
        }
    }
}
