package yp3;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wcdb.Cursor;
import com.tencent.wcdb.database.SQLiteDatabase;
import rg0.j1;

/* loaded from: classes10.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public static final k f438370a = new k();

    /* JADX WARN: Code restructure failed: missing block: B:64:0x019c, code lost:
    
        throw new oh5.j();
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x019d, code lost:
    
        r19 = r3;
        r20 = r6;
        r4 = ph5.c0.h(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x01a7, code lost:
    
        if ((-1) >= r4) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x01a9, code lost:
    
        r5 = (yp3.f) r9.get(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x01b6, code lost:
    
        if ((r5.f438360c + r5.f438361d) <= 8) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x01b8, code lost:
    
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ListFile", wk5.i0.q("  ", r4) + '[' + r5.f438359b + " bytes, " + r5.f438361d + " dirs, " + r5.f438360c + " files | " + r5.f438358a + ']', null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x01f8, code lost:
    
        r9.remove(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x01fb, code lost:
    
        r4 = r4 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x01fe, code lost:
    
        r3 = r19;
        r6 = r20;
        r4 = 0;
        r5 = false;
     */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v2, types: [com.tencent.mm.vfs.b8, java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final boolean b(android.os.CancellationSignal r29) {
        /*
            Method dump skipped, instructions count: 540
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: yp3.k.b(android.os.CancellationSignal):boolean");
    }

    public final void a() {
        int i16;
        int i17;
        SQLiteDatabase sQLiteDatabaseR = j1.u().f345459f.r();
        Cursor cursorRawQuery = sQLiteDatabaseR.rawQuery("SELECT name,sum(pgsize) FROM dbstat GROUP BY name ORDER BY sum(pgsize) DESC", null);
        while (true) {
            i16 = 1;
            i17 = 0;
            if (!cursorRawQuery.moveToNext()) {
                break;
            }
            m2.j("MicroMsg.ListFile", "name = " + cursorRawQuery.getString(0) + ", size = " + cursorRawQuery.getLong(1), null);
        }
        cursorRawQuery.close();
        Cursor cursorRawQuery2 = sQLiteDatabaseR.rawQuery("SELECT type,sum(1),sum(length(hex(content))/2) as contentSize,sum(length(hex(lvbuffer))/2),sum(length(hex(reserved))/2) FROM message GROUP BY type ORDER BY contentSize DESC", null);
        while (cursorRawQuery2.moveToNext()) {
            long j16 = cursorRawQuery2.getLong(i17);
            long j17 = cursorRawQuery2.getLong(i16);
            long j18 = cursorRawQuery2.getLong(2);
            long j19 = cursorRawQuery2.getLong(3);
            long j26 = cursorRawQuery2.getLong(4);
            m2.j("MicroMsg.ListFile", "type = " + j16 + ", count = " + j17 + ", contentSize = " + j18 + ", lvbufferSize = " + j19 + ", reservedSize = " + j26 + ", sumSize = " + (j18 + j19 + j26), null);
            i16 = 1;
            i17 = 0;
        }
        cursorRawQuery2.close();
    }
}
