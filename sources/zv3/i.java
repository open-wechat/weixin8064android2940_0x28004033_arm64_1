package zv3;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wxmm.v2helper;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.Random;

/* loaded from: classes4.dex */
public class i {
    public f B;
    public Point C;

    /* renamed from: a, reason: collision with root package name */
    public final Context f447679a;

    /* renamed from: e, reason: collision with root package name */
    public final FrameLayout f447683e;

    /* renamed from: f, reason: collision with root package name */
    public int f447684f;

    /* renamed from: g, reason: collision with root package name */
    public int f447685g;

    /* renamed from: i, reason: collision with root package name */
    public float f447687i;

    /* renamed from: j, reason: collision with root package name */
    public float f447688j;

    /* renamed from: m, reason: collision with root package name */
    public int f447691m;

    /* renamed from: n, reason: collision with root package name */
    public int f447692n;

    /* renamed from: o, reason: collision with root package name */
    public long f447693o;

    /* renamed from: p, reason: collision with root package name */
    public BitmapDrawable f447694p;

    /* renamed from: q, reason: collision with root package name */
    public float f447695q;

    /* renamed from: r, reason: collision with root package name */
    public float f447696r;

    /* renamed from: s, reason: collision with root package name */
    public float f447697s;

    /* renamed from: t, reason: collision with root package name */
    public long f447698t;

    /* renamed from: u, reason: collision with root package name */
    public long f447699u;

    /* renamed from: v, reason: collision with root package name */
    public long f447700v;

    /* renamed from: w, reason: collision with root package name */
    public float f447701w;

    /* renamed from: x, reason: collision with root package name */
    public float f447702x;

    /* renamed from: y, reason: collision with root package name */
    public Interpolator[] f447703y;

    /* renamed from: z, reason: collision with root package name */
    public long f447704z;

    /* renamed from: d, reason: collision with root package name */
    public final Random f447682d = new Random();

    /* renamed from: h, reason: collision with root package name */
    public long f447686h = 0;

    /* renamed from: k, reason: collision with root package name */
    public int f447689k = 0;

    /* renamed from: l, reason: collision with root package name */
    public int f447690l = v2helper.VOIP_ENC_HEIGHT_LV1;
    public float A = 0.8f;

    /* renamed from: b, reason: collision with root package name */
    public final LinkedList f447680b = new LinkedList();

    /* renamed from: c, reason: collision with root package name */
    public final LinkedList f447681c = new LinkedList();

    public i(Context context, FrameLayout frameLayout) {
        this.f447679a = context;
        this.f447683e = frameLayout;
    }

    public static float d(Context context, float f16) {
        SnsMethodCalculate.markStartTimeMs("dp2px", "com.tencent.mm.plugin.sns.ad.widget.touchparticle.ParticleGenerator");
        try {
            float f17 = (context.getResources().getDisplayMetrics().xdpi / 160.0f) * f16;
            SnsMethodCalculate.markEndTimeMs("dp2px", "com.tencent.mm.plugin.sns.ad.widget.touchparticle.ParticleGenerator");
            return f17;
        } catch (Throwable th6) {
            m2.e("ParticleGenerator", "dp2px, exp=" + th6.toString(), null);
            float f18 = f16 * 2.5f;
            SnsMethodCalculate.markEndTimeMs("dp2px", "com.tencent.mm.plugin.sns.ad.widget.touchparticle.ParticleGenerator");
            return f18;
        }
    }

    public void a(Point point) {
        int i16;
        int i17;
        int i18;
        SnsMethodCalculate.markStartTimeMs("addParticle", "com.tencent.mm.plugin.sns.ad.widget.touchparticle.ParticleGenerator");
        int i19 = point.x;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.f447694p == null && this.B != null && jCurrentTimeMillis - this.f447693o > 1000) {
            m2.j("ParticleGenerator", "try getBitmap", null);
            Bitmap bitmapA = this.B.a();
            if (bitmapA != null) {
                this.f447694p = new BitmapDrawable(this.f447679a.getResources(), bitmapA);
            }
            this.f447693o = jCurrentTimeMillis;
        }
        if (this.f447694p == null) {
            m2.s("ParticleGenerator", "addParticle, bmp==null", null);
            SnsMethodCalculate.markEndTimeMs("addParticle", "com.tencent.mm.plugin.sns.ad.widget.touchparticle.ParticleGenerator");
            return;
        }
        SnsMethodCalculate.markStartTimeMs("calcTimeDiff", "com.tencent.mm.plugin.sns.ad.widget.touchparticle.ParticleGenerator");
        int i26 = this.f447685g;
        if (e() <= 6) {
            i26 = 0;
        }
        if (e() >= ((int) (this.f447684f * 0.8f))) {
            i26 = (int) (this.f447685g * 1.5f);
        }
        SnsMethodCalculate.markEndTimeMs("calcTimeDiff", "com.tencent.mm.plugin.sns.ad.widget.touchparticle.ParticleGenerator");
        if (jCurrentTimeMillis - this.f447686h > i26) {
            this.f447686h = jCurrentTimeMillis;
            if (this.C == null) {
                this.C = new Point(point.x, point.y);
            }
            Point point2 = this.C;
            SnsMethodCalculate.markStartTimeMs("checkInsertPoint", "com.tencent.mm.plugin.sns.ad.widget.touchparticle.ParticleGenerator");
            if (this.f447691m <= 0 || this.f447692n <= 0) {
                m2.e("ParticleGenerator", "illegal size, w=" + this.f447691m + ", h=" + this.f447692n, null);
                SnsMethodCalculate.markEndTimeMs("checkInsertPoint", "com.tencent.mm.plugin.sns.ad.widget.touchparticle.ParticleGenerator");
            } else {
                SnsMethodCalculate.markStartTimeMs("calcPointDistance", "com.tencent.mm.plugin.sns.ad.widget.touchparticle.ParticleGenerator");
                int iSqrt = (int) Math.sqrt(Math.pow(point.x - point2.x, 2.0d) + Math.pow(point.y - point2.y, 2.0d));
                SnsMethodCalculate.markEndTimeMs("calcPointDistance", "com.tencent.mm.plugin.sns.ad.widget.touchparticle.ParticleGenerator");
                int i27 = point.x;
                int i28 = i27 - point2.x > 0 ? 1 : 0;
                c(i27, point.y, i28);
                if (e() < ((int) (this.f447684f * 0.8f)) && iSqrt >= (i16 = (int) (this.f447691m * this.f447697s))) {
                    float f16 = i16 * this.A;
                    int i29 = f16 > 0.0f ? ((int) (iSqrt / f16)) - 1 : 0;
                    m2.j("ParticleGenerator", "insert=" + i29, null);
                    if (i29 > 0) {
                        int i36 = i29 + 1;
                        int iAbs = Math.abs(point.x - point2.x) / i36;
                        int iAbs2 = Math.abs(point.y - point2.y) / i36;
                        for (int i37 = 0; i37 < i29; i37++) {
                            int i38 = point.x;
                            int i39 = point2.x;
                            if (i38 < i39) {
                                int i46 = i37 + 1;
                                i18 = i38 + (iAbs * i46);
                                int i47 = point.y;
                                int i48 = i46 * iAbs2;
                                i17 = i47 < point2.y ? i47 + i48 : i47 - i48;
                            } else {
                                int i49 = i37 + 1;
                                int i56 = i39 + (iAbs * i49);
                                int i57 = point2.y;
                                int i58 = i49 * iAbs2;
                                i17 = i57 < point.y ? i57 + i58 : i57 - i58;
                                i18 = i56;
                            }
                            c(i18, i17, i28);
                        }
                    }
                }
                SnsMethodCalculate.markEndTimeMs("checkInsertPoint", "com.tencent.mm.plugin.sns.ad.widget.touchparticle.ParticleGenerator");
            }
            this.C.set(point.x, point.y);
        }
        SnsMethodCalculate.markEndTimeMs("addParticle", "com.tencent.mm.plugin.sns.ad.widget.touchparticle.ParticleGenerator");
    }

    public View b() {
        SnsMethodCalculate.markStartTimeMs("createParticleView", "com.tencent.mm.plugin.sns.ad.widget.touchparticle.ParticleGenerator");
        View view = new View(this.f447679a);
        view.setBackground(this.f447694p);
        this.f447683e.addView(view, new FrameLayout.LayoutParams(this.f447691m, this.f447692n));
        SnsMethodCalculate.markEndTimeMs("createParticleView", "com.tencent.mm.plugin.sns.ad.widget.touchparticle.ParticleGenerator");
        return view;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x021d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c(int r25, int r26, int r27) {
        /*
            Method dump skipped, instructions count: 580
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: zv3.i.c(int, int, int):void");
    }

    public final int e() {
        SnsMethodCalculate.markStartTimeMs("getAnimCount", "com.tencent.mm.plugin.sns.ad.widget.touchparticle.ParticleGenerator");
        int size = this.f447680b.size();
        SnsMethodCalculate.markEndTimeMs("getAnimCount", "com.tencent.mm.plugin.sns.ad.widget.touchparticle.ParticleGenerator");
        return size;
    }

    public final int f() {
        SnsMethodCalculate.markStartTimeMs("getCacheCount", "com.tencent.mm.plugin.sns.ad.widget.touchparticle.ParticleGenerator");
        int size = this.f447681c.size();
        SnsMethodCalculate.markEndTimeMs("getCacheCount", "com.tencent.mm.plugin.sns.ad.widget.touchparticle.ParticleGenerator");
        return size;
    }

    public final Interpolator g(int i16) {
        SnsMethodCalculate.markStartTimeMs("getInterpolator", "com.tencent.mm.plugin.sns.ad.widget.touchparticle.ParticleGenerator");
        Interpolator[] interpolatorArr = this.f447703y;
        if (interpolatorArr == null || i16 < 0 || i16 >= interpolatorArr.length) {
            SnsMethodCalculate.markEndTimeMs("getInterpolator", "com.tencent.mm.plugin.sns.ad.widget.touchparticle.ParticleGenerator");
            return null;
        }
        Interpolator interpolator = interpolatorArr[i16];
        SnsMethodCalculate.markEndTimeMs("getInterpolator", "com.tencent.mm.plugin.sns.ad.widget.touchparticle.ParticleGenerator");
        return interpolator;
    }

    public void h() {
        SnsMethodCalculate.markStartTimeMs("reset", "com.tencent.mm.plugin.sns.ad.widget.touchparticle.ParticleGenerator");
        m2.j("ParticleGenerator", "reset", null);
        this.C = null;
        this.f447686h = 0L;
        SnsMethodCalculate.markEndTimeMs("reset", "com.tencent.mm.plugin.sns.ad.widget.touchparticle.ParticleGenerator");
    }

    public final void i(View view) {
        SnsMethodCalculate.markStartTimeMs("resetParticleView", "com.tencent.mm.plugin.sns.ad.widget.touchparticle.ParticleGenerator");
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/ad/widget/touchparticle/ParticleGenerator", "resetParticleView", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/plugin/sns/ad/widget/touchparticle/ParticleGenerator", "resetParticleView", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        SnsMethodCalculate.markEndTimeMs("resetParticleView", "com.tencent.mm.plugin.sns.ad.widget.touchparticle.ParticleGenerator");
    }

    public void j(f fVar) {
        SnsMethodCalculate.markStartTimeMs("setAnimConfig", "com.tencent.mm.plugin.sns.ad.widget.touchparticle.ParticleGenerator");
        this.B = fVar;
        this.f447694p = null;
        Bitmap bitmapA = fVar.a();
        Context context = this.f447679a;
        if (bitmapA != null) {
            m2.j("ParticleGenerator", "setAnimConfig, bmp!=null", null);
            this.f447694p = new BitmapDrawable(context.getResources(), bitmapA);
        } else {
            m2.j("ParticleGenerator", "setAnimConfig, bmp==null", null);
        }
        this.f447693o = System.currentTimeMillis();
        Interpolator[] interpolatorArr = new Interpolator[4];
        this.f447703y = interpolatorArr;
        interpolatorArr[0] = new LinearInterpolator();
        this.f447703y[1] = new AccelerateInterpolator();
        this.f447703y[2] = new DecelerateInterpolator();
        this.f447703y[3] = new AccelerateDecelerateInterpolator();
        SnsMethodCalculate.markStartTimeMs("initParam", "com.tencent.mm.plugin.sns.ad.widget.touchparticle.ParticleGenerator");
        this.f447687i = d(context, fVar.f447664m);
        this.f447688j = d(context, fVar.f447665n);
        this.f447691m = is4.a.b(context, fVar.f447653b);
        this.f447692n = is4.a.b(context, fVar.f447652a);
        this.f447684f = fVar.f447654c;
        int i16 = fVar.f447655d;
        if (i16 <= 0) {
            i16 = 30;
        }
        this.f447685g = 1000 / i16;
        this.f447701w = fVar.f447660i;
        this.f447702x = fVar.f447661j;
        long j16 = fVar.f447663l;
        this.f447699u = j16;
        if (j16 < 0) {
            m2.e("ParticleGenerator", "illegal fadeOutDelay:" + this.f447699u, null);
            this.f447699u = 300L;
        }
        long j17 = fVar.f447662k;
        this.f447700v = j17;
        if (j17 < 0) {
            m2.e("ParticleGenerator", "illegal fadeOutDuration:" + this.f447700v, null);
            this.f447700v = 300L;
        }
        this.f447695q = fVar.f447656e;
        this.f447696r = fVar.f447657f;
        this.f447697s = fVar.f447658g;
        long j18 = fVar.f447659h;
        this.f447698t = j18;
        if (j18 < 0) {
            m2.e("ParticleGenerator", "illegal scaleDuration:" + this.f447698t, null);
            this.f447698t = 300L;
        }
        float f16 = fVar.f447666o;
        this.A = f16;
        if (f16 <= 0.0f) {
            this.A = 0.8f;
        }
        this.f447704z = this.f447699u + this.f447700v + 50;
        SnsMethodCalculate.markEndTimeMs("initParam", "com.tencent.mm.plugin.sns.ad.widget.touchparticle.ParticleGenerator");
        SnsMethodCalculate.markEndTimeMs("setAnimConfig", "com.tencent.mm.plugin.sns.ad.widget.touchparticle.ParticleGenerator");
    }
}
