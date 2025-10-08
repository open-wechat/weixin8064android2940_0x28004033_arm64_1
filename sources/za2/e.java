package za2;

import oh5.f0;

/* loaded from: classes14.dex */
public final class e extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f443058d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f f443059e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(boolean z16, f fVar) {
        super(0);
        this.f443058d = z16;
        this.f443059e = fVar;
    }

    @Override // di5.a
    public Object invoke() {
        boolean z16 = this.f443058d;
        f fVar = this.f443059e;
        if (z16) {
            fVar.getMicAudioWaveViewCallback().a();
        } else {
            fVar.getMicAudioWaveViewCallback().b();
        }
        return f0.f319900a;
    }
}
