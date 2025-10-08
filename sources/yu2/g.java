package yu2;

import com.tencent.wcdb.database.SQLiteStatement;
import kotlin.jvm.internal.o;

/* loaded from: classes4.dex */
public final class g extends su2.a {
    @Override // su2.d
    public String a() {
        return "INSERT OR REPLACE INTO `LocalGameReport` (`pkgName`,`lastReportTimeStamp`) VALUES (?,?)";
    }

    @Override // su2.a
    public void b(SQLiteStatement stmt, Object obj) {
        e entity = (e) obj;
        o.g(stmt, "stmt");
        o.g(entity, "entity");
        stmt.bindAllArgs(new Object[]{entity.field_pkgName, Long.valueOf(entity.field_lastReportTimeStamp)});
    }
}
