package yu3;

import android.app.Activity;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import bv3.d0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.oj;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.o;
import oh5.f0;
import pw3.l0;
import pw3.p;
import pw3.x0;

/* loaded from: classes4.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final Activity f439793a;

    /* renamed from: b, reason: collision with root package name */
    public final ViewGroup f439794b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f439795c;

    /* renamed from: d, reason: collision with root package name */
    public String f439796d;

    /* renamed from: e, reason: collision with root package name */
    public View f439797e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f439798f;

    public b(Activity activity, ViewGroup viewGroup) {
        this(activity, viewGroup, false);
    }

    public static final void a(b bVar, int i16, int i17) {
        Object objM311constructorimpl;
        SnsMethodCalculate.markStartTimeMs("access$calcWaterMarkBound", "com.tencent.mm.plugin.sns.ad.timeline.preview.AdPreviewSnsAdHelper");
        bVar.getClass();
        SnsMethodCalculate.markStartTimeMs("calcWaterMarkBound", "com.tencent.mm.plugin.sns.ad.timeline.preview.AdPreviewSnsAdHelper");
        m2.j("SnsAd.PreviewHelper", "calc watermark bound", null);
        ViewGroup viewGroup = bVar.f439794b;
        if (viewGroup == null) {
            SnsMethodCalculate.markEndTimeMs("calcWaterMarkBound", "com.tencent.mm.plugin.sns.ad.timeline.preview.AdPreviewSnsAdHelper");
        } else {
            View view = bVar.f439797e;
            if (view == null) {
                m2.s("SnsAd.PreviewHelper", "the water mark view is null!", null);
                SnsMethodCalculate.markEndTimeMs("calcWaterMarkBound", "com.tencent.mm.plugin.sns.ad.timeline.preview.AdPreviewSnsAdHelper");
            } else {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    if (layoutParams == null) {
                        m2.s("SnsAd.PreviewHelper", "the water mark view has not layout params", null);
                        layoutParams = new ViewGroup.LayoutParams(i16, i17);
                    }
                    layoutParams.width = i16;
                    if (bVar.f439795c) {
                        layoutParams.height = i17;
                    } else {
                        View viewFindViewById = viewGroup.findViewById(R.id.f39612qh);
                        if (viewFindViewById != null) {
                            if (viewFindViewById.getVisibility() == 0) {
                                SnsMethodCalculate.markStartTimeMs("relativePositionToRoot", "com.tencent.mm.plugin.sns.ad.timeline.preview.AdPreviewSnsAdHelper");
                                Rect rect = new Rect();
                                viewFindViewById.getDrawingRect(rect);
                                viewGroup.offsetDescendantRectToMyCoords(viewFindViewById, rect);
                                SnsMethodCalculate.markEndTimeMs("relativePositionToRoot", "com.tencent.mm.plugin.sns.ad.timeline.preview.AdPreviewSnsAdHelper");
                                i17 = rect.top;
                            }
                        }
                        layoutParams.height = i17;
                    }
                    view.setLayoutParams(layoutParams);
                    objM311constructorimpl = Result.m311constructorimpl(f0.f319900a);
                } catch (Throwable th6) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
                }
                if (Result.m317isFailureimpl(objM311constructorimpl)) {
                    p.c("catching_tag", Result.m314exceptionOrNullimpl(objM311constructorimpl));
                }
                Result.m317isFailureimpl(objM311constructorimpl);
                SnsMethodCalculate.markEndTimeMs("calcWaterMarkBound", "com.tencent.mm.plugin.sns.ad.timeline.preview.AdPreviewSnsAdHelper");
            }
        }
        SnsMethodCalculate.markEndTimeMs("access$calcWaterMarkBound", "com.tencent.mm.plugin.sns.ad.timeline.preview.AdPreviewSnsAdHelper");
    }

    public final void b(SnsInfo snsInfo) {
        View viewFindViewById;
        View viewInflate;
        SnsMethodCalculate.markStartTimeMs("update", "com.tencent.mm.plugin.sns.ad.timeline.preview.AdPreviewSnsAdHelper");
        String strV = x0.V(snsInfo);
        if (strV == null) {
            m2.s("SnsAd.PreviewHelper", "the sns id is empty!!!!", null);
            SnsMethodCalculate.markEndTimeMs("update", "com.tencent.mm.plugin.sns.ad.timeline.preview.AdPreviewSnsAdHelper");
            return;
        }
        SnsMethodCalculate.markStartTimeMs("activityRootView", "com.tencent.mm.plugin.sns.ad.timeline.preview.AdPreviewSnsAdHelper");
        Activity activity = this.f439793a;
        if (activity == null) {
            SnsMethodCalculate.markEndTimeMs("activityRootView", "com.tencent.mm.plugin.sns.ad.timeline.preview.AdPreviewSnsAdHelper");
            viewFindViewById = null;
        } else {
            viewFindViewById = activity.findViewById(android.R.id.content);
            SnsMethodCalculate.markEndTimeMs("activityRootView", "com.tencent.mm.plugin.sns.ad.timeline.preview.AdPreviewSnsAdHelper");
        }
        if (viewFindViewById == null) {
            m2.e("SnsAd.PreviewHelper", "the fixed view is null!!!!", null);
            SnsMethodCalculate.markEndTimeMs("update", "com.tencent.mm.plugin.sns.ad.timeline.preview.AdPreviewSnsAdHelper");
            return;
        }
        m2.j("SnsAd.PreviewHelper", "the activityRootView is attached to windows " + viewFindViewById.isAttachedToWindow() + ", the sns id is " + this.f439796d + ", new sns id is " + strV, null);
        SnsMethodCalculate.markStartTimeMs("doInflate", "com.tencent.mm.plugin.sns.ad.timeline.preview.AdPreviewSnsAdHelper");
        if (activity != null && this.f439797e == null) {
            m2.j("SnsAd.PreviewHelper", "the watermark view is going to inflate!!", null);
            ViewGroup viewGroup = this.f439794b;
            View viewFindViewById2 = viewGroup != null ? viewGroup.findViewById(R.id.r8q) : null;
            ViewStub viewStub = viewFindViewById2 instanceof ViewStub ? (ViewStub) viewFindViewById2 : null;
            if (viewStub == null || (viewInflate = viewStub.inflate()) == null) {
                viewInflate = null;
            } else {
                String string = activity.getString(R.string.f48957ma2);
                if (string == null) {
                    string = "";
                }
                String str = string;
                int color = activity.getColor(oj.C() ? R.color.afc : R.color.afb);
                ImageView imageView = (ImageView) viewInflate.findViewById(R.id.r8s);
                if (imageView != null) {
                    imageView.setImageDrawable(new dr3.b(str, d0.a(10), color, -18.0f, 0.0f, 0, 48, null));
                }
            }
            this.f439797e = viewInflate;
        }
        SnsMethodCalculate.markEndTimeMs("doInflate", "com.tencent.mm.plugin.sns.ad.timeline.preview.AdPreviewSnsAdHelper");
        if (o.b(this.f439796d, strV) && !this.f439795c) {
            m2.j("SnsAd.PreviewHelper", "the sns id is same as the before, the current id is ".concat(strV), null);
            View view = this.f439797e;
            if (view != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/ad/timeline/preview/AdPreviewSnsAdHelper", "update", "(Lcom/tencent/mm/plugin/sns/storage/SnsInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/sns/ad/timeline/preview/AdPreviewSnsAdHelper", "update", "(Lcom/tencent/mm/plugin/sns/storage/SnsInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        } else if (this.f439798f) {
            m2.j("SnsAd.PreviewHelper", "there is already an draw listener in view tree observer!!", null);
        } else {
            this.f439798f = true;
            ViewTreeObserver viewTreeObserver = viewFindViewById.getViewTreeObserver();
            if (viewTreeObserver != null) {
                viewTreeObserver.addOnPreDrawListener(new a(this, viewFindViewById, strV));
            }
        }
        SnsMethodCalculate.markEndTimeMs("update", "com.tencent.mm.plugin.sns.ad.timeline.preview.AdPreviewSnsAdHelper");
    }

    public final void c(SnsInfo snsInfo) {
        Object objM311constructorimpl;
        boolean zY;
        f0 f0Var;
        SnsMethodCalculate.markStartTimeMs("updateWithSnsInfo", "com.tencent.mm.plugin.sns.ad.timeline.preview.AdPreviewSnsAdHelper");
        if (this.f439794b == null) {
            SnsMethodCalculate.markEndTimeMs("updateWithSnsInfo", "com.tencent.mm.plugin.sns.ad.timeline.preview.AdPreviewSnsAdHelper");
            return;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            SnsMethodCalculate.markStartTimeMs("isPreviewAd", "com.tencent.mm.plugin.sns.ad.timeline.preview.AdPreviewSnsAdHelper");
            if (snsInfo == null) {
                SnsMethodCalculate.markEndTimeMs("isPreviewAd", "com.tencent.mm.plugin.sns.ad.timeline.preview.AdPreviewSnsAdHelper");
                zY = false;
            } else {
                zY = l0.Y(snsInfo);
                SnsMethodCalculate.markEndTimeMs("isPreviewAd", "com.tencent.mm.plugin.sns.ad.timeline.preview.AdPreviewSnsAdHelper");
            }
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        if (!zY) {
            m2.j("SnsAd.PreviewHelper", "the sns feed does not need water mark", null);
            View view = this.f439797e;
            if (view != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/ad/timeline/preview/AdPreviewSnsAdHelper", "updateWithSnsInfo", "(Lcom/tencent/mm/plugin/sns/storage/SnsInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/sns/ad/timeline/preview/AdPreviewSnsAdHelper", "updateWithSnsInfo", "(Lcom/tencent/mm/plugin/sns/storage/SnsInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            SnsMethodCalculate.markEndTimeMs("updateWithSnsInfo", "com.tencent.mm.plugin.sns.ad.timeline.preview.AdPreviewSnsAdHelper");
            return;
        }
        f0 f0Var2 = f0.f319900a;
        if (snsInfo != null) {
            b(snsInfo);
            f0Var = f0Var2;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            m2.e("SnsAd.PreviewHelper", "the sns info is null, is it real sns feed ??!!!!", null);
            View view2 = this.f439797e;
            if (view2 != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ad/timeline/preview/AdPreviewSnsAdHelper", "updateWithSnsInfo", "(Lcom/tencent/mm/plugin/sns/storage/SnsInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/sns/ad/timeline/preview/AdPreviewSnsAdHelper", "updateWithSnsInfo", "(Lcom/tencent/mm/plugin/sns/storage/SnsInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        objM311constructorimpl = Result.m311constructorimpl(f0Var2);
        if (Result.m317isFailureimpl(objM311constructorimpl)) {
            p.c("catching_tag", Result.m314exceptionOrNullimpl(objM311constructorimpl));
        }
        Result.m317isFailureimpl(objM311constructorimpl);
        SnsMethodCalculate.markEndTimeMs("updateWithSnsInfo", "com.tencent.mm.plugin.sns.ad.timeline.preview.AdPreviewSnsAdHelper");
    }

    public b(Activity activity, ViewGroup viewGroup, boolean z16) {
        this.f439793a = activity;
        this.f439794b = viewGroup;
        this.f439795c = z16;
        this.f439796d = "";
    }
}
