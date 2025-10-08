package yf5;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.tencent.xwebsdk.R;

/* loaded from: classes14.dex */
public class d {

    /* renamed from: a */
    public c f436223a;

    /* renamed from: b */
    public final ImageView f436224b;

    /* renamed from: c */
    public final ImageView f436225c;

    /* renamed from: d */
    public final ImageView f436226d;

    /* renamed from: e */
    public final ImageView f436227e;

    /* renamed from: f */
    public boolean f436228f;

    /* renamed from: g */
    public float f436229g;

    /* renamed from: h */
    public float f436230h;

    /* renamed from: i */
    public float f436231i;

    public d(View view) {
        this.f436224b = (ImageView) view.findViewById(R.id.player_progress_bar_front);
        this.f436226d = (ImageView) view.findViewById(R.id.player_progress_bar_middle);
        this.f436225c = (ImageView) view.findViewById(R.id.player_progress_bar_background);
        ImageView imageView = (ImageView) view.findViewById(R.id.player_progress_point);
        this.f436227e = imageView;
        imageView.setOnTouchListener(new b(this));
    }

    public void a(float f16, boolean z16) {
        ImageView imageView;
        if ((!this.f436228f || z16) && (imageView = this.f436227e) != null) {
            ImageView imageView2 = this.f436225c;
            if (imageView2.getWidth() == 0) {
                return;
            }
            if (f16 < 0.0f) {
                f16 = 0.0f;
            } else if (f16 > 100.0f) {
                f16 = 100.0f;
            }
            this.f436231i = f16;
            ImageView imageView3 = this.f436224b;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) imageView3.getLayoutParams();
            float f17 = f16 / 100.0f;
            layoutParams.width = (int) (imageView2.getWidth() * f17);
            imageView3.setLayoutParams(layoutParams);
            imageView3.requestLayout();
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) imageView.getLayoutParams();
            layoutParams2.leftMargin = f16 <= 0.0f ? 0 : f16 >= 100.0f ? imageView2.getWidth() - (((imageView.getWidth() - imageView.getPaddingLeft()) - imageView.getPaddingRight()) / 2) : (int) (f17 * (r0 - (((imageView.getWidth() - imageView.getPaddingLeft()) - imageView.getPaddingRight()) / 2)));
            imageView.setLayoutParams(layoutParams2);
            imageView.requestLayout();
        }
    }
}
