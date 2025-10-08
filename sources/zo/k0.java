package zo;

import com.tencent.mm.sdk.platformtools.m2;
import g32.i4;
import wq4.fi2;
import wq4.gi2;
import wq4.kd;

/* loaded from: classes2.dex */
public final class k0 extends d {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(String userName, String eventName, String eventDesc, String coverUrl, long j16, int i16) {
        super(null, 1, 0 == true ? 1 : 0);
        kotlin.jvm.internal.o.g(userName, "userName");
        kotlin.jvm.internal.o.g(eventName, "eventName");
        kotlin.jvm.internal.o.g(eventDesc, "eventDesc");
        kotlin.jvm.internal.o.g(coverUrl, "coverUrl");
        fi2 fi2Var = new fi2();
        fi2Var.set(2, userName);
        fi2Var.set(3, eventName);
        fi2Var.set(4, eventDesc);
        fi2Var.set(5, coverUrl);
        fi2Var.set(1, i4.f235504a.a(4050));
        fi2Var.set(6, Long.valueOf(j16));
        fi2Var.set(7, Integer.valueOf(i16));
        gi2 gi2Var = new gi2();
        gi2Var.set(0, new kd());
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = fi2Var;
        lVar.f66575b = gi2Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderprecreateevent";
        lVar.f66577d = 4050;
        k(lVar.a());
        m2.j("Finder.LogPost.FinderPreCreateEvent", "post userName:" + userName + " eventName:" + eventName + " eventDesc:" + eventDesc + " scene:" + i16, null);
    }
}
