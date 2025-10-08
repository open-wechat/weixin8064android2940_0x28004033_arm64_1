package zo0;

import android.content.Context;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewpager.widget.ViewPager;
import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.movie_composing.MovieComposingUI;
import com.tencent.mm.mj_publisher.finder.movie_composing.widgets.MJSlidingTabLayout;
import com.tencent.mm.mj_publisher.finder.widgets.MJEditText;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import g4.e1;
import g4.o1;
import g4.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;

/* loaded from: classes12.dex */
public abstract class t extends com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.y {
    public final int L;
    public final int M;
    public final int N;
    public final oh5.g P;
    public final oh5.g Q;
    public final oh5.g R;
    public final oh5.g S;
    public final oh5.g T;
    public final oh5.g U;
    public final oh5.g V;
    public final oh5.g W;

    /* renamed from: l1 */
    public final r f446487l1;

    /* renamed from: p0 */
    public final oh5.g f446488p0;

    /* renamed from: p1 */
    public f f446489p1;

    /* renamed from: q1 */
    public e f446490q1;

    /* renamed from: x0 */
    public final oh5.g f446491x0;

    /* renamed from: y0 */
    public final ArrayList f446492y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        this.L = js4.m.a(context).getDimensionPixelSize(R.dimen.agt);
        this.M = js4.m.a(context).getDimensionPixelSize(R.dimen.agk);
        this.N = js4.m.a(context).getDimensionPixelSize(R.dimen.ago);
        this.P = oh5.h.a(new q(this));
        this.Q = oh5.h.a(new s(this));
        this.R = oh5.h.a(new i(this));
        this.S = oh5.h.a(new j(this));
        this.T = oh5.h.a(new p(this));
        this.U = oh5.h.a(new o(this));
        this.V = oh5.h.a(new h(this));
        this.W = oh5.h.a(new k(this));
        this.f446488p0 = oh5.h.a(new n(this));
        this.f446491x0 = oh5.h.a(new g(this));
        this.f446492y0 = new ArrayList();
        this.f446487l1 = new r(this);
    }

    private final e getInitTabPage() {
        e eVar = e.f446465e;
        e eVar2 = (e) j("key_open_page", eVar);
        return eVar2 == null ? eVar : eVar2;
    }

    private final MJSlidingTabLayout getTabLayout() {
        Object value = ((oh5.n) this.P).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (MJSlidingTabLayout) value;
    }

    public final ViewPager getViewPager() {
        Object value = ((oh5.n) this.Q).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (ViewPager) value;
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.y
    public void D(int i16, int i17) {
        if (i17 != 0) {
            int panelHeight = getPanelHeight();
            LinearLayout linearLayout = this.f65130o;
            if (linearLayout.getHeight() != panelHeight) {
                linearLayout.getLayoutParams().height = panelHeight;
            }
        }
        getViewPager().getLayoutParams().height = i16;
        getViewPager().requestLayout();
    }

    public final void H() {
        MJEditText editText = getSecondEditText();
        kotlin.jvm.internal.o.g(editText, "editText");
        editText.setInputType(0);
        editText.setCursorVisible(false);
        editText.setFocusableInTouchMode(false);
        getSecondEditText().setVisibility(8);
        getSecondDeleteBtn().setVisibility(8);
    }

    public float I(e page) {
        kotlin.jvm.internal.o.g(page, "page");
        if (page != e.f446466f) {
            return (page == e.f446465e || M()) ? getPanelHeight() : getPanelHeight();
        }
        float f16 = this.L;
        WeakHashMap weakHashMap = o1.f235921a;
        v2 v2VarA = e1.a(this);
        x3.d dVarA = v2VarA != null ? v2VarA.a(2) : null;
        int iC = (dVarA != null ? dVarA.f419671d - dVarA.f419669b : nk.c(getContext())) - js4.m.a(getContext()).getDimensionPixelSize(R.dimen.ajd);
        if (iC < 0) {
            iC = 0;
        }
        return f16 + iC;
    }

    public final void J() {
        getDeleteBtn().setVisibility(8);
    }

    public final void K(List tabs, f tabChangeListener) {
        kotlin.jvm.internal.o.g(tabs, "tabs");
        kotlin.jvm.internal.o.g(tabChangeListener, "tabChangeListener");
        this.f446489p1 = tabChangeListener;
        getViewPager().setAdapter(new aq0.j(tabs));
        ArrayList arrayList = this.f446492y0;
        arrayList.clear();
        arrayList.addAll(tabs);
        getTabLayout().setViewPager(getViewPager());
        getTabLayout().setOnTabSelectListener(this.f446487l1);
        getTabLayout().setSnapOnTabClick(true);
    }

    public abstract void L();

    public boolean M() {
        return getInitTabPage() == e.f446465e;
    }

    public boolean N() {
        return false;
    }

    public void O() throws Resources.NotFoundException {
        MJEditText editText = getEditText();
        kotlin.jvm.internal.o.g(editText, "editText");
        editText.setInputType(131073);
        editText.setCursorVisible(true);
        editText.setFocusableInTouchMode(true);
        editText.setSelection(editText.getText().length());
        editText.requestFocus();
        if (N()) {
            getSecondEditText().setVisibility(0);
            MJEditText editText2 = getSecondEditText();
            kotlin.jvm.internal.o.g(editText2, "editText");
            editText2.setInputType(1);
            editText2.setCursorVisible(true);
            editText2.setFocusableInTouchMode(true);
            editText2.setSelection(editText2.getText().length());
        } else {
            H();
        }
        MJEditText editText3 = getEditText();
        kotlin.jvm.internal.o.g(editText3, "editText");
        Resources resourcesA = js4.m.a(getContext());
        editText3.setPadding(resourcesA.getDimensionPixelSize(R.dimen.c9), resourcesA.getDimensionPixelSize(R.dimen.dv), resourcesA.getDimensionPixelSize(R.dimen.d8), resourcesA.getDimensionPixelSize(R.dimen.dv));
        editText3.setGravity(8388627);
        editText3.setVerticalScrollBarEnabled(true);
        editText3.setMaxLines(getEditTextMaxLineOnExpand());
        ViewGroup.LayoutParams layoutParams = editText3.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = -2;
        }
        getContentContainer().setTranslationY(0.0f);
        E();
        F(I(e.f446465e), true, null, null);
    }

    public void P() {
        MJEditText editText = getEditText();
        kotlin.jvm.internal.o.g(editText, "editText");
        editText.setInputType(0);
        editText.setCursorVisible(false);
        editText.setFocusableInTouchMode(false);
        C();
        J();
        H();
        boolean zM = M();
        MJEditText editText2 = getEditText();
        kotlin.jvm.internal.o.g(editText2, "editText");
        Resources resourcesA = js4.m.a(getContext());
        editText2.setPadding(resourcesA.getDimensionPixelSize(R.dimen.c9), 0, resourcesA.getDimensionPixelSize(R.dimen.d8), 0);
        editText2.setGravity(8388627);
        editText2.setVerticalScrollBarEnabled(false);
        ViewGroup.LayoutParams layoutParams = editText2.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = this.H;
        }
        F(I(e.f446466f), zM, new l(this), new m(this));
    }

    public final void Q() {
        getDeleteBtn().setVisibility(0);
    }

    public final void R(e page) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(page, "page");
        if (page == getSelectedTabPage()) {
            return;
        }
        Iterator it = this.f446492y0.iterator();
        int i16 = 0;
        while (true) {
            if (!it.hasNext()) {
                i16 = -1;
                break;
            } else {
                if (((dq0.c) it.next()).f215426b == page) {
                    break;
                } else {
                    i16++;
                }
            }
        }
        Integer numValueOf = Integer.valueOf(i16);
        if (!(numValueOf.intValue() >= 0)) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            getTabLayout().e(numValueOf.intValue(), false);
        }
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel, com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.q
    public ao0.g0 b() {
        return new ao0.c0(false, 1, null);
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.q
    public void c(Context context, FrameLayout bodyContainerLayout) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(bodyContainerLayout, "bodyContainerLayout");
        ad.b(context).inflate(R.layout.dg9, bodyContainerLayout);
        L();
    }

    public final LinearLayout getContentContainer() {
        Object value = ((oh5.n) this.f446491x0).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (LinearLayout) value;
    }

    public final ImageView getDeleteBtn() {
        Object value = ((oh5.n) this.V).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (ImageView) value;
    }

    public final WeImageView getDoneBtn() {
        Object value = ((oh5.n) this.R).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (WeImageView) value;
    }

    public final MJEditText getEditText() {
        Object value = ((oh5.n) this.S).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (MJEditText) value;
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.y
    public float getInitialAnimationPanelHeight() {
        return I(getInitTabPage());
    }

    public int getInputBoxHeight() {
        return this.M;
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.y
    public EditText getInputEditText() {
        return getEditText();
    }

    public final TextView getNextBtn() {
        Object value = ((oh5.n) this.W).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (TextView) value;
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel
    public Drawable getPanelBackground() {
        return new ColorDrawable(0);
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel, com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.q
    public int getPanelHeight() {
        return getInputBoxHeight() + this.N + getKeyboardViewHeight();
    }

    @Override // android.view.View
    public final LinearLayout getRootView() {
        Object value = ((oh5.n) this.f446488p0).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (LinearLayout) value;
    }

    public final ImageView getSecondDeleteBtn() {
        Object value = ((oh5.n) this.U).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (ImageView) value;
    }

    public final MJEditText getSecondEditText() {
        Object value = ((oh5.n) this.T).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (MJEditText) value;
    }

    public final e getSelectedTabPage() {
        return this.f446490q1;
    }

    public final View getStylePageView() {
        Object next;
        Iterator it = this.f446492y0.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((dq0.c) next).f215426b == e.f446466f) {
                break;
            }
        }
        dq0.c cVar = (dq0.c) next;
        if (cVar != null) {
            return cVar.f215427c;
        }
        return null;
    }

    public final View getTitlePageView() {
        Object next;
        Iterator it = this.f446492y0.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((dq0.c) next).f215426b == e.f446465e) {
                break;
            }
        }
        dq0.c cVar = (dq0.c) next;
        if (cVar != null) {
            return cVar.f215427c;
        }
        return null;
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel
    public boolean m() {
        return false;
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel
    public boolean n(MotionEvent event) {
        kotlin.jvm.internal.o.g(event, "event");
        return true;
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel
    public boolean o() {
        return false;
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel
    public void p() throws Resources.NotFoundException {
        R(getInitTabPage());
        if (N() && getSelectedTabPage() == e.f446465e) {
            getSecondEditText().setVisibility(0);
            MJEditText editText = getSecondEditText();
            kotlin.jvm.internal.o.g(editText, "editText");
            editText.setInputType(1);
            editText.setCursorVisible(true);
            editText.setFocusableInTouchMode(true);
            editText.setSelection(editText.getText().length());
        } else {
            H();
        }
        Context context = getContext();
        MovieComposingUI movieComposingUI = context instanceof MovieComposingUI ? (MovieComposingUI) context : null;
        if (movieComposingUI != null) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.INPUT_METHOD_CHANGED");
            movieComposingUI.registerReceiver(this.K, intentFilter);
        }
        float initialAnimationPanelHeight = getInitialAnimationPanelHeight();
        bq0.e eVar = this.A;
        eVar.f17376a = initialAnimationPanelHeight;
        setPanelAnimation(eVar);
        this.C.e();
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel
    public void s() {
        di5.a aVar = this.I;
        if (aVar != null) {
            aVar.invoke();
        }
        Object text = getInputEditText().getText();
        if (text == null) {
            text = "";
        }
        setResult(text);
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel
    public void x() throws Resources.NotFoundException {
        if (M()) {
            E();
        }
        R(getInitTabPage());
    }
}
