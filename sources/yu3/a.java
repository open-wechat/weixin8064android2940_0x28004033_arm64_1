package yu3;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Result;
import kotlin.ResultKt;
import oh5.f0;
import pw3.p;

/* loaded from: classes4.dex */
public final class a implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: d */
    public final /* synthetic */ b f439790d;

    /* renamed from: e */
    public final /* synthetic */ View f439791e;

    /* renamed from: f */
    public final /* synthetic */ String f439792f;

    public a(b bVar, View view, String str) {
        this.f439790d = bVar;
        this.f439791e = view;
        this.f439792f = str;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        Object objM311constructorimpl;
        SnsMethodCalculate.markStartTimeMs("onPreDraw", "com.tencent.mm.plugin.sns.ad.timeline.preview.AdPreviewSnsAdHelper$update$1");
        SnsMethodCalculate.markStartTimeMs("access$setHasPreDrawListenerAdded$p", "com.tencent.mm.plugin.sns.ad.timeline.preview.AdPreviewSnsAdHelper");
        b bVar = this.f439790d;
        bVar.f439798f = false;
        SnsMethodCalculate.markEndTimeMs("access$setHasPreDrawListenerAdded$p", "com.tencent.mm.plugin.sns.ad.timeline.preview.AdPreviewSnsAdHelper");
        View view = this.f439791e;
        String str = this.f439792f;
        try {
            Result.Companion companion = Result.INSTANCE;
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            if (viewTreeObserver != null) {
                viewTreeObserver.removeOnPreDrawListener(this);
            }
            SnsMethodCalculate.markStartTimeMs("access$getItemRootWidth", "com.tencent.mm.plugin.sns.ad.timeline.preview.AdPreviewSnsAdHelper");
            bVar.getClass();
            SnsMethodCalculate.markStartTimeMs("getItemRootWidth", "com.tencent.mm.plugin.sns.ad.timeline.preview.AdPreviewSnsAdHelper");
            ViewGroup viewGroup = bVar.f439794b;
            int width = viewGroup != null ? viewGroup.getWidth() : 0;
            SnsMethodCalculate.markEndTimeMs("getItemRootWidth", "com.tencent.mm.plugin.sns.ad.timeline.preview.AdPreviewSnsAdHelper");
            SnsMethodCalculate.markEndTimeMs("access$getItemRootWidth", "com.tencent.mm.plugin.sns.ad.timeline.preview.AdPreviewSnsAdHelper");
            SnsMethodCalculate.markStartTimeMs("access$getItemRootHeight", "com.tencent.mm.plugin.sns.ad.timeline.preview.AdPreviewSnsAdHelper");
            SnsMethodCalculate.markStartTimeMs("getItemRootHeight", "com.tencent.mm.plugin.sns.ad.timeline.preview.AdPreviewSnsAdHelper");
            ViewGroup viewGroup2 = bVar.f439794b;
            int height = viewGroup2 != null ? viewGroup2.getHeight() : 0;
            SnsMethodCalculate.markEndTimeMs("getItemRootHeight", "com.tencent.mm.plugin.sns.ad.timeline.preview.AdPreviewSnsAdHelper");
            SnsMethodCalculate.markEndTimeMs("access$getItemRootHeight", "com.tencent.mm.plugin.sns.ad.timeline.preview.AdPreviewSnsAdHelper");
            m2.j("SnsAd.PreviewHelper", "the root width is " + width + ", height is " + height, null);
            if (height > 0 && width > 0) {
                SnsMethodCalculate.markStartTimeMs("access$setSnsId$p", "com.tencent.mm.plugin.sns.ad.timeline.preview.AdPreviewSnsAdHelper");
                bVar.f439796d = str;
                SnsMethodCalculate.markEndTimeMs("access$setSnsId$p", "com.tencent.mm.plugin.sns.ad.timeline.preview.AdPreviewSnsAdHelper");
                b.a(bVar, width, height);
                m2.j("SnsAd.PreviewHelper", "the water mark view has been calculated!!", null);
            }
            objM311constructorimpl = Result.m311constructorimpl(f0.f319900a);
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        if (Result.m317isFailureimpl(objM311constructorimpl)) {
            p.c("catching_tag", Result.m314exceptionOrNullimpl(objM311constructorimpl));
        }
        Result.m317isFailureimpl(objM311constructorimpl);
        SnsMethodCalculate.markEndTimeMs("onPreDraw", "com.tencent.mm.plugin.sns.ad.timeline.preview.AdPreviewSnsAdHelper$update$1");
        return true;
    }
}
