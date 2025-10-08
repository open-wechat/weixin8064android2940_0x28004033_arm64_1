package zr;

import com.tencent.mm.sdk.event.IEvent;

/* loaded from: classes5.dex */
public class u4 extends com.tencent.mm.sdk.event.n {
    public u4() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        if (!rg0.j1.a()) {
            return false;
        }
        vc1.c.f380930a.a();
        return false;
    }
}
