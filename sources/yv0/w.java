package yv0;

import android.content.Context;
import android.database.Cursor;
import com.tencent.mm.autogen.events.NotifyNewFriendRequestEvent;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.n9;
import com.tencent.mm.storage.s6;
import com.tencent.mm.storage.u6;
import com.tencent.mm.storage.x7;
import dl.ul;
import java.util.ArrayList;
import nt0.n8;
import r53.i3;
import rg0.j1;

@cv4.b
/* loaded from: classes7.dex */
public class w extends bv4.w {
    public static s6 aa() {
        j1.b().c();
        return (s6) ((u1) ((i3) j1.s(i3.class))).sa();
    }

    public static u6 da() {
        j1.b().c();
        s6 s6VarAa = aa();
        u6 u6Var = (u6) ((u1) ((i3) j1.s(i3.class))).ya();
        u6Var.add(s6VarAa, j1.e().a());
        return u6Var;
    }

    public static x7 fa() {
        j1.b().c();
        return (x7) ((u1) ((i3) j1.s(i3.class))).Ca();
    }

    public static n9 ga() {
        j1.b().c();
        return (n9) ((u1) ((i3) j1.s(i3.class))).Pa();
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        super.onAccountInitialized(context);
        int iR0 = aa().R0();
        long jCurrentTimeMillis = System.currentTimeMillis() - x8.k1((Long) n8.b().q().l(340225, null), 0L);
        m2.j("MicroMsg.SubCoreVerify", "timeInterval = " + jCurrentTimeMillis, null);
        if (jCurrentTimeMillis <= 259200000 || iR0 <= 0) {
            return;
        }
        s6 s6VarAa = aa();
        s6VarAa.getClass();
        Cursor cursorA = s6VarAa.f183776d.a(String.format("select %s from %s where isNew = 1 ORDER BY lastModifiedTime DESC limit %d", "contentNickname", "fmessage_conversation", 2), null, 2);
        ArrayList arrayList = new ArrayList();
        while (cursorA.moveToNext()) {
            arrayList.add(cursorA.getString(cursorA.getColumnIndex("contentNickname")));
        }
        cursorA.close();
        int size = arrayList.size();
        if (size > 0) {
            String str = (String) arrayList.get(0);
            for (int i16 = 1; i16 < size; i16++) {
                str = str + ", " + ((String) arrayList.get(i16));
            }
            m2.j("MicroMsg.SubCoreVerify", "title = " + str, null);
            NotifyNewFriendRequestEvent notifyNewFriendRequestEvent = new NotifyNewFriendRequestEvent();
            ul ulVar = notifyNewFriendRequestEvent.f51895g;
            ulVar.f214259a = null;
            ulVar.f214260b = str;
            ulVar.f214261c = 0;
            notifyNewFriendRequestEvent.e();
            n8.b().q().w(340225, Long.valueOf(System.currentTimeMillis()));
        }
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        super.onAccountReleased(context);
        ((com.tencent.mm.booter.notification.x) n8.f()).h();
    }
}
