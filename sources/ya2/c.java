package ya2;

import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class c extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ h f433397d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(h hVar) {
        super(0);
        this.f433397d = hVar;
    }

    @Override // di5.a
    public Object invoke() {
        h hVar = this.f433397d;
        View view = hVar.R;
        if (view == null) {
            kotlin.jvm.internal.o.o("rootView");
            throw null;
        }
        View viewFindViewById = view.findViewById(R.id.r1l);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        return new j(view, hVar, viewFindViewById, hVar.H, hVar.f433403J);
    }
}
