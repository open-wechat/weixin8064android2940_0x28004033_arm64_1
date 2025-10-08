package yo2;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.animation.LinearInterpolator;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class b extends Drawable {

    /* renamed from: a, reason: collision with root package name */
    public final Context f438166a;

    /* renamed from: b, reason: collision with root package name */
    public final Drawable f438167b;

    /* renamed from: c, reason: collision with root package name */
    public final int f438168c;

    /* renamed from: d, reason: collision with root package name */
    public final int f438169d;

    /* renamed from: e, reason: collision with root package name */
    public final Paint f438170e;

    /* renamed from: f, reason: collision with root package name */
    public final int f438171f;

    /* renamed from: g, reason: collision with root package name */
    public final int f438172g;

    /* renamed from: h, reason: collision with root package name */
    public final int f438173h;

    /* renamed from: i, reason: collision with root package name */
    public final int f438174i;

    /* renamed from: j, reason: collision with root package name */
    public final int f438175j;

    /* renamed from: k, reason: collision with root package name */
    public final int f438176k;

    /* renamed from: l, reason: collision with root package name */
    public final int f438177l;

    /* renamed from: m, reason: collision with root package name */
    public float f438178m;

    /* renamed from: n, reason: collision with root package name */
    public float f438179n;

    /* renamed from: o, reason: collision with root package name */
    public float f438180o;

    /* renamed from: p, reason: collision with root package name */
    public float f438181p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f438182q;

    /* renamed from: r, reason: collision with root package name */
    public int f438183r;

    /* renamed from: s, reason: collision with root package name */
    public int f438184s;

    /* renamed from: t, reason: collision with root package name */
    public final ValueAnimator f438185t;

    /* renamed from: u, reason: collision with root package name */
    public final RectF f438186u;

    public b(Context context) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(context, "context");
        this.f438170e = new Paint(1);
        LinearInterpolator linearInterpolator = new LinearInterpolator();
        this.f438178m = -90.0f;
        this.f438181p = 5.0f;
        this.f438184s = 2;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 100.0f);
        this.f438185t = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setInterpolator(linearInterpolator);
        valueAnimatorOfFloat.addUpdateListener(new a(this));
        this.f438186u = new RectF();
        this.f438166a = context;
        this.f438168c = is4.a.d(context, R.color.aaq);
        this.f438169d = is4.a.d(context, R.color.a09);
        this.f438167b = context.getResources().getDrawable(js4.d.b() ? R.raw.voiceinput_icon_button_care : R.raw.voiceinput_icon_button);
        is4.a.f(context, R.dimen.ann);
        is4.a.f(context, R.dimen.anm);
        is4.a.f(context, R.dimen.ang);
        this.f438177l = is4.a.f(context, R.dimen.anl);
        this.f438172g = is4.a.d(context, R.color.aia);
        is4.a.f(context, R.dimen.ani);
        this.f438175j = is4.a.f(context, R.dimen.anh);
        this.f438176k = is4.a.d(context, R.color.aib);
        this.f438183r = is4.a.f(context, R.dimen.ank);
        this.f438173h = is4.a.f(context, R.dimen.ank);
        this.f438174i = is4.a.f(context, R.dimen.anj);
        this.f438171f = is4.a.f(context, R.dimen.ano);
    }

    public final boolean a(Canvas canvas) {
        return canvas == null || canvas.getWidth() == 0 || canvas.getHeight() == 0;
    }

    public final void b() {
        this.f438184s = 2;
        this.f438185t.cancel();
        this.f438178m = -90.0f;
        this.f438179n = 0.0f;
        this.f438180o = 0.0f;
        this.f438181p = 5.0f;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        kotlin.jvm.internal.o.g(canvas, "canvas");
        int i16 = this.f438184s;
        Paint paint = this.f438170e;
        if ((i16 == 6 || i16 == 7) && !a(canvas)) {
            int width = canvas.getWidth() >> 1;
            int height = canvas.getHeight() >> 1;
            paint.setShader(null);
            paint.setStyle(Paint.Style.FILL);
            paint.setColor(this.f438172g);
            int i17 = this.f438184s;
            int i18 = this.f438173h;
            if (i17 == 7) {
                if (this.f438182q) {
                    this.f438183r -= 4;
                } else {
                    this.f438183r += 4;
                }
                int iMin = (int) Math.min(Math.max(i18, this.f438183r), this.f438174i);
                this.f438183r = iMin;
                canvas.drawCircle(width, height, iMin, paint);
            } else {
                canvas.drawCircle(width, height, i18, paint);
            }
        }
        int i19 = this.f438177l;
        int i26 = this.f438168c;
        Drawable drawable = this.f438167b;
        if (drawable != null && !a(canvas)) {
            if (this.f438184s == 5) {
                drawable.setColorFilter(this.f438169d, PorterDuff.Mode.SRC_ATOP);
            } else {
                drawable.setColorFilter(i26, PorterDuff.Mode.SRC_ATOP);
            }
            int width2 = canvas.getWidth() / 2;
            int height2 = canvas.getHeight() / 2;
            drawable.setBounds(width2 - i19, height2 - i19, width2 + i19, height2 + i19);
            drawable.draw(canvas);
        }
        if (this.f438184s == 4) {
            paint.setColor(i26);
            paint.setStrokeWidth(this.f438171f);
            paint.setStyle(Paint.Style.STROKE);
            paint.clearShadowLayer();
            paint.setShader(null);
            RectF rectF = this.f438186u;
            int width3 = canvas.getWidth() / 2;
            int i27 = this.f438175j;
            rectF.left = width3 - i27;
            rectF.top = (canvas.getHeight() / 2) - i27;
            rectF.right = (canvas.getWidth() / 2) + i27;
            rectF.bottom = (canvas.getHeight() / 2) + i27;
            canvas.drawArc(rectF, this.f438178m, this.f438180o, false, paint);
            this.f438178m += this.f438179n;
            float f16 = this.f438180o;
            float f17 = this.f438181p;
            float f18 = f16 + f17;
            this.f438180o = f18;
            if (f18 >= 360.0f) {
                this.f438181p = -f17;
                this.f438179n = 5.0f;
            } else if (f18 <= 0.0f) {
                this.f438181p = -f17;
                this.f438179n = 0.0f;
                this.f438178m = -90.0f;
                this.f438180o = 0.0f;
            }
        }
        int i28 = this.f438184s;
        if ((i28 == 6 || i28 == 7) && !a(canvas)) {
            paint.setStyle(Paint.Style.FILL);
            paint.setColor(this.f438176k);
            canvas.drawCircle(canvas.getWidth() >> 1, canvas.getHeight() >> 1, i19, paint);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f438177l * 2;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        Context context = this.f438166a;
        if (context == null) {
            return 0;
        }
        return is4.a.B(context);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i16) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}
