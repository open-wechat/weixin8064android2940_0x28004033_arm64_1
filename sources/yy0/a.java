package yy0;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public class a implements yz0.f {
    @Override // yz0.f
    public void a(boolean z16) {
        m2.j("MicroMsg.AddrBookSyncHelper", "syncAddrBookAndUpload onSyncEnd suc:%b", Boolean.valueOf(z16));
        if (z16) {
            System.currentTimeMillis();
            rg0.j1.d().g(new rz0.s1(rz0.p0.f(), rz0.p0.d()));
        }
    }
}
