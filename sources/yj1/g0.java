package yj1;

import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes9.dex */
public final class g0 implements wm.b {
    @Override // wm.b
    public List a(int i16) {
        xj1.h hVar = (xj1.h) c();
        String strC = com.tencent.wechat.iam.biz.u.f203017b.c();
        kotlin.jvm.internal.o.f(strC, "getPersonalCenterBizSync(...)");
        return hVar.S0(zj1.l.a(strC), i16, 60);
    }

    @Override // wm.b
    public List b() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        xj1.h hVar = (xj1.h) c();
        LinkedList linkedList = new LinkedList();
        Cursor all = hVar.getAll();
        while (all.moveToNext()) {
            try {
                xj1.e eVar = new xj1.e();
                eVar.convertFrom(all);
                linkedList.add(eVar);
            } finally {
            }
        }
        ai5.b.a(all, null);
        m2.j("BizFans.ConversationStorage", "list = " + linkedList, null);
        String strC = com.tencent.wechat.iam.biz.u.f203017b.c();
        kotlin.jvm.internal.o.f(strC, "getPersonalCenterBizSync(...)");
        return hVar.S0(zj1.l.a(strC), 0, 15);
    }

    @Override // wm.b
    public ht4.l0 c() {
        xj1.h hVarFa = rj1.z0.fa();
        kotlin.jvm.internal.o.f(hVarFa, "getBizFansConversationStorage(...)");
        return hVarFa;
    }
}
