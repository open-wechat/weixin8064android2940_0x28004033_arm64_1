package zj3;

import ah0.v;
import android.view.View;
import android.widget.FrameLayout;
import c75.s0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.api.ITPPlayer;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.o;
import pp2.ma;

/* loaded from: classes9.dex */
public final class i implements ma {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ma f445293d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m f445294e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FrameLayout f445295f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ View f445296g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ long f445297h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ s0 f445298i;

    public i(m mVar, FrameLayout frameLayout, View view, long j16, s0 s0Var) throws IllegalArgumentException {
        this.f445294e = mVar;
        this.f445295f = frameLayout;
        this.f445296g = view;
        this.f445297h = j16;
        this.f445298i = s0Var;
        if (!ma.class.isInterface()) {
            throw new IllegalArgumentException("T must be an interface".toString());
        }
        Object objNewProxyInstance = Proxy.newProxyInstance(ma.class.getClassLoader(), new Class[]{ma.class}, v.f3297b);
        if (objNewProxyInstance == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.tencent.mm.plugin.findersdk.api.IFinderVideoViewCallback");
        }
        this.f445293d = (ma) objNewProxyInstance;
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void F(String str, String str2) {
        this.f445293d.F(str, str2);
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void H5(String str, String str2, Boolean bool) {
        View view;
        this.f445294e.getClass();
        FrameLayout frameLayout = this.f445295f;
        if (!o.a(frameLayout != null ? Float.valueOf(frameLayout.getAlpha()) : null, 0.0f) || (view = this.f445296g) == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/recordvideo/ui/editor/music/finder/manager/MusicPickerFinderFeedPlayManager", "showLoading", "(Landroid/widget/FrameLayout;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/recordvideo/ui/editor/music/finder/manager/MusicPickerFinderFeedPlayManager", "showLoading", "(Landroid/widget/FrameLayout;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void J(String str, String str2, int i16, int i17) {
        this.f445293d.J(str, str2, i16, i17);
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void M(String str, String str2, String str3, int i16, int i17) {
        m2.e(this.f445294e.f445311b, "[onError] sessionId:" + str + " mediaId:" + str2 + " errorMsg:" + str3 + " what:" + i16 + " extra:" + i17, null);
    }

    @Override // pp2.ma
    public void b3(int i16, int i17) {
        this.f445293d.b3(i16, i17);
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void g2(String str, String str2, boolean z16) {
        this.f445294e.a(this.f445296g);
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void h(String str, String str2) {
        this.f445293d.h(str, str2);
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void i2(String str, String str2) {
        m mVar = this.f445294e;
        xj3.c cVar = (xj3.c) ((oh5.n) mVar.f445314e).getValue();
        if (cVar != null) {
            cVar.a(this.f445297h);
        }
        m2.j(mVar.f445311b, "[onVideoFirstFrameDraw] sessionId:" + str + " mediaId:" + str2, null);
        mVar.b(this.f445298i, true);
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void k(String str, String str2) {
        this.f445293d.k(str, str2);
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void n(String str, String str2) {
        this.f445293d.n(str, str2);
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void onSeekComplete(ITPPlayer iTPPlayer) {
        this.f445293d.onSeekComplete(iTPPlayer);
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void r3(String str, String str2, int i16, int i17, int i18) {
        this.f445293d.r3(str, str2, i16, i17, i18);
    }
}
