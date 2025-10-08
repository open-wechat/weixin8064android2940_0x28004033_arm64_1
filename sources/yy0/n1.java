package yy0;

import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes10.dex */
public class n1 {

    /* renamed from: b, reason: collision with root package name */
    public static final n1 f440445b = new n1();

    /* renamed from: c, reason: collision with root package name */
    public static final AtomicBoolean f440446c = new AtomicBoolean(true);

    /* renamed from: a, reason: collision with root package name */
    public xu4.f f440447a;

    public final boolean a(xu4.f fVar, String str, String str2, String str3) {
        Exception exc = null;
        if (x8.K0(str)) {
            m2.e("TableIndexFixer", "[createIndex] rightTblName is wrong.", null);
            return false;
        }
        String strReplaceAll = str3.replaceAll(str2, str);
        try {
            fVar.e(strReplaceAll);
        } catch (Exception e16) {
            exc = e16;
            m2.e("TableIndexFixer", "CREATE INDEX, failure! sql=%s %s", strReplaceAll, exc);
            ql3.f.INSTANCE.idkeyStat(1457L, 5L, 1L, true);
            ql3.f.INSTANCE.c(20708, "1", 4, exc.getMessage() + "sql=" + strReplaceAll);
        }
        if (exc == null) {
            m2.j("TableIndexFixer", "CREATE INDEX, successfully! %s => %s", str3, strReplaceAll);
        }
        return exc == null;
    }

    public final boolean b(xu4.f fVar, String str, String str2) {
        try {
            fVar.e("DROP INDEX " + str);
            e = null;
        } catch (Exception e16) {
            e = e16;
            m2.e("TableIndexFixer", "DROP INDEX, failure! indexName=%s %s", str, e);
            ql3.f fVar2 = ql3.f.INSTANCE;
            fVar2.idkeyStat(1457L, 0L, 1L, true);
            fVar2.c(20708, "1", 0, e.getMessage() + " indexName=" + str);
        }
        if (e == null) {
            m2.j("TableIndexFixer", "DROP INDEX, successfully! indexName=%s, tblName=%s", str, str2);
        }
        return e == null;
    }

    public final int c(xu4.f fVar) {
        Cursor cursorT = fVar.t("select count(id) from ImgInfo2", null, 0, false);
        try {
            cursorT.moveToFirst();
            int i16 = cursorT.getInt(0);
            cursorT.close();
            return i16;
        } catch (Throwable th6) {
            if (cursorT != null) {
                try {
                    cursorT.close();
                } catch (Throwable th7) {
                    th6.addSuppressed(th7);
                }
            }
            throw th6;
        }
    }

    public final int d(xu4.f fVar) {
        Cursor cursorT = fVar.t("select count(filename) from videoinfo2", null, 0, false);
        try {
            cursorT.moveToFirst();
            int i16 = cursorT.getInt(0);
            cursorT.close();
            return i16;
        } catch (Throwable th6) {
            if (cursorT != null) {
                try {
                    cursorT.close();
                } catch (Throwable th7) {
                    th6.addSuppressed(th7);
                }
            }
            throw th6;
        }
    }
}
