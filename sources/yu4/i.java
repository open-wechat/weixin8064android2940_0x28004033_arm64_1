package yu4;

import com.tencent.wcdb.Cursor;
import com.tencent.wcdb.database.SQLiteCursorDriver;
import com.tencent.wcdb.database.SQLiteDatabase;
import com.tencent.wcdb.database.SQLiteProgram;
import com.tencent.wcdb.support.CancellationSignal;

/* loaded from: classes10.dex */
public class i implements SQLiteDatabase.CursorFactory {
    @Override // com.tencent.wcdb.database.SQLiteDatabase.CursorFactory
    public Cursor newCursor(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteProgram sQLiteProgram) {
        return new k(sQLiteCursorDriver, str, (n) sQLiteProgram);
    }

    @Override // com.tencent.wcdb.database.SQLiteDatabase.CursorFactory
    public SQLiteProgram newQuery(SQLiteDatabase sQLiteDatabase, String str, Object[] objArr, CancellationSignal cancellationSignal) {
        return new n(sQLiteDatabase, str, objArr, cancellationSignal);
    }
}
