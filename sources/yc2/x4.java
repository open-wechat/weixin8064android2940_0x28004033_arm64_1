package yc2;

import com.tencent.thumbplayer.adapter.player.thumbplayer.TPDrmCapability;

/* loaded from: classes11.dex */
public final class x4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final x4 f434697d = new x4();

    public x4() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        TPDrmCapability.init(com.tencent.mm.sdk.platformtools.a3.f181960a);
        int[] dRMCapabilities = TPDrmCapability.getDRMCapabilities();
        kotlin.jvm.internal.o.d(dRMCapabilities);
        return Boolean.valueOf(ph5.z.D(dRMCapabilities, 0));
    }
}
