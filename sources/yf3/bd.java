package yf3;

import di5.a;

/* loaded from: classes.dex */
public final class bd extends kotlin.jvm.internal.q implements a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ud f435429d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bd(ud udVar) {
        super(0);
        this.f435429d = udVar;
    }

    @Override // di5.a
    public Object invoke() {
        return Boolean.valueOf(this.f435429d.getIntent().getBooleanExtra("sayhi_with_sns_perm_send_verify", false));
    }
}
