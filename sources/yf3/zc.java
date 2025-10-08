package yf3;

import di5.a;

/* loaded from: classes.dex */
public final class zc extends kotlin.jvm.internal.q implements a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ud f436152d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zc(ud udVar) {
        super(0);
        this.f436152d = udVar;
    }

    @Override // di5.a
    public Object invoke() {
        return Boolean.valueOf(com.tencent.mm.storage.d3.d4(this.f436152d.getUsername()));
    }
}
