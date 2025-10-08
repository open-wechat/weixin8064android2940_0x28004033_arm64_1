package yk3;

import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import gl.m9;
import ht4.f0;
import ht4.i0;
import ht4.l0;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes10.dex */
public class d extends l0 {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f437492e = {l0.getCreateSQLs(c.D, "RemittanceRecord")};

    /* renamed from: f, reason: collision with root package name */
    public static final String[] f437493f = {"*", "rowid"};

    /* renamed from: g, reason: collision with root package name */
    public static final Map f437494g = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    public final i0 f437495d;

    public d(i0 i0Var) {
        super(i0Var, c.D, "RemittanceRecord", m9.f250991q);
        this.f437495d = i0Var;
    }

    public c G0(String str) {
        boolean zK0 = x8.K0(str);
        Map map = f437494g;
        if (!zK0 && ((HashMap) map).containsKey(str)) {
            return (c) ((HashMap) map).get(str);
        }
        c cVarX0 = x0(str);
        if (cVarX0 == null) {
            return null;
        }
        ((HashMap) map).put(str, cVarX0);
        return cVarX0;
    }

    @Override // ht4.l0
    /* renamed from: O0, reason: merged with bridge method [inline-methods] */
    public boolean replace(c cVar) {
        if (cVar != null) {
            Map map = f437494g;
            if (((HashMap) map).containsKey(cVar.field_transferId)) {
                ((HashMap) map).put(cVar.field_transferId, cVar);
            }
        }
        return super.replace(cVar);
    }

    @Override // ht4.l0
    public boolean delete(f0 f0Var, String[] strArr) {
        c cVar = (c) f0Var;
        if (cVar != null) {
            HashMap map = (HashMap) f437494g;
            if (map.containsKey(cVar.field_transferId)) {
                map.remove(cVar.field_transferId);
            }
        }
        return super.delete(cVar, strArr);
    }

    @Override // ht4.l0, ht4.g0
    public boolean insert(f0 f0Var) {
        c cVar = (c) f0Var;
        if (cVar != null) {
            HashMap map = (HashMap) f437494g;
            if (map.containsKey(cVar.field_transferId)) {
                map.put(cVar.field_transferId, cVar);
            }
        }
        return super.insert(cVar);
    }

    public c x0(String str) {
        if (x8.K0(str)) {
            return null;
        }
        Cursor cursorK = this.f437495d.k("RemittanceRecord", f437493f, "transferId=?", new String[]{str}, null, null, null, 2);
        try {
            try {
                if (cursorK.moveToFirst()) {
                    c cVar = new c();
                    cVar.convertFrom(cursorK);
                    return cVar;
                }
            } catch (Exception e16) {
                m2.n("MicroMsg.RemittanceSendRecordStorage", e16, "getRecordByTransferId error: %s", e16.getMessage());
            }
            return null;
        } finally {
            cursorK.close();
        }
    }
}
