package yf3;

import di5.a;

/* loaded from: classes.dex */
public final class td extends kotlin.jvm.internal.q implements a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ud f435972d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public td(ud udVar) {
        super(0);
        this.f435972d = udVar;
    }

    @Override // di5.a
    public Object invoke() {
        String stringExtra = this.f435972d.getIntent().getStringExtra("Contact_User");
        return stringExtra == null ? "" : stringExtra;
    }
}
