package zd2;

import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes.dex */
public final class g4 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ xd2.z f443797d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g4(xd2.z zVar) {
        super(1);
        this.f443797d = zVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        xd2.z it = (xd2.z) obj;
        kotlin.jvm.internal.o.g(it, "it");
        return Boolean.valueOf(x8.D0(this.f443797d.f422784a, it.f422784a));
    }
}
