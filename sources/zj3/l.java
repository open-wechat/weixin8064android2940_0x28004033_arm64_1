package zj3;

import android.view.KeyEvent;
import android.view.View;
import android.widget.FrameLayout;
import bv4.n0;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import di5.p;
import dz0.w8;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.x0;
import oh5.f0;
import pp2.k4;
import pp2.q6;
import y00.v0;

/* loaded from: classes9.dex */
public final class l extends vh5.l implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s0 f445305d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f445306e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ m f445307f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ FinderObject f445308g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ AudioCacheInfo f445309h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(s0 s0Var, long j16, m mVar, FinderObject finderObject, AudioCacheInfo audioCacheInfo, Continuation continuation) {
        super(2, continuation);
        this.f445305d = s0Var;
        this.f445306e = j16;
        this.f445307f = mVar;
        this.f445308g = finderObject;
        this.f445309h = audioCacheInfo;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new l(this.f445305d, this.f445306e, this.f445307f, this.f445308g, this.f445309h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        l lVar = (l) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        lVar.invokeSuspend(f0Var);
        return f0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        s0 s0Var = this.f445305d;
        FrameLayout frameLayout = (FrameLayout) s0Var.n(R.id.f42409ti5);
        View viewN = s0Var.n(R.id.rp8);
        KeyEvent.Callback callbackFindViewWithTag = frameLayout != null ? frameLayout.findViewWithTag("music_picker_video_view_tag") : null;
        k4 k4Var = callbackFindViewWithTag instanceof k4 ? (k4) callbackFindViewWithTag : null;
        View view = k4Var instanceof View ? (View) k4Var : null;
        Object tag = view != null ? view.getTag(R.id.ti6) : null;
        Long l16 = tag instanceof Long ? (Long) tag : null;
        long j16 = this.f445306e;
        boolean z16 = l16 == null || j16 != l16.longValue();
        m mVar = this.f445307f;
        String str = mVar.f445311b;
        StringBuilder sb6 = new StringBuilder("[startPlay] isPlayViewNull:");
        sb6.append(k4Var == null);
        sb6.append(" isDiffFeed:");
        sb6.append(z16);
        m2.j(str, sb6.toString(), null);
        if (k4Var == null || z16) {
            bv4.m mVarC = n0.c(v0.class);
            o.f(mVarC, "getService(...)");
            k4 k4VarSa = ((w8) ((v0) mVarC)).sa(this.f445308g, "", 0L, null, new i(this.f445307f, frameLayout, viewN, this.f445306e, this.f445305d), new j(mVar, j16, this.f445309h));
            ((q6) k4VarSa).setFluentSwitchCompleteCallback(new k(mVar, viewN, s0Var));
            mVar.a(viewN);
            mVar.b(s0Var, false);
            View view2 = (View) k4VarSa;
            view2.setTag("music_picker_video_view_tag");
            view2.setTag(R.id.ti6, new Long(j16));
            if (frameLayout != null) {
                frameLayout.addView(view2, new FrameLayout.LayoutParams(-1, -1));
            }
            k4VarSa.setMute(false);
            k4.o(k4VarSa, null, 1, null);
        } else {
            k4Var.setMute(false);
            k4Var.play();
        }
        return f0.f319900a;
    }
}
