package ye2;

import com.tencent.mm.plugin.finder.megavideo.topstory.flow.MegaVideoFlowLoader;

/* loaded from: classes2.dex */
public final class s extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p0 f435210d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(p0 p0Var) {
        super(0);
        this.f435210d = p0Var;
    }

    @Override // di5.a
    public Object invoke() {
        p0 p0Var = this.f435210d;
        MegaVideoFlowLoader megaVideoFlowLoader = new MegaVideoFlowLoader(p0Var.l());
        megaVideoFlowLoader.f113961f = new r(p0Var);
        return megaVideoFlowLoader;
    }
}
