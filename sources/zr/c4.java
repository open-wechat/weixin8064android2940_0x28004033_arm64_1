package zr;

import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.sdk.event.IEvent;

/* loaded from: classes4.dex */
public class c4 extends com.tencent.mm.sdk.event.n {
    public c4() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        if (!rg0.j1.a()) {
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandCommonKVDataStorage", "sql:%s, updateRet : %b", "update AppBrandCommonKVData set value = '0' where key like '%_unreadCount'", Boolean.valueOf(h9.ya().f258380d.i("AppBrandCommonKVData", "update AppBrandCommonKVData set value = '0' where key like '%_unreadCount'")));
        return true;
    }
}
