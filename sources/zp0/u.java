package zp0;

import com.tencent.maas.base.MJID;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.text.timeline.CaptionTimelineView;

/* loaded from: classes6.dex */
public final class u implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v0 f446633d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g f446634e;

    public u(v0 v0Var, g gVar) {
        this.f446633d = v0Var;
        this.f446634e = gVar;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        MJID mjid = (MJID) obj;
        if (mjid == null) {
            return;
        }
        v0 v0Var = this.f446633d;
        oq0.g gVar = v0Var.L;
        if (gVar == null) {
            kotlin.jvm.internal.o.o("coverThumbnailProvider");
            throw null;
        }
        oq0.p pVarD = gVar.d(mjid);
        if (pVarD != null) {
            this.f446634e.E(mjid, pVarD);
        }
        CaptionTimelineView captionTimelineViewM4 = v0Var.m4();
        if (captionTimelineViewM4 != null) {
            captionTimelineViewM4.j();
        }
    }
}
