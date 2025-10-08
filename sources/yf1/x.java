package yf1;

import android.os.SystemClock;
import bv4.n0;
import com.tencent.mm.modelavatar.b1;
import com.tencent.mm.modelavatar.q0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.ConcurrentHashMap;
import nt0.y7;
import ph5.c1;

/* loaded from: classes8.dex */
public final class x implements y7 {

    /* renamed from: a */
    public final String f435349a;

    /* renamed from: b */
    public final int f435350b;

    /* renamed from: c */
    public final String f435351c;

    /* renamed from: d */
    public final long f435352d;

    public x(String username, int i16, String url) {
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(url, "url");
        this.f435349a = username;
        this.f435350b = i16;
        this.f435351c = url;
        this.f435352d = SystemClock.elapsedRealtime();
    }

    @Override // nt0.y7
    public void a(String str, boolean z16) {
        String str2 = this.f435349a;
        if (kotlin.jvm.internal.o.b(str2, str)) {
            m2.j("MicroMsg.Avatar.AvatarRemoteGetContactCallback", "getContactCallBack " + str2 + " succ:" + z16, null);
            if (z16 && this.f435350b == 0) {
                o oVar = u.f435343f;
                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) ((oh5.n) u.f435346i).getValue();
                String str3 = this.f435351c;
                if (concurrentHashMap.containsKey(str3)) {
                    ((com.tencent.mm.feature.avatar.w) ((rt.a0) n0.c(rt.a0.class))).getClass();
                    q0 q0VarQ0 = b1.ma().q0(str2);
                    if (q0VarQ0 != null && kotlin.jvm.internal.o.b(str3, q0VarQ0.d()) && oVar.a(q0VarQ0, true, "getContactCallBack")) {
                        ((wf1.p) ((rt.b0) n0.c(rt.b0.class))).Ka(str2, c1.j(new oh5.l("request_source", "GetContactUpdate"), new oh5.l("get_contact_cost", Long.valueOf(SystemClock.elapsedRealtime() - this.f435352d))));
                    }
                }
            }
        }
    }
}
