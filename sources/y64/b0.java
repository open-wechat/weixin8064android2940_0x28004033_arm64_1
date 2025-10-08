package y64;

import com.tencent.thumbplayer.api.composition.ITPMediaAsset;

/* loaded from: classes14.dex */
public final class b0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f0 f432399d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ITPMediaAsset f432400e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(f0 f0Var, ITPMediaAsset iTPMediaAsset) {
        super(0);
        this.f432399d = f0Var;
        this.f432400e = iTPMediaAsset;
    }

    @Override // di5.a
    public Object invoke() {
        this.f432399d.f432406a.setDataSource(this.f432400e);
        return oh5.f0.f319900a;
    }
}
