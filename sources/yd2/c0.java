package yd2;

import android.content.res.Resources;

/* loaded from: classes3.dex */
public final class c0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h0 f434888d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f434889e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c f434890f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(h0 h0Var, String str, c cVar) {
        super(0);
        this.f434888d = h0Var;
        this.f434889e = str;
        this.f434890f = cVar;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        h0 h0Var = this.f434888d;
        String str = this.f434889e;
        j0 j0VarD = h0Var.d(str);
        if (j0VarD != null) {
            h0.a(this.f434888d, "post", ph5.b0.c(this.f434890f), j0VarD.f434923d, j0VarD, (o) h0Var.f434909d.get(str));
        }
        return oh5.f0.f319900a;
    }
}
