package yj4;

import android.content.Context;
import android.os.Vibrator;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.ScaleAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.tencent.mm.R;

/* loaded from: classes9.dex */
public final class b extends FrameLayout {

    /* renamed from: d, reason: collision with root package name */
    public ImageView f437394d;

    /* renamed from: e, reason: collision with root package name */
    public View f437395e;

    /* renamed from: f, reason: collision with root package name */
    public final Vibrator f437396f;

    public b(Context context) {
        super(context);
        this.f437396f = (Vibrator) context.getSystemService("vibrator");
        LayoutInflater.from(context).inflate(R.layout.d9s, this);
        ImageView imageView = (ImageView) findViewById(R.id.agc);
        this.f437394d = imageView;
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) imageView.getLayoutParams();
        int i16 = e.f437412f;
        layoutParams.height = i16;
        layoutParams.width = i16;
        this.f437394d.setLayoutParams(layoutParams);
        this.f437395e = findViewById(R.id.cgi);
    }

    public final void a(float f16, float f17) {
        ScaleAnimation scaleAnimation = new ScaleAnimation(f16, f17, f16, f17, 1, 1.0f, 1, 1.0f);
        scaleAnimation.setFillAfter(true);
        scaleAnimation.setDuration(50L);
        this.f437394d.startAnimation(scaleAnimation);
    }
}
