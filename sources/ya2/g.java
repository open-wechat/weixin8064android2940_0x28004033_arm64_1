package ya2;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class g extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ Context f433401d;

    /* renamed from: e */
    public final /* synthetic */ h f433402e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(Context context, h hVar) {
        super(0);
        this.f433401d = context;
        this.f433402e = hVar;
    }

    @Override // di5.a
    public Object invoke() {
        Context context = this.f433401d;
        h hVar = this.f433402e;
        tb2.e eVar = hVar.H;
        View view = hVar.R;
        if (view == null) {
            kotlin.jvm.internal.o.o("rootView");
            throw null;
        }
        View viewFindViewById = view.findViewById(R.id.qy8);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        return new xa2.f(context, hVar, eVar, viewFindViewById, hVar.I, hVar.f433403J, null, 64, null);
    }
}
