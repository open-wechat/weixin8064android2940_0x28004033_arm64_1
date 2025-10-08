package yb4;

import com.tencent.mm.plugin.vlog.model.i1;

/* loaded from: classes10.dex */
public final class i extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ mj3.d f433641d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(mj3.d dVar) {
        super(1);
        this.f433641d = dVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        i1 it = (i1) obj;
        kotlin.jvm.internal.o.g(it, "it");
        mj3.d dVar = it.f165549e;
        dVar.getClass();
        mj3.d tr5 = this.f433641d;
        kotlin.jvm.internal.o.g(tr5, "tr");
        if (dVar.c() >= tr5.c()) {
            tr5 = dVar;
            dVar = tr5;
        }
        return Boolean.valueOf((dVar.c() == tr5.c() && dVar.b() == tr5.b()) || dVar.b() > tr5.c());
    }
}
