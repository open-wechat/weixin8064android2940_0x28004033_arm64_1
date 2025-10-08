package zu2;

import android.database.Cursor;
import bv4.n0;
import com.tencent.mm.plugin.game.p1;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import vt2.s1;

/* loaded from: classes9.dex */
public final class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public static final c f447557d = new c();

    @Override // java.lang.Runnable
    public final void run() {
        Long lValueOf;
        j jVarBa = ((p1) ((s1) n0.c(s1.class))).Ba();
        jVarBa.getClass();
        String str = "select intervalSeconds - abs(" + x8.i1() + " - checkCgiTime) as diffTime from GameResourceDownload order by diffTime asc";
        m2.j("MicroMsg.GameResourceDownloadStorage", "getMinCheckInterval, sql: " + str, null);
        Cursor cursorRawQuery = jVarBa.rawQuery(str, new String[0]);
        if (cursorRawQuery == null) {
            lValueOf = null;
        } else {
            lValueOf = cursorRawQuery.moveToNext() ? Long.valueOf(cursorRawQuery.getLong(0)) : null;
            cursorRawQuery.close();
        }
        if (lValueOf == null) {
            g.f447569b.d();
            return;
        }
        long jLongValue = lValueOf.longValue();
        m2.j("MicroMsg.GameResourceDownloadManager", "resetCheckTimer, interval:" + jLongValue, null);
        e4 e4Var = g.f447569b;
        e4Var.d();
        if (jLongValue <= 0) {
            g.a(g.f447568a);
        } else {
            long j16 = jLongValue * 1000;
            e4Var.c(j16, j16);
        }
        lValueOf.longValue();
    }
}
