package y92;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import com.tencent.mm.R;
import com.tencent.mm.live.core.view.LivePreviewView;
import com.tencent.mm.ui.widget.RoundCornerRelativeLayout;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.view.ratio.RatioLayout;
import java.util.ArrayList;
import zd2.d4;

/* loaded from: classes3.dex */
public final class x extends com.tencent.mm.plugin.finder.live.widget.d0 implements View.OnClickListener {
    public final n92.c H;
    public final di5.l I;

    /* renamed from: J, reason: collision with root package name */
    public v72.y0 f433216J;
    public ma2.c K;
    public int L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(Context context, n92.c pluginAbility, di5.l notifyViewClick) {
        super(context, false, null, 0.6f, 6, null);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(pluginAbility, "pluginAbility");
        kotlin.jvm.internal.o.g(notifyViewClick, "notifyViewClick");
        this.H = pluginAbility;
        this.I = notifyViewClick;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public void A(View rootView) {
        kotlin.jvm.internal.o.g(rootView, "rootView");
        int i16 = R.id.f_r;
        RoundCornerRelativeLayout roundCornerRelativeLayout = (RoundCornerRelativeLayout) q5.b.a(rootView, R.id.f_r);
        if (roundCornerRelativeLayout != null) {
            i16 = R.id.fam;
            RatioLayout ratioLayout = (RatioLayout) q5.b.a(rootView, R.id.fam);
            if (ratioLayout != null) {
                i16 = R.id.rfv;
                ConstraintLayout constraintLayout = (ConstraintLayout) q5.b.a(rootView, R.id.rfv);
                if (constraintLayout != null) {
                    i16 = R.id.rfw;
                    WeImageView weImageView = (WeImageView) q5.b.a(rootView, R.id.rfw);
                    if (weImageView != null) {
                        i16 = R.id.rfx;
                        TextView textView = (TextView) q5.b.a(rootView, R.id.rfx);
                        if (textView != null) {
                            i16 = R.id.rkl;
                            TextView textView2 = (TextView) q5.b.a(rootView, R.id.rkl);
                            if (textView2 != null) {
                                i16 = R.id.rkm;
                                ConstraintLayout constraintLayout2 = (ConstraintLayout) q5.b.a(rootView, R.id.rkm);
                                if (constraintLayout2 != null) {
                                    i16 = R.id.rqo;
                                    WeImageView weImageView2 = (WeImageView) q5.b.a(rootView, R.id.rqo);
                                    if (weImageView2 != null) {
                                        i16 = R.id.rqp;
                                        TextView textView3 = (TextView) q5.b.a(rootView, R.id.rqp);
                                        if (textView3 != null) {
                                            i16 = R.id.f42291rr3;
                                            TextView textView4 = (TextView) q5.b.a(rootView, R.id.f42291rr3);
                                            if (textView4 != null) {
                                                i16 = R.id.rrj;
                                                LinearLayout linearLayout = (LinearLayout) q5.b.a(rootView, R.id.rrj);
                                                if (linearLayout != null) {
                                                    i16 = R.id.mce;
                                                    NestedScrollView nestedScrollView = (NestedScrollView) q5.b.a(rootView, R.id.mce);
                                                    if (nestedScrollView != null) {
                                                        this.f433216J = new v72.y0((LinearLayout) rootView, roundCornerRelativeLayout, ratioLayout, constraintLayout, weImageView, textView, textView2, constraintLayout2, weImageView2, textView3, textView4, linearLayout, nestedScrollView);
                                                        constraintLayout.setOnClickListener(this);
                                                        v72.y0 y0Var = this.f433216J;
                                                        if (y0Var == null) {
                                                            kotlin.jvm.internal.o.o("uiBinding");
                                                            throw null;
                                                        }
                                                        y0Var.f379998e.setOnClickListener(this);
                                                        n92.c cVar = this.H;
                                                        LivePreviewView livePreviewViewO = cVar.o();
                                                        Context context = this.f111497e;
                                                        ma2.c cVar2 = new ma2.c(context, cVar, livePreviewViewO);
                                                        this.K = cVar2;
                                                        v72.y0 y0Var2 = this.f433216J;
                                                        if (y0Var2 == null) {
                                                            kotlin.jvm.internal.o.o("uiBinding");
                                                            throw null;
                                                        }
                                                        y0Var2.f379995b.setAdapter(cVar2);
                                                        v72.y0 y0Var3 = this.f433216J;
                                                        if (y0Var3 == null) {
                                                            kotlin.jvm.internal.o.o("uiBinding");
                                                            throw null;
                                                        }
                                                        y0Var3.f379995b.setLayoutManager(new com.tencent.mm.view.ratio.a());
                                                        M(context.getDrawable(R.drawable.clh));
                                                        return;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i16)));
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public void F() {
        super.F();
        v72.y0 y0Var = this.f433216J;
        if (y0Var == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        int childCount = y0Var.f379995b.getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            v72.y0 y0Var2 = this.f433216J;
            if (y0Var2 == null) {
                kotlin.jvm.internal.o.o("uiBinding");
                throw null;
            }
            View childAt = y0Var2.f379995b.getChildAt(i16);
            if (childAt != null && (childAt instanceof na2.h)) {
                ((na2.h) childAt).c();
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public void H() {
        super.H();
        this.I.invoke(Integer.valueOf(this.L));
    }

    public final void Q() {
        v72.y0 y0Var = this.f433216J;
        if (y0Var == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        y0Var.f379997d.setVisibility(0);
        v72.y0 y0Var2 = this.f433216J;
        if (y0Var2 == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        y0Var2.f379999f.setVisibility(8);
        this.L = 0;
        v72.y0 y0Var3 = this.f433216J;
        if (y0Var3 == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        ViewGroup.LayoutParams layoutParams = y0Var3.f379995b.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = is4.a.b(this.f111497e, 96);
        }
        v72.y0 y0Var4 = this.f433216J;
        if (y0Var4 != null) {
            y0Var4.f379995b.requestLayout();
        } else {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
    }

    public final void R() {
        v72.y0 y0Var = this.f433216J;
        if (y0Var == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        y0Var.f379997d.setVisibility(8);
        v72.y0 y0Var2 = this.f433216J;
        if (y0Var2 == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        y0Var2.f379999f.setVisibility(0);
        this.L = 1;
        v72.y0 y0Var3 = this.f433216J;
        if (y0Var3 == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        ViewGroup.LayoutParams layoutParams = y0Var3.f379995b.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = -1;
        }
        v72.y0 y0Var4 = this.f433216J;
        if (y0Var4 != null) {
            y0Var4.f379995b.requestLayout();
        } else {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
    }

    public final void S(int i16) {
        com.tencent.mm.plugin.finder.live.widget.d0.J(this, null, false, 0, 7, null);
        if (i16 == 1) {
            R();
        } else {
            Q();
        }
        n92.c cVar = this.H;
        l92.c cVar2 = (l92.c) ((d4) cVar.m().a(d4.class)).B.getValue();
        if (cVar2 != null) {
            ma2.c cVar3 = this.K;
            if (cVar3 == null) {
                kotlin.jvm.internal.o.o("ratioAdapter");
                throw null;
            }
            cVar3.f303699h = cVar.i();
            ma2.c cVar4 = this.K;
            if (cVar4 != null) {
                cVar4.h(cVar2.f296819c, cVar2.f296817a);
            } else {
                kotlin.jvm.internal.o.o("ratioAdapter");
                throw null;
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public View j() {
        TextView textViewL = l();
        textViewL.setEnabled(true);
        return textViewL;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public int n() {
        return R.layout.df7;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/mic/panel/FinderLiveMicLayoutSelectWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        v72.y0 y0Var = this.f433216J;
        if (y0Var == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        int id6 = y0Var.f379996c.getId();
        if (numValueOf != null && numValueOf.intValue() == id6) {
            Q();
        } else {
            v72.y0 y0Var2 = this.f433216J;
            if (y0Var2 == null) {
                kotlin.jvm.internal.o.o("uiBinding");
                throw null;
            }
            int id7 = y0Var2.f379998e.getId();
            if (numValueOf != null && numValueOf.intValue() == id7) {
                R();
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/mic/panel/FinderLiveMicLayoutSelectWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public String y() throws Resources.NotFoundException {
        String string = this.f111497e.getResources().getString(R.string.ezb);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return string;
    }
}
