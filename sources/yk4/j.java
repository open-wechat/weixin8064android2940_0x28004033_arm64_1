package yk4;

import com.tencent.mm.autogen.events.ScanQrcodeExtDeviceLoginEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.n;
import nt0.n8;
import wk4.m0;

/* loaded from: classes9.dex */
public class j extends n {
    public j() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        ScanQrcodeExtDeviceLoginEvent scanQrcodeExtDeviceLoginEvent = (ScanQrcodeExtDeviceLoginEvent) iEvent;
        if (scanQrcodeExtDeviceLoginEvent == null) {
            return false;
        }
        m0 m0Var = new m0(scanQrcodeExtDeviceLoginEvent.f52081g.f214675a);
        n8.e().a(971, new i(this, m0Var, scanQrcodeExtDeviceLoginEvent));
        n8.e().g(m0Var);
        return false;
    }
}
