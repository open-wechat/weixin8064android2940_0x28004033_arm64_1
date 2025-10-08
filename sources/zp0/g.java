package zp0;

import android.content.Context;
import android.content.res.Resources;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.viewpager.widget.ViewPager;
import com.tencent.maas.base.MJID;
import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.sticker.subviews.FancyTextView;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.text.subviews.CaptionView;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.text.subviews.SetContentDescView;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.text.subviews.SetTitleView;
import com.tencent.mm.mj_publisher.finder.movie_composing.widgets.MJSlidingTabLayout;
import com.tencent.mm.ui.ad;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes6.dex */
public final class g extends BaseComposingPanel {
    public final oh5.g A;
    public final oh5.g B;
    public boolean C;
    public b D;
    public int E;
    public final ArrayList F;
    public di5.a G;
    public final e H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(Context context) {
        super(context, null, 0, 6, null);
        kotlin.jvm.internal.o.g(context, "context");
        this.A = oh5.h.a(new d(this));
        this.B = oh5.h.a(new f(this));
        this.F = new ArrayList();
        this.H = new e(this);
    }

    private final MJSlidingTabLayout getTabLayout() {
        Object value = ((oh5.n) this.A).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (MJSlidingTabLayout) value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ViewPager getViewPager() {
        Object value = ((oh5.n) this.B).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (ViewPager) value;
    }

    private final void setCaptionClickCallback(cq0.a aVar) {
        Object next;
        dq0.f fVar = dq0.f.f215438g;
        Iterator it = this.F.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((dq0.n) next).f215450b == fVar) {
                    break;
                }
            }
        }
        dq0.n nVar = (dq0.n) next;
        View view = nVar != null ? nVar.f215451c : null;
        CaptionView captionView = (CaptionView) (view instanceof CaptionView ? view : null);
        if (captionView != null) {
            captionView.setCaptionCallback(aVar);
        }
    }

    private final void setContentDescClickCallback(cq0.b bVar) {
        Object next;
        dq0.f fVar = dq0.f.f215436e;
        Iterator it = this.F.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((dq0.n) next).f215450b == fVar) {
                    break;
                }
            }
        }
        dq0.n nVar = (dq0.n) next;
        View view = nVar != null ? nVar.f215451c : null;
        SetContentDescView setContentDescView = (SetContentDescView) (view instanceof SetContentDescView ? view : null);
        if (setContentDescView != null) {
            setContentDescView.setDescClickCallback(bVar);
        }
    }

    private final void setFancyTextClickCallback(cq0.c cVar) {
        Object next;
        dq0.f fVar = dq0.f.f215437f;
        Iterator it = this.F.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((dq0.n) next).f215450b == fVar) {
                    break;
                }
            }
        }
        dq0.n nVar = (dq0.n) next;
        View view = nVar != null ? nVar.f215451c : null;
        FancyTextView fancyTextView = (FancyTextView) (view instanceof FancyTextView ? view : null);
        if (fancyTextView != null) {
            fancyTextView.setFancyTextClickCallback(cVar);
        }
    }

    private final void setTitleClickCallback(cq0.e eVar) {
        Object next;
        dq0.f fVar = dq0.f.f215435d;
        Iterator it = this.F.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((dq0.n) next).f215450b == fVar) {
                    break;
                }
            }
        }
        dq0.n nVar = (dq0.n) next;
        View view = nVar != null ? nVar.f215451c : null;
        SetTitleView setTitleView = (SetTitleView) (view instanceof SetTitleView ? view : null);
        if (setTitleView != null) {
            setTitleView.setTitleClickCallback(eVar);
        }
    }

    public final void C(dq0.f textPage) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(textPage, "textPage");
        if (getCurrentPage() == textPage) {
            return;
        }
        Iterator it = this.F.iterator();
        int i16 = 0;
        while (true) {
            if (!it.hasNext()) {
                i16 = -1;
                break;
            } else {
                if (((dq0.n) it.next()).f215450b == textPage) {
                    break;
                } else {
                    i16++;
                }
            }
        }
        Integer numValueOf = Integer.valueOf(i16);
        if (!(numValueOf.intValue() != -1)) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            getTabLayout().setCurrentTab(numValueOf.intValue());
        }
    }

    public final void D(List tabs, b tabChangeListener, cq0.d textCallback) {
        kotlin.jvm.internal.o.g(tabs, "tabs");
        kotlin.jvm.internal.o.g(tabChangeListener, "tabChangeListener");
        kotlin.jvm.internal.o.g(textCallback, "textCallback");
        this.D = tabChangeListener;
        ArrayList arrayList = this.F;
        arrayList.clear();
        arrayList.addAll(tabs);
        getViewPager().setAdapter(new aq0.k(tabs));
        getTabLayout().setViewPager(getViewPager());
        getTabLayout().setOnTabSelectListener(this.H);
        setTitleClickCallback(textCallback);
        setContentDescClickCallback(textCallback);
        setCaptionClickCallback(textCallback);
        setFancyTextClickCallback(textCallback);
    }

    public final void E(MJID segmentID, oq0.p thumbnailInfo) {
        Object next;
        kotlin.jvm.internal.o.g(segmentID, "segmentID");
        kotlin.jvm.internal.o.g(thumbnailInfo, "thumbnailInfo");
        dq0.f fVar = dq0.f.f215436e;
        Iterator it = this.F.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((dq0.n) next).f215450b == fVar) {
                    break;
                }
            }
        }
        dq0.n nVar = (dq0.n) next;
        View view = nVar != null ? nVar.f215451c : null;
        SetContentDescView setContentDescView = (SetContentDescView) (view instanceof SetContentDescView ? view : null);
        if (setContentDescView == null) {
            return;
        }
        setContentDescView.post(new gq0.s(setContentDescView, thumbnailInfo, segmentID));
    }

    public final int F(dq0.f page, boolean z16) {
        kotlin.jvm.internal.o.g(page, "page");
        Iterator it = this.F.iterator();
        int i16 = 0;
        while (true) {
            if (!it.hasNext()) {
                i16 = -1;
                break;
            }
            if (((dq0.n) it.next()).f215450b == page) {
                break;
            }
            i16++;
        }
        getTabLayout().e(i16, z16);
        return i16;
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel, com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.q
    public ao0.g0 b() {
        ao0.g0 g0Var;
        if (getCurrentPage() != dq0.f.f215438g) {
            return new ao0.c0(false, 1, null);
        }
        di5.a aVar = this.G;
        return (aVar == null || (g0Var = (ao0.g0) aVar.invoke()) == null) ? new ao0.c0(false, 1, null) : g0Var;
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.q
    public void c(Context context, FrameLayout bodyContainerLayout) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(bodyContainerLayout, "bodyContainerLayout");
        ad.b(context).inflate(R.layout.dga, bodyContainerLayout);
    }

    public final dq0.f getCurrentPage() {
        dq0.f fVar;
        dq0.n nVar = (dq0.n) ph5.n0.Y(this.F, getTabLayout().getCurrentTab());
        return (nVar == null || (fVar = nVar.f215450b) == null) ? dq0.f.f215435d : fVar;
    }

    public final dq0.f getInitPage() {
        dq0.f fVar;
        a aVar = (a) BaseComposingPanel.k(this, "KEY_PANEL_ARGS", null, 2, null);
        return (aVar == null || (fVar = aVar.f446539a) == null) ? getCurrentPage() : fVar;
    }

    public final MJID getSelectedContentDescSegmentID$plugin_mj_template_release() {
        Object next;
        dq0.f fVar = dq0.f.f215436e;
        Iterator it = this.F.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((dq0.n) next).f215450b == fVar) {
                break;
            }
        }
        dq0.n nVar = (dq0.n) next;
        View view = nVar != null ? nVar.f215451c : null;
        if (!(view instanceof SetContentDescView)) {
            view = null;
        }
        SetContentDescView setContentDescView = (SetContentDescView) view;
        if (setContentDescView != null) {
            return setContentDescView.getSelectedSegmentID$plugin_mj_template_release();
        }
        return null;
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel
    public boolean n(MotionEvent event) {
        kotlin.jvm.internal.o.g(event, "event");
        return true;
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel
    public void p() {
        a aVar = (a) BaseComposingPanel.k(this, "KEY_PANEL_ARGS", null, 2, null);
        this.C = aVar != null ? aVar.f446540b : false;
    }

    public final void setCaptionPageTimelineToolbarTypeGetter(di5.a getter) {
        kotlin.jvm.internal.o.g(getter, "getter");
        this.G = getter;
    }

    public final void setTitle(String title) {
        Object next;
        kotlin.jvm.internal.o.g(title, "title");
        dq0.f fVar = dq0.f.f215435d;
        Iterator it = this.F.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((dq0.n) next).f215450b == fVar) {
                    break;
                }
            }
        }
        dq0.n nVar = (dq0.n) next;
        View view = nVar != null ? nVar.f215451c : null;
        SetTitleView setTitleView = (SetTitleView) (view instanceof SetTitleView ? view : null);
        if (setTitleView != null) {
            setTitleView.setTitle(title);
        }
    }

    public final void setupFancyTextUIStateObserver$plugin_mj_template_release(androidx.lifecycle.g0 uiStateLiveData) {
        kotlin.jvm.internal.o.g(uiStateLiveData, "uiStateLiveData");
        uiStateLiveData.observe(this, new c(this));
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel
    public void t() {
        this.C = false;
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel
    public void x() {
        Object next;
        dq0.f initPage = getInitPage();
        dq0.f fVar = dq0.f.f215438g;
        if (initPage == fVar && this.C) {
            Iterator it = this.F.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (((dq0.n) next).f215450b == fVar) {
                        break;
                    }
                }
            }
            dq0.n nVar = (dq0.n) next;
            View view = nVar != null ? nVar.f215451c : null;
            CaptionView captionView = (CaptionView) (view instanceof CaptionView ? view : null);
            if (captionView != null) {
                captionView.f65239e.performClick();
            }
        }
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel
    public void z() throws Resources.NotFoundException {
        dq0.f currentPage = getCurrentPage();
        dq0.n nVar = (dq0.n) ph5.n0.Y(this.F, this.E);
        if (currentPage == (nVar != null ? nVar.f215450b : null)) {
            return;
        }
        getTabLayout().e(this.E, false);
    }
}
