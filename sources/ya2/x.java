package ya2;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class x extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ Context f433432d;

    /* renamed from: e */
    public final /* synthetic */ y f433433e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(Context context, y yVar) {
        super(0);
        this.f433432d = context;
        this.f433433e = yVar;
    }

    @Override // di5.a
    public Object invoke() {
        Context context = this.f433432d;
        y yVar = this.f433433e;
        tb2.e eVar = yVar.f433434h;
        View view = yVar.f433442s;
        if (view == null) {
            kotlin.jvm.internal.o.o("rootView");
            throw null;
        }
        View viewFindViewById = view.findViewById(R.id.qy8);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        return new xa2.m(context, yVar, eVar, viewFindViewById, yVar.f433435i, yVar.f433436m, new w(yVar));
    }
}
