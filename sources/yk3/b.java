package yk3;

import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import ht4.i0;
import ht4.l0;

/* loaded from: classes4.dex */
public class b extends l0 {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f437489e = {l0.getCreateSQLs(a.f437488p, "DelayTransferRecord")};

    /* renamed from: f, reason: collision with root package name */
    public static final String[] f437490f = {"*", "rowid"};

    /* renamed from: d, reason: collision with root package name */
    public final i0 f437491d;

    public b(i0 i0Var) {
        super(i0Var, a.f437488p, "DelayTransferRecord", null);
        this.f437491d = i0Var;
    }

    public a x0(String str) {
        if (x8.K0(str)) {
            m2.j("MicroMsg.AARecordStorage", "empty transferId", null);
            return null;
        }
        Cursor cursorK = this.f437491d.k("DelayTransferRecord", f437490f, "transferId=?", new String[]{str}, null, null, null, 2);
        try {
            try {
                if (cursorK.moveToFirst()) {
                    a aVar = new a();
                    aVar.convertFrom(cursorK);
                    cursorK.close();
                    return aVar;
                }
            } catch (Exception e16) {
                m2.n("MicroMsg.AARecordStorage", e16, "", new Object[0]);
                if (cursorK != null) {
                }
            }
            cursorK.close();
            return null;
        } catch (Throwable th6) {
            if (cursorK != null) {
                cursorK.close();
            }
            throw th6;
        }
    }
}
