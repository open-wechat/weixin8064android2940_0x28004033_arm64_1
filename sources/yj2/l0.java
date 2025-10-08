package yj2;

import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.DanmakuStrokeTextView;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.MMPAGView;
import java.util.ArrayList;
import java.util.Iterator;
import md2.j4;
import qb2.fd;
import wq4.tf1;
import zd2.b2;

/* loaded from: classes3.dex */
public final class l0 extends wo.n {

    /* renamed from: d, reason: collision with root package name */
    public final View f437330d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f437331e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f437332f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f437333g;

    /* renamed from: h, reason: collision with root package name */
    public final DanmakuStrokeTextView f437334h;

    /* renamed from: i, reason: collision with root package name */
    public final View f437335i;

    /* renamed from: j, reason: collision with root package name */
    public final View f437336j;

    /* renamed from: k, reason: collision with root package name */
    public final View f437337k;

    /* renamed from: l, reason: collision with root package name */
    public final MMPAGView f437338l;

    /* renamed from: m, reason: collision with root package name */
    public final MMPAGView f437339m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        this.f437330d = itemView;
        this.f437331e = oh5.h.a(j0.f437325d);
        this.f437332f = oh5.h.a(new k0(this));
        this.f437333g = oh5.h.a(new i0(this));
        View viewFindViewById = itemView.findViewById(R.id.i8m);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f437334h = (DanmakuStrokeTextView) viewFindViewById;
        this.f437335i = itemView.findViewById(R.id.ltj);
        View viewFindViewById2 = itemView.findViewById(R.id.qcw);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f437336j = viewFindViewById2;
        View viewFindViewById3 = itemView.findViewById(R.id.c7g);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f437337k = viewFindViewById3;
        this.f437338l = (MMPAGView) itemView.findViewById(R.id.prg);
        this.f437339m = (MMPAGView) itemView.findViewById(R.id.f41290pu4);
    }

    private final View c(View view, float f16, float f17) {
        boolean z16;
        RectF rectF = new RectF();
        ArrayList<View> touchables = view.getTouchables();
        kotlin.jvm.internal.o.f(touchables, "getTouchables(...)");
        ArrayList<View> arrayList = new ArrayList();
        Iterator<T> it = touchables.iterator();
        while (true) {
            z16 = false;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((View) next).getVisibility() == 0) {
                arrayList.add(next);
            }
        }
        View viewC = null;
        for (View view2 : arrayList) {
            float x16 = view2.getX();
            float y16 = view2.getY();
            rectF.set(x16, y16, view2.getMeasuredWidth() + x16, view2.getMeasuredWidth() + y16);
            if (rectF.contains(f16, f17)) {
                if (kotlin.jvm.internal.o.b(view2, view)) {
                    z16 = true;
                } else {
                    if (!(view2 instanceof ViewGroup)) {
                        return view2;
                    }
                    viewC = c(view, f16 - x16, f17 - f16);
                }
            }
        }
        return (z16 && viewC == null) ? view : viewC;
    }

    public static final void h(l0 l0Var, boolean z16) {
        if (z16) {
            DanmakuStrokeTextView danmakuStrokeTextView = l0Var.f437334h;
            danmakuStrokeTextView.setTextColor(danmakuStrokeTextView.getContext().getResources().getColor(R.color.f35393an));
            l0Var.f437336j.setBackgroundResource(R.drawable.a1x);
        } else {
            DanmakuStrokeTextView danmakuStrokeTextView2 = l0Var.f437334h;
            danmakuStrokeTextView2.setTextColor(danmakuStrokeTextView2.getContext().getResources().getColor(R.color.BW_100_Alpha_0_8));
            l0Var.f437336j.setBackground(null);
        }
    }

    @Override // wo.n
    public View d(xo.m touchPoint) {
        kotlin.jvm.internal.o.g(touchPoint, "touchPoint");
        View mItemView = this.f394078a;
        kotlin.jvm.internal.o.f(mItemView, "mItemView");
        Point point = touchPoint.f425684b;
        return c(mItemView, point.x - touchPoint.f425686d, point.y - touchPoint.f425687e);
    }

    @Override // wo.n
    public void e(int i16, int i17) {
        int mode = View.MeasureSpec.getMode(i16);
        oh5.g gVar = this.f437333g;
        if (mode != Integer.MIN_VALUE) {
            super.e(i16, ((Number) ((oh5.n) gVar).getValue()).intValue());
            return;
        }
        int iIntValue = ((Number) ((oh5.n) this.f437332f).getValue()).intValue();
        if (i16 < iIntValue) {
            i16 = iIntValue;
        }
        super.e(i16, ((Number) ((oh5.n) gVar).getValue()).intValue());
    }

    public void g(q config) throws Resources.NotFoundException {
        int i16;
        kotlin.jvm.internal.o.g(config, "config");
        if (j4.f304079a.E()) {
            m2.j("ViewDanmakuRender", "debug setBackground config:" + config, null);
        }
        boolean z16 = config.f437351a;
        if (!config.f437352b) {
            h(this, z16);
            return;
        }
        Object obj = config.f437353c;
        fd fdVar = obj instanceof fd ? (fd) obj : null;
        if (fdVar == null) {
            if ((obj instanceof yd2.c ? (yd2.c) obj : null) != null) {
                h(this, z16);
                return;
            }
            return;
        }
        tf1 tf1VarB = b2.G.b(fdVar);
        boolean z17 = false;
        Integer numValueOf = tf1VarB != null ? Integer.valueOf(tf1VarB.getInteger(0)) : null;
        if (numValueOf == null || numValueOf.intValue() != 2) {
            if (numValueOf != null && numValueOf.intValue() == 4) {
                h(this, z16);
                return;
            }
            return;
        }
        int integer = tf1VarB.getInteger(2);
        View view = this.f437336j;
        DanmakuStrokeTextView danmakuStrokeTextView = this.f437334h;
        if (!z16) {
            danmakuStrokeTextView.setTextColor(danmakuStrokeTextView.getContext().getResources().getColor(R.color.BW_100_Alpha_0_8));
            view.setBackground(ub2.e.f371822a.b(integer));
            return;
        }
        danmakuStrokeTextView.setTextColor(danmakuStrokeTextView.getContext().getResources().getColor(R.color.f35393an));
        ub2.e eVar = ub2.e.f371822a;
        if (40 <= integer && integer < 50) {
            i16 = R.drawable.f38504a21;
        } else {
            if (50 <= integer && integer < 60) {
                i16 = R.drawable.f38506a23;
            } else {
                if (60 <= integer && integer < 70) {
                    i16 = R.drawable.f38508a25;
                } else {
                    if (70 <= integer && integer < 80) {
                        i16 = R.drawable.a27;
                    } else {
                        if (80 <= integer && integer < 90) {
                            i16 = R.drawable.a29;
                        } else {
                            if (90 <= integer && integer < 100) {
                                z17 = true;
                            }
                            i16 = z17 ? R.drawable.a2a : R.drawable.a1z;
                        }
                    }
                }
            }
        }
        Drawable drawable = a3.f181960a.getResources().getDrawable(i16, null);
        kotlin.jvm.internal.o.f(drawable, "getDrawable(...)");
        view.setBackground(drawable);
    }
}
