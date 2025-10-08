package yr3;

import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import vr3.q;

/* loaded from: classes4.dex */
public final class e implements q {

    /* renamed from: a, reason: collision with root package name */
    public View f438996a;

    /* renamed from: b, reason: collision with root package name */
    public ImageView f438997b;

    /* renamed from: c, reason: collision with root package name */
    public FrameLayout f438998c;

    /* renamed from: d, reason: collision with root package name */
    public ImageView f438999d;

    /* renamed from: e, reason: collision with root package name */
    public ImageView f439000e;

    /* renamed from: f, reason: collision with root package name */
    public ViewStub f439001f;

    /* renamed from: g, reason: collision with root package name */
    public ViewStub f439002g;

    public final View a() {
        SnsMethodCalculate.markStartTimeMs("getItemContentView", "com.tencent.mm.plugin.sns.ad.improve.item.videoitem.AdNormalVideoItemHolder");
        View view = this.f438996a;
        SnsMethodCalculate.markEndTimeMs("getItemContentView", "com.tencent.mm.plugin.sns.ad.improve.item.videoitem.AdNormalVideoItemHolder");
        return view;
    }

    public final FrameLayout b() {
        SnsMethodCalculate.markStartTimeMs("getVideoContainer", "com.tencent.mm.plugin.sns.ad.improve.item.videoitem.AdNormalVideoItemHolder");
        FrameLayout frameLayout = this.f438998c;
        SnsMethodCalculate.markEndTimeMs("getVideoContainer", "com.tencent.mm.plugin.sns.ad.improve.item.videoitem.AdNormalVideoItemHolder");
        return frameLayout;
    }
}
