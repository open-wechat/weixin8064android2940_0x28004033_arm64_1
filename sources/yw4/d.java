package yw4;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes12.dex */
public class d implements f {

    /* renamed from: d */
    public e f440143d;

    /* renamed from: e */
    public Canvas f440144e;

    /* renamed from: f */
    public Bitmap f440145f;

    /* renamed from: g */
    public final View f440146g;

    /* renamed from: h */
    public final ViewGroup f440147h;

    /* renamed from: l */
    public boolean f440151l;

    /* renamed from: o */
    public Drawable f440154o;

    /* renamed from: q */
    public boolean f440156q;

    /* renamed from: r */
    public final Paint f440157r;

    /* renamed from: s */
    public int f440158s;

    /* renamed from: a */
    public float f440140a = 16.0f;

    /* renamed from: b */
    public float f440141b = 1.0f;

    /* renamed from: c */
    public float f440142c = 1.0f;

    /* renamed from: i */
    public final Rect f440148i = new Rect();

    /* renamed from: j */
    public final int[] f440149j = new int[2];

    /* renamed from: k */
    public final ViewTreeObserver.OnPreDrawListener f440150k = new a(this);

    /* renamed from: m */
    public boolean f440152m = true;

    /* renamed from: n */
    public final Runnable f440153n = new b(this);

    /* renamed from: p */
    public boolean f440155p = true;

    public d(View view, ViewGroup viewGroup) {
        boolean z16 = true;
        Paint paint = new Paint();
        this.f440157r = paint;
        this.f440147h = viewGroup;
        this.f440146g = view;
        this.f440143d = new i();
        paint.setFilterBitmap(true);
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        if (((int) Math.ceil(measuredHeight / 8.0f)) != 0 && ((int) Math.ceil(measuredWidth / 8.0f)) != 0) {
            z16 = false;
        }
        if (z16) {
            view.getViewTreeObserver().addOnGlobalLayoutListener(new c(this));
        } else {
            l(measuredWidth, measuredHeight);
        }
    }

    @Override // yw4.f
    public void a(Canvas canvas) {
        this.f440151l = true;
        if (this.f440152m) {
            Drawable drawable = this.f440154o;
            if (drawable == null) {
                this.f440145f.eraseColor(0);
            } else {
                drawable.draw(this.f440144e);
            }
            boolean z16 = this.f440156q;
            ViewGroup viewGroup = this.f440147h;
            if (z16) {
                viewGroup.draw(this.f440144e);
            } else {
                this.f440144e.save();
                m();
                viewGroup.draw(this.f440144e);
                this.f440144e.restore();
            }
            this.f440145f = this.f440143d.b(this.f440145f, this.f440140a);
            canvas.save();
            canvas.scale(this.f440141b * 8.0f, this.f440142c * 8.0f);
            canvas.drawBitmap(this.f440145f, 0.0f, 0.0f, this.f440157r);
            canvas.restore();
        }
    }

    @Override // yw4.f
    public void b(Canvas canvas) {
        this.f440146g.post(this.f440153n);
    }

    @Override // yw4.f
    public void c(boolean z16) {
        this.f440152m = z16;
        i(z16);
        this.f440146g.invalidate();
    }

    @Override // yw4.f
    public void d(boolean z16) {
        this.f440155p = z16;
    }

    @Override // yw4.f
    public void destroy() {
        i(false);
        this.f440143d.destroy();
        Bitmap bitmap = this.f440145f;
        if (bitmap != null) {
            bitmap.recycle();
        }
    }

    @Override // yw4.f
    public void e(int i16) {
        this.f440158s = i16;
    }

    @Override // yw4.f
    public void f() {
        View view = this.f440146g;
        l(view.getMeasuredWidth(), view.getMeasuredHeight());
    }

    @Override // yw4.f
    public void g(float f16) {
        this.f440140a = f16;
    }

    @Override // yw4.f
    public void h(e eVar) {
        this.f440143d = eVar;
    }

    @Override // yw4.f
    public void i(boolean z16) {
        View view = this.f440146g;
        ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        ViewTreeObserver.OnPreDrawListener onPreDrawListener = this.f440150k;
        viewTreeObserver.removeOnPreDrawListener(onPreDrawListener);
        if (z16) {
            view.getViewTreeObserver().addOnPreDrawListener(onPreDrawListener);
        }
    }

    @Override // yw4.f
    public void j(Drawable drawable) {
        this.f440154o = drawable;
    }

    @Override // yw4.f
    public void k(boolean z16) {
        this.f440156q = z16;
    }

    public void l(int i16, int i17) {
        double d16 = i17 / 8.0f;
        boolean z16 = ((int) Math.ceil(d16)) == 0 || ((int) Math.ceil((double) (((float) i16) / 8.0f))) == 0;
        View view = this.f440146g;
        if (z16) {
            this.f440152m = false;
            view.setWillNotDraw(true);
            i(false);
            return;
        }
        this.f440152m = true;
        view.setWillNotDraw(false);
        int iCeil = (int) Math.ceil(i16 / 8.0f);
        int iCeil2 = (int) Math.ceil(d16);
        int i18 = iCeil % 16;
        int i19 = i18 == 0 ? iCeil : (iCeil - i18) + 16;
        int i26 = iCeil2 % 16;
        int i27 = i26 == 0 ? iCeil2 : (iCeil2 - i26) + 16;
        this.f440142c = iCeil2 / i27;
        this.f440141b = iCeil / i19;
        Bitmap.Config configA = this.f440143d.a();
        ArrayList arrayList = new ArrayList();
        arrayList.add(configA);
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i27));
        arrayList.add(Integer.valueOf(i19));
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/ui/blur/BlockingBlurController", "allocateBitmap", "(II)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
        ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/ui/blur/BlockingBlurController", "allocateBitmap", "(II)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        this.f440145f = bitmapCreateBitmap;
        this.f440144e = new Canvas(this.f440145f);
        i(true);
        if (this.f440156q) {
            m();
        }
    }

    public final void m() {
        View view = this.f440146g;
        Rect rect = this.f440148i;
        view.getDrawingRect(rect);
        if (this.f440155p) {
            try {
                this.f440147h.offsetDescendantRectToMyCoords(view, rect);
            } catch (IllegalArgumentException unused) {
                this.f440155p = false;
            }
        } else {
            int[] iArr = this.f440149j;
            view.getLocationInWindow(iArr);
            rect.offset(iArr[0], iArr[1]);
        }
        rect.offset(0, this.f440158s);
        float f16 = this.f440141b * 8.0f;
        float f17 = this.f440142c * 8.0f;
        this.f440144e.translate(((-rect.left) / f16) - (view.getTranslationX() / f16), ((-rect.top) / f17) - (view.getTranslationY() / f17));
        this.f440144e.scale(1.0f / f16, 1.0f / f17);
    }
}
