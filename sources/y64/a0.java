package y64;

import android.content.res.AssetFileDescriptor;

/* loaded from: classes14.dex */
public final class a0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f0 f432397d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AssetFileDescriptor f432398e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(f0 f0Var, AssetFileDescriptor assetFileDescriptor) {
        super(0);
        this.f432397d = f0Var;
        this.f432398e = assetFileDescriptor;
    }

    @Override // di5.a
    public Object invoke() {
        this.f432397d.f432406a.setDataSource(this.f432398e);
        return oh5.f0.f319900a;
    }
}
