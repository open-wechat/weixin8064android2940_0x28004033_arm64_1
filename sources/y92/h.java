package y92;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class h extends com.tencent.mm.plugin.finder.live.widget.f implements View.OnClickListener {

    /* renamed from: h */
    public final di5.l f433027h;

    /* renamed from: i */
    public v72.z f433028i;

    /* renamed from: m */
    public int f433029m;

    /* renamed from: n */
    public int f433030n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(Context context, di5.l onAcceptWayChange) {
        super(context, false, null, false, 14, null);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(onAcceptWayChange, "onAcceptWayChange");
        this.f433027h = onAcceptWayChange;
        boolean z16 = true;
        this.f433029m = 1;
        ViewGroup.LayoutParams layoutParams = this.f111735g.f389043d.getLayoutParams();
        if (layoutParams != null) {
            Point pointB = nk.b(a3.f181960a);
            int i16 = pointB.x;
            int i17 = pointB.y;
            System.nanoTime();
            if (!oj.y() && !oj.Q() && !oj.A()) {
                z16 = false;
            }
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            if (!z16) {
                i17 = i17 >= i16 ? i17 : i16;
            }
            layoutParams.height = i17 / 2;
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public View b() {
        return g();
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public int h() {
        return R.layout.auf;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public String l() throws Resources.NotFoundException {
        String string = this.f111732d.getResources().getString(R.string.dvv);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return string;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void m(View rootView) {
        kotlin.jvm.internal.o.g(rootView, "rootView");
        int i16 = R.id.nm;
        WeImageView weImageView = (WeImageView) q5.b.a(rootView, R.id.nm);
        if (weImageView != null) {
            i16 = R.id.tk;
            ConstraintLayout constraintLayout = (ConstraintLayout) q5.b.a(rootView, R.id.tk);
            if (constraintLayout != null) {
                i16 = R.id.a98;
                WeImageView weImageView2 = (WeImageView) q5.b.a(rootView, R.id.a98);
                if (weImageView2 != null) {
                    i16 = R.id.a99;
                    ConstraintLayout constraintLayout2 = (ConstraintLayout) q5.b.a(rootView, R.id.a99);
                    if (constraintLayout2 != null) {
                        i16 = R.id.jjo;
                        TextView textView = (TextView) q5.b.a(rootView, R.id.jjo);
                        if (textView != null) {
                            this.f433028i = new v72.z((LinearLayout) rootView, weImageView, constraintLayout, weImageView2, constraintLayout2, textView);
                            constraintLayout.setOnClickListener(this);
                            v72.z zVar = this.f433028i;
                            if (zVar != null) {
                                zVar.f380004e.setOnClickListener(this);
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
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i16)));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/mic/panel/FinderLiveMicAcceptWayWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        v72.z zVar = this.f433028i;
        if (zVar == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        int id6 = zVar.f380002c.getId();
        qa2.s sVar = qa2.s.f334078a;
        if (numValueOf != null && numValueOf.intValue() == id6) {
            qa2.s.b(sVar, yc2.m2.B, "1", null, 0, 0, 28, null);
            this.f433029m = 1;
        } else {
            v72.z zVar2 = this.f433028i;
            if (zVar2 == null) {
                kotlin.jvm.internal.o.o("uiBinding");
                throw null;
            }
            int id7 = zVar2.f380004e.getId();
            if (numValueOf != null && numValueOf.intValue() == id7) {
                qa2.s.b(sVar, yc2.m2.B, "2", null, 0, 0, 28, null);
                this.f433029m = 2;
            }
        }
        w(this.f433029m);
        a();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/mic/panel/FinderLiveMicAcceptWayWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void q() {
        w(this.f433029m);
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void s() {
        a();
        w(this.f433029m);
    }

    public final void w(int i16) {
        int i17;
        int i18 = this.f433030n;
        if (i16 == 1) {
            Pattern pattern = ah0.v.f3296a;
            i17 = i18 & (-17);
        } else {
            Pattern pattern2 = ah0.v.f3296a;
            i17 = i18 | 16;
        }
        this.f433027h.invoke(Integer.valueOf(i17));
    }

    public final void x(int i16) {
        this.f433030n = i16;
        int i17 = ah0.v.y(i16, 16) ? 2 : 1;
        this.f433029m = i17;
        if (i17 == 2) {
            v72.z zVar = this.f433028i;
            if (zVar == null) {
                kotlin.jvm.internal.o.o("uiBinding");
                throw null;
            }
            zVar.f380003d.setVisibility(0);
            v72.z zVar2 = this.f433028i;
            if (zVar2 == null) {
                kotlin.jvm.internal.o.o("uiBinding");
                throw null;
            }
            zVar2.f380001b.setVisibility(8);
        } else {
            v72.z zVar3 = this.f433028i;
            if (zVar3 == null) {
                kotlin.jvm.internal.o.o("uiBinding");
                throw null;
            }
            zVar3.f380003d.setVisibility(8);
            v72.z zVar4 = this.f433028i;
            if (zVar4 == null) {
                kotlin.jvm.internal.o.o("uiBinding");
                throw null;
            }
            zVar4.f380001b.setVisibility(0);
        }
        u();
    }
}
