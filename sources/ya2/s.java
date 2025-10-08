package ya2;

import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class s extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ y f433427d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(y yVar) {
        super(0);
        this.f433427d = yVar;
    }

    @Override // di5.a
    public Object invoke() {
        y yVar = this.f433427d;
        View view = yVar.f433442s;
        if (view == null) {
            kotlin.jvm.internal.o.o("rootView");
            throw null;
        }
        View viewFindViewById = view.findViewById(R.id.r1l);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        return new r(view, yVar, viewFindViewById, yVar.f433434h, yVar.f433436m);
    }
}
