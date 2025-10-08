package zh0;

import android.content.Context;
import android.graphics.Point;
import android.graphics.PointF;
import android.view.View;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.oj;
import java.util.Objects;
import kotlin.jvm.internal.o;
import yh0.a0;

/* loaded from: classes3.dex */
public final class b {
    public c A;

    /* renamed from: a, reason: collision with root package name */
    public final Context f444767a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f444768b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f444769c;

    /* renamed from: d, reason: collision with root package name */
    public a0 f444770d;

    /* renamed from: e, reason: collision with root package name */
    public int f444771e;

    /* renamed from: f, reason: collision with root package name */
    public int f444772f;

    /* renamed from: g, reason: collision with root package name */
    public final int f444773g;

    /* renamed from: h, reason: collision with root package name */
    public View f444774h;

    /* renamed from: i, reason: collision with root package name */
    public final int[] f444775i;

    /* renamed from: j, reason: collision with root package name */
    public PointF f444776j;

    /* renamed from: k, reason: collision with root package name */
    public int f444777k;

    /* renamed from: l, reason: collision with root package name */
    public PointF f444778l;

    /* renamed from: m, reason: collision with root package name */
    public PointF f444779m;

    /* renamed from: n, reason: collision with root package name */
    public float f444780n;

    /* renamed from: o, reason: collision with root package name */
    public float f444781o;

    /* renamed from: p, reason: collision with root package name */
    public float f444782p;

    /* renamed from: q, reason: collision with root package name */
    public float f444783q;

    /* renamed from: r, reason: collision with root package name */
    public float f444784r;

    /* renamed from: s, reason: collision with root package name */
    public float f444785s;

    /* renamed from: t, reason: collision with root package name */
    public float f444786t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f444787u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f444788v;

    /* renamed from: w, reason: collision with root package name */
    public float f444789w;

    /* renamed from: x, reason: collision with root package name */
    public float f444790x;

    /* renamed from: y, reason: collision with root package name */
    public float f444791y;

    /* renamed from: z, reason: collision with root package name */
    public float f444792z;

    public b(Context context) {
        int i16;
        o.g(context, "context");
        this.f444767a = context;
        boolean z16 = true;
        this.f444769c = true;
        int iC = nk.c(context);
        Point pointB = nk.b(a3.f181960a);
        int i17 = pointB.x;
        int i18 = pointB.y;
        System.nanoTime();
        if (!oj.y() && !oj.Q() && !oj.A()) {
            z16 = false;
        }
        String str = z.f182616a;
        if (z16) {
            i16 = i18 - iC;
        } else {
            i16 = (i18 >= i17 ? i18 : i17) - iC;
        }
        this.f444773g = i16;
        this.f444775i = new int[2];
        this.f444776j = new PointF();
        this.f444778l = new PointF();
        this.f444779m = new PointF();
        this.f444785s = 1.0f;
        this.f444786t = 1.0f;
        this.f444789w = 3.0f;
        this.f444790x = 2.0f;
        this.f444791y = 0.85f;
        this.f444792z = 1.0f;
        this.A = c.f444793d;
    }

    public final void a() {
        View view = this.f444774h;
        if (view != null) {
            Objects.toString(this.f444778l);
            a0 a0Var = this.f444770d;
            if (a0Var != null) {
                a0Var.e0(this.f444786t == 1.0f);
            }
            view.setScaleX(this.f444786t);
            view.setScaleY(this.f444786t);
            view.setTranslationX(this.f444783q);
            view.setTranslationY(this.f444784r);
        }
    }

    public final void b(PointF pointF) {
        PointF pointF2 = this.f444778l;
        pointF2.x = pointF.x;
        pointF2.y = pointF.y;
        if (this.A != c.f444794e) {
            return;
        }
        pointF2.y = (this.f444772f / this.f444773g) * pointF.y;
    }

    public final void c(int i16, int i17) {
        this.f444771e = i16;
        this.f444772f = i17;
        View view = this.f444774h;
        int[] iArr = this.f444775i;
        if (view != null) {
            view.getLocationOnScreen(iArr);
        }
        c cVar = (this.f444767a.getResources().getConfiguration().orientation != 2 && ((float) (this.f444771e / this.f444772f)) >= 1.0f) ? c.f444794e : c.f444793d;
        this.A = cVar;
        if (cVar == c.f444794e) {
            this.f444790x = this.f444773g / i17;
        } else {
            this.f444790x = 2.0f;
        }
        this.f444789w = (this.f444790x * 3) / 2.0f;
        this.f444792z = 1.0f;
        this.f444791y = 0.85f;
        int i18 = iArr[0];
        int i19 = iArr[1];
    }

    public final void d() {
        if (this.f444771e <= 0 || this.f444772f <= 0) {
            return;
        }
        if (this.f444786t <= 1.0f) {
            this.f444783q = 0.0f;
            this.f444784r = 0.0f;
            return;
        }
        this.f444783q += this.f444781o;
        this.f444784r += this.f444782p;
        View view = this.f444774h;
        if (view != null) {
            float f16 = 1;
            float pivotX = view.getPivotX() * (this.f444786t - f16);
            float pivotX2 = (view.getPivotX() - this.f444771e) * (this.f444786t - f16);
            if (this.f444783q > pivotX) {
                this.f444783q = pivotX;
            }
            if (this.f444783q < pivotX2) {
                this.f444783q = pivotX2;
            }
            if (this.A == c.f444793d) {
                float pivotY = view.getPivotY() * (this.f444786t - f16);
                float pivotY2 = (view.getPivotY() - this.f444772f) * (this.f444786t - f16);
                view.getPivotX();
                view.getPivotY();
                if (this.f444784r > pivotY) {
                    this.f444784r = pivotY;
                }
                if (this.f444784r < pivotY2) {
                    this.f444784r = pivotY2;
                    return;
                }
                return;
            }
            float pivotY3 = view.getPivotY();
            float f17 = this.f444786t;
            float f18 = (pivotY3 * (f17 - f16)) - this.f444775i[1];
            float f19 = (this.f444773g + f18) - (this.f444772f * f17);
            view.getPivotX();
            view.getPivotY();
            if (this.f444784r < f18) {
                this.f444784r = f18;
            }
            if (this.f444784r > f19) {
                this.f444784r = f19;
            }
        }
    }
}
