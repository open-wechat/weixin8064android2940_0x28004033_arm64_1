package yu4;

import android.database.CharArrayBuffer;
import android.database.ContentObserver;
import android.database.DataSetObserver;
import android.util.SparseArray;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.g3;
import com.tencent.wcdb.AbstractCursor;
import com.tencent.wcdb.DatabaseUtils;
import com.tencent.wcdb.database.SQLiteCursorDriver;
import com.tencent.wcdb.database.SQLiteDatabase;
import com.tencent.wcdb.support.Log;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes10.dex */
public class k extends AbstractCursor implements e {

    /* renamed from: r */
    public static final SQLiteDatabase.CursorFactory f439817r = new i();

    /* renamed from: d */
    public final String[] f439818d;

    /* renamed from: e */
    public final n f439819e;

    /* renamed from: f */
    public final SQLiteCursorDriver f439820f;

    /* renamed from: h */
    public Map f439822h;

    /* renamed from: m */
    public j f439824m;

    /* renamed from: n */
    public boolean f439825n;

    /* renamed from: o */
    public b f439826o;

    /* renamed from: p */
    public d f439827p;

    /* renamed from: q */
    public boolean f439828q;

    /* renamed from: g */
    public int f439821g = -1;

    /* renamed from: i */
    public int f439823i = 3000;

    public k(SQLiteCursorDriver sQLiteCursorDriver, String str, n nVar) {
        if (nVar == null) {
            throw new IllegalArgumentException("query object cannot be null");
        }
        this.f439820f = sQLiteCursorDriver;
        this.f439822h = null;
        this.f439819e = nVar;
        String[] columnNames = nVar.getColumnNames();
        this.f439818d = columnNames;
        this.mRowIdColumnIndex = DatabaseUtils.findRowIdColumnIndex(columnNames);
    }

    @Override // yu4.e
    public a A1(Object obj) {
        if (!this.f439825n) {
            Log.e("WCDB.SQLiteNewCursor", "newcursor getItemByKey error " + obj);
            return null;
        }
        b bVar = this.f439826o;
        if (bVar == null) {
            Log.e("WCDB.SQLiteNewCursor", "newcursor error getItemByKey window is null");
            return null;
        }
        HashMap map = bVar.f439800e;
        if (map == null) {
            return null;
        }
        return (a) map.get(obj);
    }

    @Override // yu4.e
    public void H1(int i16) {
        if (i16 > 15000 || i16 < 2000) {
            return;
        }
        this.f439823i = i16;
    }

    @Override // yu4.e
    public boolean O0(int i16) {
        if (!this.f439825n) {
            return false;
        }
        this.f439826o.getClass();
        return i16 <= 50;
    }

    @Override // yu4.e
    public boolean S0(Object obj, a aVar) {
        b bVar;
        boolean z16;
        boolean z17 = this.f439825n;
        if (!z17 || (bVar = this.f439826o) == null) {
            if (!z17) {
                this.f439827p.a();
            }
            return false;
        }
        if (!this.f439828q && (obj instanceof Object[]) && bVar.n0(obj)) {
            Object[] objArr = (Object[]) obj;
            this.f439821g -= objArr.length;
            this.f439823i -= objArr.length;
        }
        b bVar2 = this.f439826o;
        bVar2.getClass();
        HashMap map = bVar2.f439800e;
        if (aVar != null) {
            Objects.toString(obj);
            aVar.toString();
            map.put(obj, aVar);
        } else if (obj instanceof Object[]) {
            Object[] objArr2 = (Object[]) obj;
            for (Object obj2 : objArr2) {
                map.remove(obj2);
            }
            SparseArray sparseArray = new SparseArray();
            int i16 = 0;
            for (int i17 = 0; i17 < bVar2.f439799d.size(); i17++) {
                int iKeyAt = bVar2.f439799d.keyAt(i17);
                Object objValueAt = bVar2.f439799d.valueAt(i17);
                int length = objArr2.length;
                int i18 = 0;
                while (true) {
                    if (i18 >= length) {
                        z16 = true;
                        break;
                    }
                    if (objArr2[i18].equals(objValueAt)) {
                        i16++;
                        z16 = false;
                        break;
                    }
                    i18++;
                }
                if (z16) {
                    sparseArray.put(iKeyAt - i16, objValueAt);
                } else {
                    m2.j("MicroMsg.CursorDataWindow", "newcursor delete index : " + i17 + " obj : " + objValueAt, null);
                }
            }
            if (bVar2.f439799d.size() != sparseArray.size()) {
                m2.j("MicroMsg.CursorDataWindow", "newcursor oldposition size :" + bVar2.f439799d.size() + " newposistion Size : " + sparseArray.size(), null);
            }
            bVar2.f439799d = sparseArray;
        } else {
            if (bVar2.f439801f == null) {
                bVar2.f439801f = new ArrayList();
            }
            if (!bVar2.f439801f.contains(obj)) {
                bVar2.f439801f.add(obj);
                m2.j("MicroMsg.CursorDataWindow", "newcursor cursor clearData : " + obj, null);
            }
            map.remove(obj);
        }
        return false;
    }

    @Override // yu4.e
    public HashMap W() {
        return this.f439826o.f439800e;
    }

    /* JADX WARN: Code restructure failed: missing block: B:187:0x00d4, code lost:
    
        if (r4 != false) goto L189;
     */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x00d6, code lost:
    
        r0 = r0 + r14.step(Integer.MAX_VALUE);
     */
    /* JADX WARN: Code restructure failed: missing block: B:189:0x00de, code lost:
    
        r14.reset(true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x00e1, code lost:
    
        r2.releaseReference();
        r14.releaseReference();
     */
    /* JADX WARN: Code restructure failed: missing block: B:238:0x01b9, code lost:
    
        if (r11 != false) goto L240;
     */
    /* JADX WARN: Code restructure failed: missing block: B:239:0x01bb, code lost:
    
        r0 = r0 + r14.step(Integer.MAX_VALUE);
     */
    /* JADX WARN: Code restructure failed: missing block: B:240:0x01c3, code lost:
    
        r5 = r0;
        r14.reset(true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:277:?, code lost:
    
        return r0;
     */
    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:154:0x005e A[Catch: all -> 0x00eb, SQLiteException -> 0x00ed, IllegalStateException -> 0x0114, TryCatch #1 {SQLiteException -> 0x00ed, blocks: (B:148:0x0036, B:150:0x003c, B:152:0x0056, B:154:0x005e, B:156:0x0064, B:158:0x006a, B:164:0x0078, B:166:0x0080, B:167:0x0084, B:168:0x008c, B:169:0x008d, B:171:0x0095), top: B:251:0x0036 }] */
    /* JADX WARN: Removed duplicated region for block: B:213:0x015d A[Catch: all -> 0x01cb, SQLiteException -> 0x01cd, TryCatch #0 {SQLiteException -> 0x01cd, blocks: (B:210:0x0143, B:212:0x0149, B:213:0x015d, B:215:0x0166, B:217:0x016c, B:219:0x0173, B:227:0x0183, B:234:0x01aa, B:228:0x0188, B:229:0x018d, B:230:0x018e, B:231:0x0194, B:232:0x019e, B:235:0x01b1, B:239:0x01bb, B:240:0x01c3), top: B:250:0x0143, outer: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:256:0x00d2 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int a(int r19) {
        /*
            Method dump skipped, instructions count: 503
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: yu4.k.a(int):int");
    }

    @Override // com.tencent.wcdb.AbstractCursor
    public void checkPosition() {
        super.checkPosition();
    }

    @Override // com.tencent.wcdb.AbstractCursor, com.tencent.wcdb.Cursor, android.database.Cursor, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        super.close();
        synchronized (this) {
            this.f439819e.close();
            this.f439820f.cursorClosed();
        }
    }

    @Override // com.tencent.wcdb.AbstractCursor, com.tencent.wcdb.Cursor, android.database.Cursor
    public void copyStringToBuffer(int i16, CharArrayBuffer charArrayBuffer) {
    }

    @Override // com.tencent.wcdb.AbstractCursor, com.tencent.wcdb.Cursor, android.database.Cursor
    public void deactivate() {
        super.deactivate();
        this.f439820f.cursorDeactivated();
    }

    @Override // com.tencent.wcdb.AbstractCursor
    public void finalize() {
        try {
            if (this.f439826o != null) {
                close();
            }
        } finally {
            super.finalize();
        }
    }

    @Override // com.tencent.wcdb.AbstractCursor, com.tencent.wcdb.Cursor, android.database.Cursor
    public byte[] getBlob(int i16) {
        if (this.f439825n) {
            return null;
        }
        return this.f439827p.getBlob(i16);
    }

    @Override // com.tencent.wcdb.AbstractCursor, com.tencent.wcdb.Cursor, android.database.Cursor
    public int getColumnIndex(String str) {
        if (this.f439822h == null) {
            String[] strArr = this.f439818d;
            int length = strArr.length;
            HashMap map = new HashMap(length, 1.0f);
            for (int i16 = 0; i16 < length; i16++) {
                map.put(strArr[i16], Integer.valueOf(i16));
            }
            this.f439822h = map;
        }
        int iLastIndexOf = str.lastIndexOf(46);
        if (iLastIndexOf != -1) {
            Log.e("WCDB.SQLiteNewCursor", "requesting column name with table name -- ".concat(str), new Exception());
            str = str.substring(iLastIndexOf + 1);
        }
        Integer num = (Integer) this.f439822h.get(str);
        if (num != null) {
            return num.intValue();
        }
        return -1;
    }

    @Override // com.tencent.wcdb.AbstractCursor, com.tencent.wcdb.Cursor, android.database.Cursor
    public String[] getColumnNames() {
        return this.f439818d;
    }

    @Override // com.tencent.wcdb.AbstractCursor, com.tencent.wcdb.Cursor, android.database.Cursor
    public int getCount() {
        if (this.f439821g == -1) {
            int iA = a(0);
            this.f439821g = iA;
            b bVar = this.f439826o;
            if (bVar != null) {
                this.f439828q = iA != -1 && iA == bVar.f439799d.size();
            }
        }
        if (!this.f439825n || !this.f439828q) {
            return this.f439821g;
        }
        b bVar2 = this.f439826o;
        if (bVar2 == null) {
            return 0;
        }
        return bVar2.f439799d.size();
    }

    @Override // com.tencent.wcdb.AbstractCursor, com.tencent.wcdb.Cursor, android.database.Cursor
    public double getDouble(int i16) {
        if (this.f439825n) {
            return 0.0d;
        }
        return this.f439827p.getDouble(i16);
    }

    @Override // com.tencent.wcdb.AbstractCursor, com.tencent.wcdb.Cursor, android.database.Cursor
    public float getFloat(int i16) {
        if (this.f439825n) {
            return 0.0f;
        }
        return this.f439827p.getFloat(i16);
    }

    @Override // com.tencent.wcdb.AbstractCursor, com.tencent.wcdb.Cursor, android.database.Cursor
    public int getInt(int i16) {
        if (this.f439825n) {
            return 0;
        }
        return this.f439827p.getInt(i16);
    }

    @Override // yu4.e
    public a getItem(int i16) {
        b bVar = this.f439826o;
        if (bVar == null) {
            return null;
        }
        if (!(bVar.f439799d.indexOfKey(i16) > -1)) {
            m2.e("MicroMsg.CursorDataWindow", "newcursor cursor getItem error: pos " + i16 + " loaded num :" + bVar.f439799d.size(), null);
            return null;
        }
        Object obj = bVar.f439799d.get(i16);
        HashMap map = bVar.f439800e;
        a aVar = (a) map.get(obj);
        if (aVar != null) {
            return aVar;
        }
        m2.j("MicroMsg.CursorDataWindow", "get data null %s", obj);
        ArrayList arrayList = bVar.f439801f;
        if (arrayList != null && !arrayList.isEmpty()) {
            ArrayList arrayList2 = bVar.f439801f;
            j jVar = ((h) bVar).f439816h.f439824m;
            ArrayList arrayListU = jVar != null ? ((g3) ((l) jVar).f439829a).f195523c.u(arrayList2) : null;
            if (arrayListU != null) {
                for (int i17 = 0; i17 < arrayListU.size(); i17++) {
                    a aVar2 = (a) arrayListU.get(i17);
                    if (aVar2 != null) {
                        map.put(aVar2.getKey(), aVar2);
                    } else {
                        m2.e("MicroMsg.CursorDataWindow", "newcursor obj is null", null);
                    }
                }
            }
            bVar.f439801f.clear();
        }
        a aVar3 = (a) map.get(obj);
        if (aVar3 == null) {
            m2.e("MicroMsg.CursorDataWindow", "newcursor error obj : " + obj + "pos:" + i16, null);
        }
        return aVar3;
    }

    @Override // com.tencent.wcdb.AbstractCursor, com.tencent.wcdb.Cursor, android.database.Cursor
    public long getLong(int i16) {
        if (this.f439825n) {
            return 0L;
        }
        return this.f439827p.getLong(i16);
    }

    @Override // com.tencent.wcdb.AbstractCursor, com.tencent.wcdb.Cursor, android.database.Cursor
    public short getShort(int i16) {
        if (this.f439825n) {
            return (short) 0;
        }
        return this.f439827p.getShort(i16);
    }

    @Override // com.tencent.wcdb.AbstractCursor, com.tencent.wcdb.Cursor, android.database.Cursor
    public String getString(int i16) {
        if (this.f439825n) {
            return null;
        }
        return this.f439827p.getString(i16);
    }

    @Override // com.tencent.wcdb.AbstractCursor, com.tencent.wcdb.Cursor, android.database.Cursor
    public boolean isNull(int i16) {
        if (this.f439825n) {
            return false;
        }
        return this.f439827p.isNull(i16);
    }

    @Override // yu4.e
    public boolean n0(Object obj) {
        b bVar;
        if (this.f439825n && (bVar = this.f439826o) != null) {
            return bVar.n0(obj);
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0016  */
    @Override // com.tencent.wcdb.AbstractCursor, com.tencent.wcdb.CrossProcessCursor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onMove(int r7, int r8) {
        /*
            r6 = this;
            boolean r7 = r6.f439825n
            r0 = 0
            r1 = 1
            if (r7 == 0) goto L1e
            yu4.b r7 = r6.f439826o
            if (r7 == 0) goto L16
            android.util.SparseArray r7 = r7.f439799d
            int r7 = r7.indexOfKey(r8)
            r2 = -1
            if (r7 <= r2) goto L14
            r0 = r1
        L14:
            if (r0 != 0) goto L5b
        L16:
            int r7 = r6.f439823i
            int r8 = r8 / r7
            int r8 = r8 * r7
            r6.a(r8)
            goto L5b
        L1e:
            yu4.d r7 = r6.f439827p
            if (r7 != 0) goto L2d
            if (r7 != 0) goto L2d
            yu4.d r7 = new yu4.d
            java.lang.String[] r2 = r6.f439818d
            r7.<init>(r2)
            r6.f439827p = r7
        L2d:
            yu4.d r7 = r6.f439827p
            int r2 = r7.f439810g
            int r3 = r8 / r2
            android.util.SparseArray r4 = r7.f439808e
            int r5 = r4.indexOfKey(r3)
            if (r5 >= 0) goto L3c
            goto L4c
        L3c:
            int r2 = r8 % r2
            int r7 = r7.f439809f
            int r2 = r2 * r7
            java.lang.Object r7 = r4.get(r3)
            java.lang.Object[] r7 = (java.lang.Object[]) r7
            r7 = r7[r2]
            if (r7 == 0) goto L4c
            r0 = r1
        L4c:
            if (r0 != 0) goto L56
            int r7 = r6.f439823i
            int r0 = r8 / r7
            int r0 = r0 * r7
            r6.a(r0)
        L56:
            yu4.d r7 = r6.f439827p
            r7.moveToPosition(r8)
        L5b:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: yu4.k.onMove(int, int):boolean");
    }

    @Override // yu4.e
    public void r(boolean z16) {
        this.f439825n = z16;
    }

    @Override // com.tencent.wcdb.AbstractCursor, com.tencent.wcdb.Cursor, android.database.Cursor
    public void registerContentObserver(ContentObserver contentObserver) {
    }

    @Override // com.tencent.wcdb.AbstractCursor, com.tencent.wcdb.Cursor, android.database.Cursor
    public void registerDataSetObserver(DataSetObserver dataSetObserver) {
    }

    @Override // com.tencent.wcdb.AbstractCursor, com.tencent.wcdb.Cursor, android.database.Cursor
    public boolean requery() {
        if (isClosed()) {
            return false;
        }
        synchronized (this) {
            try {
                if (!this.f439819e.getDatabase().isOpen()) {
                    return false;
                }
                b bVar = this.f439826o;
                if (bVar != null) {
                    m2.j("MicroMsg.CursorDataWindow", "clearData", null);
                    bVar.f439799d.clear();
                    bVar.f439800e.clear();
                }
                this.mPos = -1;
                this.f439821g = -1;
                this.f439820f.cursorRequeried(this);
                try {
                    return super.requery();
                } catch (IllegalStateException e16) {
                    Log.w("WCDB.SQLiteNewCursor", "requery() failed " + e16.getMessage(), e16);
                    return false;
                }
            } catch (Throwable th6) {
                throw th6;
            }
        }
    }

    @Override // yu4.e
    public boolean s() {
        return this.f439828q;
    }

    @Override // yu4.e
    public SparseArray[] t1() {
        if (this.f439825n) {
            return new SparseArray[]{this.f439826o.f439799d};
        }
        return null;
    }

    @Override // com.tencent.wcdb.AbstractCursor, com.tencent.wcdb.Cursor, android.database.Cursor
    public void unregisterContentObserver(ContentObserver contentObserver) {
    }

    @Override // com.tencent.wcdb.AbstractCursor, com.tencent.wcdb.Cursor, android.database.Cursor
    public void unregisterDataSetObserver(DataSetObserver dataSetObserver) {
    }

    @Override // yu4.e
    public void w0(j jVar) {
        this.f439824m = jVar;
    }
}
