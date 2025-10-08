package zd2;

import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes.dex */
public final class j3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f443856d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j3(String str) {
        super(1);
        this.f443856d = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        return Boolean.valueOf(x8.D0(((xd2.p) obj).f422724f, this.f443856d));
    }
}
