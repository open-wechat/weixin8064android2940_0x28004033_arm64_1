package ya5;

import com.tencent.mm.zoomimage.subsampling.internal.m0;
import di5.l;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import kotlinx.coroutines.flow.g3;
import oh5.f0;

/* loaded from: classes14.dex */
public final class d extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f433473d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(e eVar) {
        super(1);
        this.f433473d = eVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        m0 it = (m0) obj;
        o.g(it, "it");
        e eVar = this.f433473d;
        ((g3) eVar.f433487n).i(it.f201639y);
        ((g3) eVar.f433486m).i(it.f201638x);
        ((g3) eVar.f433488o).i(Integer.valueOf(it.f201640z));
        ((g3) eVar.f433489p).i(it.A);
        return f0.f319900a;
    }
}
