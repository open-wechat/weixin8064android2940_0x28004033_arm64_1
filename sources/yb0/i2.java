package yb0;

import android.content.Intent;

/* loaded from: classes.dex */
public final class i2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Intent f433533d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i2(Intent intent) {
        super(0);
        this.f433533d = intent;
    }

    @Override // di5.a
    public Object invoke() {
        return Boolean.valueOf(this.f433533d.getBooleanExtra("usePlugin", true));
    }
}
