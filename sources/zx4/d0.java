package zx4;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes.dex */
public final class d0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final d0 f448042d = new d0();

    public d0() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        Boolean boolValueOf = Boolean.valueOf(((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_scan_code_disable_pre_scan_in_chat, 0) == 1);
        m2.j("MicroMsg.ImageScanCodeManager", "disablePreScanCode " + boolValueOf.booleanValue(), null);
        return boolValueOf;
    }
}
