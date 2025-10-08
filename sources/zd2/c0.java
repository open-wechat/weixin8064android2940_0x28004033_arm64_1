package zd2;

import android.content.Context;
import com.tencent.mm.R;
import tw4.u7;
import wq4.rh2;

/* loaded from: classes3.dex */
public final class c0 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ yd2.c f443627a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e0 f443628b;

    public c0(yd2.c cVar, e0 e0Var) {
        this.f443627a = cVar;
        this.f443628b = e0Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        yd2.c cVar;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i16 = fVar.f66520a;
        oh5.f0 f0Var = oh5.f0.f319900a;
        e0 e0Var = this.f443628b;
        if (i16 == 0 && fVar.f66521b == 0) {
            com.tencent.mm.protobuf.f fVar2 = fVar.f66523d;
            if (fVar2 == null || (cVar = this.f443627a) == null) {
                return null;
            }
            ah0.v.V(new b0(cVar, (rh2) fVar2, e0Var));
            return f0Var;
        }
        if (fVar.f66521b == -200014) {
            e0Var.f443733i = false;
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            u7.makeText(context, context.getResources().getString(R.string.ebz), 0).show();
        }
        com.tencent.mm.sdk.platformtools.m2.e("Finder.LiveBoxSlice", "postMsg error errType: " + fVar.f66520a + " errCode: " + fVar.f66521b + " errMsg: " + fVar.f66522c, null);
        return f0Var;
    }
}
