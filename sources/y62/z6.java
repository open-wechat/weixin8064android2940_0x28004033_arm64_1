package y62;

import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.view.MMPAGView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import wq4.mp3;
import wq4.rx3;

/* loaded from: classes3.dex */
public final class z6 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j7 f432308d;

    public z6(j7 j7Var) {
        this.f432308d = j7Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        Object objG;
        TextView textView;
        LinkedList list;
        mp3 mp3Var;
        TextView textView2;
        WeImageView weImageView;
        rx3 rx3Var = (rx3) obj;
        j7 j7Var = this.f432308d;
        String str = j7Var.f430970m;
        StringBuilder sb6 = new StringBuilder("update card info:");
        if (rx3Var == null || (objG = ah0.b0.g(rx3Var)) == null) {
            objG = "null";
        }
        sb6.append(objG);
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        if (rx3Var == null || rx3Var.getBoolean(8)) {
            j7Var.f430980s = rx3Var;
            j7Var.a4(y5.f432236m);
            return;
        }
        boolean zV3 = j7Var.V3(rx3Var);
        String str2 = j7Var.f430970m;
        if (zV3) {
            StringBuilder sb7 = new StringBuilder("client has close task:");
            rx3 rx3Var2 = j7Var.f430980s;
            sb7.append(rx3Var2 != null ? rx3Var2.getString(5) : null);
            sb7.append(", dont show");
            com.tencent.mm.sdk.platformtools.m2.j(str2, sb7.toString(), null);
            return;
        }
        j7Var.a4(y5.f432236m);
        j7Var.f430980s = rx3Var;
        ld2.u.i(j7Var, kotlinx.coroutines.p1.f293216c, kotlinx.coroutines.z0.DEFAULT, new i6(j7Var, null));
        View viewG3 = j7Var.G3(R.id.f41191f00, R.id.ezz);
        j7Var.f430972o = viewG3;
        j7Var.f430973p = viewG3 != null ? (TextView) viewG3.findViewById(R.id.f0_) : null;
        View view = j7Var.f430972o;
        j7Var.f430976q = view != null ? (TextView) view.findViewById(R.id.f0a) : null;
        View view2 = j7Var.f430972o;
        j7Var.f430978r = view2 != null ? (ScrollView) view2.findViewById(R.id.f07) : null;
        View view3 = j7Var.f430972o;
        j7Var.A = view3 != null ? view3.findViewById(R.id.f0g) : null;
        View view4 = j7Var.f430972o;
        j7Var.C = view4 != null ? view4.findViewById(R.id.f0h) : null;
        View view5 = j7Var.f430972o;
        j7Var.D = view5 != null ? (TextView) view5.findViewById(R.id.f0c) : null;
        View view6 = j7Var.f430972o;
        j7Var.H = view6 != null ? (MMPAGView) view6.findViewById(R.id.f0i) : null;
        View view7 = j7Var.f430972o;
        j7Var.E = view7 != null ? (TextView) view7.findViewById(R.id.f0k) : null;
        View view8 = j7Var.f430972o;
        j7Var.B = view8 != null ? view8.findViewById(R.id.f0d) : null;
        View view9 = j7Var.f430972o;
        j7Var.I = view9 != null ? view9.findViewById(R.id.f08) : null;
        View view10 = j7Var.f430972o;
        j7Var.K = view10 != null ? view10.findViewById(R.id.f06) : null;
        View view11 = j7Var.f430972o;
        j7Var.F = view11 != null ? (TextView) view11.findViewById(R.id.f0f) : null;
        View view12 = j7Var.f430972o;
        j7Var.G = view12 != null ? (TextView) view12.findViewById(R.id.f0l) : null;
        View view13 = j7Var.f430972o;
        j7Var.f430968J = view13 != null ? (ImageView) view13.findViewById(R.id.f0b) : null;
        View view14 = j7Var.f430972o;
        j7Var.L = view14 != null ? (TextView) view14.findViewById(R.id.f0e) : null;
        View view15 = j7Var.f430972o;
        j7Var.M = view15 != null ? (TextView) view15.findViewById(R.id.f09) : null;
        View view16 = j7Var.f430972o;
        if (view16 != null) {
        }
        View view17 = j7Var.f430972o;
        j7Var.N = view17 != null ? view17.findViewById(R.id.q5_) : null;
        View view18 = j7Var.f430972o;
        j7Var.P = view18 != null ? (TextView) view18.findViewById(R.id.q5c) : null;
        View view19 = j7Var.f430972o;
        j7Var.Q = view19 != null ? (TextView) view19.findViewById(R.id.q5d) : null;
        View view20 = j7Var.f430972o;
        j7Var.R = view20 != null ? view20.findViewById(R.id.q59) : null;
        View view21 = j7Var.f430972o;
        j7Var.S = view21 != null ? view21.findViewById(R.id.q5a) : null;
        View view22 = j7Var.f430972o;
        j7Var.T = view22 != null ? (WeImageView) view22.findViewById(R.id.q58) : null;
        View view23 = j7Var.f430972o;
        j7Var.U = view23 != null ? view23.findViewById(R.id.q57) : null;
        View view24 = j7Var.f430972o;
        j7Var.V = view24 != null ? (ViewGroup) view24.findViewById(R.id.ltm) : null;
        View view25 = j7Var.f430972o;
        j7Var.W = view25 != null ? (ViewGroup) view25.findViewById(R.id.ltl) : null;
        Bitmap bitmap = (Bitmap) qb2.nc.f334710v.get("15_#FFDA98");
        if (bitmap != null && (weImageView = j7Var.T) != null) {
            weImageView.setImageBitmap(bitmap);
        }
        s65.k2 k2Var = s65.k2.f352543a;
        s65.i2[] i2VarArr = s65.i2.f352507d;
        MMPAGView mMPAGView = j7Var.H;
        if (mMPAGView != null) {
            mMPAGView.o(x52.nl.f420402a.a(s65.x5.A1));
        }
        MMPAGView mMPAGView2 = j7Var.H;
        if (mMPAGView2 != null) {
            mMPAGView2.setComposition(j7Var.f430971n);
        }
        MMPAGView mMPAGView3 = j7Var.H;
        if (mMPAGView3 != null) {
            mMPAGView3.setRepeatCount(-1);
        }
        MMPAGView mMPAGView4 = j7Var.H;
        if (mMPAGView4 != null) {
            mMPAGView4.setScaleMode(3);
        }
        TextView textView3 = j7Var.M;
        if (textView3 != null) {
            textView3.setTextSize(1, 14.0f);
        }
        TextView textView4 = j7Var.f430973p;
        if (textView4 != null) {
            textView4.setTextSize(1, 14.0f);
        }
        TextView textView5 = j7Var.f430976q;
        if (textView5 != null) {
            textView5.setTextSize(1, 14.0f);
        }
        TextView textView6 = j7Var.L;
        if (textView6 != null) {
            textView6.setTextSize(1, 14.0f);
        }
        TextView textView7 = j7Var.F;
        if (textView7 != null) {
            textView7.setTextSize(1, 14.0f);
        }
        TextView textView8 = j7Var.D;
        if (textView8 != null) {
            textView8.setTextSize(1, 14.0f);
        }
        TextView textView9 = j7Var.E;
        if (textView9 != null) {
            textView9.setTextSize(1, 14.0f);
        }
        TextView textView10 = j7Var.G;
        if (textView10 != null) {
            textView10.setTextSize(1, 14.0f);
        }
        TextView textView11 = j7Var.P;
        if (textView11 != null) {
            textView11.setTextSize(1, 14.0f);
        }
        TextView textView12 = j7Var.Q;
        if (textView12 != null) {
            textView12.setTextSize(1, 14.0f);
        }
        View view26 = j7Var.A;
        if (view26 != null) {
            view26.setOnClickListener((View.OnClickListener) ((oh5.n) j7Var.f430981s1).getValue());
        }
        View view27 = j7Var.K;
        if (view27 != null) {
            view27.setOnClickListener(new k6(j7Var));
        }
        rx3 rx3Var3 = j7Var.f430980s;
        if (rx3Var3 != null && (list = rx3Var3.getList(2)) != null && (mp3Var = (mp3) ph5.n0.X(list)) != null) {
            z52.h hVar = (z52.h) qb2.w6.f335066d.get(mp3Var.getString(0));
            ImageView imageView = j7Var.f430968J;
            if (imageView != null) {
                View view28 = j7Var.R;
                if (view28 != null) {
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(0);
                    Collections.reverse(arrayList);
                    ie0.a.d(view28, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/controller/GiftFundingCardController", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view28.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(view28, "com/tencent/mm/plugin/finder/live/controller/GiftFundingCardController", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                imageView.setVisibility(0);
                WeImageView weImageView2 = j7Var.T;
                if (weImageView2 != null) {
                    weImageView2.setVisibility(8);
                }
                if (mp3Var.getInteger(3) == 1) {
                    imageView.setVisibility(8);
                    TextView textView13 = j7Var.L;
                    if (textView13 != null) {
                        textView13.setText((hVar != null ? Integer.valueOf((int) hVar.field_price) : "").toString());
                    }
                } else if (mp3Var.getInteger(3) == 2) {
                    View view29 = j7Var.R;
                    if (view29 != null) {
                        ArrayList arrayList2 = new ArrayList();
                        ThreadLocal threadLocal2 = je0.c.f279565a;
                        arrayList2.add(8);
                        Collections.reverse(arrayList2);
                        ie0.a.d(view29, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/controller/GiftFundingCardController", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        view29.setVisibility(((Integer) arrayList2.get(0)).intValue());
                        ie0.a.f(view29, "com/tencent/mm/plugin/finder/live/controller/GiftFundingCardController", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                    WeImageView weImageView3 = j7Var.T;
                    if (weImageView3 != null) {
                        weImageView3.setVisibility(0);
                    }
                    imageView.setVisibility(8);
                } else {
                    TextView textView14 = j7Var.L;
                    if (textView14 != null) {
                        textView14.setText((hVar != null ? Integer.valueOf((int) hVar.field_price) : "").toString());
                    }
                    oe2.m1 m1Var = new oe2.m1((ij0.e) ((oh5.n) ((oe2.p3) ((oe2.r4) d05.u.f207372a.e(pp2.f5.class).c(oe2.r4.class))).H).getValue());
                    String str3 = hVar != null ? hVar.field_thumbnailFileUrl : null;
                    if (str3 == null) {
                        str3 = "";
                    }
                    gj0.c cVarA = m1Var.a(new oe2.z3(str3, f40.f119622f));
                    cVarA.f247285d = new m6(imageView);
                    cVarA.f();
                }
            }
            TextView textView15 = j7Var.F;
            if (textView15 != null) {
                StringBuilder sb8 = new StringBuilder();
                sb8.append(mp3Var.getInteger(2));
                sb8.append(' ');
                textView15.setText(sb8.toString());
            }
            TextView textView16 = j7Var.G;
            if (textView16 != null) {
                StringBuilder sb9 = new StringBuilder();
                sb9.append(mp3Var.getInteger(1));
                sb9.append(' ');
                textView16.setText(sb9.toString());
            }
            int integer = mp3Var.getInteger(3);
            if (integer == 0) {
                TextView textView17 = j7Var.Q;
                if (textView17 != null) {
                    textView17.setText(j7Var.B3().getString(R.string.li_));
                }
            } else {
                if ((integer == 1 || integer == 2) && (textView2 = j7Var.Q) != null) {
                    textView2.setText(j7Var.B3().getString(R.string.lia));
                }
            }
            if (mp3Var.getInteger(1) > 999) {
                WeImageView weImageView4 = j7Var.T;
                if (weImageView4 != null) {
                    md2.k4.f304092a.Q2(weImageView4);
                    ViewGroup viewGroup = j7Var.V;
                    if (viewGroup != null) {
                        viewGroup.addView(weImageView4);
                    }
                }
                ImageView imageView2 = j7Var.f430968J;
                if (imageView2 != null) {
                    md2.k4.f304092a.Q2(imageView2);
                    ViewGroup viewGroup2 = j7Var.V;
                    if (viewGroup2 != null) {
                        viewGroup2.addView(imageView2);
                    }
                }
                ViewGroup viewGroup3 = j7Var.V;
                if (viewGroup3 != null) {
                    viewGroup3.setVisibility(0);
                }
                ViewGroup viewGroup4 = j7Var.W;
                if (viewGroup4 != null) {
                    viewGroup4.setVisibility(8);
                }
            } else {
                WeImageView weImageView5 = j7Var.T;
                if (weImageView5 != null) {
                    md2.k4.f304092a.Q2(weImageView5);
                    ViewGroup viewGroup5 = j7Var.W;
                    if (viewGroup5 != null) {
                        viewGroup5.addView(weImageView5);
                    }
                }
                ImageView imageView3 = j7Var.f430968J;
                if (imageView3 != null) {
                    md2.k4.f304092a.Q2(imageView3);
                    ViewGroup viewGroup6 = j7Var.W;
                    if (viewGroup6 != null) {
                        viewGroup6.addView(imageView3);
                    }
                }
                ViewGroup viewGroup7 = j7Var.V;
                if (viewGroup7 != null) {
                    viewGroup7.setVisibility(8);
                }
                ViewGroup viewGroup8 = j7Var.W;
                if (viewGroup8 != null) {
                    viewGroup8.setVisibility(0);
                }
            }
        }
        rx3 rx3Var4 = j7Var.f430980s;
        if (rx3Var4 != null && (textView = j7Var.E) != null) {
            String string = rx3Var4.getString(3);
            j7Var.b4(textView, string != null ? string : "", 5000L, true);
        }
        ah0.v.T(100L, new n6(j7Var));
        TextView textView18 = j7Var.f430973p;
        if (textView18 != null) {
            textView18.setTextColor(j7Var.Q3());
        }
        TextView textView19 = j7Var.f430976q;
        if (textView19 != null) {
            textView19.setTextColor(j7Var.Q3());
        }
        View view30 = j7Var.f430972o;
        if (view30 != null) {
            com.tencent.mm.sdk.platformtools.m2.j(str2, "visibleBarrier new, view = " + view30.hashCode(), null);
            d72.c0 c0Var = new d72.c0(view30, j7Var);
            j7Var.f430979r1 = c0Var;
            j7Var.f208505i = new o6(c0Var);
        }
        View view31 = j7Var.K;
        if (view31 != null) {
            md2.k4.b3(md2.k4.f304092a, view31, 0, 0, 6, null);
        }
        View view32 = j7Var.f430972o;
        if (view32 != null) {
            view32.setOnClickListener(p6.f431462d);
        }
        j7Var.Y3();
        j7Var.a4(y5.f432230d);
        com.tencent.mm.sdk.platformtools.m2.j(str2, "[tryToShow] showCard", null);
        ct ctVar = (ct) j7Var.controller(ct.class);
        if (ctVar != null) {
            ctVar.R3(j7Var);
        }
        j7 j7Var2 = this.f432308d;
        ld2.u.p(j7Var2, kotlinx.coroutines.internal.b0.f293133a, null, new y6(j7Var2, null), 2, null);
    }
}
