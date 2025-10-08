package zd2;

import wq4.d30;

/* loaded from: classes3.dex */
public final class m0 extends e {

    /* renamed from: f, reason: collision with root package name */
    public d30 f443937f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f443938g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f443939h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(tb2.e liveContext) {
        super(liveContext);
        kotlin.jvm.internal.o.g(liveContext, "liveContext");
    }

    public final void A3(boolean z16) {
        this.f443938g = z16;
    }

    public final void B3(d30 d30Var) {
        StringBuilder sb6 = new StringBuilder("setHintWording: hintword: ");
        sb6.append(d30Var != null ? d30Var.getString(0) : null);
        sb6.append(" changed_hint_word: ");
        sb6.append(d30Var != null ? d30Var.getString(1) : null);
        com.tencent.mm.sdk.platformtools.m2.j("LiveCommentSlice", sb6.toString(), null);
        this.f443937f = d30Var;
    }
}
