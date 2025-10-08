package zn1;

import ao1.f;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.e2;
import com.tencent.mm.storage.f2;
import eo4.e;
import gl.v1;
import java.util.HashMap;
import java.util.LinkedList;
import lt4.d0;
import lt4.h0;
import lt4.i0;
import rg0.j1;

/* loaded from: classes.dex */
public class a implements f, wg0.a {

    /* renamed from: d */
    public volatile f2 f446356d;

    /* renamed from: e */
    public boolean f446357e;

    /* renamed from: f */
    public final HashMap f446358f = new HashMap();

    /* renamed from: g */
    public final HashMap f446359g = new HashMap();

    public f2 a() {
        if (this.f446356d == null && j1.a()) {
            synchronized (this) {
                if (this.f446356d == null) {
                    this.f446356d = new f2(j1.u().f345459f);
                }
            }
        }
        return this.f446356d;
    }

    public boolean b(String str) {
        if (this.f446357e) {
            return false;
        }
        HashMap map = this.f446358f;
        try {
            if (map.containsKey(str)) {
                return ((Boolean) map.get(str)).booleanValue();
            }
            e2 e2VarG0 = a().G0(str);
            boolean z16 = true;
            boolean z17 = (((long) e2VarG0.field_chatroomStatus) & 16384) != 0;
            int iB = ((com.tencent.mm.plugin.zero.a) ((e) j1.s(e.class))).b().b("ChatRoomAdminSwitch", -1);
            int iB2 = ((com.tencent.mm.plugin.zero.a) ((e) j1.s(e.class))).b().b("ChatRoomAdminMinMemberCount", -1);
            m2.j("MicroMsg.ChatroomService", "[isEnableRoomManager] chatroomName:%s isStatusEnable:%s switchFlag:%s minCount:%d memberCount:%d", str, Boolean.valueOf(z17), Integer.valueOf(iB), Integer.valueOf(iB2), Integer.valueOf(e2VarG0.J0().size()));
            if (iB <= 0 || (!z17 && iB2 > e2VarG0.J0().size())) {
                z16 = false;
            }
            map.put(str, Boolean.valueOf(z16));
            return z16;
        } catch (Exception e16) {
            m2.n("MicroMsg.ChatroomService", e16, "[isEnableRoomManager]", new Object[0]);
            return false;
        }
    }

    public boolean c(String str) {
        HashMap map = this.f446359g;
        try {
            if (map.containsKey(str)) {
                return ((Boolean) map.get(str)).booleanValue();
            }
            boolean z16 = (((long) a().G0(str).field_chatroomStatus) & 2) == 2;
            if (z16) {
                map.put(str, Boolean.valueOf(z16));
            }
            return z16;
        } catch (Exception e16) {
            m2.n("MicroMsg.ChatroomService", e16, "[isEnableRoomManager]", new Object[0]);
            return false;
        }
    }

    public boolean d(String str) {
        i0 i0Var = v1.M;
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        LinkedList linkedList3 = new LinkedList();
        linkedList.add(v1.U);
        h0 h0VarJ = v1.P.j(str);
        d0 d0VarG = v1.M.g(linkedList);
        d0VarG.f300465d = h0VarJ;
        d0VarG.d(linkedList2);
        d0VarG.b(linkedList3);
        v1 v1Var = (v1) d0VarG.a().o(v1.P1.L2(), v1.class);
        return ((v1Var != null ? v1Var.field_spamStatus : 0) & 1) == 1;
    }

    public void e(boolean z16) {
        this.f446357e = z16;
    }
}
