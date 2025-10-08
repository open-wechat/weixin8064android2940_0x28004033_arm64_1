package zl4;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wenote.model.nativenote.manager.WXRTEditText;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import tl4.n0;

/* loaded from: classes13.dex */
public abstract class u extends a {

    /* renamed from: w */
    public static final int f446240w;

    /* renamed from: x */
    public static final int f446241x;

    /* renamed from: f */
    public final ImageView f446242f;

    /* renamed from: g */
    public final WXRTEditText f446243g;

    /* renamed from: h */
    public final WXRTEditText f446244h;

    /* renamed from: i */
    public final LinearLayout f446245i;

    /* renamed from: m */
    public final TextView f446246m;

    /* renamed from: n */
    public final TextView f446247n;

    /* renamed from: o */
    public final ImageView f446248o;

    /* renamed from: p */
    public final View f446249p;

    /* renamed from: q */
    public final LinearLayout f446250q;

    /* renamed from: r */
    public final LinearLayout f446251r;

    /* renamed from: s */
    public final LinearLayout f446252s;

    /* renamed from: t */
    public final LinearLayout f446253t;

    /* renamed from: u */
    public final LinearLayout f446254u;

    /* renamed from: v */
    public final View.OnClickListener f446255v;

    static {
        float f16 = Resources.getSystem().getDisplayMetrics().density;
        f446240w = Resources.getSystem().getDisplayMetrics().widthPixels;
        f446241x = (int) ((f16 * 40.0f) + 0.5f);
    }

    public u(View view, n0 n0Var, tl4.d dVar) {
        super(view, n0Var, dVar);
        this.f446255v = new y(this);
        this.f446242f = (ImageView) view.findViewById(R.id.d67);
        this.f446249p = view.findViewById(R.id.oy4);
        this.f446245i = (LinearLayout) view.findViewById(R.id.kea);
        this.f446250q = (LinearLayout) view.findViewById(R.id.kf3);
        TextView textView = (TextView) view.findViewById(R.id.keb);
        this.f446246m = textView;
        TextView textView2 = (TextView) view.findViewById(R.id.ke9);
        this.f446247n = textView2;
        this.f446248o = (ImageView) view.findViewById(R.id.ke_);
        textView.setTextSize(16.0f);
        textView2.setTextSize(12.0f);
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.kf1);
        this.f446251r = linearLayout;
        linearLayout.setVisibility(8);
        ((LinearLayout) view.findViewById(R.id.keu)).setVisibility(8);
        LinearLayout linearLayout2 = (LinearLayout) view.findViewById(R.id.ke8);
        this.f446253t = linearLayout2;
        linearLayout2.setVisibility(8);
        LinearLayout linearLayout3 = (LinearLayout) view.findViewById(R.id.kmx);
        this.f446254u = linearLayout3;
        linearLayout3.setBackgroundColor(1347529272);
        linearLayout3.setVisibility(8);
        linearLayout3.setOnClickListener(new v(this));
        LinearLayout linearLayout4 = (LinearLayout) view.findViewById(R.id.kn7);
        linearLayout4.setBackgroundColor(1347529272);
        linearLayout4.setVisibility(4);
        LinearLayout linearLayout5 = (LinearLayout) view.findViewById(R.id.kn1);
        linearLayout5.setBackgroundColor(1347529272);
        linearLayout5.setVisibility(4);
        LinearLayout linearLayout6 = (LinearLayout) view.findViewById(R.id.d77);
        this.f446252s = linearLayout6;
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) linearLayout6.getLayoutParams();
        layoutParams.width = f446240w - f446241x;
        layoutParams.height = -2;
        linearLayout6.setLayoutParams(layoutParams);
        WXRTEditText wXRTEditText = (WXRTEditText) view.findViewById(R.id.azq);
        this.f446244h = wXRTEditText;
        WXRTEditText wXRTEditText2 = (WXRTEditText) view.findViewById(R.id.azt);
        this.f446243g = wXRTEditText2;
        ((LinearLayout) view.findViewById(R.id.azr)).setOnClickListener(new w(this));
        ((LinearLayout) view.findViewById(R.id.azu)).setOnClickListener(new x(this));
        wXRTEditText.setEditTextType(2);
        wXRTEditText2.setEditTextType(1);
        wXRTEditText2.F = this;
        wXRTEditText.F = this;
        if (n0Var.f365683q != 2 || !this.f446193d.f365684r) {
            wXRTEditText.setKeyListener(null);
            wXRTEditText.setEnabled(false);
            wXRTEditText.setFocusable(false);
            wXRTEditText2.setKeyListener(null);
            wXRTEditText2.setEnabled(false);
            wXRTEditText2.setFocusable(false);
        }
        this.f446193d.k(wXRTEditText2);
        this.f446193d.k(wXRTEditText);
    }

    @Override // zl4.a
    public void i(pl4.c cVar, final int i16, int i17) {
        m2.j("Micromsg.NoteOtherItemHolder", "ImageItemHolder position is " + getLayoutPosition(), null);
        WXRTEditText wXRTEditText = this.f446243g;
        wXRTEditText.setPosInDataList(i16);
        WXRTEditText wXRTEditText2 = this.f446244h;
        wXRTEditText2.setPosInDataList(i16);
        if (ul4.u.M) {
            ul4.u.h().G(l(this.itemView), this.itemView, false);
        }
        cVar.f328358d = wXRTEditText;
        cVar.f328359e = wXRTEditText2;
        cVar.f328360f = null;
        n(cVar);
        LinearLayout linearLayout = this.f446245i;
        if (linearLayout.getVisibility() == 0) {
            if (cVar.f328363i) {
                linearLayout.setBackgroundResource(R.drawable.bbg);
            } else {
                linearLayout.setBackgroundResource(R.drawable.bbf);
            }
        }
        if (j() != null) {
            int iH = h();
            View viewJ = j();
            Context context = viewJ.getContext();
            if (iH == 20) {
                viewJ.setContentDescription(context.getResources().getString(R.string.l_r));
                context.getResources().getString(R.string.l_r);
            } else if (iH == 30) {
                viewJ.setContentDescription(context.getResources().getString(R.string.b1n));
                context.getResources().getString(R.string.b1n);
            } else if (iH == -3) {
                viewJ.setContentDescription(context.getResources().getString(R.string.fw9));
                context.getResources().getString(R.string.fw9);
            } else if (iH == -2) {
                viewJ.setContentDescription(context.getResources().getString(R.string.aot));
                context.getResources().getString(R.string.aot);
            } else if (iH == 2) {
                viewJ.setContentDescription(context.getResources().getString(R.string.h_f));
                context.getResources().getString(R.string.h_f);
            } else if (iH == 3) {
                viewJ.setContentDescription(context.getResources().getString(R.string.h_g));
                context.getResources().getString(R.string.h_g);
            } else if (iH == 4) {
                viewJ.setContentDescription(context.getResources().getString(R.string.l_s));
                context.getResources().getString(R.string.l_s);
            } else if (iH == 5) {
                viewJ.setContentDescription(context.getResources().getString(R.string.h_e));
                context.getResources().getString(R.string.h_e);
            } else if (iH == 6) {
                viewJ.setContentDescription(context.getResources().getString(R.string.l_r));
                context.getResources().getString(R.string.l_r);
            }
        }
        View viewK = k();
        if (viewK != null) {
            viewK.setOnLongClickListener(new View.OnLongClickListener() { // from class: zl4.u$$a
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    Object obj = new Object();
                    ArrayList arrayList = new ArrayList();
                    int i18 = i16;
                    arrayList.add(Integer.valueOf(i18));
                    arrayList.add(view);
                    Object[] array = arrayList.toArray();
                    arrayList.clear();
                    ie0.a.b("com/tencent/mm/plugin/wenote/ui/nativenote/itemholder/NoteOtherItemHolder", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", obj, array);
                    Object obj2 = new Object();
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(Integer.valueOf(i18));
                    arrayList2.add(view);
                    Object[] array2 = arrayList2.toArray();
                    arrayList2.clear();
                    ie0.a.b("com/tencent/mm/plugin/wenote/ui/nativenote/itemholder/NoteOtherItemHolder", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", obj2, array2);
                    ul4.u.h().y(i18, 0, i18, 0);
                    ul4.u.h().w();
                    ie0.a.i(true, new Object(), "com/tencent/mm/plugin/wenote/ui/nativenote/itemholder/NoteOtherItemHolder", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
                    ie0.a.i(true, new Object(), "com/tencent/mm/plugin/wenote/ui/nativenote/itemholder/NoteOtherItemHolder", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
                    return true;
                }
            });
        }
    }

    public View j() {
        return null;
    }

    public View k() {
        return null;
    }

    public ul4.d l(View view) {
        return ul4.v.a(view);
    }

    public void n(pl4.c cVar) {
        boolean z16 = cVar.f328356b;
        WXRTEditText wXRTEditText = this.f446244h;
        WXRTEditText wXRTEditText2 = this.f446243g;
        if (z16) {
            if (cVar.f328362h) {
                wXRTEditText2.requestFocus();
                return;
            } else {
                wXRTEditText.requestFocus();
                return;
            }
        }
        if (wXRTEditText2.hasFocus()) {
            wXRTEditText2.clearFocus();
        }
        if (wXRTEditText.hasFocus()) {
            wXRTEditText.clearFocus();
        }
    }
}
