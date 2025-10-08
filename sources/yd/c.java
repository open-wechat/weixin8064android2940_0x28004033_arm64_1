package yd;

import com.tencent.mm.sdk.platformtools.e4;
import oh5.f0;

/* loaded from: classes8.dex */
public final class c extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f434797d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(n nVar) {
        super(0);
        this.f434797d = nVar;
    }

    @Override // di5.a
    public Object invoke() {
        n nVar = this.f434797d;
        e4 e4Var = (e4) ((oh5.n) nVar.f434816h).getValue();
        oh5.g gVar = nVar.f434815g;
        e4Var.c(((Number) ((oh5.n) gVar).getValue()).longValue(), ((Number) ((oh5.n) gVar).getValue()).longValue());
        return f0.f319900a;
    }
}
