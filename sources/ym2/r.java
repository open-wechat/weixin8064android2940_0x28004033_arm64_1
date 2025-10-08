package ym2;

import com.tencent.mm.plugin.finder.video.FinderVideoLayout;
import xm2.o9;

/* loaded from: classes2.dex */
public final class r extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ FinderVideoLayout f437837d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(FinderVideoLayout finderVideoLayout) {
        super(1);
        this.f437837d = finderVideoLayout;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        o9 view = (o9) obj;
        kotlin.jvm.internal.o.g(view, "view");
        FinderVideoLayout finderVideoLayout = this.f437837d;
        return Boolean.valueOf(finderVideoLayout != null ? true ^ kotlin.jvm.internal.o.b(finderVideoLayout.getVideoView(), view.getVideoView()) : true);
    }
}
