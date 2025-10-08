package yq;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.Interpolator;
import com.tencent.mm.ext.ui.SwipeBackLayout;
import java.util.Arrays;

/* loaded from: classes12.dex */
public class x {

    /* renamed from: a, reason: collision with root package name */
    public int f438438a;

    /* renamed from: b, reason: collision with root package name */
    public final int f438439b;

    /* renamed from: d, reason: collision with root package name */
    public float[] f438441d;

    /* renamed from: e, reason: collision with root package name */
    public float[] f438442e;

    /* renamed from: f, reason: collision with root package name */
    public float[] f438443f;

    /* renamed from: g, reason: collision with root package name */
    public float[] f438444g;

    /* renamed from: h, reason: collision with root package name */
    public int f438445h;

    /* renamed from: i, reason: collision with root package name */
    public int[] f438446i;

    /* renamed from: j, reason: collision with root package name */
    public int[] f438447j;

    /* renamed from: k, reason: collision with root package name */
    public int[] f438448k;

    /* renamed from: l, reason: collision with root package name */
    public int f438449l;

    /* renamed from: m, reason: collision with root package name */
    public VelocityTracker f438450m;

    /* renamed from: n, reason: collision with root package name */
    public float f438451n;

    /* renamed from: o, reason: collision with root package name */
    public float f438452o;

    /* renamed from: p, reason: collision with root package name */
    public int f438453p;

    /* renamed from: q, reason: collision with root package name */
    public int f438454q;

    /* renamed from: r, reason: collision with root package name */
    public final androidx.core.widget.s f438455r;

    /* renamed from: s, reason: collision with root package name */
    public final w f438456s;

    /* renamed from: t, reason: collision with root package name */
    public View f438457t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f438458u;

    /* renamed from: v, reason: collision with root package name */
    public final ViewGroup f438459v;

    /* renamed from: c, reason: collision with root package name */
    public int f438440c = -1;

    /* renamed from: w, reason: collision with root package name */
    public final Runnable f438460w = new v(this);

    public x(Context context, ViewGroup viewGroup, w wVar, Interpolator interpolator) {
        if (viewGroup == null) {
            throw new IllegalArgumentException("Parent view may not be null");
        }
        if (wVar == null) {
            throw new IllegalArgumentException("Callback may not be null");
        }
        this.f438459v = viewGroup;
        this.f438456s = wVar;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f438453p = (int) ((context.getResources().getDisplayMetrics().density * 20.0f) + 0.5f);
        this.f438439b = viewConfiguration.getScaledTouchSlop();
        this.f438451n = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f438452o = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f438455r = new androidx.core.widget.s(context, interpolator);
    }

    public void a() {
        this.f438440c = -1;
        float[] fArr = this.f438441d;
        if (fArr != null) {
            Arrays.fill(fArr, 0.0f);
            Arrays.fill(this.f438442e, 0.0f);
            Arrays.fill(this.f438443f, 0.0f);
            Arrays.fill(this.f438444g, 0.0f);
            Arrays.fill(this.f438446i, 0);
            Arrays.fill(this.f438447j, 0);
            Arrays.fill(this.f438448k, 0);
            this.f438449l = 0;
        }
        VelocityTracker velocityTracker = this.f438450m;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f438450m = null;
        }
    }

    public final boolean b(float f16, float f17, int i16, int i17) {
        float fAbs = Math.abs(f16);
        float fAbs2 = Math.abs(f17);
        if ((this.f438446i[i16] & i17) != i17 || (this.f438454q & i17) == 0 || (this.f438448k[i16] & i17) == i17 || (this.f438447j[i16] & i17) == i17) {
            return false;
        }
        int i18 = this.f438439b;
        if (fAbs <= i18 && fAbs2 <= i18) {
            return false;
        }
        if (fAbs < fAbs2 * 0.5f) {
            this.f438456s.getClass();
        }
        return (this.f438447j[i16] & i17) == 0 && fAbs > ((float) i18);
    }

    public final void c(int i16) {
        float[] fArr = this.f438441d;
        if (fArr == null) {
            return;
        }
        fArr[i16] = 0.0f;
        this.f438442e[i16] = 0.0f;
        this.f438443f[i16] = 0.0f;
        this.f438444g[i16] = 0.0f;
        this.f438446i[i16] = 0;
        this.f438447j[i16] = 0;
        this.f438448k[i16] = 0;
        this.f438449l = (~(1 << i16)) & this.f438449l;
    }

    public final int d(int i16, int i17, int i18) {
        if (i16 == 0) {
            return 0;
        }
        float width = this.f438459v.getWidth() / 2;
        float fSin = width + (((float) Math.sin((float) ((Math.min(1.0f, Math.abs(i16) / r0) - 0.5f) * 0.4712389167638204d))) * width);
        int iAbs = Math.abs(i17);
        return Math.min(iAbs > 0 ? Math.round(Math.abs(fSin / iAbs) * 1000.0f) * 4 : (int) (((Math.abs(i16) / i18) + 1.0f) * 256.0f), 600);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0169  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void e(float r18, float r19) {
        /*
            Method dump skipped, instructions count: 377
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: yq.x.e(float, float):void");
    }

    public View f(int i16, int i17) {
        ViewGroup viewGroup = this.f438459v;
        for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
            this.f438456s.getClass();
            View childAt = viewGroup.getChildAt(childCount);
            if (i16 >= childAt.getLeft() && i16 < childAt.getRight() && i17 >= childAt.getTop() && i17 < childAt.getBottom()) {
                return childAt;
            }
        }
        return null;
    }

    public final int g(int i16, int i17) {
        ViewGroup viewGroup = this.f438459v;
        int i18 = i16 < viewGroup.getLeft() + this.f438453p ? 1 : 0;
        if (i17 < viewGroup.getTop() + this.f438453p) {
            i18 |= 4;
        }
        if (i16 > viewGroup.getRight() - this.f438453p) {
            i18 |= 2;
        }
        return i17 > viewGroup.getBottom() - this.f438453p ? i18 | 8 : i18;
    }

    /* JADX WARN: Removed duplicated region for block: B:92:0x01ab  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void h(android.view.MotionEvent r19) {
        /*
            Method dump skipped, instructions count: 492
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: yq.x.h(android.view.MotionEvent):void");
    }

    public final void i() {
        this.f438450m.computeCurrentVelocity(1000, this.f438451n);
        float xVelocity = this.f438450m.getXVelocity(this.f438440c);
        float f16 = this.f438452o;
        float f17 = this.f438451n;
        float fAbs = Math.abs(xVelocity);
        float f18 = 0.0f;
        if (fAbs < f16) {
            xVelocity = 0.0f;
        } else if (fAbs > f17) {
            xVelocity = xVelocity > 0.0f ? f17 : -f17;
        }
        float yVelocity = this.f438450m.getYVelocity(this.f438440c);
        float f19 = this.f438452o;
        float f26 = this.f438451n;
        float fAbs2 = Math.abs(yVelocity);
        if (fAbs2 >= f19) {
            if (fAbs2 <= f26) {
                f18 = yVelocity;
            } else if (yVelocity > 0.0f) {
                f18 = f26;
            } else {
                yVelocity = -f26;
                f18 = yVelocity;
            }
        }
        e(xVelocity, f18);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    public final void j(float f16, float f17, int i16) {
        boolean zB = b(f16, f17, i16, 1);
        boolean z16 = zB;
        if (b(f17, f16, i16, 4)) {
            z16 = (zB ? 1 : 0) | 4;
        }
        boolean z17 = z16;
        if (b(f16, f17, i16, 2)) {
            z17 = (z16 ? 1 : 0) | 2;
        }
        ?? r06 = z17;
        if (b(f17, f16, i16, 8)) {
            r06 = (z17 ? 1 : 0) | 8;
        }
        if (r06 != 0) {
            int[] iArr = this.f438447j;
            iArr[i16] = iArr[i16] | r06;
            this.f438456s.getClass();
        }
    }

    public final void k(float f16, float f17, int i16) {
        float[] fArr = this.f438441d;
        if (fArr == null || fArr.length <= i16) {
            int i17 = i16 + 1;
            float[] fArr2 = new float[i17];
            float[] fArr3 = new float[i17];
            float[] fArr4 = new float[i17];
            float[] fArr5 = new float[i17];
            int[] iArr = new int[i17];
            int[] iArr2 = new int[i17];
            int[] iArr3 = new int[i17];
            if (fArr != null) {
                System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
                float[] fArr6 = this.f438442e;
                System.arraycopy(fArr6, 0, fArr3, 0, fArr6.length);
                float[] fArr7 = this.f438443f;
                System.arraycopy(fArr7, 0, fArr4, 0, fArr7.length);
                float[] fArr8 = this.f438444g;
                System.arraycopy(fArr8, 0, fArr5, 0, fArr8.length);
                int[] iArr4 = this.f438446i;
                System.arraycopy(iArr4, 0, iArr, 0, iArr4.length);
                int[] iArr5 = this.f438447j;
                System.arraycopy(iArr5, 0, iArr2, 0, iArr5.length);
                int[] iArr6 = this.f438448k;
                System.arraycopy(iArr6, 0, iArr3, 0, iArr6.length);
            }
            this.f438441d = fArr2;
            this.f438442e = fArr3;
            this.f438443f = fArr4;
            this.f438444g = fArr5;
            this.f438446i = iArr;
            this.f438447j = iArr2;
            this.f438448k = iArr3;
            this.f438445h = i16;
        }
        float[] fArr9 = this.f438441d;
        this.f438443f[i16] = f16;
        fArr9[i16] = f16;
        float[] fArr10 = this.f438442e;
        this.f438444g[i16] = f17;
        fArr10[i16] = f17;
        this.f438446i[i16] = g((int) f16, (int) f17);
        this.f438449l |= 1 << i16;
    }

    public final void l(MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount();
        for (int i16 = 0; i16 < pointerCount; i16++) {
            int pointerId = motionEvent.getPointerId(i16);
            float x16 = motionEvent.getX(i16);
            float y16 = motionEvent.getY(i16);
            this.f438443f[pointerId] = x16;
            this.f438444g[pointerId] = y16;
        }
    }

    public void m(int i16) {
        if (this.f438438a != i16) {
            this.f438438a = i16;
            t tVar = (t) this.f438456s;
            Integer numValueOf = Integer.valueOf(i16);
            SwipeBackLayout swipeBackLayout = tVar.f438428c;
            rc.c.c("MicroMsg.SwipeBackLayout", "ashutest::onViewDragStateChanged state %d, requestedTranslucent %B fastRelease %B", numValueOf, Boolean.valueOf(swipeBackLayout.f61869t), Boolean.valueOf(swipeBackLayout.f61873x));
            if (1 == i16) {
                rc.c.c("MicroMsg.SwipeBackLayout", "ashutest:: on drag", new Object[0]);
                if ((swipeBackLayout.getContext() instanceof Activity) && swipeBackLayout.A == null) {
                    swipeBackLayout.A = ((Activity) swipeBackLayout.getContext()).getWindow().getDecorView().getBackground();
                    if (swipeBackLayout.D) {
                        ((Activity) swipeBackLayout.getContext()).getWindow().getDecorView().setBackgroundResource(R.color.transparent);
                    }
                }
                swipeBackLayout.f61871v = false;
                if (swipeBackLayout.f61870u) {
                    k.b(0.0f);
                }
            }
            if (i16 == 0 && !swipeBackLayout.f61873x) {
                rc.c.c("MicroMsg.SwipeBackLayout", "ashutest:: on cancel", new Object[0]);
                if (swipeBackLayout.E != null) {
                    if ((swipeBackLayout.getContext() instanceof Activity) && swipeBackLayout.A != null) {
                        if (swipeBackLayout.D) {
                            ((Activity) swipeBackLayout.getContext()).getWindow().getDecorView().setBackground(swipeBackLayout.A);
                        }
                        swipeBackLayout.A = null;
                    }
                    swipeBackLayout.E.getClass();
                }
                k.b(1.0f);
            }
            if (1 == i16 && swipeBackLayout.f61868s && (swipeBackLayout.getContext() instanceof Activity) && !swipeBackLayout.f61870u && !swipeBackLayout.f61869t) {
                rc.c.c("MicroMsg.SwipeBackLayout", "ashutest:: match dragging", new Object[0]);
                swipeBackLayout.f61869t = true;
                d.a((Activity) swipeBackLayout.getContext(), tVar);
            }
            if (2 == i16) {
                rc.c.c("MicroMsg.SwipeBackLayout", "ashutest:: notify settle, mReleasedLeft %d", Integer.valueOf(tVar.f438427b));
                int i17 = tVar.f438427b;
                k.a(i17 > 0, i17);
            }
            if (i16 == 0) {
                this.f438457t = null;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00bd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean n(android.view.MotionEvent r11) {
        /*
            Method dump skipped, instructions count: 243
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: yq.x.n(android.view.MotionEvent):boolean");
    }

    public boolean o(View view, int i16) {
        if (view == this.f438457t && this.f438440c == i16) {
            return true;
        }
        if (view != null) {
            w wVar = this.f438456s;
            x xVar = ((t) wVar).f438428c.f61863n;
            if (((xVar.f438449l & (1 << i16)) != 0) && (xVar.f438446i[i16] & 1) != 0) {
                this.f438440c = i16;
                ViewParent parent = view.getParent();
                ViewGroup viewGroup = this.f438459v;
                if (parent != viewGroup) {
                    throw new IllegalArgumentException("captureChildView: parameter must be a descendant of the ViewDragHelper's tracked parent view (" + viewGroup + ")");
                }
                this.f438457t = view;
                this.f438440c = i16;
                wVar.getClass();
                m(1);
                return true;
            }
        }
        return false;
    }
}
