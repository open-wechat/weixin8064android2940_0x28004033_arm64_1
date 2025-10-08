package yi0;

import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.i9;
import ht4.i0;
import ht4.l0;
import java.util.LinkedList;
import xu4.a0;

/* loaded from: classes7.dex */
public class e extends l0 implements c {

    /* renamed from: f, reason: collision with root package name */
    public static final String[] f437026f = {l0.getCreateSQLs(d.f437025z, "LiveTipsBar")};

    /* renamed from: g, reason: collision with root package name */
    public static e f437027g;

    /* renamed from: d, reason: collision with root package name */
    public final i0 f437028d;

    /* renamed from: e, reason: collision with root package name */
    public b f437029e;

    public e(a0 a0Var) {
        super(a0Var, d.f437025z, "LiveTipsBar", null);
        this.f437028d = a0Var;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jB = a0Var.b(Thread.currentThread().getId());
        System.currentTimeMillis();
        a0Var.i("LiveTipsBar", "CREATE INDEX IF NOT EXISTS HostRoom ON LiveTipsBar ( hostRoomId )");
        System.currentTimeMillis();
        a0Var.h(jB);
        m2.j("MicroMsg.LiveTipsBarStorage", "executeInitSQL last time[%d]", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    public void G0(long j16) {
        b bVar;
        a0 a0Var = (a0) this.f437028d;
        String str = null;
        Cursor cursorA = a0Var.a("SELECT * FROM LiveTipsBar WHERE liveId = '" + j16 + "'", null, 0);
        if (cursorA != null) {
            if (cursorA.moveToFirst()) {
                d dVar = new d();
                dVar.convertFrom(cursorA);
                str = dVar.field_hostRoomId;
            }
            cursorA.close();
        }
        int iDelete = a0Var.delete("LiveTipsBar", "liveId= ? ", new String[]{"" + j16});
        if (iDelete < 0) {
            m2.e("MicroMsg.LiveTipsBarStorage", "deleteByLiveId failed, result:%d", Integer.valueOf(iDelete));
        } else {
            Object[] objArr = new Object[3];
            objArr[0] = Long.valueOf(j16);
            objArr[1] = str != null ? str : "";
            objArr[2] = Boolean.valueOf(this.f437029e == null);
            m2.j("MicroMsg.LiveTipsBarStorage", "deleteByLiveId success, liveId:%d, hostRoomId:%s, liveTipsBarNotify null:%b", objArr);
        }
        if (str == null || (bVar = this.f437029e) == null) {
            return;
        }
        ((i9) bVar).a(str);
    }

    public LinkedList O0(String str) {
        LinkedList linkedList = new LinkedList();
        Cursor cursorA = ((a0) this.f437028d).a("SELECT * FROM LiveTipsBar WHERE hostRoomId = '" + str + "' ORDER BY timeStamp", null, 0);
        if (cursorA == null) {
            m2.e("MicroMsg.LiveTipsBarStorage", "getTipsBarDataByHostRoomId failed, hostRoomId:%s", str);
            return linkedList;
        }
        while (cursorA.moveToNext()) {
            d dVar = new d();
            dVar.convertFrom(cursorA);
            linkedList.add(dVar);
        }
        cursorA.close();
        return linkedList;
    }

    public boolean x0() {
        boolean zI = ((a0) this.f437028d).i("LiveTipsBar", "delete from LiveTipsBar");
        m2.j("MicroMsg.LiveTipsBarStorage", "deleteAllData, result:%b", Boolean.valueOf(zI));
        return zI;
    }
}
