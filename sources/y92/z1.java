package y92;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.sj;
import com.tencent.mm.ui.tools.z3;
import com.tencent.mm.ui.widget.MMEditText;
import com.tencent.mm.ui.widget.RoundCornerLinearLayout;
import com.tencent.mm.ui.widget.RoundCornerRelativeLayout;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import kotlinx.coroutines.flow.g3;
import md2.k4;
import pp2.f5;
import tw4.u7;
import wq4.l35;
import wq4.na4;
import zd2.c5;
import zd2.d4;

/* loaded from: classes3.dex */
public final class z1 extends com.tencent.mm.plugin.finder.live.widget.d0 implements View.OnClickListener {
    public final tb2.e H;
    public final aj0.c I;

    /* renamed from: J, reason: collision with root package name */
    public final com.tencent.mm.plugin.finder.live.plugin.i f433229J;
    public v72.m1 K;
    public l35 L;
    public int M;
    public boolean N;
    public final oh5.g P;
    public final oh5.g Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z1(Context context, tb2.e buContext, aj0.c statusMonitor, com.tencent.mm.plugin.finder.live.plugin.i basePlugin) {
        super(context, false, null, 0.0f, 12, null);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(buContext, "buContext");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        kotlin.jvm.internal.o.g(basePlugin, "basePlugin");
        this.H = buContext;
        this.I = statusMonitor;
        this.f433229J = basePlugin;
        this.M = 1;
        this.P = oh5.h.a(new y1(context, this));
        this.Q = oh5.h.a(new u1(context, this));
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public void A(View rootView) {
        kotlin.jvm.internal.o.g(rootView, "rootView");
        int i16 = R.id.f39803rc0;
        RelativeLayout relativeLayout = (RelativeLayout) q5.b.a(rootView, R.id.f39803rc0);
        if (relativeLayout != null) {
            i16 = R.id.f39804rc1;
            WeImageView weImageView = (WeImageView) q5.b.a(rootView, R.id.f39804rc1);
            if (weImageView != null) {
                i16 = R.id.f39982rc4;
                RoundCornerLinearLayout roundCornerLinearLayout = (RoundCornerLinearLayout) q5.b.a(rootView, R.id.f39982rc4);
                if (roundCornerLinearLayout != null) {
                    i16 = R.id.f39983rc5;
                    TextView textView = (TextView) q5.b.a(rootView, R.id.f39983rc5);
                    if (textView != null) {
                        i16 = R.id.a6v;
                        WeImageView weImageView2 = (WeImageView) q5.b.a(rootView, R.id.a6v);
                        if (weImageView2 != null) {
                            i16 = R.id.f40017a71;
                            RelativeLayout relativeLayout2 = (RelativeLayout) q5.b.a(rootView, R.id.f40017a71);
                            if (relativeLayout2 != null) {
                                i16 = R.id.rce;
                                WeImageView weImageView3 = (WeImageView) q5.b.a(rootView, R.id.rce);
                                if (weImageView3 != null) {
                                    i16 = R.id.rcf;
                                    View viewA = q5.b.a(rootView, R.id.rcf);
                                    if (viewA != null) {
                                        i16 = R.id.a_n;
                                        ImageView imageView = (ImageView) q5.b.a(rootView, R.id.a_n);
                                        if (imageView != null) {
                                            i16 = R.id.ava;
                                            RelativeLayout relativeLayout3 = (RelativeLayout) q5.b.a(rootView, R.id.ava);
                                            if (relativeLayout3 != null) {
                                                i16 = R.id.rdv;
                                                TextView textView2 = (TextView) q5.b.a(rootView, R.id.rdv);
                                                if (textView2 != null) {
                                                    i16 = R.id.che;
                                                    LinearLayout linearLayout = (LinearLayout) q5.b.a(rootView, R.id.che);
                                                    if (linearLayout != null) {
                                                        i16 = R.id.f40747rj1;
                                                        RoundCornerRelativeLayout roundCornerRelativeLayout = (RoundCornerRelativeLayout) q5.b.a(rootView, R.id.f40747rj1);
                                                        if (roundCornerRelativeLayout != null) {
                                                            i16 = R.id.d98;
                                                            MMEditText mMEditText = (MMEditText) q5.b.a(rootView, R.id.d98);
                                                            if (mMEditText != null) {
                                                                i16 = R.id.rjj;
                                                                TextView textView3 = (TextView) q5.b.a(rootView, R.id.rjj);
                                                                if (textView3 != null) {
                                                                    i16 = R.id.rjv;
                                                                    LinearLayout linearLayout2 = (LinearLayout) q5.b.a(rootView, R.id.rjv);
                                                                    if (linearLayout2 != null) {
                                                                        i16 = R.id.f6a;
                                                                        View viewA2 = q5.b.a(rootView, R.id.f6a);
                                                                        if (viewA2 != null) {
                                                                            i16 = R.id.f6c;
                                                                            FrameLayout frameLayout = (FrameLayout) q5.b.a(rootView, R.id.f6c);
                                                                            if (frameLayout != null) {
                                                                                i16 = R.id.rtk;
                                                                                TextView textView4 = (TextView) q5.b.a(rootView, R.id.rtk);
                                                                                if (textView4 != null) {
                                                                                    i16 = R.id.rxe;
                                                                                    TextView textView5 = (TextView) q5.b.a(rootView, R.id.rxe);
                                                                                    if (textView5 != null) {
                                                                                        i16 = R.id.rxp;
                                                                                        RoundCornerLinearLayout roundCornerLinearLayout2 = (RoundCornerLinearLayout) q5.b.a(rootView, R.id.rxp);
                                                                                        if (roundCornerLinearLayout2 != null) {
                                                                                            i16 = R.id.ryp;
                                                                                            TextView textView6 = (TextView) q5.b.a(rootView, R.id.ryp);
                                                                                            if (textView6 != null) {
                                                                                                i16 = R.id.m3m;
                                                                                                WeImageView weImageView4 = (WeImageView) q5.b.a(rootView, R.id.m3m);
                                                                                                if (weImageView4 != null) {
                                                                                                    i16 = R.id.mce;
                                                                                                    LinearLayout linearLayout3 = (LinearLayout) q5.b.a(rootView, R.id.mce);
                                                                                                    if (linearLayout3 != null) {
                                                                                                        i16 = R.id.s5e;
                                                                                                        TextView textView7 = (TextView) q5.b.a(rootView, R.id.s5e);
                                                                                                        if (textView7 != null) {
                                                                                                            i16 = R.id.s96;
                                                                                                            View viewA3 = q5.b.a(rootView, R.id.s96);
                                                                                                            if (viewA3 != null) {
                                                                                                                i16 = R.id.f43697oz4;
                                                                                                                WeImageView weImageView5 = (WeImageView) q5.b.a(rootView, R.id.f43697oz4);
                                                                                                                if (weImageView5 != null) {
                                                                                                                    i16 = R.id.oz_;
                                                                                                                    RelativeLayout relativeLayout4 = (RelativeLayout) q5.b.a(rootView, R.id.oz_);
                                                                                                                    if (relativeLayout4 != null) {
                                                                                                                        i16 = R.id.s_j;
                                                                                                                        WeImageView weImageView6 = (WeImageView) q5.b.a(rootView, R.id.s_j);
                                                                                                                        if (weImageView6 != null) {
                                                                                                                            i16 = R.id.s_k;
                                                                                                                            View viewA4 = q5.b.a(rootView, R.id.s_k);
                                                                                                                            if (viewA4 != null) {
                                                                                                                                this.K = new v72.m1((FrameLayout) rootView, relativeLayout, weImageView, roundCornerLinearLayout, textView, weImageView2, relativeLayout2, weImageView3, viewA, imageView, relativeLayout3, textView2, linearLayout, roundCornerRelativeLayout, mMEditText, textView3, linearLayout2, viewA2, frameLayout, textView4, textView5, roundCornerLinearLayout2, textView6, weImageView4, linearLayout3, textView7, viewA3, weImageView5, relativeLayout4, weImageView6, viewA4);
                                                                                                                                sj.a(textView6);
                                                                                                                                v72.m1 m1Var = this.K;
                                                                                                                                if (m1Var == null) {
                                                                                                                                    kotlin.jvm.internal.o.o("uiBinding");
                                                                                                                                    throw null;
                                                                                                                                }
                                                                                                                                m1Var.f379863m.addTextChangedListener(new s1(this));
                                                                                                                                v72.m1 m1Var2 = this.K;
                                                                                                                                if (m1Var2 == null) {
                                                                                                                                    kotlin.jvm.internal.o.o("uiBinding");
                                                                                                                                    throw null;
                                                                                                                                }
                                                                                                                                m1Var2.f379867q.setOnClickListener(this);
                                                                                                                                v72.m1 m1Var3 = this.K;
                                                                                                                                if (m1Var3 == null) {
                                                                                                                                    kotlin.jvm.internal.o.o("uiBinding");
                                                                                                                                    throw null;
                                                                                                                                }
                                                                                                                                m1Var3.f379872v.setOnClickListener(this);
                                                                                                                                v72.m1 m1Var4 = this.K;
                                                                                                                                if (m1Var4 == null) {
                                                                                                                                    kotlin.jvm.internal.o.o("uiBinding");
                                                                                                                                    throw null;
                                                                                                                                }
                                                                                                                                m1Var4.f379865o.setOnClickListener(this);
                                                                                                                                v72.m1 m1Var5 = this.K;
                                                                                                                                if (m1Var5 == null) {
                                                                                                                                    kotlin.jvm.internal.o.o("uiBinding");
                                                                                                                                    throw null;
                                                                                                                                }
                                                                                                                                m1Var5.A.setOnClickListener(this);
                                                                                                                                v72.m1 m1Var6 = this.K;
                                                                                                                                if (m1Var6 == null) {
                                                                                                                                    kotlin.jvm.internal.o.o("uiBinding");
                                                                                                                                    throw null;
                                                                                                                                }
                                                                                                                                m1Var6.f379857g.setOnClickListener(this);
                                                                                                                                v72.m1 m1Var7 = this.K;
                                                                                                                                if (m1Var7 == null) {
                                                                                                                                    kotlin.jvm.internal.o.o("uiBinding");
                                                                                                                                    throw null;
                                                                                                                                }
                                                                                                                                m1Var7.f379852b.setOnClickListener(this);
                                                                                                                                v72.m1 m1Var8 = this.K;
                                                                                                                                if (m1Var8 != null) {
                                                                                                                                    m1Var8.f379854d.setOnClickListener(this);
                                                                                                                                    return;
                                                                                                                                } else {
                                                                                                                                    kotlin.jvm.internal.o.o("uiBinding");
                                                                                                                                    throw null;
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
        if (!this.N) {
            v72.m1 m1Var = this.K;
            if (m1Var == null) {
                kotlin.jvm.internal.o.o("uiBinding");
                throw null;
            }
            m1Var.f379863m.getText().clear();
        }
        S();
        ((z3) ((oh5.n) this.Q).getValue()).d();
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public void H() {
        super.H();
        this.I.statusChange(aj0.b.f3738a3, null);
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public void I(com.tencent.mm.plugin.finder.live.widget.d0 d0Var, boolean z16, int i16) throws Resources.NotFoundException {
        Dialog dialog;
        super.I(d0Var, z16, i16);
        com.tencent.mm.ui.widget.dialog.v1 v1Var = this.B;
        if (v1Var == null || (dialog = v1Var.f198616d) == null) {
            return;
        }
        dialog.setOnKeyListener(new w1(this));
    }

    public final void Q() {
        l35 l35Var;
        tb2.e eVar = this.H;
        if (!((Boolean) ((g3) ((d4) eVar.a(d4.class)).G).getValue()).booleanValue()) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveRequestPayMic", "skip apply mic, disable mic", null);
            Context context = this.f111497e;
            u7.makeText(context, context.getResources().getString(R.string.mkj), 0).show();
            return;
        }
        if (R()) {
            int i16 = this.M != 2 ? 1 : 2;
            v72.m1 m1Var = this.K;
            if (m1Var == null) {
                kotlin.jvm.internal.o.o("uiBinding");
                throw null;
            }
            String string = m1Var.f379863m.getEditableText().toString();
            if (string == null) {
                string = "";
            }
            boolean z16 = this.M == 3;
            na4 na4Var = ((d4) eVar.a(d4.class)).T;
            z92.a aVar = new z92.a(i16, string, z16, (na4Var == null || (l35Var = na4Var.f405538g) == null) ? 0 : l35Var.f403720f);
            com.tencent.mm.plugin.finder.live.widget.d0.h(this, false, 1, null);
            aa2.n nVar = (aa2.n) ((oh5.n) this.P).getValue();
            nVar.getClass();
            nVar.K = aVar;
            com.tencent.mm.plugin.finder.live.widget.d0.J(nVar, null, false, 0, 7, null);
        }
    }

    public final boolean R() {
        v72.m1 m1Var = this.K;
        if (m1Var != null) {
            return m1Var.f379863m.getEditableText().toString().length() <= 50;
        }
        kotlin.jvm.internal.o.o("uiBinding");
        throw null;
    }

    public final void S() {
        v72.m1 m1Var = this.K;
        if (m1Var == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        m1Var.f379863m.clearFocus();
        Object systemService = this.f111497e.getSystemService("input_method");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        InputMethodManager inputMethodManager = (InputMethodManager) systemService;
        v72.m1 m1Var2 = this.K;
        if (m1Var2 != null) {
            inputMethodManager.hideSoftInputFromWindow(m1Var2.f379863m.getWindowToken(), 0);
        } else {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
    }

    public final void T() {
        v72.m1 m1Var = this.K;
        if (m1Var == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        m1Var.B.setVisibility(8);
        v72.m1 m1Var2 = this.K;
        if (m1Var2 == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        m1Var2.f379858h.setVisibility(0);
        v72.m1 m1Var3 = this.K;
        if (m1Var3 == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        m1Var3.f379853c.setVisibility(8);
        this.M = 1;
    }

    public final void U() {
        l35 l35Var;
        tb2.e eVar = this.H;
        double d16 = ((c5) eVar.a(c5.class)).f443639f;
        if (d16 <= 0.0d) {
            v72.m1 m1Var = this.K;
            if (m1Var == null) {
                kotlin.jvm.internal.o.o("uiBinding");
                throw null;
            }
            m1Var.f379864n.setVisibility(0);
            v72.m1 m1Var2 = this.K;
            if (m1Var2 == null) {
                kotlin.jvm.internal.o.o("uiBinding");
                throw null;
            }
            m1Var2.f379865o.setVisibility(4);
        } else {
            v72.m1 m1Var3 = this.K;
            if (m1Var3 == null) {
                kotlin.jvm.internal.o.o("uiBinding");
                throw null;
            }
            m1Var3.f379864n.setVisibility(8);
            v72.m1 m1Var4 = this.K;
            if (m1Var4 == null) {
                kotlin.jvm.internal.o.o("uiBinding");
                throw null;
            }
            m1Var4.f379865o.setVisibility(0);
        }
        v72.m1 m1Var5 = this.K;
        if (m1Var5 == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        m1Var5.f379874x.setText(String.valueOf(d16));
        na4 na4Var = ((d4) eVar.a(d4.class)).T;
        if (na4Var != null && (l35Var = na4Var.f405538g) != null) {
            v72.m1 m1Var6 = this.K;
            if (m1Var6 == null) {
                kotlin.jvm.internal.o.o("uiBinding");
                throw null;
            }
            m1Var6.f379869s.setText(this.f111497e.getResources().getString(R.string.mlj, Integer.valueOf(l35Var.f403718d)));
            v72.m1 m1Var7 = this.K;
            if (m1Var7 == null) {
                kotlin.jvm.internal.o.o("uiBinding");
                throw null;
            }
            m1Var7.f379855e.setText(String.valueOf(l35Var.f403720f));
        }
        na4 na4Var2 = ((d4) eVar.a(d4.class)).T;
        this.L = na4Var2 != null ? na4Var2.f405538g : null;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public View j() {
        WeImageView weImageView = new WeImageView(this.f111497e);
        weImageView.setIconColor(weImageView.getContext().getResources().getColor(R.color.FG_0));
        weImageView.setLayoutParams(new ViewGroup.LayoutParams(is4.a.b(weImageView.getContext(), 24), is4.a.b(weImageView.getContext(), 24)));
        weImageView.setImageResource(R.raw.finder_live_view_setting_icon);
        return weImageView;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public int n() {
        return R.layout.dsg;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/mic/panel/FinderLiveRequestPayMicPanel", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        v72.m1 m1Var = this.K;
        if (m1Var == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        int id6 = m1Var.f379867q.getId();
        if (numValueOf != null && numValueOf.intValue() == id6) {
            com.tencent.mm.plugin.finder.live.widget.d0.h(this, false, 1, null);
        } else {
            v72.m1 m1Var2 = this.K;
            if (m1Var2 == null) {
                kotlin.jvm.internal.o.o("uiBinding");
                throw null;
            }
            int id7 = m1Var2.f379872v.getId();
            if (numValueOf != null && numValueOf.intValue() == id7) {
                H();
            } else {
                v72.m1 m1Var3 = this.K;
                if (m1Var3 == null) {
                    kotlin.jvm.internal.o.o("uiBinding");
                    throw null;
                }
                int id8 = m1Var3.A.getId();
                if (numValueOf != null && numValueOf.intValue() == id8) {
                    v72.m1 m1Var4 = this.K;
                    if (m1Var4 == null) {
                        kotlin.jvm.internal.o.o("uiBinding");
                        throw null;
                    }
                    m1Var4.B.setVisibility(0);
                    v72.m1 m1Var5 = this.K;
                    if (m1Var5 == null) {
                        kotlin.jvm.internal.o.o("uiBinding");
                        throw null;
                    }
                    m1Var5.f379858h.setVisibility(8);
                    v72.m1 m1Var6 = this.K;
                    if (m1Var6 == null) {
                        kotlin.jvm.internal.o.o("uiBinding");
                        throw null;
                    }
                    m1Var6.f379853c.setVisibility(8);
                    this.M = 2;
                } else {
                    v72.m1 m1Var7 = this.K;
                    if (m1Var7 == null) {
                        kotlin.jvm.internal.o.o("uiBinding");
                        throw null;
                    }
                    int id9 = m1Var7.f379857g.getId();
                    if (numValueOf != null && numValueOf.intValue() == id9) {
                        T();
                    } else {
                        v72.m1 m1Var8 = this.K;
                        if (m1Var8 == null) {
                            kotlin.jvm.internal.o.o("uiBinding");
                            throw null;
                        }
                        int id10 = m1Var8.f379852b.getId();
                        if (numValueOf != null && numValueOf.intValue() == id10) {
                            v72.m1 m1Var9 = this.K;
                            if (m1Var9 == null) {
                                kotlin.jvm.internal.o.o("uiBinding");
                                throw null;
                            }
                            m1Var9.B.setVisibility(8);
                            v72.m1 m1Var10 = this.K;
                            if (m1Var10 == null) {
                                kotlin.jvm.internal.o.o("uiBinding");
                                throw null;
                            }
                            m1Var10.f379858h.setVisibility(8);
                            v72.m1 m1Var11 = this.K;
                            if (m1Var11 == null) {
                                kotlin.jvm.internal.o.o("uiBinding");
                                throw null;
                            }
                            m1Var11.f379853c.setVisibility(0);
                            this.M = 3;
                        } else {
                            v72.m1 m1Var12 = this.K;
                            if (m1Var12 == null) {
                                kotlin.jvm.internal.o.o("uiBinding");
                                throw null;
                            }
                            int id11 = m1Var12.f379865o.getId();
                            Context context = this.f111497e;
                            tb2.e eVar = this.H;
                            if (numValueOf != null && numValueOf.intValue() == id11) {
                                FinderJumpInfo finderJumpInfo = ((c5) eVar.a(c5.class)).f443642i;
                                if (finderJumpInfo != null) {
                                    ((f5) bv4.n0.c(f5.class)).getClass();
                                    kotlin.jvm.internal.o.g(context, "context");
                                    y42.t2 t2Var = y42.t2.f429717a;
                                    y42.l0 l0Var = new y42.l0(finderJumpInfo);
                                    l0Var.f429624n = 0;
                                    y42.t2.g(t2Var, context, l0Var, 0, null, 8, null);
                                }
                            } else {
                                v72.m1 m1Var13 = this.K;
                                if (m1Var13 == null) {
                                    kotlin.jvm.internal.o.o("uiBinding");
                                    throw null;
                                }
                                int id12 = m1Var13.f379854d.getId();
                                if (numValueOf != null && numValueOf.intValue() == id12) {
                                    this.N = true;
                                    l35 l35Var = this.L;
                                    na4 na4Var = ((d4) eVar.a(d4.class)).T;
                                    l35 l35Var2 = na4Var != null ? na4Var.f405538g : null;
                                    if (l35Var != null && l35Var2 != null && ((d4) eVar.a(d4.class)).n4(l35Var, l35Var2)) {
                                        Context context2 = a3.f181960a;
                                        u7.makeText(context2, context2.getResources().getString(R.string.mki), 0).show();
                                        U();
                                        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/mic/panel/FinderLiveRequestPayMicPanel", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                                        return;
                                    }
                                    k4 k4Var = k4.f304092a;
                                    Context context3 = this.f111497e;
                                    tb2.e eVarS0 = this.f433229J.S0();
                                    String string = context.getString(R.string.ec6);
                                    kotlin.jvm.internal.o.f(string, "getString(...)");
                                    String string2 = context.getString(R.string.f47711ec4);
                                    kotlin.jvm.internal.o.f(string2, "getString(...)");
                                    if (k4Var.D(context3, eVarS0, string, string2, new v1(this))) {
                                        com.tencent.mm.plugin.finder.live.widget.d0.h(this, false, 1, null);
                                        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/mic/panel/FinderLiveRequestPayMicPanel", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                                        return;
                                    }
                                    Q();
                                }
                            }
                        }
                    }
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/mic/panel/FinderLiveRequestPayMicPanel", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public int q() {
        return 8;
    }
}
