package zj3;

import com.tencent.mm.plugin.vlog.model.h0;
import com.tencent.mm.plugin.vlog.model.i0;
import com.tencent.mm.plugin.vlog.model.j0;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

/* loaded from: classes6.dex */
public final class h extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ m f445292d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(m mVar) {
        super(0);
        this.f445292d = mVar;
    }

    @Override // di5.a
    public Object invoke() {
        h0 h0Var = j0.f165561a;
        i0 scene = this.f445292d.f445310a;
        h0Var.getClass();
        o.g(scene, "scene");
        String str = (String) h0.f165523b.get(scene);
        if (str == null) {
            str = "";
        }
        if (str.length() > 0) {
            return new xj3.c("FeedLoading", str);
        }
        return null;
    }
}
