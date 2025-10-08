package yu4;

import android.database.CharArrayBuffer;
import android.database.ContentObserver;
import android.database.DataSetObserver;
import android.util.SparseArray;
import com.tencent.wcdb.AbstractCursor;
import java.util.HashMap;

/* loaded from: classes10.dex */
public class g extends AbstractCursor implements e {

    /* renamed from: d, reason: collision with root package name */
    public final DataSetObserver f439813d = new f(this);

    /* renamed from: e, reason: collision with root package name */
    public e f439814e;

    /* renamed from: f, reason: collision with root package name */
    public final e[] f439815f;

    public g(e[] eVarArr) {
        this.f439815f = eVarArr;
        int i16 = 0;
        this.f439814e = eVarArr[0];
        while (true) {
            e[] eVarArr2 = this.f439815f;
            if (i16 >= eVarArr2.length) {
                return;
            }
            e eVar = eVarArr2[i16];
            if (eVar != null) {
                eVar.registerDataSetObserver(this.f439813d);
            }
            i16++;
        }
    }

    @Override // yu4.e
    public a A1(Object obj) {
        return this.f439814e.A1(obj);
    }

    @Override // yu4.e
    public void H1(int i16) {
        for (e eVar : this.f439815f) {
            if (eVar != null) {
                eVar.H1(i16);
            }
        }
    }

    @Override // yu4.e
    public boolean O0(int i16) {
        boolean z16 = true;
        for (e eVar : this.f439815f) {
            if (eVar != null && !eVar.O0(i16)) {
                z16 = false;
            }
        }
        return z16;
    }

    @Override // yu4.e
    public boolean S0(Object obj, a aVar) {
        boolean z16 = false;
        for (e eVar : this.f439815f) {
            if (eVar != null && eVar.S0(obj, aVar)) {
                z16 = true;
            }
        }
        return z16;
    }

    @Override // yu4.e
    public HashMap W() {
        return null;
    }

    @Override // com.tencent.wcdb.AbstractCursor, com.tencent.wcdb.Cursor, android.database.Cursor, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        for (e eVar : this.f439815f) {
            if (eVar != null) {
                eVar.close();
            }
        }
        super.close();
    }

    @Override // com.tencent.wcdb.AbstractCursor, com.tencent.wcdb.Cursor, android.database.Cursor
    public void copyStringToBuffer(int i16, CharArrayBuffer charArrayBuffer) {
    }

    @Override // com.tencent.wcdb.AbstractCursor, com.tencent.wcdb.Cursor, android.database.Cursor
    public void deactivate() {
        for (e eVar : this.f439815f) {
            if (eVar != null) {
                eVar.deactivate();
            }
        }
        super.deactivate();
    }

    @Override // com.tencent.wcdb.AbstractCursor, com.tencent.wcdb.Cursor, android.database.Cursor
    public byte[] getBlob(int i16) {
        return this.f439814e.getBlob(i16);
    }

    @Override // com.tencent.wcdb.AbstractCursor, com.tencent.wcdb.Cursor, android.database.Cursor
    public String[] getColumnNames() {
        e eVar = this.f439814e;
        return eVar != null ? eVar.getColumnNames() : new String[0];
    }

    @Override // com.tencent.wcdb.AbstractCursor, com.tencent.wcdb.Cursor, android.database.Cursor
    public int getCount() {
        int count = 0;
        for (e eVar : this.f439815f) {
            if (eVar != null) {
                count += eVar.getCount();
            }
        }
        return count;
    }

    @Override // com.tencent.wcdb.AbstractCursor, com.tencent.wcdb.Cursor, android.database.Cursor
    public double getDouble(int i16) {
        return this.f439814e.getDouble(i16);
    }

    @Override // com.tencent.wcdb.AbstractCursor, com.tencent.wcdb.Cursor, android.database.Cursor
    public float getFloat(int i16) {
        return this.f439814e.getFloat(i16);
    }

    @Override // com.tencent.wcdb.AbstractCursor, com.tencent.wcdb.Cursor, android.database.Cursor
    public int getInt(int i16) {
        return this.f439814e.getInt(i16);
    }

    @Override // yu4.e
    public a getItem(int i16) {
        e[] eVarArr = this.f439815f;
        int length = eVarArr.length;
        for (int i17 = 0; i17 < length; i17++) {
            int count = eVarArr[i17].getCount();
            if (i16 < count) {
                return eVarArr[i17].getItem(i16);
            }
            i16 -= count;
        }
        return null;
    }

    @Override // com.tencent.wcdb.AbstractCursor, com.tencent.wcdb.Cursor, android.database.Cursor
    public long getLong(int i16) {
        return this.f439814e.getLong(i16);
    }

    @Override // com.tencent.wcdb.AbstractCursor, com.tencent.wcdb.Cursor, android.database.Cursor
    public short getShort(int i16) {
        return this.f439814e.getShort(i16);
    }

    @Override // com.tencent.wcdb.AbstractCursor, com.tencent.wcdb.Cursor, android.database.Cursor
    public String getString(int i16) {
        return this.f439814e.getString(i16);
    }

    @Override // com.tencent.wcdb.AbstractCursor, com.tencent.wcdb.Cursor, android.database.Cursor
    public boolean isNull(int i16) {
        return this.f439814e.isNull(i16);
    }

    @Override // yu4.e
    public boolean n0(Object obj) {
        boolean z16 = false;
        for (e eVar : this.f439815f) {
            if (eVar != null && eVar.n0(obj)) {
                z16 = true;
            }
        }
        return z16;
    }

    @Override // com.tencent.wcdb.AbstractCursor, com.tencent.wcdb.CrossProcessCursor
    public boolean onMove(int i16, int i17) {
        this.f439814e = null;
        e[] eVarArr = this.f439815f;
        int length = eVarArr.length;
        int i18 = 0;
        int count = 0;
        while (true) {
            if (i18 >= length) {
                break;
            }
            e eVar = eVarArr[i18];
            if (eVar != null) {
                if (i17 < eVar.getCount() + count) {
                    this.f439814e = eVarArr[i18];
                    break;
                }
                count += eVarArr[i18].getCount();
            }
            i18++;
        }
        e eVar2 = this.f439814e;
        if (eVar2 != null) {
            return eVar2.moveToPosition(i17 - count);
        }
        return false;
    }

    @Override // yu4.e
    public void r(boolean z16) {
        for (e eVar : this.f439815f) {
            if (eVar != null) {
                eVar.r(z16);
            }
        }
    }

    @Override // com.tencent.wcdb.AbstractCursor, com.tencent.wcdb.Cursor, android.database.Cursor
    public void registerContentObserver(ContentObserver contentObserver) {
        for (e eVar : this.f439815f) {
            if (eVar != null) {
                eVar.registerContentObserver(contentObserver);
            }
        }
    }

    @Override // com.tencent.wcdb.AbstractCursor, com.tencent.wcdb.Cursor, android.database.Cursor
    public void registerDataSetObserver(DataSetObserver dataSetObserver) {
        for (e eVar : this.f439815f) {
            if (eVar != null) {
                eVar.registerDataSetObserver(dataSetObserver);
            }
        }
    }

    @Override // com.tencent.wcdb.AbstractCursor, com.tencent.wcdb.Cursor, android.database.Cursor
    public boolean requery() {
        for (e eVar : this.f439815f) {
            if (eVar != null && !eVar.requery()) {
                return false;
            }
        }
        return true;
    }

    @Override // yu4.e
    public boolean s() {
        boolean z16 = true;
        for (e eVar : this.f439815f) {
            if (eVar != null && !eVar.s()) {
                z16 = false;
            }
        }
        return z16;
    }

    @Override // yu4.e
    public SparseArray[] t1() {
        e[] eVarArr = this.f439815f;
        int length = eVarArr.length;
        SparseArray[] sparseArrayArr = new SparseArray[length];
        for (int i16 = 0; i16 < length; i16++) {
            SparseArray[] sparseArrayArrT1 = eVarArr[i16].t1();
            sparseArrayArr[i16] = sparseArrayArrT1 != null ? sparseArrayArrT1[0] : null;
        }
        return sparseArrayArr;
    }

    @Override // com.tencent.wcdb.AbstractCursor, com.tencent.wcdb.Cursor, android.database.Cursor
    public void unregisterContentObserver(ContentObserver contentObserver) {
        for (e eVar : this.f439815f) {
            if (eVar != null) {
                eVar.unregisterContentObserver(contentObserver);
            }
        }
    }

    @Override // com.tencent.wcdb.AbstractCursor, com.tencent.wcdb.Cursor, android.database.Cursor
    public void unregisterDataSetObserver(DataSetObserver dataSetObserver) {
        for (e eVar : this.f439815f) {
            if (eVar != null) {
                eVar.unregisterDataSetObserver(dataSetObserver);
            }
        }
    }

    @Override // yu4.e
    public void w0(j jVar) {
        for (e eVar : this.f439815f) {
            if (eVar != null) {
                eVar.w0(jVar);
            }
        }
    }
}
