package zd2;

import wq4.d62;

/* loaded from: classes3.dex */
public final class q extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f444003d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d62 f444004e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(w wVar, d62 d62Var) {
        super(0);
        this.f444003d = wVar;
        this.f444004e = d62Var;
    }

    @Override // di5.a
    public Object invoke() {
        String string = this.f444004e.getString(0);
        if (string == null) {
            string = "";
        }
        w.A3(this.f444003d, string);
        return oh5.f0.f319900a;
    }
}
