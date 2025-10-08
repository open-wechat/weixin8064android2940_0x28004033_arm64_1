package ya5;

import com.tencent.mm.zoomimage.subsampling.internal.m0;
import di5.l;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import kotlinx.coroutines.flow.g3;
import oh5.f0;

/* loaded from: classes14.dex */
public final class c extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f433472d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(e eVar) {
        super(1);
        this.f433472d = eVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        m0 it = (m0) obj;
        o.g(it, "it");
        e eVar = this.f433472d;
        ((g3) eVar.f433485l).i(Boolean.valueOf(it.f201637w));
        ((g3) eVar.f433484k).i(it.f201636v);
        ((g3) eVar.f433490q).i(it.B);
        ((g3) eVar.f433481h).i(Boolean.valueOf(it.f201633s));
        return f0.f319900a;
    }
}
