package zr2;

import ai5.b;
import android.database.Cursor;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import e10.q;
import ht4.l0;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.o;
import mh0.g;
import nt0.kc;
import rg0.j1;
import xr2.c0;
import xu4.a0;
import yr2.j;

/* loaded from: classes7.dex */
public final class a extends l0 {

    /* renamed from: d */
    public static final a f447209d = new a();

    /* renamed from: e */
    public static final a0 f447210e;

    /* renamed from: f */
    public static final ConcurrentHashMap f447211f;

    static {
        a0 a0Var = j1.u().f345459f;
        o.d(a0Var);
        f447210e = a0Var;
        f447211f = new ConcurrentHashMap();
    }

    public a() {
        super(j1.u().f345459f, j.D, "ForceNotifyData", new String[]{"DROP INDEX IF EXISTS statusIndex", "CREATE INDEX IF NOT EXISTS userNameIndex ON ForceNotifyData(UserName)", "CREATE INDEX IF NOT EXISTS forcePushIdIndex ON ForceNotifyData(ForcePushId)", "CREATE INDEX IF NOT EXISTS ForceNotifyData_statusIndex ON ForceNotifyData(Status)", "CREATE INDEX IF NOT EXISTS expireTimeIndex ON ForceNotifyData(ExpiredTime)"});
    }

    public final j G0(String forcePushId) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        o.g(forcePushId, "forcePushId");
        m2.j("MicroMsg.ForceNotifyStorage", "getById(" + forcePushId + ')', null);
        Cursor cursorK = f447210e.k("ForceNotifyData", new String[]{"*"}, "ForcePushId=?", new String[]{forcePushId}, null, null, "ExpiredTime Desc", 2);
        j jVar = new j();
        try {
            cursorK.moveToFirst();
            if (cursorK.isAfterLast()) {
                b.a(cursorK, null);
                return null;
            }
            jVar.convertFrom(cursorK);
            b.a(cursorK, null);
            return jVar;
        } finally {
        }
    }

    @Override // ht4.l0
    /* renamed from: O0 */
    public boolean replace(j info) {
        o.g(info, "info");
        boolean zReplace = super.replace(info);
        if (zReplace) {
            String field_ForcePushId = info.field_ForcePushId;
            o.f(field_ForcePushId, "field_ForcePushId");
            g.f304931a.k(field_ForcePushId, new mh0.b(field_ForcePushId, info.field_CreateTime, info.field_ExpiredTime, info.field_Status, info.field_Type));
        }
        return zReplace;
    }

    public final void R0(String forcePushId, int i16) {
        o.g(forcePushId, "forcePushId");
        m2.j("MicroMsg.ForceNotifyStorage", "updateStatus(" + forcePushId + ", " + i16 + ')', null);
        j jVar = new j();
        jVar.field_ForcePushId = forcePushId;
        if (get(jVar, new String[0])) {
            jVar.field_Status = i16;
            m2.j("MicroMsg.ForceNotifyStorage", "[updateStatus] ret:%s %s", Long.valueOf(f447210e.d("ForceNotifyData", "ForcePushId", jVar.convertTo())), jVar);
            f447211f.put(forcePushId, jVar);
            doNotify();
            String field_ForcePushId = jVar.field_ForcePushId;
            o.f(field_ForcePushId, "field_ForcePushId");
            g.f304931a.k(field_ForcePushId, new mh0.b(field_ForcePushId, jVar.field_CreateTime, jVar.field_ExpiredTime, jVar.field_Status, jVar.field_Type));
        }
    }

    public final boolean e(String forcePushId) {
        o.g(forcePushId, "forcePushId");
        m2.j("MicroMsg.ForceNotifyStorage", "delete(" + forcePushId + ')', null);
        if (f447210e.delete("ForceNotifyData", "ForcePushId=?", new String[]{forcePushId}) < 0) {
            return false;
        }
        f447211f.remove(forcePushId);
        doNotify();
        r4 r4VarA = g.f304931a.e().a();
        if (r4VarA != null) {
            r4VarA.remove(forcePushId);
        }
        m2.j("MicroMsg.LightPushKV", "deleteLightPushForceNotifyData forcePushId = %s", forcePushId);
        return true;
    }

    public final void x0() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        m2.j("MicroMsg.ForceNotifyStorage", "deleteExpireInfo()", null);
        if (!j1.a() || n0.c(q.class) == null) {
            return;
        }
        Cursor cursorK = f447210e.k("ForceNotifyData", new String[]{"*"}, "ExpiredTime<=?", new String[]{String.valueOf(kc.c())}, null, null, null, 2);
        try {
            cursorK.moveToFirst();
            while (!cursorK.isAfterLast()) {
                j jVar = new j();
                jVar.convertFrom(cursorK);
                ((c0) ((q) n0.c(q.class))).aa(jVar.field_ForcePushId, 5, kc.c() / 1000);
                cursorK.moveToNext();
            }
            b.a(cursorK, null);
            m2.j("MicroMsg.ForceNotifyStorage", "[deleteExpireInfo] ret:%s", Integer.valueOf(f447210e.delete("ForceNotifyData", "ExpiredTime<=?", new String[]{String.valueOf(kc.c())})));
        } catch (Throwable th6) {
            try {
                throw th6;
            } catch (Throwable th7) {
                b.a(cursorK, th6);
                throw th7;
            }
        }
    }
}
