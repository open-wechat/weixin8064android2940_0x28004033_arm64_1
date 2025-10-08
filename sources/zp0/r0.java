package zp0;

import com.tencent.mm.mj_publisher.finder.movie_composing.panel.text.subviews.CaptionView;

/* loaded from: classes6.dex */
public final class r0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v0 f446627d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f446628e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(v0 v0Var, float f16) {
        super(0);
        this.f446627d = v0Var;
        this.f446628e = f16;
    }

    @Override // di5.a
    public Object invoke() {
        CaptionView captionViewN4 = this.f446627d.n4();
        if (captionViewN4 != null) {
            captionViewN4.c(this.f446628e);
        }
        return oh5.f0.f319900a;
    }
}
